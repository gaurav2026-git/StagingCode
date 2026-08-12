package com.nic.mparivahan.Dashboard.Adapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.provider.Settings
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardAlertViewDetails
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils.Companion.checkExpireBeforeAfter
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils.Companion.checkisvalidate
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils.Companion.is_ValidDate
import com.nic.mparivahan.Dashboard.Interface.UpdateDashboardRc
import com.nic.mparivahan.Dashboard.Interface.UpdateRC
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.RC.Model.NrvDetails
import com.nic.mparivahan.RC.Model.RcModelsDet
import com.nic.mparivahan.RC.RcInterface.DeletMyRcRcDeletListner
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.RcUtils.RcUtilFields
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
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*


class HomeAlertsAdapter(
    private var rc_details: ArrayList<Document>,
    private val context: Context,
    private val deletMyRcRcDeletListner: DeletMyRcRcDeletListner,
    private val updateDashboardRc: UpdateDashboardRc, private val updte: UpdateRC
) :
    RecyclerView.Adapter<HomeAlertsAdapter.ViewHolder>() {
    lateinit var rcService: RcService
    var rcModle: RcModelsDet? = null
    var databasehelper = DatabaseHelper.getInstance(context)
    var sessionManager: UserSessionManager = UserSessionManager(context)

    // create new views
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (rc_details.size > 1) {
            var view =
                LayoutInflater.from(parent.context).inflate(R.layout.home_alerts, parent, false)
            return ViewHolder(view)
        } else if (databasehelper.getDLDetailsList() != null) {
            var view =
                LayoutInflater.from(parent.context).inflate(R.layout.home_alerts, parent, false)
            return ViewHolder(view)
        } else {
            var view = LayoutInflater.from(parent.context)
                .inflate(R.layout.home_alert_single, parent, false)
            return ViewHolder(view)
        }

    }


    // binds the list items to a view
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        try {
            var sessionLanguage = LanguageKeySession(context)
            holder.progressBar.visibility = View.GONE
            val nrvDetails = databasehelper.get_Rc_details_for_RC_Id(rc_details[position].rc)
            holder.notify.text = sessionLanguage.getPrefsData(
                LanguageConstants.tap_notify,
                "We will notify you 30 days before the any validity expiry."
            )
            if (!DashUtils.is_Null(rc_details[position].rc) && nrvDetails == null) {
                holder.insurance_layout.visibility = View.GONE
                holder.progressBar.visibility = View.VISIBLE
                val mId =
                    Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
                var UserSessionManager = UserSessionManager(context)

                var doc_id = databasehelper.getDocIdByRc(rc_details[position].rc.trim())
                val requestBody: RequestBody = RequestBody.create(
                    "application/json".toMediaTypeOrNull(),
                    RcUtilFields.getReqUpdateRC(
                        sessionManager.getID(),
                        doc_id,
                        mId,
                        UserSessionManager.getMobileNo().toString(),
                        UserSessionManager.getCitizenToken()
                    ).toString()
                )
                rcService = RcService.getInstance(context)
                var currentTime: String = System.currentTimeMillis().toString()
                val response = rcService.UpdateVirtualRC(
                    NapixCons.getNexgenNrapi() + APIController.getInstance().VirtualRC(),
                    requestBody,
                    currentTime
                )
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
                                    SecurityNexGen.decryptWithAES(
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
                                }
                            } else {

                            }

                        } catch (e: Exception) {

                        }

                    }

                    override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                        holder.progressBar.visibility = View.GONE
                    }
                })
            } else {
                var rc_details_db: NrvDetails? =
                    databasehelper.get_Rc_details_for_RC_Id(rc_details[position].rc)
                holder.vehicle_text_alerts.text = rc_details_db?.rc_regn_no.toString()
                if (is_ValidDate(rc_details_db?.rc_insurance_upto.toString()) && checkisvalidate(
                        rc_details_db?.rc_insurance_upto.toString()
                    )
                ) {
                    Log.e("Test", "1")
                    holder.insurance_layout.visibility = View.VISIBLE
                    holder.service_name.text =
                        sessionLanguage.getPrefsData(LanguageConstants.Insurance, "Insurance")
                    var expired_txt =
                        checkExpireBeforeAfter(
                            context,
                            rc_details_db?.rc_insurance_upto.toString(),
                            " "
                        )
                    if (expired_txt.isBlank()) {
                        holder.expire_insurance.text = ""
                    } else {
                        holder.expire_insurance.text = expired_txt
                        changeColor(expired_txt, holder.expire_insurance)
                    }
                } else if (is_ValidDate(rc_details_db?.rc_pucc_upto.toString()) && checkisvalidate(
                        rc_details_db?.rc_pucc_upto.toString()
                    )
                ) {
                    var expired_txt =
                        checkExpireBeforeAfter(context, rc_details_db?.rc_pucc_upto.toString(), " ")
                    Log.e("Test", "2")

                    holder.service_name.text =
                        sessionLanguage.getPrefsData(LanguageConstants.pucc, "PUCC")

                    if (expired_txt.isBlank()) {
                        holder.expire_insurance.text = ""

                    } else {
                        holder.expire_insurance.text = expired_txt
                        changeColor(expired_txt, holder.expire_insurance)
                    }
                } else if (is_ValidDate(rc_details_db?.rc_tax_upto.toString()) && checkisvalidate(
                        rc_details_db?.rc_tax_upto.toString()
                    )
                ) {
                    Log.e("Test", "3")

                    holder.service_name.text =
                        sessionLanguage.getPrefsData(LanguageConstants.mv_Tax, "MV Tax")
                    var expired_txt =
                        checkExpireBeforeAfter(context, rc_details_db?.rc_tax_upto.toString(), " ")
                    if (expired_txt.isBlank()) {
                        holder.expire_insurance.text = ""

                    } else {

                        holder.expire_insurance.text = expired_txt
                        changeColor(expired_txt, holder.expire_insurance)

                    }
                } else if (is_ValidDate(rc_details_db?.rc_permit_valid_upto.toString()) && checkisvalidate(
                        rc_details_db?.rc_permit_valid_upto.toString()
                    )
                ) {
                    Log.e("Test", "5")

                    holder.service_name.text = "Permit"
                    var expired_txt =
                        checkExpireBeforeAfter(
                            context,
                            rc_details_db?.rc_permit_valid_upto.toString(),
                            " "
                        )

                    if (expired_txt.isBlank()) {
                        holder.expire_insurance.text = ""
                    } else {
                        holder.expire_insurance.text = expired_txt
                        changeColor(expired_txt, holder.expire_insurance)

                    }
                } else if (is_ValidDate(rc_details_db?.rc_np_upto.toString()) && checkisvalidate(
                        rc_details_db?.rc_np_upto.toString()
                    )
                ) {
                    holder.service_name.text = sessionLanguage.getPrefsData(
                        LanguageConstants.national_permit,
                        "National Permit"
                    )
                    Log.e("Test", "6")

                    var expired_txt =
                        checkExpireBeforeAfter(context, rc_details_db?.rc_np_upto.toString(), " ")
                    if (expired_txt.isBlank()) {
                        holder.expire_insurance.text = ""
                    } else {
                        holder.expire_insurance.text = expired_txt
                        changeColor(expired_txt, holder.expire_insurance)
                    }
                } else {
                    //holder.national_layout.visibility = View.GONE
                }

                holder.viewmore.setOnClickListener {

                    var intent = Intent(context, DashBoardAlertViewDetails::class.java)
                    intent.putExtra("RcNumber", rc_details_db?.rc_regn_no)
                    context.startActivity(intent)
                }

                holder.refresh.setOnClickListener {

                    holder.progressBar.visibility = View.VISIBLE
                    updte.onUpdateRc(rc_details_db?.rc_regn_no.toString(), position)
                }


            }
        } catch (error: Exception) {

            Log.e("AdapterEoor", error.toString())
        }

    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return rc_details.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val vehicle_text_alerts: TextView = itemView.findViewById(R.id.vehicle_text_alerts)
        val insurance_layout: LinearLayout = itemView.findViewById(R.id.insurance_layout)
        val expire_insurance: TextView = itemView.findViewById(R.id.expire_insurance)
        var progressBar: ProgressBar = itemView.findViewById(R.id.progress_bar)
        var service_name: TextView = itemView.findViewById(R.id.service_name)
        var viewmore: AppCompatImageView = itemView.findViewById(R.id.viewmore)
        var refresh: AppCompatImageView = itemView.findViewById(R.id.refresh)
        var notify: TextView = itemView.findViewById(R.id.notify)
    }

    fun changeColor(change_color: String, textView: TextView) {
        if (change_color.contains("Expired", true) || change_color.contains("पर समाप्त", true)) {
            textView.setTextColor(ContextCompat.getColor(context, R.color.danger))
        }
        if (change_color.contains("Expiring", true)) {
            textView.setTextColor(ContextCompat.getColor(context, R.color.vehicle_fit))
        }
    }

    fun checkExpireBeforeAfter1(d1: String?): String {
        try {
            val today = Date()
            @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("dd-MMM-yyyy")
            val date1 = sdf.parse(d1)
            if (date1.before(today)) {
                return "Expired on " + d1
            }
            if (date1.after(today)) {
                if (DashUtils.getdays(d1) > 30) {
                    return ""
                } else {
                    return "Expiring on " + d1
                }
            } else {
                return "Expired on " + d1
            }
        } catch (ex: ParseException) {
            ex.printStackTrace()
            return "Expiring on" + d1.toString()

        } catch (ex: java.lang.Exception) {
            ex.printStackTrace()
            return d1.toString()

        }
    }


}

