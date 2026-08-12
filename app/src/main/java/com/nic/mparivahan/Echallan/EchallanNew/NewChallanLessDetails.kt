package com.nic.mparivahan.Echallan.EchallanNew

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.provider.Settings
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.Model.ChallanListResultModal
import com.nic.mparivahan.Echallan.EchallanNew.Networking.SearchChallanService
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanRepository
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanViewFactory
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.GenerateUserVerify
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.NewChallanDetailsLessActivityBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import io.github.glailton.expandabletextview.EXPAND_TYPE_LAYOUT

class NewChallanLessDetails : AppCompatActivity() {

    private lateinit var binding: NewChallanDetailsLessActivityBinding
    var selectedChallan: ChallanListResultModal? = null
    private lateinit var retrofitService: SearchChallanService
    private lateinit var viewModel: EchallanViewModel
    lateinit var viewModelAddMob: VahanProViewModle
    lateinit var retrofitServiceAddMob: VahanProService
    lateinit var sessionManager: UserSessionManager
    private lateinit var session: LanguageKeySession
    lateinit var viewModelv1: VahanProViewModle
    lateinit var proservice: VahanProService
    var recordId: String = ""
    var mobileNo: String = ""
    var fromActivity = ""
    //var stateCodeValue = ""
    var inputType = ""
    var chassisNo = ""
    var d: Dialog? = null
    private lateinit var progressDialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = NewChallanDetailsLessActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        selectedChallan = intent.getParcelableExtra(EchallanConstant.SELECTED_DATA)
        if (intent.hasExtra(EchallanConstant.INPUT_TYPE)) {
            inputType = intent.getStringExtra(EchallanConstant.INPUT_TYPE)!!
        }
        if (intent.hasExtra(EchallanConstant.INPUT_CHASSIS_NO)) {
            chassisNo = intent.getStringExtra(EchallanConstant.INPUT_CHASSIS_NO)!!
        }
        fromActivity = intent.getStringExtra(EchallanConstant.FROM_ACTIVITY)!!
        sessionManager = UserSessionManager(this@NewChallanLessDetails)
        session = LanguageKeySession(this@NewChallanLessDetails)
        //stateCodeValue = selectedChallan!!.docNo.trim().substring(0, 2)
        d = Dialog(this)
        progressDialog = ProgressDialog(this@NewChallanLessDetails)
        progressDialog.setMessage("Please wait")
        progressDialog.setCanceledOnTouchOutside(false)
        progressDialog.setCancelable(false)
        initUI()
        setValue(selectedChallan)

        viewModel.allChallanSuccessModel.observe(this) {
            try {
                if (progressDialog.isShowing)
                    progressDialog.dismiss()

                if (it.statusCode == "MPR001") {
                    if (fromActivity.equals("verifyPaymentActivity", true)) {
                        if (it.result[0].paymentEligibility.paymentEligible == 0) {
                            val intent = Intent(
                                this@NewChallanLessDetails,
                                VerifyPaymentChallanDetails::class.java
                            )
                            intent.putExtra(EchallanConstant.CHALLAN_NO, selectedChallan?.challanNo)
                            intent.putExtra(EchallanConstant.DL_NO, selectedChallan?.dlNo)
                            intent.putExtra(
                                EchallanConstant.CHALLAN_PLACE,
                                selectedChallan?.challanPlace
                            )
                            intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO, chassisNo)
                            intent.putExtra(EchallanConstant.INPUT_TYPE, "Challan")
                            intent.putExtra(EchallanConstant.SELECTED_DATA, it.result[0])
                            startActivity(intent)
                        } else {
                            popUpMsg(getString(R.string.no_transcation_found))
                        }
                    } else if (fromActivity.equals("paymentChallan", true)) {
                        if (it.result.size > 0) {
                            val intent = Intent(
                                this@NewChallanLessDetails,
                                PaymentSearchChallanDetails::class.java
                            )
                            intent.putExtra(EchallanConstant.CHALLAN_NO, selectedChallan?.challanNo)
                            intent.putExtra(EchallanConstant.DL_NO, selectedChallan?.dlNo)
                            intent.putExtra(
                                EchallanConstant.CHALLAN_PLACE,
                                selectedChallan?.challanPlace
                            )
                            intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO, chassisNo)
                            intent.putExtra(EchallanConstant.INPUT_TYPE, "Challan")
                            intent.putExtra(EchallanConstant.SELECTED_DATA, it.result[0])
                            startActivity(intent)
                        } else {
                            if (Utility.isNotNullEmpty(it.message)) {
                                popUpMsg(it.message)
                            } else {
                                popUpMsg(
                                    session.getPrefsData(
                                        LanguageConstants.LABEL_WENT_WRONG,
                                        getString(R.string.something_please_try_after_some_time)
                                    )!!
                                )
                            }
                        }
                    } else {
                        if (it.result.size > 0) {
                            val intent =
                                Intent(this@NewChallanLessDetails, SearchChallanDetails::class.java)
                            intent.putExtra(EchallanConstant.CHALLAN_NO, selectedChallan?.challanNo)
                            intent.putExtra(EchallanConstant.DL_NO, selectedChallan?.dlNo)
                            intent.putExtra(
                                EchallanConstant.CHALLAN_PLACE,
                                selectedChallan?.challanPlace
                            )
                            intent.putExtra(EchallanConstant.SELECTED_DATA, it.result[0])
                            intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO, chassisNo)
                            intent.putExtra(EchallanConstant.INPUT_TYPE, "Challan")
                            startActivity(intent)
                        } else {
                            if (Utility.isNotNullEmpty(it.message)) {
                                popUpMsg(it.message)
                            } else {
                                popUpMsg(
                                    session.getPrefsData(
                                        LanguageConstants.LABEL_WENT_WRONG,
                                        getString(R.string.something_please_try_after_some_time)
                                    )!!
                                )
                            }
                        }
                    }
                } else {
                    popUpMsg(it.message)
                }
            } catch (e: Exception) {
                if (progressDialog.isShowing)
                    progressDialog.dismiss()
            }
        }

        viewModel.allChallanErrorModel.observe(this) {
            if (progressDialog.isShowing)
                progressDialog.dismiss()
        }

        /*
        For generateNewOtp api call using chassis no
         */
        viewModelv1.vahanotpstatus.observe(this) {
            try {

                if (progressDialog.isShowing)
                    progressDialog.dismiss()

                if (it.apiMessage.statusCode == 200) {
                    if (Contstant.Nexgendebug) {
                        if (Utility.isNotNullEmpty(it.data.otp)) {
                            validateOtpForVehicleNo(
                                this,
                                it.apiMessage.developerMessage.toString() + " otp :" + it.data.otp.toString()
                            )
                        } else {
                            validateOtpForVehicleNo(
                                this,
                                it.apiMessage.developerMessage.toString()
                            )
                        }
                    } else {
                        validateOtpForVehicleNo(
                            this,
                            it.apiMessage.developerMessage.toString()
                        )
                    }
                } else {
                    val toast = Toast.makeText(
                        applicationContext,
                        it.apiMessage.developerMessage,
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                }

            } catch (error: Exception) {
                error.printStackTrace()
                val toast = Toast.makeText(
                    applicationContext,
                    "Unable to send the OTP, Please try after some times",
                    Toast.LENGTH_LONG
                )

                toast.show()

            }

        }

        viewModelv1.vahanotpstatusError.observe(this) {
            try {
                if (progressDialog.isShowing)
                    progressDialog.dismiss()
            } catch (error: Exception) {
                error.printStackTrace()
                val toast = Toast.makeText(
                    applicationContext,
                    "Unable to send the OTP, Please try after some times",
                    Toast.LENGTH_LONG
                )
                toast.show()
            }
        }

        viewModelv1.vahanReSendOTPstatus.observe(this) {
            try {
                if (progressDialog.isShowing)
                    progressDialog.dismiss()
                if (it.apiMessage.statusCode == 200) {
                    popUpMsg(
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_RESEND_OTP,
                            "We have resent the OTP Verification to your mobile number"
                        )
                    )
                } else {
                    popUpMsg("Unable to send the OTP, Please try after some time")
                }

            } catch (error: Exception) {
                error.printStackTrace()
                popUpMsg("Unable to send the OTP, Please try after some time")
            }

        }

        viewModelv1.vahanReSendOTPstatusError.observe(this) {
            try {
                if (progressDialog.isShowing)
                    progressDialog.dismiss()
            } catch (error: Exception) {
                error.printStackTrace()
            }
        }

        viewModelv1.vahanOtpVerResult.observe(this) {
            try {
                if (progressDialog.isShowing)
                    progressDialog.dismiss()
                if (d != null) {
                    d!!.dismiss()
                }
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
                getChallanDetails(selectedChallan!!.challanNo)

            } catch (error: Exception) {
                if (progressDialog.isShowing)
                    progressDialog.dismiss()
                error.printStackTrace()
                popUpMsg(
                    session.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                        "Unable to Verify the OTP, Please try after some time."
                    )
                )
            }
        }

        viewModelv1.vahanOtpVerResultError.observe(this) {
            if (progressDialog.isShowing)
                progressDialog.dismiss()
            if (it.equals("ERROR", true)) {
                popUpMsg(
                    session.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                        "Unable to Verify the OTP, Please try after some time."
                    )
                )
            } else {
                popUpMsg(it)
            }
        }
    }

    @SuppressLint("HardwareIds")
    private fun initUI() {
        retrofitService = SearchChallanService.getInstanceForEchallan(this)
        proservice = VahanProService.getInstance(this)
        viewModel = ViewModelProvider(
            this,
            EchallanViewFactory(EchallanRepository(retrofitService))
        )[EchallanViewModel::class.java]
        retrofitServiceAddMob = VahanProService.getInstance(this)
        viewModelAddMob = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitServiceAddMob))
        )[VahanProViewModle::class.java]
        viewModelv1 =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(proservice))
            )[VahanProViewModle::class.java]

        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }


        if (fromActivity.equals("verifyPaymentActivity", true)) {
            binding.topHolder.vahanServiceLable.text = session.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_VERIFY_PAYMENT_STATUS,
                getString(R.string.verify_challan_payment)
            )
        } else if (fromActivity.equals("paymentChallan", true)) {
            binding.topHolder.vahanServiceLable.text = session.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT_SEARCH,
                getString(R.string.online_challan_payment)
            )
        } else {
            binding.topHolder.vahanServiceLable.text = session.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_STATUS,
                getString(R.string.challan1)
            )
        }


        binding.viewMoreTv.setOnClickListener {
            if (Contstant.Nexgendebug) {
                if (Utility.isNotNullEmpty(selectedChallan!!.docNo) && selectedChallan!!.docNo.trim()
                        .substring(0, 2) == "AP"
                ) {
                    getChallanDetails(selectedChallan!!.challanNo)
                } else {
                    if (Utility.isNotNullEmpty(inputType) && inputType != EchallanConstant.RC) {
                        popUpForEnterChassisNo()
                    } else {
                        val purCd = ArrayList<String>()
                        purCd.add("62")
                        val mId =
                            Settings.Secure.getString(
                                this.contentResolver,
                                Settings.Secure.ANDROID_ID
                            )
                        val generateOtp = GenerateUserVerify(
                            " ",
                            "",
                            chassisNo,
                            mId,
                            "No",
                            " ",
                            "", "",
                            " ",
                            true,
                            purCd,
                            binding.rcNoValue.text.toString(),
                            selectedChallan!!.stateCd,
                            sessionManager.getCitizenToken(),
                            "",
                            sessionManager.getID()
                        )
                        progressDialog.show()
                        viewModelv1.vahanUserVerifyRequest(this, generateOtp)
                    }
                }
            } else {
                if (Utility.isNotNullEmpty(selectedChallan!!.docNo) && selectedChallan!!.docNo.trim()
                        .substring(0, 2) == "AP"
                ) {
                    getChallanDetails(selectedChallan!!.challanNo)
                } else {
                    if (Utility.isNotNullEmpty(inputType) && inputType != EchallanConstant.RC) {
                        popUpForEnterChassisNo()
                    } else {
                        val purCd = ArrayList<String>()
                        purCd.add("62")
                        val mId =
                            Settings.Secure.getString(
                                this.contentResolver,
                                Settings.Secure.ANDROID_ID
                            )
                        val generateOtp = GenerateUserVerify(
                            " ",
                            "",
                            chassisNo,
                            mId,
                            "No",
                            " ",
                            "", "",
                            " ",
                            true,
                            purCd,
                            binding.rcNoValue.text.toString(),
                            selectedChallan!!.stateCd,
                            sessionManager.getCitizenToken(),
                            "",
                            sessionManager.getID()
                        )
                        progressDialog.show()
                        viewModelv1.vahanUserVerifyRequest(this, generateOtp)
                    }
                }
            }
        }

    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    private fun setValue(selectedChallan: ChallanListResultModal?) {

        if (selectedChallan?.accusedName?.isNotEmpty()!!)
            binding.accusedNameValue.text = selectedChallan.accusedName

        if (selectedChallan.docNo.isNotEmpty())
            binding.rcNoValue.text = selectedChallan.docNo

        if (selectedChallan.dlNo.length > 7)
            binding.dlNoValue.text = selectedChallan.dlNo
        else
            binding.dlNoHolder.visibility = View.GONE

        if (selectedChallan.challanNo.isNotEmpty())
            binding.challanValue.text = selectedChallan.challanNo

        if (selectedChallan.challanDateTime.isNotEmpty())
            binding.challanDateValue.text =
                echallanUtils.dateformat_for_echallan(selectedChallan.challanDateTime)

        if (selectedChallan.status.isNotEmpty())
            binding.statusValue.text = selectedChallan.status

        if (selectedChallan.challanPlace.isNotEmpty())
            binding.challanPlaceValue.text = selectedChallan.challanPlace
        var offenceStringValue = ""
        if (selectedChallan.offences.size > 0) {
            for (i in selectedChallan.offences.indices) {
                if (i == 0) {
                    offenceStringValue =
                        (i + 1).toString() + ". " + selectedChallan.offences[i].offenceName
                } else {
                    offenceStringValue += "\n" + (i + 1).toString() + ". " + selectedChallan.offences[i].offenceName
                }
            }
        }

        binding.expandableTv
            .setEllipsizedTextColor(ContextCompat.getColor(this, R.color.back_color))
        binding.expandableTv.setExpandType(EXPAND_TYPE_LAYOUT)
        binding.expandableTv.setReadLessText("Read More")
        binding.expandableTv.setReadLessText("Read Less")
        binding.expandableTv.setAnimationDuration(500)
        binding.expandableTv.text = offenceStringValue

        if (selectedChallan.stateCd.isNotEmpty()) {
            binding.stateValue.text =
                VContant.createStateList(selectedChallan.stateCd).toString().trim()
        }

    }

    fun getChallanDetails(challanNo: String) {
        try {
            progressDialog.show()
            viewModel.getChallanDetails(
                this@NewChallanLessDetails,
                challanNo,
                "",
                "",
                selectedChallan?.stateCd!!, selectedChallan?.docNo!!, "62", chassisNo
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun popUpMsg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.setCanceledOnTouchOutside(false)
        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        val tv_title: TextView = d.findViewById(R.id.tv_title)

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            MultiServiceConstants.NextGen_Par
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            MultiServiceConstants.OK
        )

        ok_button.setOnClickListener {
            d.dismiss()
        }

        d.show()
    }

    /*
    Validate OTP popup for new generate OTP
     */
    @SuppressLint("SetTextI18n", "HardwareIds")
    fun validateOtpForVehicleNo(context: Context, developermess: String) {
        d?.setContentView(R.layout.validateotp)
        d?.setCanceledOnTouchOutside(false)
        d?.setCancelable(false)
        d?.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val ok_button: ImageView = d?.findViewById(R.id.pop_up_close)!!
        val resendOtp: TextView = d?.findViewById(R.id.resendOtp)!!
        val shownPin: ImageView = d?.findViewById(R.id.showmpin)!!
        val submitOtp: TextView = d?.findViewById(R.id.submitOtp)!!
        val enterOtp: EditText = d?.findViewById(R.id.enterOtp)!!
        val time_text: TextView = d?.findViewById(R.id.time_text)!!
        val txt_reset: TextView = d?.findViewById(R.id.txt_reset)!!
        val disPlay_mobile: TextView = d?.findViewById(R.id.disPlay_mobile)!!
        val enter_otp_txt: TextView = d?.findViewById(R.id.enter_otp_txt)!!
        val disPlay: TextView = d?.findViewById(R.id.disPlay)!!
        val otpdisplay: TextView = d?.findViewById(R.id.otpdisplay)!!

        try{
            if (Contstant.Nexgendebug) {
                Log.e("OTP:", developermess)
                otpdisplay.text = developermess
            }
            val langSession = LanguageKeySession(context)
            enter_otp_txt.text = langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                context.getString(R.string.enter_otp)
            )
            disPlay.text = langSession.getPrefsData(
                LanguageConstants.OTP_VERIFICATION,
                context.getString(R.string.otp_verification)
            )
            submitOtp.text = langSession.getPrefsData(
                LanguageConstants.VAHAN_BTN_SUBMIT,
                context.getString(R.string.submit)
            )
            txt_reset.text =
                langSession.getPrefsData(LanguageConstants.BTN_RESET, context.getString(R.string.reset))
            resendOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_RESEND_OTP,
                context.getString(R.string.resend_otp)
            )
            enterOtp.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                context.getString(R.string.enter_otp)
            )

            // disPlay_mobile.text = "OTP has been sent to your mobile \n+91 $mobile_Sec"
            if(developermess.isNullOrEmpty()){
                disPlay_mobile.text =
                    langSession.getPrefsData(
                        LanguageConstants.label_otp_sent_to_mobile,
                        context.getString(R.string.otp_sent)
                    )
            }else{
                disPlay_mobile.text = developermess
            }

            object : CountDownTimer(30000, 1000) {
                @SuppressLint("SetTextI18n")
                override fun onTick(millisUntilFinished: Long) {

                    time_text.text = langSession.getPrefsData(
                        LanguageConstants.TIME_REMAIN,
                        context.getString(R.string.time_remaining)
                    ) + " : " + millisUntilFinished / 1000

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
                object : CountDownTimer(30000, 1000) {
                    override fun onTick(millisUntilFinished: Long) {

                        time_text.text = langSession.getPrefsData(
                            LanguageConstants.TIME_REMAIN,
                            context.getString(R.string.time_remaining)
                        ) + " : " + millisUntilFinished / 1000

                        resendOtp.visibility = View.GONE
                        time_text.visibility = View.VISIBLE
                    }

                    override fun onFinish() {
                        resendOtp.visibility = View.VISIBLE
                        time_text.text = "0"
                        time_text.visibility = View.GONE
                    }
                }.start()

                progressDialog.show()
                val purList = ArrayList<String>()
                purList.clear()
                purList.add("62")
                val mId = Settings.Secure.getString(this.contentResolver, Settings.Secure.ANDROID_ID)
                val generateOtp = GenerateUserVerify(
                    " ",
                    "",
                    chassisNo,
                    mId,
                    "No",
                    " ",
                    "",
                    "",
                    " ",
                    true,
                    purList,
                    binding.rcNoValue.text.toString(),
                    selectedChallan!!.stateCd,
                    sessionManager.getCitizenToken(),
                    "",
                    sessionManager.getID()
                )
                viewModelv1.vahanResendOtp(this, generateOtp)
            }



            submitOtp.setOnClickListener {
                val otp = enterOtp.text.toString()
                when {
                    otp.isEmpty() -> {

                        Toast.makeText(
                            context,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_ENTR_OTP,
                                context.getString(R.string.pls_enter_otp)
                            ),
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    otp.length < 4 -> {
                        Toast.makeText(
                            context,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_ENTR_VAL_OTP, "Please enter the valid OTP"
                            ),
                            Toast.LENGTH_SHORT
                        ).show()

                    }

                    else -> {
                        progressDialog.show()
                        val session = UserSessionManager(this)
                        viewModelv1.vahanVerifyOtp(
                            this,
                            "",
                            binding.rcNoValue.text.toString(),
                            selectedChallan!!.stateCd,
                            "M",
                            "62",
                            otp,
                            "",
                            session.getID(),
                            chassisNo
                        )
                    }
                }

            }

            txt_reset.setOnClickListener {
                enterOtp.setText("")
            }

            ok_button.setOnClickListener {
                d?.dismiss()
            }
            d?.show()
        }catch (e : Exception){}

    }

    /*
    PopUp for entering chassis no
     */
    @SuppressLint("SetTextI18n", "HardwareIds")
    fun popUpForEnterChassisNo() {
        val d = Dialog(this@NewChallanLessDetails)
        d.setContentView(R.layout.dialog_enter_chassis_no_new)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setLayout(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        val chassisNoTv: TextView = d.findViewById(R.id.tv_chassi_no)
        val enteredChassisNo: EditText = d.findViewById(R.id.chassis_no_et)
        val proceedBtn: TextView = d.findViewById(R.id.proceedBtn)
        val closeBtn: TextView = d.findViewById(R.id.closeBtn)

        proceedBtn.setOnClickListener {
            if (enteredChassisNo.text.toString().length < 5) {
                Toast.makeText(
                    applicationContext,

                    session.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_VALID_CHASSIS_NO,
                        "Please enter the valid last 5 digit of chassis no."
                    ),
                    Toast.LENGTH_LONG
                ).show()
            } else {
                d.dismiss()
                chassisNo = enteredChassisNo.text.toString()
                val purCd = ArrayList<String>()
                purCd.add("62")
                val mId =
                    Settings.Secure.getString(this.contentResolver, Settings.Secure.ANDROID_ID)
                val generateOtp = GenerateUserVerify(
                    " ",
                    "",
                    enteredChassisNo.text.toString(),
                    mId,
                    "No",
                    " ",
                    "", "",
                    " ",
                    true,
                    purCd,
                    binding.rcNoValue.text.toString(),
                    selectedChallan?.stateCd!!,
                    sessionManager.getCitizenToken(),
                    "",
                    sessionManager.getID()
                )
                progressDialog.show()
                viewModelv1.vahanUserVerifyRequest(this, generateOtp)
            }
        }

        closeBtn.setOnClickListener {
            d.dismiss()
        }

        d.show()
    }
}