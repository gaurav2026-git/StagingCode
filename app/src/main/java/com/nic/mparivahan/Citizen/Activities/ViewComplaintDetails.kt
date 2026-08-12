package com.nic.mparivahan.Citizen.Activities

import android.annotation.SuppressLint
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.util.Base64
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
//import com.downloader.utils.Utils
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.OnMapReadyCallback
import com.nic.mparivahan.Citizen.Adapters.GetTrafficFeedbackAdapter
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Models.MparViolationFeedback
import com.nic.mparivahan.Citizen.Models.VoilationEvidenceModel
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.Utility.OffenceUtilFields
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.Conts.LanguageChange.Companion.ViewAComplaintDetailsClass
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityViewComplaintDetailsBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.utilities.bitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ViewComplaintDetails : AppCompatActivity(), OnMapReadyCallback {

    lateinit var mContext: Context
    lateinit var txtLocation: TextView
    lateinit var txtStatus: TextView
    lateinit var txtVehicleNumber: TextView
    lateinit var txtId: TextView
    lateinit var mMapView: MapView
    lateinit var mvvm_back: ImageView
    lateinit var OkButton: TextView
    lateinit var violOffenceId: String

    lateinit var trafficFeedBackRecyclerView: RecyclerView

    lateinit var pDialog: ProgressDialog
    lateinit var mOffenceViewModel: OffenceViewModel
    lateinit var mOffenceInterface : OffenceInterface

    lateinit var mListVal: ArrayList<MparViolationFeedback>
    lateinit var evidenceImg: ImageView
    lateinit var evidenceVideo: ImageView
    var showVideo: Boolean = false
    var showImage: Boolean = false
    var videoLink: String = ""
    var imageLink: String = ""
    var videoLinkAfterDecode: String = ""

    private lateinit var binding: ActivityViewComplaintDetailsBinding
    lateinit var session: LanguageKeySession
    var imageBt:Bitmap? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityViewComplaintDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        mContext = this@ViewComplaintDetails
        mOffenceInterface = OffenceInterface.getInstance(this@ViewComplaintDetails)
        violOffenceId = intent.getStringExtra("violOffenceId").toString()

	session = LanguageKeySession(this@ViewComplaintDetails)
	ViewAComplaintDetailsClass(this@ViewComplaintDetails, binding)

        binding.headerDetails.serviceLabel.text = session.getPrefsData(
            LanguageConstants.report_traffic_violation,
            "View Details")

        getId()
        pDialog.show()
        binding.cimage.visibility = View.VISIBLE
        mOffenceViewModel.getViolationEvidence(violOffenceId)

        binding.headerDetails.mvvmBack.setOnClickListener {
            finish()
        }


    }

    @SuppressLint("SetTextI18n")
    private fun getId()
    {
        evidenceImg = findViewById(R.id.imageView)
        evidenceVideo = findViewById(R.id.videoView)
        trafficFeedBackRecyclerView = findViewById(R.id.traffic_feedback)
        OkButton = findViewById(R.id.b_ok_button)
        evidenceImg.setOnClickListener(View.OnClickListener {

            if (imageLink.isNotEmpty())
            {
                val imageBt = bitmap(imageLink)
                if (imageBt != null)
                {
                    OffenceUtilFields.showImageDiloge(this, imageBt)
                }
            }
        })


        OkButton.setOnClickListener {
            if (violOffenceId != null) {
                val intent = Intent(this, TrafficFeedback::class.java)
                intent.putExtra("violOffenceId", violOffenceId.toString())
                startActivity(intent)
            }
        }
        txtLocation = findViewById(R.id.txt_location)
        txtStatus = findViewById(R.id.txt_status)
        txtVehicleNumber = findViewById(R.id.txt_vehicle_number)
        txtId = findViewById(R.id.txt_id)
        txtLocation.text = intent.getStringExtra("location")

        if (intent.getStringExtra("status") == "0")
        {
            txtStatus.text = "Pending"
        }
        else {
            txtStatus.text = "Active"
        }
        txtVehicleNumber.text = intent.getStringExtra("vehicleNumber")

        if (violOffenceId != null) {
            txtId.text = "Violation ID: #$violOffenceId"

        }


        mOffenceViewModel = ViewModelProvider(
            this,
            OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        ).get(OffenceViewModel::class.java)


        mOffenceViewModel.getTrafficFeedbacks.observe(this) {
            try {
                pDialog.dismiss()

                if (it.statusDesc == "Success") {
                    trafficFeedBackRecyclerView.layoutManager = LinearLayoutManager(this)
                    trafficFeedBackRecyclerView.adapter = null

                    mListVal = it.violationFeedbacks
                    mListVal.reverse()
                    val adapter = GetTrafficFeedbackAdapter(mList = mListVal, mContext)
                    trafficFeedBackRecyclerView.adapter = adapter

                }

            } catch (error: Exception) {

            }
        }

        mOffenceViewModel.errorTrafficFeedbacks.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
        }

        mOffenceViewModel.getTrafficVoilationEvidence.observe(this) {
            if (it.statusDesc == "Success")
            {
                try {

                    val evidenceArray: ArrayList<VoilationEvidenceModel> = it.evidences
                    if (evidenceArray.size > 0) {
                        for (i in evidenceArray.indices) {
                            if (evidenceArray[i].evidenceType == "IMG")
                            {
                                showImage = true
                                imageLink = evidenceArray[i].evidenceVal
                            }
                            else
                            {
                                binding.cimage.visibility = View.GONE
                            }

                            if (evidenceArray[i].evidenceType == "VID") {
                                showVideo = true
                                if (evidenceArray[i].evidenceVal.isNotEmpty())
                                {
                                    videoLink = evidenceArray[i].evidenceVal
                                }
                            }
                        }
                        lifecycleScope.launch {
                            setData()
                        }

                    }

                } catch (e: Exception) {
                    evidenceImg.visibility = View.GONE
                    evidenceVideo.visibility = View.GONE
                    e.printStackTrace()
                    pDialog.dismiss()
                }
            } else {
                evidenceImg.visibility = View.GONE
                evidenceVideo.visibility = View.GONE
                pDialog.dismiss()
            }


        }

        evidenceVideo.setOnClickListener {
            if (Utility.isNotNullEmpty(videoLinkAfterDecode)) {
                val intent =
                    Intent(this@ViewComplaintDetails, EvidenceVideoPlayActivity::class.java)
                intent.putExtra("videoUrl", videoLinkAfterDecode)
                startActivity(intent)
            }
        }

    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun setData()
    {

        if (showImage) {
            evidenceImg.visibility = View.VISIBLE
            if (imageLink.isNotEmpty())
            {
                val imageBt = bitmap(imageLink)
                evidenceImg.setImageBitmap(imageBt)
                pDialog.dismiss()
                binding.cimage.visibility = View.GONE

            }
        } else {
            evidenceImg.visibility = View.GONE
            binding.cimage.visibility = View.GONE
        }
        if (showVideo)
        {
            evidenceVideo.visibility = View.VISIBLE
            val datasd = Base64.decode(videoLink, Base64.DEFAULT)
            videoLinkAfterDecode = String(datasd, charset("UTF-8"))
            Log.e("VideoLink - ",videoLinkAfterDecode)
        }
        else
        {
            evidenceVideo.visibility = View.GONE
        }
    }

    override fun onResume() {
        super.onResume()
        mOffenceViewModel.getTrafficFeedback(violOffenceId)
    }


    override fun onMapReady(googleMap: GoogleMap) {
//        googleMap.addMarker(
//            MarkerOptions().position(
//                LatLng(
//                    parseDouble(intent.getStringExtra("traffic_latitude")),
//                    parseDouble(intent.getStringExtra("traffic_longitude"))
//                )
//            ).title("location")
//        )
//        val latlng = LatLng (parseDouble(intent.getStringExtra("traffic_latitude")),
//            parseDouble(intent.getStringExtra("traffic_longitude")))
//        googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latlng, 15F))
    }


    private fun languageData() {
        session = LanguageKeySession(this)
        binding.tvVehicleNo.text = session.getPrefsData(LanguageKey.label_traff_vehicle_no, "Vehicle No")
        binding.tvStatus.text = session.getPrefsData(LanguageKey.label_traff_status, "Status")
        binding.tvLocation.text = session.getPrefsData(LanguageKey.label_traff_location, "Location")
        binding.bOkButton.text = session.getPrefsData(LanguageKey.butt_traff_send_feedback, "Send Feedback")
    }
}