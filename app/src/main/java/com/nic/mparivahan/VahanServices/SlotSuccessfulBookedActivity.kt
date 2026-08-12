package com.nic.mparivahan.VahanServices

import android.Manifest
import android.annotation.SuppressLint
import android.app.Dialog
import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.*
import android.util.Log
import android.view.Window
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Conts.Contstant.Companion.CHALLAN
import com.nic.mparivahan.Conts.Contstant.Companion.Nexgendebug
import com.nic.mparivahan.Conts.Contstant.Companion.slotConts
import com.nic.mparivahan.Conts.LanguageChange.Companion.slot_successfull_booked_activity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.PdfViewer.PdfViewActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanUtils.FileDownloader
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.databinding.VahanSlotSuccessBookedBinding
import java.io.File
import java.util.concurrent.Executors

class SlotSuccessfulBookedActivity : AppCompatActivity() {

    private val PERMISSION_CODE_READ_EXTERNAL_STORAGE: Int = 10210
    lateinit var binding: VahanSlotSuccessBookedBinding
    private var apptId: String = ""
    private var applNo: String = ""
    private var stateCd: String = ""
    private var offCd: String = ""
    private val myExecutor = Executors.newSingleThreadExecutor()
    private val myHandler = Handler(Looper.getMainLooper())
    var receiptUrl = ""
    lateinit var languageKeySession:LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vahan_slot_success_booked)
        binding = VahanSlotSuccessBookedBinding.inflate(layoutInflater)
        setContentView(binding.root)
        slot_successfull_booked_activity(this,binding)
        languageKeySession = LanguageKeySession(this)

        if (intent != null) {
            if (intent.hasExtra("appNo")) {
                applNo = intent.getStringExtra("appNo")!!
            }

            if (intent.hasExtra("apptId")) {
                apptId = intent.getStringExtra("apptId")!!
            }

            if (intent.hasExtra("stateCd")) {
                stateCd = intent.getStringExtra("stateCd")!!
            }

            if (intent.hasExtra("offCd")) {
                offCd = intent.getStringExtra("offCd")!!
            }
        }

        initUI()
    }

    override fun onBackPressed() {
        //super.onBackPressed()


        VUtility.exitAppPopUp(this, languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))


    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()

            VUtility. exitAppPopUp(this,languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))

        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }

        binding.homeTv.setOnClickListener {
            openHomeActivity()
        }

        binding.apptNoTv.text =
            languageKeySession.getPrefsData(LanguageConstants.LABEL_SLOT_APPOINTMENT_BOOKED, "Your appointment has been Booked with Appointment ID is") + " : " + apptId +" "+ languageKeySession.getPrefsData(LanguageConstants.LABEL_SLOT_BOOKED_APPOINTMENT_NO, " for Application No.") + " : " + applNo

        receiptUrl = if(Nexgendebug)
        {
            "https://staging.parivahan.gov.in/vahancapi-bookappointment/apptreceipt/getappointmentreceipt/$apptId/$stateCd/$offCd"
        }
        else
        {
            APIController.getInstance().getNapixBase1()+slotConts()+apptId+"/"+stateCd+"/"+offCd
        }


        binding.reprintRecipt.setOnClickListener {
            val intent = Intent(this, PdfViewActivity::class.java)
            intent.putExtra("url", receiptUrl)
            intent.putExtra("formType", "Appointment Receipt")
            intent.putExtra("applNo", apptId)
            startActivity(intent)

        }

    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }


    private fun download()
    {
        try
        {
            val downloadManager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            val downloadReq = DownloadManager.Request(Uri.parse(receiptUrl))
            downloadReq.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            downloadReq.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS,
                "$apptId.pdf"
            )
            downloadReq.setTitle(apptId)
            downloadManager.enqueue(downloadReq)
            ValidationDiloge(this,
                languageKeySession.getPrefsData(LanguageConstants.LABEL_SLOT_RECEIPT_SAVED, "Receipt Saved Successfully in the Storage")
                    .toString()
            )
        }
        catch (e: Exception)
        {
            e.printStackTrace()
        }
    }

    public fun ValidationDiloge(context: Context, title: String) {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.mvvm_number_dialog)
        val body = dialog.findViewById(R.id.txt_dialog) as TextView
        body.text = title
        val yesBtn = dialog.findViewById(R.id.ok) as TextView
        yesBtn.setOnClickListener {
            dialog.dismiss()


        }
        dialog.show()

    }

}