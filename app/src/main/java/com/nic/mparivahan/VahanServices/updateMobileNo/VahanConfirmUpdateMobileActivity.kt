package com.nic.mparivahan.VahanServices.updateMobileNo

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
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_confirm_update_mobile
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanRespository.UpdateMobileNoRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository
import com.nic.mparivahan.VahanServices.VahanService.UpdateMobileNoService
import com.nic.mparivahan.VahanServices.VahanService.VahanServiceConnection
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanViewModel.*
import com.nic.mparivahan.databinding.ActivityVahanConfirmUpdateMobileBinding
import org.json.JSONObject

class VahanConfirmUpdateMobileActivity : AppCompatActivity() {

    private lateinit var binding : ActivityVahanConfirmUpdateMobileBinding
    private var isAadharEnable : Boolean = false
    private var regNo: String = ""
    private var stateCd: String  = ""
    private var stateName: String = ""
    private var ownerName: String = ""
    private var mobileNo: String = ""
    private var aadharNo: String = ""
    private var emailId: String = ""
    var otpId: String = ""
    var rcNo: String = ""


    lateinit var viewModel: UpdateMobileViewModel
    lateinit var retrofitService: UpdateMobileNoService
    private lateinit var dialog : ProgressDialog
    lateinit var verifyOtpViewModel: VahanVerifyOtpViewModle
    lateinit var verifyOtpRetrofitService: VahanServiceConnection
    lateinit var viewModel1: VahanViewM
    lateinit var retrofitService1: VahanServiceConnection
    lateinit var d :Dialog
    lateinit var languageKeySession:LanguageKeySession


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vahan_confirm_update_mobile)
        binding = ActivityVahanConfirmUpdateMobileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_confirm_update_mobile(this,binding)
        binding.topHolder.vahanServiceLable.text = getString(R.string.update_mobile_no)
        languageKeySession = LanguageKeySession((this))

        d = Dialog(this)
        retrofitService = UpdateMobileNoService.getInstance(this)
        retrofitService1 = VahanServiceConnection.getInstance(this)

        verifyOtpRetrofitService = VahanServiceConnection.getInstance(this)

        verifyOtpViewModel = ViewModelProvider(
                this, VahanVerifyOTPViewModleFactory(VahanRepository(verifyOtpRetrofitService))
        ).get(VahanVerifyOtpViewModle::class.java)

        viewModel1 =
                ViewModelProvider(this, VahanViewMFactory(VahanRepository(retrofitService1))).get(
                        VahanViewM::class.java
                )

        dialog = ProgressDialog(this)
        dialog.setCancelable(false)
        dialog.setCanceledOnTouchOutside(false)
        dialog.setMessage("Please wait...")

        getData()
        initUI()
    }

    private fun getData() {
        if (intent != null){

            isAadharEnable = intent.getBooleanExtra("isAadharEnable", false)

            if (intent.hasExtra("regNo"))
            {
                regNo = intent.getStringExtra("regNo")!!
                binding.vehicleNoTv.text = languageKeySession.getPrefsData(LanguageConstants.VEHICLE_NO2, "Vehicle No.:")+" "+regNo
            }
            if (intent.hasExtra("stateCd")){
                stateCd = intent.getStringExtra("stateCd")!!
            }

            if (intent.hasExtra("stateName"))
                stateName = intent.getStringExtra("stateName")!!

            if (intent.hasExtra("ownerName"))
                ownerName = intent.getStringExtra("ownerName")!!

            if (intent.hasExtra("mobileNo"))
                mobileNo = intent.getStringExtra("mobileNo")!!

            if (intent.hasExtra("aadharNo"))
                aadharNo = intent.getStringExtra("aadharNo")!!

            if (intent.hasExtra("emailId"))
                emailId = intent.getStringExtra("emailId")!!

            setData()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun setData() {
       // binding.aadharNoEt.setText(aadharNo)

        if(!isAadharEnable)
        {
              binding.registeredNameEt.setText(ownerName)
              binding.mobileNoEt.setText(mobileNo)
        }
        var langSession = LanguageKeySession(this)


    }

    @SuppressLint("SetTextI18n", "NewApi")
    private fun initUI()
    {
        viewModel1.getSendOtpResponse.observe(this) {
            try {
                dialog.dismiss()
                if (it.statusCode.equals("AL001", ignoreCase = true))
                {
                    validate_otp(this, binding.newMobileNoEt.text.toString())
                    otpId = it.recordId.toString()
                    rcNo = regNo

                } else if (it.statusCode.equals("AL022", ignoreCase = true)) {
                    val toast = Toast.makeText(
                            applicationContext,
                            it.statusDesc.toString(),
                            Toast.LENGTH_LONG
                    )
                    toast.show()

                } else if (it.statusCode.equals("AL014", ignoreCase = true)) {
                    val toast = Toast.makeText(
                            applicationContext,
                            it.statusDesc.toString(),
                            Toast.LENGTH_LONG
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

            //      Log.e("if", it.toString())
            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    if (dialog.isShowing) {
                        dialog.dismiss()
                    }
                    if (d.isShowing)
                    {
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

        binding.agreeTermCond.setOnClickListener(View.OnClickListener {
            val dialog = Dialog(this@VahanConfirmUpdateMobileActivity)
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

        })


        viewModel =
            ViewModelProvider(this, UpdateMobileNoViewFactory(UpdateMobileNoRespository(retrofitService))).get(
                UpdateMobileViewModel::class.java
            )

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

        if (isAadharEnable)
        {
            binding.aadharTv.visibility = View.VISIBLE
            binding.aadharNoEt.visibility = View.VISIBLE
            binding.newMobileNoTv.visibility = View.GONE
            binding.newMobileNoEt.visibility = View.GONE
            binding.termCndLl.visibility = View.VISIBLE
            binding.noteTv.visibility = View.GONE
            binding.note1Tv.visibility = View.GONE
            binding.updateMobileNoBtn.text = "Validate with Aadhaar"
        }
        else
        {
            binding.mobileNoEt.focusable = View.NOT_FOCUSABLE
            binding.registeredNameEt.focusable = View.NOT_FOCUSABLE
            binding.aadharTv.visibility = View.GONE
            binding.aadharNoEt.visibility = View.GONE
            binding.newMobileNoTv.visibility = View.VISIBLE
            binding.newMobileNoEt.visibility = View.VISIBLE
            binding.termCndLl.visibility = View.VISIBLE
            binding.registerNameTv.text = "Owner Name (As per Vahan)"

            binding.registerNameTv.text = languageKeySession.getPrefsData(
                LanguageConstants.LABEL_DL_OWNERNAME_AS_AADHAAR,"Owner Name (As per Vahan)"
            )
            binding.registeredMobileNoTv.text = languageKeySession.getPrefsData(
                LanguageConstants.lbl_owner_Mobile_no_as_per_Aadhaar,"Existing Mobile No (As per Vahan)"
            )
            binding.noteTv.visibility = View.VISIBLE
            binding.note1Tv.visibility = View.VISIBLE
            binding.updateMobileNoBtn.text = "Update Mobile No."
        }

        binding.updateMobileNoBtn.setOnClickListener {
            if (binding.updateMobileNoBtn.text.toString() == "Validate with Aadhaar")
            {
                if (validateAadharData())
                {
                    mobileNo = binding.mobileNoEt.text.toString()
                    callValidateAadharApi(mobileNo)
                }
            }
            else
            {

                if(isAadharEnable)
                {
                    if(validateMobileDataAadhaarEnable())
                    {
                        callUpdateMobileApi()
                    }
                }
                else
                {
                    if(validateMobileData())
                    {
                        dialog.show()
                        val session = UserSessionManager(this)
                        var mobile_number = binding.newMobileNoEt.text.toString()
                        viewModel1.getSendOtpResult(this,mobile_number, session.getID())

                    }
                }
            }

        }

        viewModel.updateMobileNoSuccessResponse.observe(this) {
            if (dialog.isShowing)
                dialog.dismiss()
            showErrorMsg(it, 1)
        }

        viewModel.updateMobileNoErrorResponse.observe(this) {
            if (dialog.isShowing)
                dialog.dismiss()
            showErrorMsg(it, 0)
        }

        viewModel.validateAadharSuccessModel.observe(this) {
            if (dialog.isShowing)
                dialog.dismiss()
            if (it)
            {
                binding.mobileNoEt.focusable = View.NOT_FOCUSABLE
                binding.registeredNameEt.focusable = View.NOT_FOCUSABLE
                binding.aadharNoEt.focusable = View.NOT_FOCUSABLE

                binding.newMobileNoTv.visibility = View.GONE
                binding.newMobileNoEt.visibility = View.GONE
                binding.termCndLl.visibility = View.VISIBLE
             //   binding.noteTv.visibility = View.VISIBLE
               // binding.note1Tv.visibility = View.VISIBLE
            //    binding.updateMobileNoBtn.text = "Update Mobile No."

                    callUpdateMobileApi()

            }
        }

        viewModel.validateAadharErrorModel.observe(this) {
            if (dialog.isShowing)
                dialog.dismiss()

            showErrorMsg(it, 0)
        }

        binding.termCndLl.setOnClickListener {
            binding.termCondition.isChecked = !binding.termCondition.isChecked
        }
    }

    private fun callValidateAadharApi( mobile_no:String) {
        try {
            if (dialog.isShowing)
                dialog.dismiss()

            dialog.show()
            val jsonObject = JSONObject()
            jsonObject.put("aadharNo", binding.aadharNoEt.text.toString())
            jsonObject.put("mobile_no", mobile_no)
            jsonObject.put("regn_no", regNo)
            jsonObject.put("state_cd", stateCd)
            jsonObject.put("name", binding.registeredNameEt.text.toString())

            viewModel.validateAadhar(jsonObject)
        }catch (e: Exception){
            e.printStackTrace()
        }
    }

    private fun callUpdateMobileApi() {
        try {
            if (dialog.isShowing)
                dialog.dismiss()

            dialog.show()
            val jsonObject = JSONObject()
            val finalObj = JSONObject()
            jsonObject.put("emailid", emailId)
            if(isAadharEnable)
            {
                jsonObject.put("mobile", binding.mobileNoEt.text.toString())
            }
            else
            {
                jsonObject.put("mobile", binding.newMobileNoEt.text.toString())
            }

            jsonObject.put("regn_no", regNo)
            jsonObject.put("state_cd", stateCd)

            viewModel.updateMobileNo(jsonObject)
        }catch (e: Exception){
            e.printStackTrace()
        }
    }

    private fun validateMobileData(): Boolean
    {
        if (binding.registeredNameEt.text.toString().isEmpty())
        {
            binding.registeredNameEt.error = getString(R.string.enter_owner_name)
            binding.registeredNameEt.requestFocus()
            return false
        }
        else if (binding.newMobileNoEt.text.toString().isEmpty())
        {
            binding.newMobileNoEt.error = getString(R.string.enter_mobile_no)
            binding.newMobileNoEt.requestFocus()
            return false
        }
        else if (!UtilityUserAccout.isMobileValid(binding.newMobileNoEt.text.toString()))
        {
            binding.newMobileNoEt.error = getString(R.string.enter_mobile_no)
            binding.newMobileNoEt.requestFocus()
            return false
        }
        else if (!binding.termCondition.isChecked)
        {
            Toast.makeText(this, "Please accept term & Condition", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }


    private fun validateMobileDataAadhaarEnable(): Boolean
    {

         if (binding.mobileNoEt.text.toString().isEmpty())
        {
            binding.newMobileNoEt.error = getString(R.string.enter_mobile_no)
            binding.newMobileNoEt.requestFocus()
            return false
        }
        else if (!binding.termCondition.isChecked)
        {
            Toast.makeText(this, "Please accept term & Condition", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun validateAadharData(): Boolean
    {
        if (binding.aadharNoEt.text.toString().isEmpty())
        {
            binding.aadharNoEt.error = getString(R.string.enter_aadhar_no)
            binding.aadharNoEt.requestFocus()
            return false
        }
        else if (binding.registeredNameEt.text.toString().isEmpty())
        {
            binding.registeredNameEt.error = getString(R.string.enter_owner_name)
            binding.registeredNameEt.requestFocus()
            return false
        }
        else if(binding.mobileNoEt.text.toString().isEmpty())
        {
            binding.mobileNoEt.error = "Please enter the mobile no"
            binding.mobileNoEt.requestFocus()
            return false
        }
        else if (!binding.termCondition.isChecked)
        {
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

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView
        cancle.visibility = View.GONE
        ok_button.text = "Ok"

        ok_button.background = ContextCompat.getDrawable(this, R.drawable.shape_red)
        ok_button.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = it

        ok_button.setOnClickListener {
            d.dismiss()
            if (showHomePage ==1 ){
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

    override fun onBackPressed()
    {

        VUtility.exitAppPopUp(this, languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
    }


    //otp Verify popup-->

    @SuppressLint("SetTextI18n")
    fun validate_otp(context: Context, mobile_no: String) {
     //   val d = Dialog(context)
        d.setContentView(R.layout.validateotp)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val ok_button = d.findViewById(R.id.pop_up_close) as ImageView
        val resendOtp = d.findViewById(R.id.resendOtp) as TextView
        val shownPin = d.findViewById(R.id.showmpin) as ImageView
        val submitOtp = d.findViewById(R.id.submitOtp) as TextView
        val enterOtp = d.findViewById(R.id.enterOtp) as EditText
        val time_text = d.findViewById(R.id.time_text) as TextView
        val txt_reset = d.findViewById(R.id.txt_reset) as TextView
        val disPlay_mobile = d.findViewById(R.id.disPlay_mobile) as TextView


        //  android:text="Enter the otp sent to +91 87890000089"


        var strPattern = "\\d(?=\\d{4})"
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

            if (enterOtp.transformationMethod
                            .equals(PasswordTransformationMethod.getInstance())
            ) {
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

            verifyOtpViewModel.getOtpResend(this,otpId)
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
                    verifyOtpViewModel.otpVerfication(this,otp, otpId)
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

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }








}