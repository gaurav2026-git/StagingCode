package com.nic.mparivahan.VahanServices.VahanMultiService

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.ImageDecoder
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.util.Base64
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.github.dhaval2404.imagepicker.ImagePicker
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanDmsMultiService
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DMS.DInterface.DMSService
import com.nic.mparivahan.VahanServices.DMS.DMSRepository
import com.nic.mparivahan.VahanServices.DMS.DMSViewFactory
import com.nic.mparivahan.VahanServices.DMS.DmsAdapters.VDmsUploadedAdapter
import com.nic.mparivahan.VahanServices.DMS.DmsModle.DmsFileDetail
import com.nic.mparivahan.VahanServices.DMS.DmsModle.DmsUploadReq
import com.nic.mparivahan.VahanServices.DMS.DmsModle.NonUploaded
import com.nic.mparivahan.VahanServices.DMS.DmsModle.Uploaded
import com.nic.mparivahan.VahanServices.DMS.DmsViewModle
import com.nic.mparivahan.VahanServices.SlotAppointmentBookingActivity
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanDmsAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.getReasonCode
import com.nic.mparivahan.VahanServices.VahanLog.DocUpdateLogs
import com.nic.mparivahan.VahanServices.VahanLog.VahanLogUpdateDoc.Companion.UpdatevahanLogDOC
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel.MultiServiceBeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanFaceLessConfirmation
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.VahanMultiServiceDmsBinding
import com.nic.mparivahan.dlservices.utilities.CheckPermission
import com.nic.mparivahan.dlservices.utilities.ConvertPdfToString
import com.nic.mparivahan.dlservices.utilities.checkCameraPermission
import com.nic.mparivahan.dlservices.utilities.checkStoragePermission
import com.nic.mparivahan.dlservices.utilities.comp
import com.nic.mparivahan.dlservices.utilities.getfileName
import com.nic.mparivahan.dlservices.utilities.getfileType
import java.io.File
import java.io.FileOutputStream


class VahanMultiDmsAPI : AppCompatActivity(), VahanDmsAdapter.ApplDocListItemListener,
    VDmsUploadedAdapter.AppUploadeddoc {
    lateinit var pDialog: ProgressDialog
    lateinit var slotService: VahanProService
    lateinit var slotViewModel: VahanProViewModle
    lateinit var state_code: String
    lateinit var appl_no: String
    lateinit var rc_no: String
    lateinit var purpose_code: String
    lateinit var offCd: String
    lateinit var dmsViewModle: DmsViewModle
    lateinit var dmsService: DMSService
    lateinit var paymentRequest: MultiServiceBeforePaymentRequest
    lateinit var binding: VahanMultiServiceDmsBinding
    private lateinit var imgType: String
    lateinit var adapter: VahanDmsAdapter
    var non_uploaded_list: ArrayList<NonUploaded>? = null
    var position: Int = -1
    var bitmap_sel: Bitmap? = null
    lateinit var uploaded_adapter: VDmsUploadedAdapter
    var uploaded_list: List<Uploaded>? = null
    private var selectedCatId: String = ""
    private var selectedSubId: String = ""
    var isFaceless: Boolean = false
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var vahlogReptDate: String = " "
    var vahlogFeeAmt: Double = 0.0
    var vahlogReptNo: String = " "
    lateinit var languageKeySession: LanguageKeySession

    lateinit var viewModelMulti: MultiSelectionViewModel
    lateinit var multiService: MultiService
    var multiServiceList: ArrayList<String>? = ArrayList()


    override fun onBackPressed() {
        //  super.onBackPressed()
        VUtility.exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }

    companion object {
        private const val PERMISSION_CODE_READ_EXTERNAL_STORAGE = 5001
    }

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vahan_multi_service_dms)
        binding = VahanMultiServiceDmsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahanDmsMultiService(this, binding)
        languageKeySession = LanguageKeySession(this)
        slotService = VahanProService.getInstance(this)
        dmsService = DMSService.getInstance(this)
        createReadPermission()
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        binding.topHolder.mvvmBack.setOnClickListener {

            VUtility.exitAppPopUp(
                this,
                languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )
        }

        slotViewModel =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(slotService))
            )[VahanProViewModle::class.java]


        dmsViewModle = ViewModelProvider(
            this,
            DMSViewFactory(DMSRepository(dmsService))
        )[DmsViewModle::class.java]

        multiService = MultiService.getInstance(this)
        viewModelMulti =
            ViewModelProvider(this, VahanModelFactory(MultiServicRepository(multiService))).get(
                MultiSelectionViewModel::class.java
            )
        binding.uploadListRv.layoutManager = LinearLayoutManager(this)
        binding.uploadedList.layoutManager = LinearLayoutManager(this)

        try {
            state_code = intent.getStringExtra("state_code")!!
            appl_no = intent.getStringExtra("App_no")!!
            rc_no = intent.getStringExtra("rc_number")!!
            purpose_code = intent.getStringExtra("purpose_code")!!
            offCd = intent.getStringExtra("off_code")!!
            paymentRequest =
                intent.getSerializableExtra(VContant.FINAL_SUBMIT) as MultiServiceBeforePaymentRequest
            binding.vehicleNumber.text = languageKeySession.getPrefsData(
                LanguageConstants.VEHICLE_NO2,
                "Vehicle No. :"
            ) + " " + rc_no
            binding.applicationNo.text = languageKeySession.getPrefsData(
                LanguageConstants.VAHAN_APPLICATION_NO,
                "Application No."
            ) + " " + appl_no
            multiServiceList =
                intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?

            //    binding.headerLayout.serviceLabel.text = VContant.service_name(this,purpose_code)
            isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
            aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
            aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
            rc_number = intent.getStringExtra("RC").toString()
            rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
            vahlogReptDate = intent.getStringExtra("vahlogReptDate").toString()
            vahlogFeeAmt = intent.getDoubleExtra("vahlogFeeAmt", 0.0)
            vahlogReptNo = intent.getStringExtra("vahlogReptNo").toString()


            if (multiServiceList!!.size <= 1) {
                languageKeySession = LanguageKeySession(this)
                binding.topHolder.vahanServiceLable.text =
                    VContant.service_name(this, multiServiceList!!.get(0))
            } else {
                val ServicetitleUnderLine = SpannableString(
                    languageKeySession.getPrefsData(
                        LanguageConstants.rcServices,
                        getString(R.string.rc_service)
                    )
                )
                ServicetitleUnderLine.setSpan(UnderlineSpan(), 0, ServicetitleUnderLine.length, 0)
                binding.topHolder.vahanServiceLable.text = ServicetitleUnderLine
            }
            binding.topHolder.multiServiceLabel.visibility = View.VISIBLE
            binding.topHolder.multiServiceLabel.text = rc_number
            val strUnderLine = SpannableString(rc_number)
            strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)
            binding.topHolder.multiServiceLabel.text = strUnderLine

            /*
                        binding.vehicleView.text = languageKeySession.getPrefsData(
                                LanguageConstants.VIEW_VEHICLE_DETAILS,
                        "View Vehicle Details"
                        )
            */
            // binding.vehicleView.setPaintFlags(binding.vehicleView.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)
            binding.topHolder.multiServiceLabel.setOnClickListener {
                val intent = Intent(this, VahanVehicleDetailsService::class.java)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
            }
            if (isFaceless) {
                binding.dmsLayout.parentLayout.weightSum = 3f
            }
            VContant.setVisbility(isFaceless, binding.dmsLayout.appMent)
            binding.next.visibility = View.GONE
            binding.parentBottom.weightSum = 1f
            pDialog.show()

            val pcode = paymentRequest.purCodList.joinToString(",")
            purpose_code = pcode
            if (pcode.contains(VContant.DUPLICATE_RC_PURPOSE_CODE)) {
                try {
                    if (!DashUtils.is_Null(getReasonCode(paymentRequest.durcdto?.reason!!).toString())) {
                        dmsViewModle.dmsConfig(
                            appl_no,
                            purpose_code,
                            state_code,
                            rcdetails.vehTypeAsInt!!,
                            getReasonCode(paymentRequest.durcdto?.reason!!),
                            rcdetails
                        )
                    } else {
                        dmsViewModle.dmsConfig(
                            appl_no,
                            purpose_code,
                            state_code,
                            rcdetails.vehTypeAsInt!!,
                            10,
                            rcdetails
                        )
                    }
                } catch (e: Exception) {
                    dmsViewModle.dmsConfig(
                        appl_no,
                        purpose_code,
                        state_code,
                        rcdetails.vehTypeAsInt!!,
                        10,
                        rcdetails
                    )
                }
            } else {
                dmsViewModle.dmsConfig(
                    appl_no,
                    purpose_code,
                    state_code,
                    rcdetails.vehTypeAsInt!!,
                    10,
                    rcdetails
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        binding.uploadedDocList.setOnClickListener {

            if (binding.uploadedList.visibility == View.VISIBLE) {
                binding.uploadedList.visibility = View.GONE
            } else {
                binding.uploadedList.visibility = View.VISIBLE
            }
        }

        dmsViewModle.dmsConfigLiveData.observe(this) {
            pDialog.dismiss()
            //Log.e("StatusCODE--> ", it.statusCode.toString())
            try {
                if (it.statusCode.equals("V001", true)) {
                    binding.linearParent.visibility = View.VISIBLE
                    binding.nextBtnFl.visibility = View.VISIBLE

                    non_uploaded_list = it.uploadDataDto?.nonUploadedList as ArrayList<NonUploaded>
                    if (non_uploaded_list?.size == 0 && it.uploadDataDto?.uploadedList?.size!! > 0) {
                        binding.uploadListRv.visibility = View.GONE
                        binding.next.visibility = View.VISIBLE
                        binding.uploadBt.visibility = View.GONE
                    } else if (non_uploaded_list?.size!! > 0) {
                        Log.e("StatusCODE--> ", "2")
                        adapter = VahanDmsAdapter(this, this, non_uploaded_list)
                        binding.uploadListRv.adapter = adapter
                    } else {
                        Log.e("StatusCODE--> ", "Blank")
                    }

                    if (it.uploadDataDto?.uploadedList?.size!! > 0) {
                        binding.uploadedDocList.visibility = View.VISIBLE
                        uploaded_list = it.uploadDataDto?.uploadedList
                        uploaded_adapter = VDmsUploadedAdapter(this, this, uploaded_list)
                        binding.uploadedList.adapter = uploaded_adapter
                    } else {
                        binding.uploadedDocList.visibility = View.GONE
                    }
                } else if (!DashUtils.is_Null(it.statusDesc.toString())) {
                    binding.linearParent.visibility = View.GONE
                    validate(
                        this,
                        it.statusDesc.toString()
                    )
                } else {
                    binding.linearParent.visibility = View.GONE
                    validate(
                        this,
                        getString(R.string.service_unavable_please_try)
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()
                binding.linearParent.visibility = View.GONE
                validate(
                    this,
                    getString(R.string.service_unavable_please_try)
                )
            }
        }


        dmsViewModle.dmsConfigLiveDataError.observe(this) {
            pDialog.dismiss()
            binding.linearParent.visibility = View.GONE
            validate(
                this,
                getString(R.string.service_unavable_please_try)
            )
        }


//upload doc response -->
        dmsViewModle.dmsUploadLiveData.observe(this) {
            binding.uploadBt.isEnabled = true
            //    Log.e("Upload Doc Response--> ", it.statusCode.toString())
            try {
                if (it.statusCode.equals("V001", true)) {
                    if (purpose_code.equals(VContant.DUPLICATE_RC_PURPOSE_CODE)) {
                        try {
                            dmsViewModle.getUploadedList(
                                appl_no,
                                purpose_code,
                                state_code,
                                rcdetails.vehTypeAsInt!!,
                                getReasonCode(paymentRequest.durcdto?.reason!!),
                                rcdetails
                            )
                        } catch (e: Exception) {
                            // pDialog.dismiss()
                            dmsViewModle.getUploadedList(
                                appl_no,
                                purpose_code,
                                state_code,
                                rcdetails.vehTypeAsInt!!,
                                10,
                                rcdetails
                            )
                        }
                    } else {
                        dmsViewModle.getUploadedList(
                            appl_no,
                            purpose_code,
                            state_code,
                            rcdetails.vehTypeAsInt!!,
                            10,
                            rcdetails
                        )
                    }
                    pop_up_msg(
                        this,
                        languageKeySession.getPrefsData(
                            LanguageConstants.doc_uploaded_successfully,
                            "Documents has been Successfully Uploaded!"
                        )
                    )
                } else {
                    Log.e("Error1", "erro")
                    pDialog.dismiss()
                    pop_close_msg(this)
                }

            } catch (e: Exception) {
                Log.e("Error", e.printStackTrace().toString())
                pDialog.dismiss()
                pop_close_msg(this)
            }
        }


        dmsViewModle.dmsUploadLiveDataError.observe(this) {
            binding.uploadBt.isEnabled = true
            pDialog.dismiss()
            pop_close_msg(this)
        }

        dmsViewModle.dmsUploadedLiveData.observe(this) {
            pDialog.dismiss()
            if (it.statusCode.equals("V001", true)) {
                non_uploaded_list?.clear()
                non_uploaded_list = it.uploadDataDto?.nonUploadedList as ArrayList<NonUploaded>?
                if (non_uploaded_list?.size!! > 0) {
                    binding.uploadListRv.adapter = null
                    adapter = VahanDmsAdapter(this, this, non_uploaded_list)
                    binding.uploadListRv.adapter = adapter
                    adapter.notifyDataSetChanged()
                } else {
                    non_uploaded_list?.clear()
                    binding.uploadListRv.adapter = null
                    adapter.notifyDataSetChanged()
                }
                if (it.uploadDataDto?.uploadedList?.size!! > 0) {
                    try {
                        binding.uploadedDocList.visibility = View.VISIBLE
                        uploaded_list = it.uploadDataDto?.uploadedList
                        binding.uploadedList.adapter = null
                        uploaded_adapter = VDmsUploadedAdapter(this, this, uploaded_list)
                        binding.uploadedList.adapter = uploaded_adapter
                        uploaded_adapter.notifyDataSetChanged()
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
                if (checkMandatory(non_uploaded_list)) {
                    binding.next.visibility = View.GONE
                    binding.uploadBt.visibility = View.VISIBLE
                } else {
                    binding.next.visibility = View.VISIBLE
                    binding.uploadBt.visibility = View.GONE
                }
            }
        }

        dmsViewModle.dmsUploadedLiveDataError.observe(this) {
            pDialog.dismiss()
        }


// view uploaded doc
        dmsViewModle.viewUplDocLiveData.observe(this) {
            pDialog.dismiss()
            if (it.statusCode.equals("V001", true)) {
                if (it.fileExt.equals(".pdf", true)) {
                    try {
                        openPDF(it.fileName, it.fileContent)
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                } else {
                    showUplDocDiloge(this, it.fileContent)
                }
            }
        }

        dmsViewModle.viewUplDocLiveDataError.observe(this) {
            pDialog.dismiss()
        }


        binding.uploadBt.setOnClickListener {
            if (checkDocForUpload(non_uploaded_list)) {
                pDialog.show()
                try {
                    uploadAllDocument(non_uploaded_list)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else {
                pop_of_dms_document(
                    this,
                    languageKeySession.getPrefsData(
                        LanguageConstants.doc_mandatory,
                        "Please Upload all the mandatory documents"
                    )
                )
            }
        }

        binding.next.setOnClickListener {
            if (checkMandatory(non_uploaded_list)) {
                pop_of_dms_document(
                    this,
                    languageKeySession.getPrefsData(
                        LanguageConstants.doc_mandatory,
                        "Please Upload all the mandatory documents"
                    )
                )
            } else {
                try {
                    //val currentTimestamp:String = System.currentTimeMillis().toString()
                    val doc_log: DocUpdateLogs = DocUpdateLogs(
                        vahlogReptDate,
                        vahlogReptDate,
                        vahlogReptNo,
                        vahlogFeeAmt,
                        appl_no,
                        rc_number,
                        Contstant.getCurrenTime(),
                        Contstant.getCurrenTime()
                    )
                    UpdatevahanLogDOC(this, doc_log)
                } catch (e: Exception) {
                    e.toString()
                }

                pDialog.show()
                viewModelMulti.submitFinalRequest(paymentRequest)
            }
        }
        viewModelMulti.FinalRequestSubmitResponseLivedata.observe(this) {

            try {
                if (it != null) {
                    if (it.application_status) {
                        if (isFaceless) {
                            val intent = Intent(this, VahanFaceLessConfirmation::class.java)
                            intent.putExtra("state_code", state_code)
                            intent.putExtra("rc_number", rc_no)
                            intent.putExtra(VContant.APP_NO, appl_no)
                            intent.putExtra("purpose_code", purpose_code)
                            startActivity(intent)
                            finish()
                        } else {
                            checkPaymentStatus()
                        }
                    } else {
                        if (pDialog.isShowing) {
                            pDialog.dismiss()
                        }
                        pop_up_for_validation(
                            this,
                            languageKeySession.getPrefsData(
                                LanguageConstants.Final_Submission,
                                "Please Upload all the Required Documents then You will be able to do Final Submission of Application."
                            )
                        )
                    }

                } else {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }
                    pop_up_for_validation(
                        this,
                        languageKeySession.getPrefsData(
                            LanguageConstants.Final_Submission,
                            "Please Upload all the Required Documents then You will be able to do Final Submission of Application."
                        )
                    )
                }

            } catch (e: Exception) {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                    pop_up_for_validation(
                        this,
                        languageKeySession.getPrefsData(
                            LanguageConstants.Final_Submission,
                            "Please Upload all the Required Documents then You will be able to do Final Submission of Application."
                        )
                    )

                }
            }
        }

        viewModelMulti.FinalRequestSubmitResponseLivedataError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
                pop_up_for_validation(
                    this,
                    languageKeySession.getPrefsData(
                        LanguageConstants.Final_Submission,
                        "Please Upload all the Required Documents then You will be able to do Final Submission of Application."
                    )
                )
            }
        }


        slotViewModel.slotUserDataResponseData.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

                val intent = Intent(this, SlotAppointmentBookingActivity::class.java)
                intent.putExtra("appl_no", it.appl_no)
                intent.putExtra("stateCd", it.state_cd)
                intent.putExtra("purCd", purpose_code)
                intent.putExtra("offCd", it.off_cd)
                intent.putExtra("rcNo", it.regn_no)
                intent.putExtra("vehicleClass", it.owner_dobj.vh_class)
                intent.putExtra("vehicleCat", it.owner_dobj.vch_catg)
                intent.putExtra("ownerName", it.owner_dobj.owner_name)
                intent.putExtra("vehicleClassDes", it.owner_dobj.vh_class_desc)
                intent.putStringArrayListExtra("availableDates", it.availableDates)
                intent.putStringArrayListExtra("alreadyBookedDates", it.alreadyBookedDates)
                intent.putStringArrayListExtra("holidayDeclareDates", it.holidayDeclareDates)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finish()

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        slotViewModel.slotUserDataErrorData.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

                if (it.equals("Internet Issue", true)) {
                    Toast.makeText(
                        this@VahanMultiDmsAPI,
                        getString(R.string.no_internet),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    if (it.isNullOrBlank()) {
                        popUpErrorSlotMsg(this, getString(R.string.service_unavable_please_try))
                    } else {
                        popUpErrorSlotMsg(this, it)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }


    private fun createReadPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
            if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
                val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                requestPermissions(permissions, PERMISSION_CODE_READ_EXTERNAL_STORAGE)
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_CODE_READ_EXTERNAL_STORAGE) {
            if (grantResults.isNotEmpty() && grantResults[0] != PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Please grant permission to proceed", Toast.LENGTH_SHORT)
                    .show()
                createReadPermission()
            }
        }
    }


    override fun onUpdateDoc(pos: Int) {
        non_uploaded_list?.get(pos)?.isAttached = false
        non_uploaded_list?.get(pos)?.bitmap = null
        non_uploaded_list?.get(pos)?.subId = ""
        non_uploaded_list?.get(pos)?.catId = ""
        adapter.notifyItemChanged(pos)
    }

    override fun onBrowseDoc(pos: Int, cat_id: String, sub_id: String) {
        if (checkStoragePermission(this)) {
            //  Log.e("calling1", pos.toString())
            imgType = "signature"
            position = pos
            selectedCatId = cat_id
            selectedSubId = sub_id
            showGalleryOption()

        }
    }

    private fun showGalleryOption() {
        val d = Dialog(this@VahanMultiDmsAPI)
        d.setContentView(R.layout.dms_gallery_option_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val galleryTv: TextView = d.findViewById(R.id.galleryTv)
        val documentTv: TextView = d.findViewById(R.id.documentTv)
        val cancelTv: TextView = d.findViewById(R.id.cancelTv)

        cancelTv.setOnClickListener {
            d.dismiss()
        }

        galleryTv.setOnClickListener {
            d.dismiss()
            ImagePicker.with(this)
                .galleryOnly()
                .compress(600)
                .crop()
                .createIntent { intent ->
                    startForProfileImageResult.launch(intent)
                    //setProgressDialogVisibility(true)

                }
        }
        documentTv.setOnClickListener {
            d.dismiss()
            getDocLauncher.launch("application/pdf")
        }
        d.show()
    }

    override fun onCapturePhoto(pos: Int, cat_id: String, sub_id: String) {

        if (!CheckPermission.checkCameraPerm(this)) {
            if (checkCameraPermission(this)) {
                imgType = "photo"
                position = pos
                selectedCatId = cat_id
                selectedSubId = sub_id
                /*intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                getProfileLauncher.launch(intent)*/
                ImagePicker.with(this)
                    .cameraOnly()
                    .compress(600)
                    .crop()
                    .createIntent { intent ->
                        startForProfileImageResult.launch(intent)
                        //setProgressDialogVisibility(true)

                    }
            }

        } else {
            imgType = "photo"
            position = pos
            selectedCatId = cat_id
            selectedSubId = sub_id
            /*intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            getProfileLauncher.launch(intent)*/
            ImagePicker.with(this)
                .cameraOnly()
                .compress(600)
                .crop()
                .createIntent { intent ->
                    startForProfileImageResult.launch(intent)
                    //setProgressDialogVisibility(true)

                }
        }
    }

    override fun onDelete(pos: Int) {

    }

    // Chnages by Kishan Singh
    private fun uploadAllDocument(non_uploaded_list: ArrayList<NonUploaded>?) {
        val anyList: MutableList<DmsFileDetail> = ArrayList()
        var doc_item: DmsFileDetail
        non_uploaded_list.let {
            for (i in non_uploaded_list!!.indices) {
                if (non_uploaded_list[i].isAttached == true && (non_uploaded_list[i].bitmap != null || non_uploaded_list[i].docBase64 != null)) {

                    if (non_uploaded_list[i].docType == 1 && non_uploaded_list[i].docBase64 != null) {

                        doc_item = DmsFileDetail(
                            non_uploaded_list[i].docBase64!!,
                            non_uploaded_list[i].catId!!,
                            non_uploaded_list[i].subId!!,
                            "file_" + System.currentTimeMillis() + i + ".pdf",
                            false
                        )
                    } else {
                        doc_item = DmsFileDetail(
                            comp(non_uploaded_list[i].bitmap!!),
                            non_uploaded_list[i].catId!!,
                            non_uploaded_list[i].subId!!,
                            "file_" + System.currentTimeMillis() + i + ".jpg",
                            false
                        )
                    }
                    anyList.addAll(listOf(doc_item))
                }

            }
        }

        Log.v("List Size", anyList.size.toString())
        anyList.let {
            val dmsdoc = DmsUploadReq(appl_no.trim(), anyList, state_code.trim())
            binding.uploadBt.isEnabled = false
            dmsViewModle.uploadDMSdoc(dmsdoc)
        }
    }

    // upload the doc -->
    override fun onUploadDoc(pos: Int, sub_id: String, cat_id: String, bitmap: Bitmap?) {
        pDialog.show()
        position = pos
        val doc_item = DmsFileDetail(
            comp(bitmap!!),
            cat_id,
            sub_id,
            "file_" + System.currentTimeMillis() + ".jpg",
            false
        )
        val anyList: List<DmsFileDetail> = listOf<DmsFileDetail>(doc_item)
        val dmsdoc: DmsUploadReq = DmsUploadReq(appl_no.trim(), anyList, state_code.trim())
        dmsViewModle.uploadDMSdoc(dmsdoc)
    }

    private val startForProfileImageResult =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result: ActivityResult ->
            try {
                val resultCode = result.resultCode
                val data = result.data

                if (resultCode == Activity.RESULT_OK) {
                    val uri = data?.data!!
                    val bitmap: Bitmap
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                        bitmap =
                            ImageDecoder.decodeBitmap(
                                ImageDecoder.createSource(
                                    contentResolver,
                                    uri
                                )
                            )
                    } else {
                        bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri)
                    }
                    //  val f = File(RealPathUtil.getRealPath(this, uri))
                    when (imgType) {
                        "photo" -> {
                            setupPhoto(bitmap)
                        }

                        "signature" -> {
                            setupPhoto(bitmap)
                        }
                    }
                    //setProgressDialogVisibility(false)

                } else if (resultCode == ImagePicker.RESULT_ERROR) {
                    //setProgressDialogVisibility(false)

                    Toast.makeText(this, ImagePicker.getError(data), Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    /*var getProfileLauncher =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
                if (result.resultCode == RESULT_OK)
                {
                    val data: Intent? = result.data
                    val bundle = data?.extras
                    when (imgType)
                    {
                        "photo" -> bundle?.let {
                            //setupPhoto(it)
                        }
                    }
                }
            }*/

    var getDocLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let { uri ->
            try {
                val filename: String = getfileName(this, uri)
                val extension: String = getfileType(this, uri)
                if (fileExtension().contains(extension.trim())) {
                    if (extension.trim().equals("pdf", true)) {
                        val pdfBase64 = ConvertPdfToString(this, uri)
                        non_uploaded_list?.get(position)?.isAttached = true
                        non_uploaded_list?.get(position)?.bitmap = bitmap_sel
                        non_uploaded_list?.get(position)?.catId = selectedCatId
                        non_uploaded_list?.get(position)?.subId = selectedSubId
                        non_uploaded_list?.get(position)?.docType = 1
                        non_uploaded_list?.get(position)?.docBase64 = pdfBase64
                        non_uploaded_list?.get(position)?.file_name = filename
                        adapter.notifyItemChanged(position)

                    }
                    /*else
                    {
                        val bitmap = MediaStore.Images.Media.getBitmap(this.contentResolver, uri)
                        handleImageOnKitkatURI(bitmap)
                    }*/

                } else {
                    Toast.makeText(
                        this,
                        languageKeySession.getPrefsData(
                            LanguageConstants.UPLOAD_FILE_TYPES,
                            "You can only upload file types (JPEG/JPG/PDF) and Maximum File Size is 200KB."
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    /*private fun handleImageOnKitkatURI(uri: Bitmap) {
        Log.e("calling","2")
        renderImage(uri)
    }*/


    /*private fun getImagePath(uri: Uri?, selection: String?): String {
        var path: String? = null
        val cursor = contentResolver.query(uri!!, null, selection, null, null)
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                path = cursor.getString(cursor.getColumnIndex(MediaStore.Images.Media.DATA))
            }
            cursor.close()
        }
        return path!!
    }*/

    private fun setupPhoto(bitmap: Bitmap?) {
        //val bitmap = bundle.get("data") as Bitmap?
        // mApplPhoto = base64(bitmap)
        bitmap_sel = bitmap

        non_uploaded_list?.get(position)?.isAttached = true
        non_uploaded_list?.get(position)?.bitmap = bitmap_sel
        non_uploaded_list?.get(position)?.catId = selectedCatId
        non_uploaded_list?.get(position)?.subId = selectedSubId
        // adapter.notifyDataSetChanged()
        adapter.notifyItemChanged(position)

    }

    @SuppressLint("SetTextI18n")
            /*private fun renderImage(imagePath: Bitmap?)
            {
                if (imagePath != null)
                {
                    Log.e("calling","2")

                    // val bitmap = BitmapFactory.decodeFile(imagePath)
                    bitmap_sel = imagePath
                    non_uploaded_list?.get(position)?.isAttached = true
                    non_uploaded_list?.get(position)?.bitmap = bitmap_sel
                    non_uploaded_list?.get(position)?.catId = selectedCatId
                    non_uploaded_list?.get(position)?.subId = selectedSubId
                    adapter.notifyItemChanged(position)

                }
                else
                {
                    Log.e("calling","3")

                }
            }*/

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.doc_uploading_diloge_ui)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        val languageKeySession = LanguageKeySession(context)
        ok_button.text = languageKeySession.getPrefsData(
            LanguageConstants.BTN_OK,
            context.getString(R.string.ok_txt)
        )

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    //
    fun pop_close_msg(context: Context?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.close_doc_upload)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun convertString64ToImage(base64String: String): Bitmap? {
        val decodedString = Base64.decode(base64String, Base64.DEFAULT)
        return BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
    }

    fun showUplDocDiloge(context: Context?, base64: String) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.show_dms_doc)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val image_view: ImageView = d.findViewById(R.id.images_upload)
        image_view.setImageBitmap(convertString64ToImage(base64))

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    override fun onViewDoc(doc_number: String) {
        try {
            pDialog.show()
            // Log.e("Print --OBJ--> ", doc_number)
            val busket = doc_number.split("/")
            dmsViewModle.viewUplDoc(busket[0].trim(), busket[2].trim(), busket[1].trim())

        } catch (e: Exception) {
            pDialog.dismiss()
            e.printStackTrace()

        }

    }


    fun pop_up_for_validation(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.validate_pop_up_for_document)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()

            val intent = Intent(this, VahanMultiDmsAPI::class.java)
            intent.putExtra("state_code", state_code)
            intent.putExtra("App_no", appl_no)
            intent.putExtra("rc_number", rc_no)
            intent.putExtra("purpose_code", purpose_code)
            intent.putExtra("off_code", offCd)
            intent.putExtra(VContant.FINAL_SUBMIT, paymentRequest)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("vahlogReptDate", vahlogReptDate)
            intent.putExtra("vahlogFeeAmt", vahlogFeeAmt)
            intent.putExtra("vahlogReptNo", vahlogReptNo)
            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
            startActivity(intent)
            finish()
        }

        d.show()
    }


    fun pop_of_dms_document(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.validate_pop_up_for_document)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val tv_title: TextView = d.findViewById(R.id.tv_title)

        val langSession = LanguageKeySession(context)
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }

        d.show()
    }

    private fun checkPaymentStatus() {
        try {
            slotViewModel.checkSlotEligility(this, appl_no)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


    @SuppressLint("SetTextI18n")
    private fun popUpErrorSlotMsg(context: Context, it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)
        val tv_title: TextView = d.findViewById(R.id.tv_title)

        cancle.visibility = View.GONE

        val langSession = LanguageKeySession(context)
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))
        cancle.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_BTN_CANCEL,
            context.getString(R.string.cancel)
        )



        ok_button.background = ContextCompat.getDrawable(this, R.drawable.shape_red)
        ok_button.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = it

        ok_button.setOnClickListener {
            d.dismiss()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    fun checkMandatory(list: ArrayList<NonUploaded>?): Boolean {

        if (list != null) {
            if (list.size > 0) {

                //    Log.e("size", list.size.toString())
                list.forEach {

                    if (it.mandatory.toString().equals("Y", true)) {
                        Log.e("check", "y")
                        return true

                    }

                }

            } else {
                return false
            }

        }
        return false
    }


    // CHECK UPLOADED DOC -->

    fun checkDocForUpload(list: ArrayList<NonUploaded>?): Boolean {

        if (list != null) {
            if (list.size > 0) {

                //    Log.e("size", list.size.toString())

                list.forEach {

                    if (it.isAttached == true) {
                        return true
                    }
                }
            } else {
                return false
            }

        }
        return false
    }


    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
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


    fun fileExtension(): ArrayList<String> {
        val fileExtension: ArrayList<String> = ArrayList()

        fileExtension.add("JPEG")
        fileExtension.add("JPG")
        fileExtension.add("PDF")
        fileExtension.add("jpeg")
        fileExtension.add("jpg")
        fileExtension.add("pdf")
        fileExtension.add("PNG")
        fileExtension.add("png")

        return fileExtension
    }


    fun openPDF(file_name: String, base64Pdf: String) {
        val dir_path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                .toString() + "/" + "mParivahan_doc" + "/"
        } else {
            Environment.getExternalStorageDirectory()
                .toString() + "/" + "mParivahan_doc" + "/"
        }

        var pdfFile = File(dir_path)
        if (!pdfFile.exists()) {
            pdfFile.mkdirs()
        }

        val fName = file_name
        val newFileValue = File(dir_path + fName)

        if (!newFileValue.exists()) {
            val pdfAsBytes: ByteArray =
                Base64.decode(base64Pdf, Base64.DEFAULT)
            val os = FileOutputStream(newFileValue)
            os.write(pdfAsBytes)
            os.flush()
            os.close()
        }

        val path =
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                .toString() + "/" + "mParivahan_doc" + "/" + /*"my_pdf_file.pdf"*/file_name

        pdfFile = File(path)
        val path1 = FileProvider.getUriForFile(
            this,
            BuildConfig.APPLICATION_ID + ".provider",
            pdfFile
        )
        //   Log.e("create pdf uri path==>", "" + path1)
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.setDataAndType(path1, "application/pdf")
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            startActivity(intent)
            //finish();
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }

    }
}