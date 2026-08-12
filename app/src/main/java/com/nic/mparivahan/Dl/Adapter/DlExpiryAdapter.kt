package com.nic.mparivahan.Dl.Adapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.provider.Settings
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.Interface.UpdateDL
import com.nic.mparivahan.Dl.DLVirtualAlertScreen
import com.nic.mparivahan.Dl.DlInterface.DlService
import com.nic.mparivahan.Dl.DlUtils.DlUtilFields
import com.nic.mparivahan.Dl.Model.DLDocument
import com.nic.mparivahan.Dl.Model.DLServiceResponseModleV1
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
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


class DlExpiryAdapter
    (
    private val context: Context,
    private val mList: ArrayList<DLDocument>,
    val updatedl: UpdateDL
) : RecyclerView.Adapter<DlExpiryAdapter.ViewHolder>() {

    lateinit var session: LanguageKeySession

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        var databaseHelper = DatabaseHelper.getInstance(context)
        if (databaseHelper.checkRCExpireAfterUpdate() != null)
        {
            try
            {
                if (databaseHelper.checkRCExpireAfterUpdate().size > 0)
                {
                    val view =
                        LayoutInflater.from(parent.context).inflate(R.layout.dlexpire1, parent, false)

                    return ViewHolder(view)
                }
                else
                {
                    Log.e("Alerts - else -1", "Alerts--23")

                    val view = LayoutInflater.from(parent.context)
                        .inflate(R.layout.dl_expiry_adapter, parent, false)

                    return ViewHolder(view)
                }



            }
            catch (e:Exception)
            {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.dl_expiry_adapter, parent, false)

                return ViewHolder(view)

            }

        }
        else
        {
            Log.e("Alerts - else", "Alerts--23")
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.dl_expiry_adapter, parent, false)
            return ViewHolder(view)
        }

    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        try {
            holder.progressBar.visibility = View.GONE
            var databaseHelper = DatabaseHelper.getInstance(context)
            var langSession = LanguageKeySession(context)
            val ItemsViewModel = databaseHelper.getDLDetailsList()[0]

            if(langSession.getlangCode().equals("english",true))
            {
                holder.notify.text = "We will notify you 30 days before the any validity expiry.          "
            }
            else
            {
                if(langSession.getPrefsData(
                        LanguageConstants.tap_notify,
                        "We will notify you 30 days before the any validity expiry.          "
                    ).toString().length>=70)
                {

                    var stringBuffer = StringBuffer(langSession.getPrefsData(
                        LanguageConstants.tap_notify,
                        "We will notify you 30 days before the any validity expiry.          "
                    ))

                    stringBuffer.insert(48,"  \n  ")
                    holder.notify.text = stringBuffer

                }
                else
                {

                    holder.notify.text = langSession.getPrefsData(
                        LanguageConstants.tap_notify,
                        "We will notify you 30 days before the any validity expiry.          "
                    )

                }
            }


            if (!ItemsViewModel.docnumber.isNullOrEmpty() && ItemsViewModel.dldetails == null) {
                val mId =
                    Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
                var UserSessionManager = UserSessionManager(context)
                var currentTime: String = System.currentTimeMillis().toString()
                holder.progressBar.visibility = View.VISIBLE
                holder.doc_number.text = ItemsViewModel.docnumber
                val mDlService = DlService.getInstance(context)
                var dateStr = sutils.changedateformat1(ItemsViewModel.dob.toString())
                val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                    DlUtilFields.getRequestParamV1(
                        ItemsViewModel.docnumber,
                        dateStr,
                        context,
                        mId,
                        UserSessionManager.getMobileNo()
                    ).toString()
                )
                val response = mDlService.getDlDetails_new(NapixCons.getNexgenNrapi()+APIController.getInstance().GetLicenceDetails(),requestBody, currentTime)
                response.enqueue(object : Callback<SecurityModle> {
                    override fun onResponse(
                        call: Call<SecurityModle>?,
                        response: Response<SecurityModle>?
                    ) {
                        try {
                            var databaseHelper = DatabaseHelper.getInstance(context)
                            holder.progressBar.visibility = View.GONE
                            val res = response?.body()
                            var decryptedString: String =
                                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                    SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(Base64.getDecoder().decode(res?.data))
                                    ).toString()
                                } else {
                                    com.nic.mparivahan.SecurityNexGen.decryptWithAES(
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
                            val mDLServiceResponseModleV1: DLServiceResponseModleV1 =
                                gson.fromJson(
                                    decryptedString.toString(),
                                    DLServiceResponseModleV1::class.java
                                )

                            databaseHelper.saveDLDetailsForVirtualDoc(
                                mDLServiceResponseModleV1.dldetobj[0].dlobj.dlLicno.trim(),
                                mDLServiceResponseModleV1.dldetobj[0]
                            )
                            notifyItemChanged(position)

                        } catch (erro: Exception) {
                            holder.progressBar.visibility = View.GONE
                            //     Log.e("DL",erro.toString())
                        }
                    }

                    override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                        //  Log.e("dl_response","111111116")
                        holder.progressBar.visibility = View.GONE

                    }
                })


            } else {
                //  Log.e("DL","calling-1")
                holder.doc_number.text = ItemsViewModel.docnumber
                if (DashUtils.is_ValidDate(ItemsViewModel.dldetails?.dlobj?.dlNtValdtoDt.toString()) && DashUtils.checkisvalidate(
                        ItemsViewModel.dldetails?.dlobj?.dlNtValdtoDt.toString()
                    )
                ) {
                    //   Log.e("DL","calling-2")

                    holder.doc_expiry_date.text =
                        ItemsViewModel.dldetails?.dlobj?.dlNtValdtoDt.toString()
                    holder.service_name.text =
                        langSession.getPrefsData(LanguageConstants.validity_nt, "Validity (NT)")
                    var validity_text =
                        checkExpireBeforeAfter(ItemsViewModel.dldetails?.dlobj?.dlNtValdtoDt.toString())
                    holder.doc_expiry_date.text = validity_text
                    changeColor(validity_text, holder.doc_expiry_date)
                } else {
                    Log.e("DL", "calling-3")
                    holder.service_name.text =
                        langSession.getPrefsData(LanguageConstants.validity_nt, "Validity (NT)")
                    var validity_text =
                        checkExpireBeforeAfter(ItemsViewModel.dldetails?.dlobj?.dlNtValdtoDt.toString())
                    //  Log.e("DL","calling-3"+" "+validity_text)
                    //  Log.e("DL","calling-3"+" "+ItemsViewModel.dldetails?.dlobj?.dlNtValdtoDt.toString())

                    holder.doc_expiry_date.text = validity_text
                    changeColor(validity_text, holder.doc_expiry_date)
                }
            }

            holder.viewmore.setOnClickListener {

                if (ItemsViewModel.dldetails != null) {
                    var dlvirtualScreen = Intent(context, DLVirtualAlertScreen::class.java)
                    dlvirtualScreen.putExtra("Flag", true)
                    context.startActivity(dlvirtualScreen)
                }
            }

            holder.refresh.setOnClickListener {

                holder.progressBar.visibility = View.VISIBLE
                updatedl.onUpdateDL("", position)

            }


        } catch (e: Exception) {
            e.printStackTrace()
            Log.e("DL", "calling-2")
        }
    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val doc_number: TextView = itemView.findViewById(R.id.doc_number)
        val doc_expiry_date: TextView = itemView.findViewById(R.id.doc_expiry_date)
        var progressBar: ProgressBar = itemView.findViewById(R.id.progress_bar)
        var service_name: TextView = itemView.findViewById(R.id.service_name)
        var viewmore: AppCompatImageView = itemView.findViewById(R.id.viewmore)
        var refresh: AppCompatImageView = itemView.findViewById(R.id.refresh)
        var notify: TextView = itemView.findViewById(R.id.notify)

    }

    fun getdays(d1: String?): Int {
        try {
            val today = Date()
            @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("dd-MMM-yyyy")
            val date1 = sdf.parse(d1)

            val date1InMs = date1.time
            val date2InMs = today.time

            var timeDiff: Long = 0
            timeDiff = if (date1InMs > date2InMs)
            {
                date1InMs - date2InMs
            } else {
                date2InMs - date1InMs
            }
            //  Log.e("days-->",daysDiff+"  ");
            return (timeDiff / (1000 * 60 * 60 * 24)).toInt()


        } catch (ex: ParseException) {
            ex.printStackTrace()
            return 0

        } catch (ex: java.lang.Exception) {
            ex.printStackTrace()
            return 0

        }
    }


    fun checkExpireBeforeAfter(d1: String?): String {
        try {
            val today = Date()
            @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("dd-MMM-yyyy")
            val date1 = sdf.parse(d1)
            if (date1.before(today)) {
                return "Expired on " + d1
            }
            if (date1.after(today))
            {

                if (getdays(d1) > 30)
                {
                    return d1 + " "
                }
                else if (getdays(d1) <= 7)
                {
                    return "Expiring on " + d1
                }
                else
                {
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

    fun changeColor(change_color: String, textView: TextView) {

        if (change_color.contains("Expired", true)) {
            textView.setTextColor(ContextCompat.getColor(context, R.color.danger))
        } else if (change_color.contains("Expiring", true)) {
            textView.setTextColor(ContextCompat.getColor(context, R.color.vehicle_fit))
        } else {
            textView.setTextColor(ContextCompat.getColor(context, R.color.vehicle_fit))
        }
    }

}