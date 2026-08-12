package com.nic.mparivahan.Citizen.UpdatedAPI

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Models.MparAccidentFeedback
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityUpdatedAccDetailsBinding
import com.nic.mparivahan.dlservices.lib.generatepdf.PDFUtility.decodeBase64Bitmap
import java.text.SimpleDateFormat
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

class UpdatedAccDetails : AppCompatActivity() {

    lateinit var mContext: Context
    lateinit var txtLocation: TextView
    lateinit var txtStatus: TextView
    lateinit var txtVehicleNumber: TextView
    lateinit var txtId: TextView
    lateinit var mvvm_back: ImageView

    lateinit var accRecordId: String
    lateinit var iradRecordId: String
    lateinit var pDialog: ProgressDialog
    lateinit var mOffenceViewModel: OffenceViewModel
    lateinit var mOffenceInterface: OffenceInterface

    lateinit var mListVal: ArrayList<MparAccidentFeedback>

    lateinit var evidenceImg: ImageView
    lateinit var evidenceVideo: ImageView
    var imageLink: String = ""
    var videoLinkAfterDecode: String = ""

    lateinit var mOffenceModel: OffenceModel
    lateinit var mOffenceUpdatedInterface: OffenceUpdatedInterface

    private lateinit var binding: ActivityUpdatedAccDetailsBinding
    lateinit var session: LanguageKeySession


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        getId()
        instanceInitializer()

        /*
                binding.headerDetails.serviceLabel.text = session.getPrefsData(
                    LanguageConstants.report_traffic_violation,
                    "Report Traffic Violation"
                )
        */
        binding.headerDetails.serviceLabel.text = "Reported Accident Details"

        binding.headerDetails.mvvmBack.setOnClickListener {
            finish()
        }

        mOffenceModel.mProof.observe(this) {
            pDialog.cancel()
            try {
                if (it.statusCode == "200") {
                    binding.llUpdated.visibility = View.VISIBLE

                    binding.tvNameTxt.text = it.citizen_name
                    binding.txtDateTxt.text = it.date_time
                    binding.txtDistTxt.text = it.district_name
                    binding.txtLocation.text = it.location_address
                    binding.tvRemarksTxt.text = it.remarks
                    binding.tvStatusTxt.text = it.genuine_flag

                    if (it.vehicle_regn_no == null || it.vehicle_regn_no == "") {
                        binding.txtVehicleNumber.text = "NA"
                    } else {
                        binding.txtVehicleNumber.text = it.vehicle_regn_no.replace(",", "\n")
                    }
                    binding.txtId.text = "Reported Accident ID: #$accRecordId"

                    imageLink = it.photo
                    if (imageLink.isNotEmpty()) {
                        binding.framePhoto.visibility = View.VISIBLE
                        evidenceImg.visibility = View.VISIBLE
                        evidenceImg.setImageBitmap(decodeBase64Bitmap(it.photo))
                    } else {
                        evidenceImg.visibility = View.GONE
                        binding.framePhoto.visibility = View.GONE
                    }


                } else {
                    pop_up_finish(it.message)
                    binding.llUpdated.visibility = View.GONE
                    evidenceImg.visibility = View.GONE
                    evidenceVideo.visibility = View.GONE
                }
            } catch (e: Exception) {
                pop_up_finish("No record found")
                evidenceImg.visibility = View.GONE
                evidenceVideo.visibility = View.GONE
            }
        }


        mOffenceModel.errorMessage.observe(this) {
            pDialog.cancel()
            pop_up_finish("No record found")
            evidenceImg.visibility = View.GONE
            evidenceVideo.visibility = View.GONE
        }

        binding.checkStatus.setOnClickListener {
            pDialog.show()
            mOffenceModel.getStatusInfo(accRecordId)
        }

        mOffenceModel.mStatus.observe(this) {
            pDialog.cancel()
            try {
                if (it.statusCode == "ACCD001" || it.statusDesc.equals("Success", ignoreCase = true)) {
                    //binding.txtStatus.text =  it.statusDesc
                    pop_up_msg("Reported Accident Status : " + it.data)
                } else {
                    pop_up_msg("Reported Accident Status : " + it.statusDesc)
                }
            } catch (e: Exception) {
                pop_up_msg("Something went wrong, Please try after some time.")
            }
        }

        mOffenceModel.mError.observe(this) {
            pDialog.cancel()
            pop_up_msg("Something went wrong, Please try after some time.")
        }

        binding.closeIv.setOnClickListener {
            try {
                val d = Dialog(this)
                d.setContentView(R.layout.report_image)
                d.window!!.setBackgroundDrawable(ColorDrawable(Color.WHITE))

                val imageView: ImageView = d.findViewById(R.id.image_view)
                val zoomCross: ImageView = d.findViewById(R.id.zoom_cross)

                zoomCross.setOnClickListener {
                    d.dismiss()
                }

                if (imageLink.isNotEmpty()) {
                    imageView.visibility = View.VISIBLE
                    imageView.setImageBitmap(decodeBase64Bitmap(imageLink))
                } else {
                    evidenceImg.visibility = View.GONE
                }

                d.show()

            }catch (e : Exception){}
        }
    }

    @SuppressLint("SimpleDateFormat")
    fun changeDate(date: String): String {
        return try {
            val inputFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ssXXX")
            val outFormat = SimpleDateFormat("dd-MM-yyy HH:mm:ss")
            outFormat.format(inputFormat.parse(date))
        } catch (e: Exception) {
            e.printStackTrace()
            date
        }
    }

    private fun pop_up_msg(message: String?) {

        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun pop_up_finish(message: String?) {

        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }
        d.show()
    }

    private fun instanceInitializer() {
        mOffenceViewModel = ViewModelProvider(
            this,
            OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        )[OffenceViewModel::class.java]

        mOffenceUpdatedInterface = OffenceUpdatedInterface.getInstance(mContext)
        mOffenceModel = ViewModelProvider(
            this, OfffeneFactory(OffenceRepo(mOffenceUpdatedInterface))
        )[OffenceModel::class.java]

        accRecordId = intent.getStringExtra("accRecordId").toString()
        iradRecordId = intent.getStringExtra("iradRecordId").toString()
        pDialog.show()
        mOffenceModel.getAccProof(accRecordId)
    }

    @SuppressLint("SetTextI18n")
    private fun getId() {

        binding = ActivityUpdatedAccDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        mContext = this@UpdatedAccDetails
        mOffenceInterface = OffenceInterface.getInstance(mContext)
        session = LanguageKeySession(this@UpdatedAccDetails)

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        try {

            evidenceImg = findViewById(R.id.imageView)
            evidenceVideo = findViewById(R.id.videoView)
            txtLocation = findViewById(R.id.txt_location)
            txtStatus = findViewById(R.id.txt_status)
            txtVehicleNumber = findViewById(R.id.txt_vehicle_number)
            txtId = findViewById(R.id.txt_id)
//            binding.txtStatus.text = intent.getStringExtra("status")

//            binding.txtStatus.text = intent.getStringExtra("status")
//            binding.txtVehicleNumber.text = intent.getStringExtra("vehicleNumber")
//            if (accRecordId != null) {
//                binding.txtId.text = "Accident ID: #$accRecordId"
//            }
//            binding.tvNameTxt.text = intent.getStringExtra("names")
//            binding.txtDateTxt.text = intent.getStringExtra("iradDateTime")
//            binding.txtDistTxt.text = intent.getStringExtra("iradDistName")
//            binding.txtLocation.text = intent.getStringExtra("iradLocationAddress")

        } catch (e: Exception) {
        }

    }
}