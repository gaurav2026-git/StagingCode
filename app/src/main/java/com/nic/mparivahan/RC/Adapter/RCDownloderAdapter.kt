package com.nic.mparivahan.RC.Adapter

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.provider.Settings
import android.util.Log
import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.nic.mparivahan.APIController
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.RC.Model.NrvDetails
import com.nic.mparivahan.RC.Model.RcModelsDet
import com.nic.mparivahan.RC.RcInterface.DeletMyRcRcDeletListner
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.RcUtils.RcUtilFields
import com.nic.mparivahan.RC.SharedRcScreen
import com.nic.mparivahan.RC.VirtualRcScreen
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.SecurityNexGen
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*


class RCDownloderAdapter(
    private var rc_details: ArrayList<Document>,
    private val context: Context,
    private val deletMyRcRcDeletListner: DeletMyRcRcDeletListner
) : RecyclerView.Adapter<RCDownloderAdapter.ViewHolder>() {
    var databasehelper = DatabaseHelper.getInstance(context)
    lateinit var rcService: RcService
    var userSessionManager: UserSessionManager = UserSessionManager(context)


    // create new views
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.my_doc_item, parent, false)
        return ViewHolder(view)
    }

    fun removeItem(position: Int) {
        rc_details.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position, rc_details.size)
    }


    // binds the list items to a view
    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, @SuppressLint("RecyclerView") position: Int) {
        try {
            var languageKeySession = LanguageKeySession(context)

            var rc_numer: String = rc_details[position].rc
            var rc_details_db: NrvDetails? = databasehelper.get_Rc_details_for_RC_Id(rc_numer)

            if (rc_numer != null && rc_numer.isNotBlank()) {
                holder.rc_number.text = rc_details[position].rc
            }
            if (rc_details_db != null) {
                val rc_numer = rc_details_db.rc_regn_no
                val owner_name_val = rc_details_db.rc_owner_name
                val address_val = rc_details_db.rc_present_address
                val issue_date_val = rc_details_db.rc_regn_dt
                val valid_date_val = rc_details_db.rc_fit_upto

                holder.rc_number.text = rc_numer
                holder.owner_name.text = owner_name_val
                holder.address.text = address_val

                holder.issue_date.text = languageKeySession.getPrefsData(LanguageConstants.issue_date,"Issue Date")+" - " + issue_date_val
                holder.valid_upto.text = languageKeySession.getPrefsData(LanguageConstants.LABEL_DL_SERV_VALID_UPTO,"Valid Upto")+" - " + valid_date_val

            } else {
                val mId =
                    Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
                holder.progressBar.visibility = View.VISIBLE
                var doc_id = databasehelper.getDocIdByRc(rc_details[position].rc.trim())
                val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                    RcUtilFields.getReqUpdateRC(
                        userSessionManager.getID(),
                        doc_id,
                        mId,
                        userSessionManager.getMobileNo(),
                        userSessionManager.getCitizenToken()
                    ).toString()
                )
                rcService = RcService.getInstance(context)
                var currentTime: String = System.currentTimeMillis().toString()
                val response = rcService.UpdateVirtualRC(NapixCons.getNexgenNrapi()+ APIController.getInstance().VirtualRC(),requestBody, currentTime)
                response.enqueue(object : Callback<SecurityModle> {
                    override fun onResponse(
                        call: Call<SecurityModle>?,
                        response: Response<SecurityModle>?
                    ) {
                        holder.progressBar.visibility = View.GONE
                        try {
                            val res = response?.body()
                            var decryptedString: String =
                                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {

                                    SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(Base64.getDecoder().decode(res?.data))
                                    ).toString()
                                } else {
                                    com.nic.mparivahan.Security.SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(
                                            android.util.Base64.decode(
                                                res?.data,
                                                android.util.Base64.DEFAULT
                                            )
                                        )
                                    ).toString()
                                }
                            val gson = Gson()
                            val rcModle: RcModelsDet =
                                gson.fromJson(decryptedString.toString(), RcModelsDet::class.java)

                            if (rcModle?.statusCode.equals("NP001", true)) {

                                if (databasehelper.updateRCDetails(
                                        rc_details[position].rc.trim(),
                                        rcModle?.nrvDetails
                                    ) > 0
                                ) {
                                    notifyItemChanged(position)
                                    //	updateDashboardRc.onUpdateRecycleView(position)

                                }
                            } else {
                                holder.downloadButton.visibility = View.VISIBLE
                                holder.option_menu.visibility = View.GONE

                            }
                        } catch (e: Exception) {
                            holder.downloadButton.visibility = View.VISIBLE
                            holder.option_menu.visibility = View.GONE

                            Log.e("Error -- >002", e.toString())

                        }

                    }

                    override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                        holder.progressBar.visibility = View.GONE
                        holder.downloadButton.visibility = View.VISIBLE
                        holder.option_menu.visibility = View.GONE


                        Log.e("Error -- >001", t?.message.toString())
                    }
                })
            }

            holder.shareDoc.setOnClickListener {
            }


            holder.linear_parent.setOnClickListener {


            }


            holder.delet.setOnClickListener {


            }



            holder.update.setOnClickListener {


            }


            holder.downloadButton.setOnClickListener {

                holder.progressBar.visibility = View.VISIBLE
                holder.downloadButton.visibility = View.GONE
                val mId =
                    Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)

                var doc_id = databasehelper.getDocIdByRc(rc_details[position].rc.trim())
                val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                    RcUtilFields.getReqUpdateRC(
                        userSessionManager.getID(),
                        doc_id,
                        mId,
                        userSessionManager.getMobileNo(),
                        userSessionManager.getCitizenToken()
                    ).toString()
                )
                rcService = RcService.getInstance(context)
                var currentTime: String = System.currentTimeMillis().toString()
                val response = rcService.UpdateVirtualRC(NapixCons.getNexgenNrapi()+ APIController.getInstance().VirtualRC(),requestBody, currentTime)
                response.enqueue(object : Callback<SecurityModle> {
                    override fun onResponse(
                        call: Call<SecurityModle>?,
                        response: Response<SecurityModle>?
                    ) {
                        holder.progressBar.visibility = View.GONE
                        try {
                            val res = response?.body()
                            var decryptedString: String =
                                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {

                                    SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(Base64.getDecoder().decode(res?.data))
                                    ).toString()
                                } else {
                                    com.nic.mparivahan.Security.SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(
                                            android.util.Base64.decode(
                                                res?.data,
                                                android.util.Base64.DEFAULT
                                            )
                                        )
                                    ).toString()
                                }
                            val gson = Gson()
                            val rcModle: RcModelsDet =
                                gson.fromJson(decryptedString.toString(), RcModelsDet::class.java)

                            if (rcModle?.statusCode.equals("NP001", true)) {
                                holder.option_menu.visibility = View.VISIBLE
                                if (databasehelper.updateRCDetails(
                                        rc_details[position].rc.trim(),
                                        rcModle?.nrvDetails
                                    ) > 0
                                ) {
                                    notifyItemChanged(position)
                                    //	updateDashboardRc.onUpdateRecycleView(position)

                                }
                            } else {
                                holder.downloadButton.visibility = View.VISIBLE
                                holder.option_menu.visibility = View.GONE


                            }
                        } catch (e: Exception) {
                            holder.downloadButton.visibility = View.VISIBLE
                            holder.option_menu.visibility = View.GONE

                            Log.e("Error -- >002", e.toString())

                        }

                    }

                    override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                        holder.progressBar.visibility = View.GONE
                        holder.downloadButton.visibility = View.VISIBLE
                        holder.option_menu.visibility = View.GONE


                        Log.e("Error -- >001", t?.message.toString())
                    }
                })
            }


            // for pop up menu -- >
            holder.option_menu.setOnClickListener {

                val popup = PopupMenu(context, holder.option_menu)

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    popup.gravity = Gravity.END
                }
                popup.inflate(R.menu.menu_item_option)

                val menu1 : MenuItem = popup.menu.findItem(R.id.menu1)
                val menu2 : MenuItem = popup.menu.findItem(R.id.menu2)
                val menu3 : MenuItem = popup.menu.findItem(R.id.menu3)
                val menu4 : MenuItem = popup.menu.findItem(R.id.menu4)

                menu1.title = languageKeySession.getPrefsData(LanguageConstants.LABEL_VIEW,"View")
                menu2.title = languageKeySession.getPrefsData(LanguageConstants.LABEL_SHARE,"Share")
                menu3.title = languageKeySession.getPrefsData(LanguageConstants.refresh,"Refresh")
                menu4.title = languageKeySession.getPrefsData(LanguageConstants.delete,"Delete")


                popup.setOnMenuItemClickListener { item ->
                    when (item.itemId) {
                        R.id.menu1 -> {

                            var intent = Intent(context, VirtualRcScreen::class.java)
                            intent.putExtra("RcNumber", rc_numer)
                            context.startActivity(intent)
                        }
                        R.id.menu2 -> {

                            if (CheckConnection.checkForInternet(context)) {
                                var intent = Intent(context, SharedRcScreen::class.java)
                                intent.putExtra("RcNumber", rc_numer)
                                context.startActivity(intent)
                            } else {
                                Toast.makeText(
                                    context,
                                    context.getString(R.string.kindly_check_your_internet_connection),
                                    Toast.LENGTH_SHORT
                                ).show()

                            }
                        }
                        R.id.menu3 -> {
                            deletMyRcRcDeletListner.onUpateListner(rc_numer, position)
                        }

                        R.id.menu4 -> {

                            pop_up_confirm(
                                context,
                                languageKeySession.getPrefsData(
                                    LanguageConstants.sure_to_dlt,
                                    "Are you sure, You want to delete ?"
                                ),
                                rc_numer,
                                position
                            )

                        }
                    }
                    false
                }
                //displaying the popup
                //displaying the popup
                popup.show()


            }


        } catch (error: Exception) {

        }

    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return rc_details.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val shared_rc: TextView = itemView.findViewById(R.id.shared_rc)
        val update: ImageView = itemView.findViewById(R.id.update)
        val delet: ImageView = itemView.findViewById(R.id.delet)
        val rc_number: TextView = itemView.findViewById(R.id.rc_number)
        val owner_name: TextView = itemView.findViewById(R.id.owner_name)
        val address: TextView = itemView.findViewById(R.id.address)
        val issue_date: TextView = itemView.findViewById(R.id.issue_date)
        val valid_upto: TextView = itemView.findViewById(R.id.valid_upto)
        val linear_parent: LinearLayout = itemView.findViewById(R.id.linear_parent)
        val shareDoc: ImageView = itemView.findViewById(R.id.share_doc)
        val option_menu: ImageView = itemView.findViewById(R.id.option_menu)
        val progressBar: ProgressBar = itemView.findViewById(R.id.progress_bar)
        val downloadButton: ImageView = itemView.findViewById(R.id.download_rc)


    }


    private fun pop_up_confirm(
        context: Context?,
        message: String?,
        rc_number: String?,
        position: Int
    ) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.confirmation_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        var session = LanguageKeySession(context)

        val pop_up_msg = d.findViewById(R.id.pop_up_msg) as TextView
        val pop_up_proceed = d.findViewById(R.id.pop_up_proceed) as TextView
        val pop_up_cancel = d.findViewById(R.id.pop_up_cancel) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        pop_up_msg.text = message
/*
        pop_up_proceed.text = "Yes"
        pop_up_cancel.text = "No"
*/

        tv_title.text = session.getPrefsData( LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        pop_up_proceed.text = session.getPrefsData( LanguageConstants.RADIO_DL_SERV_YES,"Yes")
        pop_up_cancel.text = session.getPrefsData( LanguageConstants.RADIO_DL_SERV_NO,"No")


        pop_up_cancel.setOnClickListener {
            d.dismiss()
        }

        pop_up_proceed.setOnClickListener {

            d.dismiss()
            deletMyRcRcDeletListner.onDeletListnerMyRc(rc_number, position)


        }
        d.show()
    }

}
