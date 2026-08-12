package com.nic.mparivahan.Citizen.Activities

import android.annotation.SuppressLint
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Base64
import android.util.Log
import android.view.View
import android.webkit.JavascriptInterface
import android.widget.ImageView
import android.widget.TextView
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Citizen.Adapters.GetAccidentFeedbackAdapter
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Models.MparAccidentFeedback
import com.nic.mparivahan.Citizen.Models.VoilationEvidenceModel
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityViewAccidentDetailsBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.utilities.bitmap
import com.nic.mparivahan.Conts.LanguageChange.Companion.ViewAccidentDetailsClass
import com.nic.mparivahan.Conts.LanguageConstants
import java.util.*

class ViewAccidentDetails : AppCompatActivity() {

    lateinit var mContext: Context
    lateinit var txtLocation: TextView
    lateinit var txtStatus: TextView
    lateinit var txtVehicleNumber: TextView
    lateinit var txtId: TextView
    lateinit var mvvm_back: ImageView
    lateinit var OkButton: TextView
    lateinit var accFeedback: RecyclerView

    lateinit var accRecordId: String
    lateinit var pDialog: ProgressDialog
    lateinit var mOffenceViewModel: OffenceViewModel
    lateinit var mOffenceInterface : OffenceInterface

    lateinit var mListVal: ArrayList<MparAccidentFeedback>

    lateinit var evidenceImg: ImageView
    lateinit var evidenceVideo : ImageView
    var showVideo: Boolean = false
    var showImage : Boolean = false
    var videoLink: String = ""
    var imageLink: String = ""
    var videoLinkAfterDecode: String = ""

    private lateinit var binding: ActivityViewAccidentDetailsBinding
    lateinit var session: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityViewAccidentDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        /////setContentView(R.layout.activity_view_accident_details)

        mContext = this@ViewAccidentDetails

        mOffenceInterface = OffenceInterface.getInstance(mContext)

	session = LanguageKeySession(this@ViewAccidentDetails)

	ViewAccidentDetailsClass(this@ViewAccidentDetails, binding)

        binding.headerDetails.serviceLabel.text = session.getPrefsData(
            LanguageConstants.report_traffic_violation,
            "Report Traffic Violation"
        )

        accRecordId = intent.getStringExtra("accRecordId").toString()
        getId()
        mOffenceViewModel.getAccidentViolationEvidence(accRecordId)
        //binding.headerDetails.serviceLabel.text = "View Details"
        binding.headerDetails.mvvmBack.setOnClickListener {
            finish()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun getId() {

        evidenceImg = findViewById(R.id.imageView)
        evidenceVideo = findViewById(R.id.videoView)
        accFeedback = findViewById(R.id.acc_feedback)
        OkButton = findViewById(R.id.b_ok_button)



        OkButton.setOnClickListener {
            if (accRecordId != null) {
                val intent = Intent(this, AccidentFeedback::class.java)
                intent.putExtra("accRecordId", accRecordId.toString())
                startActivity(intent)
            }
            //finish()
        }

        txtLocation = findViewById(R.id.txt_location)
        txtStatus = findViewById(R.id.txt_status)
        txtVehicleNumber = findViewById(R.id.txt_vehicle_number)
        txtId = findViewById(R.id.txt_id)

        txtLocation.text = intent.getStringExtra("location")
        if (intent.getStringExtra("status") == "0") {
            txtStatus.text = "Pending"
        } else {
            txtStatus.text = "Active"
        }

        txtVehicleNumber.text = intent.getStringExtra("vehicleNumber")
        if (accRecordId != null) {
            txtId.text = "Accident ID: #$accRecordId"
        }

        mOffenceViewModel = ViewModelProvider(
            this,
            OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        ).get(OffenceViewModel::class.java)

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)


        mOffenceViewModel.getAccidentFeedbacks.observe(this) {
            pDialog.dismiss()
            if (it.statusDesc == "Success") {
                accFeedback.layoutManager = LinearLayoutManager(this)
                accFeedback.adapter = null

                mListVal = it.mparAccidentFeedbacks
                Collections.reverse(mListVal)
                val adapter = GetAccidentFeedbackAdapter(mList = mListVal, mContext)
                accFeedback.adapter = adapter

            } else {
            }
        }

        mOffenceViewModel.getTrafficVoilationEvidence.observe(this) {
            if (it.statusDesc == "Success") {
                try {
                    val evidenceArray: ArrayList<VoilationEvidenceModel> = it.evidences
                    if (evidenceArray.size > 0) {
                        for (i in evidenceArray.indices) {
                            if (evidenceArray[i].evidenceType == "IMG") {
                                showImage = true
                                imageLink = evidenceArray[i].evidenceVal
                            }
                            if (evidenceArray[i].evidenceType == "VID") {
                                showVideo = true
                                videoLink = evidenceArray[i].evidenceVal
                                Log.e("VID--",videoLink)
                            }
                        }

                        setData()
                    }


                } catch (e: Exception) {
                    evidenceImg.visibility = View.GONE
                    evidenceVideo.visibility = View.GONE
                }
            } else {
                evidenceImg.visibility = View.GONE
                evidenceVideo.visibility = View.GONE
            }
        }

        evidenceVideo.setOnClickListener {
            Log.e("VID--",showVideo.toString())

            if (Utility.isNotNullEmpty(videoLinkAfterDecode)) {
                val intent =
                    Intent(this@ViewAccidentDetails, EvidenceVideoPlayActivity::class.java)
                intent.putExtra("videoUrl", videoLinkAfterDecode)
                Log.e("VideoLink--> ",videoLinkAfterDecode)
                startActivity(intent)
            }
        }
    }

    private fun setData() {
        if (showImage){
            evidenceImg.visibility = View.VISIBLE
            if (imageLink.isNotEmpty()){
                val imageBt =  bitmap(imageLink)
                evidenceImg.setImageBitmap(imageBt)
            }
        }else{
            evidenceImg.visibility = View.GONE
        }

        if (showVideo)
        {
            evidenceVideo.visibility = View.VISIBLE
            val datasd = Base64.decode(videoLink, Base64.DEFAULT)
            videoLinkAfterDecode = String(datasd, charset("UTF-8"))
        }
        else
        {
            evidenceVideo.visibility = View.GONE
        }
    }


    override fun onResume() {
        super.onResume()
        mOffenceViewModel.getAccidentFeedbacks(accRecordId)

    }

    private class MyJavaScriptInterface(private val ctx: Context) {
        @JavascriptInterface
        fun showHTML(html: String?) {
        }
    }

    private fun languageData() {
        session = LanguageKeySession(this)
        binding.tvVehicleNo.text = session.getPrefsData(LanguageKey.label_acci_vehicle_no, "Vehicle No")
        binding.tvStatus.text = session.getPrefsData(LanguageKey.label_acci_status, "Status")
        binding.tvLocation.text = session.getPrefsData(LanguageKey.label_acci_location, "Location")
        binding.bOkButton.text = session.getPrefsData(LanguageKey.butt_acci_send_feedback, "Send Feedback")

    }
}