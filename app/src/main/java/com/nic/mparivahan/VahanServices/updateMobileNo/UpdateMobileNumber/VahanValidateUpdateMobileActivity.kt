package com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_confirm_update_mobile
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanEkyc.EkYCService
import com.nic.mparivahan.VahanEkyc.VahanEkycRespository
import com.nic.mparivahan.VahanEkyc.VahanEkycViewModle
import com.nic.mparivahan.VahanEkyc.VahaneEkycViewFactory
import com.nic.mparivahan.VahanServices.SingletonInstance.InstanceObj
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.conForPurCode
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.OwnerDetailPuccPermit
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository
import com.nic.mparivahan.VahanServices.VahanService.UpdateMobileUpdated
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanService.VahanServiceConnection
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanViewModel.UpdateMobileViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanVerifyOTPViewModleFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanVerifyOtpViewModle
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewM
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewMFactory
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileUpdateModel.OwnerDetailEntity
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel.UpdateMobRespository
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel.UpdateMobViewModel
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.Verify.AahaarVerification
import com.nic.mparivahan.databinding.ActivityVahanConfirmUpdateMobileBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import org.json.JSONObject

class VahanValidateUpdateMobileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVahanConfirmUpdateMobileBinding
    private var isAadharEnable: Boolean = false
    private var regNo: String = ""
    private var stateCd: String = ""
    private var stateName: String = ""
    private var ownerName: String = ""
    private var mobileNo: String = ""
    private var aadharNo: String = ""
    private var emailId: String = ""
    var otpId: String = ""
    var rcNo: String = ""
    var chassiNo: String = ""

    lateinit var viewModel: UpdateMobViewModel
    lateinit var retrofitService: UpdateMobileUpdated
    private lateinit var dialog: ProgressDialog
    lateinit var verifyOtpViewModel: VahanVerifyOtpViewModle
    lateinit var verifyOtpRetrofitService: VahanServiceConnection
    lateinit var viewModel1: VahanViewM
    lateinit var retrofitService1: VahanServiceConnection
    lateinit var d: Dialog
    lateinit var languageKeySession: LanguageKeySession

    lateinit var rc_number: String
    var rcdetails: NrvDetails? = null
    var off_code: String = ""
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false
    lateinit var vahanViewModle: VahanProViewModle
    lateinit var vahanService: VahanProService
    private var launcherAadhaar: ActivityResultLauncher<Intent>? = null
    var authMode: String = ""
    var serviceSelectionHashMap: HashMap<String, String> = HashMap()

    //Aadhar Based Generate OTP
    private lateinit var mView: VahanEkycViewModle
    private lateinit var retrofitService_one: EkYCService
    private var txnNo: String = ""
    private var receivedOwnerObjList: ArrayList<OwnerDetailEntity> = ArrayList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vahan_confirm_update_mobile)
        binding = ActivityVahanConfirmUpdateMobileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_confirm_update_mobile(this, binding)
        binding.topHolder.vahanServiceLable.text = getString(R.string.update_mobile_no)
        languageKeySession = LanguageKeySession((this))

        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        val ownerGsonIntent = intent.getStringExtra("OwnerDetails")
        if (ownerGsonIntent != null) {
            val gson = Gson()
            val type = object : TypeToken<ArrayList<OwnerDetailEntity>>() {}.type
            receivedOwnerObjList = gson.fromJson(ownerGsonIntent, type)

            // Now, 'receivedList' contains your ArrayList of MyObject
            receivedOwnerObjList.forEach {
                Log.d("SecondActivity", "Received: Name=${it.state_name}, Value=${it.maker_name}")
            }
        }
        //rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails

        d = Dialog(this)
        retrofitService = UpdateMobileUpdated.getInstance(this)
        retrofitService1 = VahanServiceConnection.getInstance(this)
        verifyOtpRetrofitService = VahanServiceConnection.getInstance(this)
        retrofitService_one = EkYCService.getInstance(this)
        verifyOtpViewModel = ViewModelProvider(
            this, VahanVerifyOTPViewModleFactory(VahanRepository(verifyOtpRetrofitService))
        )[VahanVerifyOtpViewModle::class.java]
        viewModel1 = ViewModelProvider(
            this, VahanViewMFactory(VahanRepository(retrofitService1))
        )[VahanViewM::class.java]
        vahanService = VahanProService.getInstance(this)
        vahanViewModle = ViewModelProvider(
            this, VahanProViewFactory(VahanProRespository(vahanService))
        )[VahanProViewModle::class.java]
        mView = ViewModelProvider(
            this, VahaneEkycViewFactory(VahanEkycRespository(retrofitService_one))
        )[VahanEkycViewModle::class.java]

        dialog = ProgressDialog(this)
        dialog.setCancelable(false)
        dialog.setCanceledOnTouchOutside(false)
        dialog.setMessage("Please wait...")

        getData()
        initUI()


        launcherAadhaar = registerForActivityResult<Intent, ActivityResult>(
            ActivityResultContracts.StartActivityForResult()
        ) { result: ActivityResult ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data
                authMode = data!!.getStringExtra(VContant.AUTHMODE).toString()
                isFaceless = data.getBooleanExtra(VContant.NEXGEN_isFACELESS, true)
                aadhar_name = data.getStringExtra(VContant.NEXGEN_addahar_name).toString()
                aadhar_address = data.getStringExtra(VContant.NEXGEN_addahar_address).toString()

                if (dialog.isShowing) {
                    dialog.dismiss()
                    dialog.show()
                }

                vahanViewModle.getRcDetails(
                    this,
                    regNo,
                    stateCd,
                    VContant.UPDATE_MOBILE_PURPOSE_CODE,
                    chassiNo.substring(chassiNo.length.minus(5), chassiNo.length)
                )
            }
        }

        //Aadhar Generate OTP Change
        mView.ekycWrapperResponse.observe(this) {
            if (dialog.isShowing) dialog.dismiss()
            try {
                if (it.apiMessage?.statusCode == 200) {
                    txnNo = it.data?.txNo.toString()
                    val vahanSession = VahanSession(this)
                    vahanSession.saveAadhaarTraNo(it.data?.txNo.toString())
                    validateOtpForAadhar(this, it.data?.lastFourMobileNumber.toString())
                } else {
                    pop_up_msg(this, it.apiMessage?.developerMessage.toString())
                }
            } catch (e: Exception) {
                e.printStackTrace()

                pop_up_msg(
                    this, "Unable to process the request, Please try after some time"
                )
            }
        }



        mView.ekycWrapperResponseError.observe(this) {
            if (dialog.isShowing) dialog.dismiss()
            pop_up_msg(
                this, "Unable to process the request, Please try after some time"
            )
        }

        mView.ekycVerifyRes.observe(this) {
            if (dialog.isShowing) dialog.dismiss()
            try {
                if (it.apiMessage?.statusCode == 200) {
                    val jsonObject = JSONObject()
                    jsonObject.put("aadharNo", binding.aadharNoEt.text.toString())
                    jsonObject.put("mobileNo", binding.mobileNoEt.text.toString())
                    jsonObject.put("regnNo", regNo)
                    jsonObject.put("stateCode", stateCd)
                    jsonObject.put("nameAsAadhae", binding.registeredNameEt.text.toString())
                    jsonObject.put("officeCode", off_code)
                    jsonObject.put("purposeCode", VContant.UPDATE_MOBILE_PURPOSE_CODE)
                    viewModel.validateAadhar(jsonObject)
                } else {
                    Log.e("Calling Otp", "calling otp")
                    pop_up_msg(this, it.apiMessage?.developerMessage.toString())
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        mView.ekycVerifyResError.observe(this) {
            if (dialog.isShowing) dialog.dismiss()
            pop_up_msg(this, "Unable to verify the request, Please try after some time")

        }

    }

    @SuppressLint("SetTextI18n")
    private fun getData() {
        if (intent != null) {
            isAadharEnable = intent.getBooleanExtra("isAadharEnable", false)
            if (intent.hasExtra("regNo")) {
                regNo = intent.getStringExtra("regNo")!!
                binding.vehicleNoTv.text = languageKeySession.getPrefsData(
                    LanguageConstants.VEHICLE_NO2, "Vehicle No.:"
                ) + " " + regNo
            }
            if (intent.hasExtra("stateCd")) {
                stateCd = intent.getStringExtra("stateCd")!!
            }

            if (intent.hasExtra("stateName")) stateName = intent.getStringExtra("stateName")!!

            if (intent.hasExtra("ownerName")) ownerName = intent.getStringExtra("ownerName")!!

            if (intent.hasExtra("mobileNo")) mobileNo = intent.getStringExtra("mobileNo")!!

            if (intent.hasExtra("aadharNo")) aadharNo = intent.getStringExtra("aadharNo")!!

            if (intent.hasExtra("emailId")) emailId = intent.getStringExtra("emailId")!!
            chassiNo = intent.getStringExtra("chassiNo")!!

            setData()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun setData() {
        if (!isAadharEnable) {
            binding.registeredNameEt.setText(ownerName)
            binding.mobileNoEt.setText(mobileNo)
        }
    }

    @SuppressLint("SetTextI18n", "NewApi")
    private fun initUI() {
        viewModel1.getSendOtpResponse.observe(this) {
            try {
                dialog.dismiss()
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    validate_otp(this, binding.newMobileNoEt.text.toString())
                    otpId = it.recordId.toString()
                    rcNo = regNo
                } else if (it.statusCode.equals("AL022", ignoreCase = true)) {
                    val toast = Toast.makeText(
                        applicationContext, it.statusDesc.toString(), Toast.LENGTH_LONG
                    )
                    toast.show()

                } else if (it.statusCode.equals("AL014", ignoreCase = true)) {
                    val toast = Toast.makeText(
                        applicationContext, it.statusDesc.toString(), Toast.LENGTH_LONG
                    )
                    toast.show()

                } else if (it.statusCode.equals("AL099", ignoreCase = true)) {
                    val toast = Toast.makeText(
                        applicationContext,
                        "Unable to send the OTP, Please try after some times!",
                        Toast.LENGTH_LONG
                    )
                    toast.show()

                } else {
                    val toast = Toast.makeText(
                        applicationContext,
                        "Unable to send the OTP, Please try after some times!",
                        Toast.LENGTH_LONG
                    ).show()


                }

            } catch (error: Exception) {
                //   Log.e("error-1-", it.toString())
                error.printStackTrace()

                val toast = Toast.makeText(
                    applicationContext,
                    "Unable to send the OTP, Please try after some times",
                    Toast.LENGTH_LONG
                )
                toast.show()
            }
        }
        //otp verify result -- >
        verifyOtpViewModel.otpverifyResult.observe(this) {
            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    if (dialog.isShowing) {
                        dialog.dismiss()
                    }
                    if (d.isShowing) {
                        d.dismiss()
                    }
                    callUpdateMobileApi()
                } else {
                    if (dialog.isShowing) {
                        dialog.dismiss()
                    }
                    pop_up_msg(this, it.statusDesc)
                }
            } catch (error: Exception) {
                if (dialog.isShowing) {
                    dialog.dismiss()
                }
                pop_up_msg(this, "Unable to Verify the OTP, Please try after some time")
            }
        }

//otp resend -- >
        verifyOtpViewModel.getresendotpResponse.observe(this) {

            //  Log.e("if", it.toString())
            try {
                when {
                    it.statusCode.equals("AL001", ignoreCase = true) -> {
                        dialog.dismiss()

                        pop_up_msg(this, "We have resent the OTP to your Mobile Number")

                    }

                    it.statusCode.equals("AL002", ignoreCase = true) -> {
                        pop_up_msg(this, it.statusDesc)
                    }

                    else -> {
                        dialog.dismiss()
                        pop_up_msg(this, it.statusDesc)

                    }
                }


            } catch (error: Exception) {
                dialog.dismiss()
                pop_up_msg(this, "Unable to Verify the OTP, Please try after some time")
            }

        }

        binding.agreeTermCond.setOnClickListener {
            val dialog = Dialog(this@VahanValidateUpdateMobileActivity)
            dialog.setContentView(R.layout.term_cond_dialog)
            dialog.let {
                val width = ViewGroup.LayoutParams.MATCH_PARENT
                val height = ViewGroup.LayoutParams.MATCH_PARENT
                it.window?.setLayout(width, height)
            }

            dialog.setCanceledOnTouchOutside(true)
            dialog.setCancelable(true)
            val aboutUsUrl: String =
                NapixCons.getNapixPages() + languageKeySession.getlangCode() + "/mparivahan-info-terms-of-use.html"
            val cancelIv: ImageView = dialog.findViewById(R.id.cancelIv)
            val termConditionWv: WebView = dialog.findViewById(R.id.termConditionWv)

            cancelIv.setOnClickListener {
                dialog.dismiss()
            }

            termConditionWv.loadUrl(aboutUsUrl)
            dialog.show()
        }


        viewModel = ViewModelProvider(
            this, UpdateMobileViewFactory(UpdateMobRespository(retrofitService))
        )[UpdateMobViewModel::class.java]

        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }

        binding.cancelBtn.setOnClickListener {
            onBackPressed()
        }

        binding.aadharTv.visibility = View.GONE
        binding.aadharNoEt.visibility = View.GONE

        if (isAadharEnable) {
            binding.aadharTv.visibility = View.VISIBLE
            binding.aadharNoEt.visibility = View.VISIBLE
            binding.newMobileNoTv.visibility = View.GONE
            binding.newMobileNoEt.visibility = View.GONE
            binding.termCndLl.visibility = View.VISIBLE
            binding.noteTv.visibility = View.VISIBLE
            binding.note1Tv.visibility = View.VISIBLE
            binding.updateMobileNoBtn.text = "Validate with Aadhaar"
        } else {
            binding.mobileNoEt.focusable = View.NOT_FOCUSABLE
            binding.registeredNameEt.focusable = View.NOT_FOCUSABLE
            binding.aadharTv.visibility = View.GONE
            binding.aadharNoEt.visibility = View.GONE
            binding.newMobileNoTv.visibility = View.VISIBLE
            binding.newMobileNoEt.visibility = View.VISIBLE
            binding.termCndLl.visibility = View.VISIBLE
            binding.registerNameTv.text = "Owner Name (As per Vahan)"

            binding.registerNameTv.text = languageKeySession.getPrefsData(
                LanguageConstants.LABEL_DL_OWNERNAME_AS_AADHAAR, "Owner Name (As per Vahan)"
            )
            binding.registeredMobileNoTv.text = languageKeySession.getPrefsData(
                LanguageConstants.lbl_owner_Mobile_no_as_per_Aadhaar,
                "Existing Mobile No (As per Vahan)"
            )
            binding.noteTv.visibility = View.VISIBLE
            binding.note1Tv.visibility = View.VISIBLE
            binding.updateMobileNoBtn.text = "Update Mobile No."
        }

        binding.updateMobileNoBtn.setOnClickListener {
            if (binding.updateMobileNoBtn.text.toString() == "Validate with Aadhaar") {
                if (validateAadharData()) {
                    mobileNo = binding.mobileNoEt.text.toString()
                    //callValidateAadharApi(mobileNo)
                    generateOtpToValidateAadhar()
                }
            } else {
                if (isAadharEnable) {
                    if (validateMobileDataAadhaarEnable()) {
                        callUpdateMobileApi()
                    }
                } else {
                    if (validateMobileData()) {
                        dialog.show()
                        val session = UserSessionManager(this)
                        val mobile_number = binding.newMobileNoEt.text.toString()
                        viewModel1.getSendOtpResult(this, mobile_number, session.getID())
                    }
                }
            }
        }

        viewModel.updateMobileNoSuccessResponse.observe(this) {
            if (dialog.isShowing) dialog.dismiss()
            if (it.apiMessage?.statusCode == 200) {
                if (isFaceless) {
                    /*val intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                    intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.UPDATE_MOBILE_CODE)
                    intent.putExtra(VContant.UPDATE_MOBILE_CODE, it.data)
                    intent.putExtra(VContant.APP_NO, it.data?.applNo)
                    intent.putExtra("state_code", rcdetails?.state_cd)
                    intent.putExtra("rc_number", rc_number)
                    intent.putExtra(VContant.PURPOSE_CODE, VContant.UPDATE_MOBILE_PURPOSE_CODE)
                    intent.putExtra("off_code", off_code)
                    intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("RcDetails", rcdetails)
                    intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                    intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                    startActivity(intent)
                    finish()*/

                    //Updated Code on 030925
                    val ownerdetails: OwnerDetailEntity = receivedOwnerObjList[0]
                    val ownerdetailsCopy = ownerdetails.copy(chasi_no = chassiNo)
                    rcdetails = VContant.OwnerConvertRcDetailsForUpdateMobile(ownerdetailsCopy, binding.mobileNoEt.text.toString())
                    val intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                    intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.UPDATE_MOBILE_CODE)
                    intent.putExtra(VContant.UPDATE_MOBILE_CODE, it.data)
                    intent.putExtra(VContant.APP_NO, it.data?.applNo)
                    intent.putExtra("state_code", rcdetails?.state_cd)
                    intent.putExtra("rc_number", rc_number)
                    intent.putExtra(VContant.PURPOSE_CODE, VContant.UPDATE_MOBILE_PURPOSE_CODE)
                    intent.putExtra("off_code", off_code)
                    intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("RcDetails", rcdetails)
                    intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                    intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                    startActivity(intent)
                    finish()
                } else {
                    showErrorMsg(it.apiMessage.developerMessage, 1)
                }
            }
        }

        viewModel.updateMobileNoErrorResponse.observe(this) {
            if (dialog.isShowing) dialog.dismiss()
            showErrorMsg(it, 0)
        }

        viewModel.validateAadharSuccessModel.observe(this) {
            if (dialog.isShowing) dialog.dismiss()
            if (it.apiMessage?.statusCode == 200) {
                binding.mobileNoEt.focusable = View.NOT_FOCUSABLE
                binding.registeredNameEt.focusable = View.NOT_FOCUSABLE
                binding.aadharNoEt.focusable = View.NOT_FOCUSABLE
                binding.newMobileNoTv.visibility = View.GONE
                binding.newMobileNoEt.visibility = View.GONE
                binding.termCndLl.visibility = View.VISIBLE
                callUpdateMobileApi()
            }
        }

        viewModel.validateAadharErrorModel.observe(this) {
            if (dialog.isShowing) dialog.dismiss()

            //dangure
            showErrorMsg(it, 0)
        }


        //0025-2
        // number Updated Successfully
        viewModel.numberUpdated.observe(this) {
            if (dialog.isShowing) dialog.dismiss()

            //dangure

            MobileNumberUpdatePop(this, it)
        }


        binding.termCndLl.setOnClickListener {
            binding.termCondition.isChecked = !binding.termCondition.isChecked
        }

        vahanViewModle.rclist1.observe(this) {
            try { //009
                if (!it.regn_no.isNullOrEmpty()) {

                    val ownerdetails: OwnerDetailPuccPermit = it
                    val ownerdetailsCopy = ownerdetails.copy(chasi_no = chassiNo)
                    rcdetails = VContant.OwnerConvertRcDetails(ownerdetailsCopy)
                    val jsonObject = JSONObject()
                    jsonObject.put("aadharNo", binding.aadharNoEt.text.toString())
                    jsonObject.put("mobileNo", binding.mobileNoEt.text.toString())
                    jsonObject.put("regnNo", regNo)
                    jsonObject.put("stateCode", stateCd)
                    jsonObject.put("nameAsAadhae", binding.registeredNameEt.text.toString())
                    jsonObject.put("officeCode", rcdetails!!.rc_off_cd)
                    jsonObject.put("purposeCode", VContant.UPDATE_MOBILE_PURPOSE_CODE)
                    viewModel.validateAadhar(jsonObject)
                }
            } catch (e: Exception) {
                dialog.dismiss()
                e.printStackTrace()
            }

        }

        vahanViewModle.rcListError1.observe(this) {

            dialog.dismiss()
            if (it.equals("error", true)) {
                validate(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.record_error_msg,
                        getString(R.string.service_unavable_please_try)
                    )
                )
            } else {
                validate(this, it)
            }
        }

        //Show Hide Aadhar No
        binding.showHideAadhar.setOnClickListener {

            if (binding.aadharNoEt.transformationMethod.equals(PasswordTransformationMethod.getInstance())) {
                binding.showHideAadhar.setImageResource(R.drawable.pass_visible)
                binding.aadharNoEt.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
            } else {
                binding.showHideAadhar.setImageResource(R.drawable.mvvm_visibility)
                binding.aadharNoEt.transformationMethod = PasswordTransformationMethod.getInstance()

            }
        }

    }

    //025-->
    /*private fun callValidateAadharApi(mobile_no: String) {
        try {
            if (dialog.isShowing) dialog.dismiss()
            dialog.show()
            try {
                //0025-1
                serviceSelectionHashMap[VContant.UPDATE_MOBILE] = VContant.UPDATE_MOBILE_CODE
                val intent = Intent(this, AahaarVerification::class.java)
                val genrateData = InstanceObj.getGenDataObj(
                    rc_number,
                    serviceSelectionHashMap,
                    off_code,
                    stateCd,
                    chassiNo.substring(chassiNo.length.minus(5), chassiNo.length),
                    VContant.MOBILE_NUMBER_UPDATE,
                    VContant.UPDATE_MOBILE_PURPOSE_CODE
                )
                intent.putExtra(VContant.AAHARAUTH, genrateData)
                launcherAadhaar!!.launch(intent)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }*/

    private fun callUpdateMobileApi() {
        try {
            if (dialog.isShowing) dialog.dismiss()

            dialog.show()
            val jsonObject = JSONObject()
            jsonObject.put("applNo", "")
            if (isAadharEnable) {
                jsonObject.put("authMode", "A")
                jsonObject.put("mobileNo", binding.mobileNoEt.text.toString())
            } else {
                jsonObject.put("authMode", "M")
                jsonObject.put("mobileNo", binding.newMobileNoEt.text.toString())
            }
            jsonObject.put("regnNo", regNo)
            jsonObject.put("stateCode", stateCd)
            jsonObject.put("officeCode", off_code)
            jsonObject.put("purposeCode", VContant.UPDATE_MOBILE_PURPOSE_CODE)
            jsonObject.put("openDate", Utility.getCurrentdate())
            viewModel.updateMobileNo(jsonObject)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun validateMobileData(): Boolean {
        if (binding.registeredNameEt.text.toString().isEmpty()) {
            binding.registeredNameEt.error = getString(R.string.enter_owner_name)
            binding.registeredNameEt.requestFocus()
            return false
        } else if (binding.newMobileNoEt.text.toString().isEmpty()) {
            binding.newMobileNoEt.error = getString(R.string.enter_mobile_no)
            binding.newMobileNoEt.requestFocus()
            return false
        } else if (!UtilityUserAccout.isMobileValid(binding.newMobileNoEt.text.toString())) {
            binding.newMobileNoEt.error = getString(R.string.enter_mobile_no)
            binding.newMobileNoEt.requestFocus()
            return false
        } else if (!binding.termCondition.isChecked) {
            Toast.makeText(this, "Please accept term & Condition", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }


    private fun validateMobileDataAadhaarEnable(): Boolean {
        if (binding.mobileNoEt.text.toString().isEmpty()) {
            binding.newMobileNoEt.error = getString(R.string.enter_mobile_no)
            binding.newMobileNoEt.requestFocus()
            return false
        } else if (!binding.termCondition.isChecked) {
            Toast.makeText(this, "Please accept term & Condition", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun validateAadharData(): Boolean {
        if (binding.aadharNoEt.text.toString().isEmpty()) {
            binding.aadharNoEt.error = getString(R.string.enter_aadhar_no)
            binding.aadharNoEt.requestFocus()
            return false
        } else if (binding.registeredNameEt.text.toString().isEmpty()) {
            binding.registeredNameEt.error = getString(R.string.enter_owner_name)
            binding.registeredNameEt.requestFocus()
            return false
        } else if (binding.mobileNoEt.text.toString().isEmpty()) {
            binding.mobileNoEt.error = "Please enter the mobile no"
            binding.mobileNoEt.requestFocus()
            return false
        } else if (!binding.termCondition.isChecked) {
            Toast.makeText(this, "Please accept term & Condition", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    @SuppressLint("SetTextI18n")
    private fun showErrorMsg(it: String?, showHomePage: Int) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)
        cancle.visibility = View.GONE
        ok_button.text = "Ok"

        ok_button.background = ContextCompat.getDrawable(this, R.drawable.shape_red)
        ok_button.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = it

        ok_button.setOnClickListener {
            d.dismiss()
            if (showHomePage == 1) {
                openHomeActivity()
            }

        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    override fun onBackPressed() {
        VUtility.exitAppPopUp(
            this, languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }


    //otp Verify popup-->
    @SuppressLint("SetTextI18n")
    fun validate_otp(context: Context, mobile_no: String) {
        //   val d = Dialog(context)
        d.setContentView(R.layout.validateotp)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val ok_button: ImageView = d.findViewById(R.id.pop_up_close)
        val resendOtp: TextView = d.findViewById(R.id.resendOtp)
        val shownPin: ImageView = d.findViewById(R.id.showmpin)
        val submitOtp: TextView = d.findViewById(R.id.submitOtp)
        val enterOtp: EditText = d.findViewById(R.id.enterOtp)
        val time_text: TextView = d.findViewById(R.id.time_text)
        val txt_reset: TextView = d.findViewById(R.id.txt_reset)
        val disPlay_mobile: TextView = d.findViewById(R.id.disPlay_mobile)


        //  android:text="Enter the otp sent to +91 87890000089"


        val strPattern = "\\d(?=\\d{4})"
        var mobile_Sec = ""

        for (phoneNumber in mobile_no) {
            mobile_Sec =
                mobile_no.replace("[^0-9]".toRegex(), "").replace(strPattern.toRegex(), "X")
        }

        disPlay_mobile.text = "OTP has been sent to your mobile \n+91 $mobile_Sec"


        object : CountDownTimer(30000, 1000) {
            @SuppressLint("SetTextI18n")
            override fun onTick(millisUntilFinished: Long) {
                //   Log.e("calling", "321")
                time_text.text = "Time remaining : " + millisUntilFinished / 1000
                resendOtp.visibility = View.GONE
                time_text.visibility = View.VISIBLE
            }

            override fun onFinish() {
                resendOtp.visibility = View.VISIBLE
                time_text.text = "0"
                time_text.visibility = View.GONE
            }
        }.start()


        shownPin.setOnClickListener {

            if (enterOtp.transformationMethod.equals(PasswordTransformationMethod.getInstance())) {
                shownPin.setImageResource(R.drawable.pass_visible)
                enterOtp.transformationMethod = HideReturnsTransformationMethod.getInstance()
            } else {
                shownPin.setImageResource(R.drawable.mvvm_visibility)
                enterOtp.transformationMethod = PasswordTransformationMethod.getInstance()

            }
        }

        resendOtp.setOnClickListener {
            dialog.show()

            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    time_text.text = "Time remaining : " + millisUntilFinished / 1000
                    resendOtp.visibility = View.GONE
                    time_text.visibility = View.VISIBLE
                }

                override fun onFinish() {
                    resendOtp.visibility = View.VISIBLE
                    time_text.text = "0"
                    time_text.visibility = View.GONE
                }
            }.start()

            verifyOtpViewModel.getOtpResend(this, otpId)
        }



        submitOtp.setOnClickListener {

            val otp = enterOtp.text.toString()
            when {
                otp.isEmpty() -> {

                    Toast.makeText(this, "Please enter the OTP", Toast.LENGTH_SHORT).show()
                }

                otp.length < 6 -> {
                    Toast.makeText(this, "Please enter the valid OTP", Toast.LENGTH_SHORT).show()

                }

                else -> {
                    if (dialog.isShowing) {
                        dialog.dismiss()
                    }
                    dialog.show()
                    verifyOtpViewModel.otpVerfication(this, otp, otpId)
                }
            }

        }




        txt_reset.setOnClickListener {
            enterOtp.setText("")
        }

        ok_button.setOnClickListener {
            d.dismiss()
            // finish()
        }
        d.show()
    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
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

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val tv_title: TextView = d.findViewById(R.id.tv_title)
        txt_dialog.text = message

        val langSession = LanguageKeySession(context)
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))

        ok_button.setOnClickListener {
            d.dismiss()
            // finish()
        }
        d.show()
    }


    // Confirmation popup --

    fun MobileNumberUpdatePop(context: Context?, message: String?) {
        val d = Dialog(context!!)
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

    /*
    Function to generate aadhar OTP
     */
    private fun generateOtpToValidateAadhar() {
        try {
            if (dialog.isShowing) dialog.dismiss()
            dialog.show()
            serviceSelectionHashMap[VContant.UPDATE_MOBILE] = VContant.UPDATE_MOBILE_CODE
            mView.otpGenerateRequestv1(
                this,
                binding.aadharNoEt.text.toString(),
                rc_number,
                chassiNo,
                "A",
                conForPurCode(serviceSelectionHashMap),
                stateCd
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    @SuppressLint("SetTextI18n")
    fun validateOtpForAadhar(context: Context, mobile_no: String) {
        d = Dialog(context)
        d.setContentView(R.layout.aadhaar_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val ok_button: LinearLayout = d.findViewById(R.id.pop_up_close)
        val resendOtp: TextView = d.findViewById(R.id.resendOtp)
        val shownPin: ImageView = d.findViewById(R.id.showmpin)
        val submitOtp: TextView = d.findViewById(R.id.submitOtp)
        val enterOtp: EditText = d.findViewById(R.id.enterOtp)
        val time_text: TextView = d.findViewById(R.id.time_text)
        val txt_reset: TextView = d.findViewById(R.id.txt_reset)
        val disPlay_mobile: TextView = d.findViewById(R.id.disPlay_mobile)

        //  android:text="Enter the otp sent to +91 87890000089"
        disPlay_mobile.text =
            "OTP has been sent on your aadhar linked mobile number  \n+91 $mobile_no"

        object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                time_text.text = "Time remaining : " + millisUntilFinished / 1000
                resendOtp.visibility = View.GONE
                time_text.visibility = View.VISIBLE
            }

            override fun onFinish() {
                resendOtp.visibility = View.VISIBLE
                time_text.text = "0"
                time_text.visibility = View.GONE
            }
        }.start()


        shownPin.setOnClickListener {

            if (enterOtp.transformationMethod.equals(PasswordTransformationMethod.getInstance())) {
                shownPin.setImageResource(R.drawable.pass_visible)
                enterOtp.transformationMethod = HideReturnsTransformationMethod.getInstance()
            } else {
                shownPin.setImageResource(R.drawable.mvvm_visibility)
                enterOtp.transformationMethod = PasswordTransformationMethod.getInstance()

            }
        }



        resendOtp.setOnClickListener {
            if (dialog.isShowing) dialog.dismiss()

            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    time_text.text = "Time remaining : " + millisUntilFinished / 1000
                    resendOtp.visibility = View.GONE
                    time_text.visibility = View.VISIBLE
                }

                override fun onFinish() {
                    resendOtp.visibility = View.VISIBLE
                    time_text.text = "0"
                    time_text.visibility = View.GONE
                }
            }.start()



            dialog.show()
            if (d.isShowing)
                d.dismiss()
            serviceSelectionHashMap[VContant.UPDATE_MOBILE] = VContant.UPDATE_MOBILE_CODE
            mView.otpGenerateRequestv1(
                this,
                binding.aadharNoEt.text.toString(),
                rc_number,
                chassiNo,
                "A",
                conForPurCode(serviceSelectionHashMap),
                stateCd
            )
        }

        submitOtp.setOnClickListener {

            val otp = enterOtp.text.toString()
            when {
                otp.isEmpty() -> {

                    Toast.makeText(this, "Please enter the OTP", Toast.LENGTH_SHORT).show()

                }

                otp.length < 6 -> {
                    Toast.makeText(this, "Please enter the valid OTP", Toast.LENGTH_SHORT).show()

                }

                else -> {
                    if (dialog.isShowing) dialog.dismiss()
                    dialog.show()
                    d.dismiss()
                    val vahanSession = VahanSession(this)
                    serviceSelectionHashMap[VContant.UPDATE_MOBILE] = VContant.UPDATE_MOBILE_CODE
                    vahanSession.getAadharTran()
                    mView.verifyOtpRequestV1(
                        this,
                        binding.aadharNoEt.text.toString(),
                        rc_number,
                        chassiNo,
                        "A",
                        conForPurCode(serviceSelectionHashMap),
                        otp,
                        vahanSession.getAadharTran(),
                        stateCd
                    )
                }

            }
        }

        txt_reset.setOnClickListener {
            enterOtp.setText("")
        }

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

}