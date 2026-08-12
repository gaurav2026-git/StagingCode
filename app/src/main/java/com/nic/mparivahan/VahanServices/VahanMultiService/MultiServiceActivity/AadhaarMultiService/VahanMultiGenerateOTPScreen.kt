package com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity.AadhaarMultiService

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.text.SpannableString
import android.text.method.HideReturnsTransformationMethod
import android.text.method.LinkMovementMethod
import android.text.method.PasswordTransformationMethod
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.webkit.WebView
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.AppCompatImageView
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_process_with_MobileNO
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Tax.PayTaxActivity
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.VahanAlterationOfVehicle
import com.nic.mparivahan.VahanServices.CompoundingFee.CompoundingFeeActivity
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MiscellaneousFeePayment
import com.nic.mparivahan.VahanServices.Nominee.NomineeActivity
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAuthorizationPermit
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RenewalOfPermitMainScreen
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox.MyCustomAlertDiaolg
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.MultiServiceDraft
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity.TranferofOwnerShip.AddressDetailTOOMobile
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity.TranferofOwnerShip.AddressDetailTOOMulti
import com.nic.mparivahan.VahanServices.VahanMultiService.VahanMultiSelectionScreen
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanService.VahanServiceConnection
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.*
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.VahanTransferOfOwnerShipActivity
import com.nic.mparivahan.VahanServices.VahanViewModel.*
import com.nic.mparivahan.VahanServices.updateMobileNo.VahanUpdateMobileActivity
import com.nic.mparivahan.databinding.ActivityVahanGenerateOTPScreenBinding
import java.util.ArrayList

class VahanMultiGenerateOTPScreen : AppCompatActivity() {
    //private lateinit var bottomSheetBehavior: BottomSheetBehavior<CoordinatorLayout>
    lateinit var bottom: CoordinatorLayout
    lateinit var generateOtp: AppCompatButton
    lateinit var reset: AppCompatButton
    lateinit var txtVehicleNumber: TextView
    lateinit var term_condition: CheckBox
    lateinit var edit_mobile_number:EditText
    lateinit var mvvm_back: AppCompatImageView
    lateinit var nexGenHolder: RelativeLayout
    lateinit var pDialog: ProgressDialog
    lateinit var viewModel: VahanViewM
    lateinit var retrofitService: VahanServiceConnection
    lateinit var agreeTermCond: MyTextView
    lateinit var session_manger: UserSessionManager
    var serviceSelection_HashMap: HashMap<String, String> = HashMap()
    lateinit var mobile_number: String
    lateinit var selectedServiceTv: TextView
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String

    //Changes for verify OTP
    lateinit var enterMobileTv: TextView
    lateinit var termCndLl: LinearLayout
    lateinit var verifyOtpLl: LinearLayout
    lateinit var disPlay: TextView
    lateinit var enterOtp: EditText
    lateinit var shownPin: ImageView
    lateinit var time_text: MyTextView
    lateinit var resendOtp: MyTextView
    lateinit var verifyOtpBtn: LinearLayout
    lateinit var submitOtp: TextView
    lateinit var txt_reset: TextView
    lateinit var update_mob: TextView
    lateinit var note_text: TextView
    lateinit var viewModelv1: VahanProViewModle
    lateinit var proservice: VahanProService
    lateinit var verifyOtpViewModel: VahanVerifyOtpViewModle
    lateinit var verifyOtpRetrofitService: VahanServiceConnection
    var otpId: String = ""
    var rcNo: String = ""
    var rc_number: String = ""
    lateinit var binding: ActivityVahanGenerateOTPScreenBinding
    lateinit var session: LanguageKeySession

    var multiServiceList:ArrayList<String>? = ArrayList<String>()
    var multiServiceobj : MultiServiceDraft? = null
    var isFaceless: Boolean = false
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String


    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vahan_generate_o_t_p_screen)
        binding = ActivityVahanGenerateOTPScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        session = LanguageKeySession(this)
        bottom = findViewById(R.id.bottom)
        generateOtp = findViewById(R.id.generate_otp)
        reset = findViewById(R.id.reset_button)
        vahan_process_with_MobileNO(this,binding,reset,generateOtp)
        txtVehicleNumber = findViewById(R.id.txt_vehicle_number)
        term_condition = findViewById(R.id.term_condition)
        edit_mobile_number = findViewById(R.id.edit_mobile_number)
        mvvm_back = findViewById(R.id.mvvm_back)
        nexGenHolder = findViewById(R.id.nexGenHolder)
        agreeTermCond = findViewById(R.id.agreeTermCond)
        selectedServiceTv = findViewById(R.id.selectedServiceTv)
        note_text = findViewById(R.id.note_text)
        proservice = VahanProService.getInstance(this)
        viewModelv1 =
            ViewModelProvider(this, VahanProViewFactory(VahanProRespository(proservice))).get(
                VahanProViewModle::class.java
            )
        retrofitService = VahanServiceConnection.getInstance(this@VahanMultiGenerateOTPScreen)
        retrofitService = VahanServiceConnection.getInstance(this@VahanMultiGenerateOTPScreen)
        verifyOtpRetrofitService = VahanServiceConnection.getInstance(this@VahanMultiGenerateOTPScreen)
        enterMobileTv = findViewById(R.id.enterMobileTv)
        termCndLl = findViewById(R.id.termCndLl)
        verifyOtpLl = findViewById(R.id.verifyOtpLl)
        disPlay = findViewById(R.id.disPlay)
        enterOtp = findViewById(R.id.enterOtp)
        shownPin = findViewById(R.id.showmpin)
        time_text = findViewById(R.id.time_text)
        resendOtp = findViewById(R.id.resendOtp)
        verifyOtpBtn = findViewById(R.id.verifyOtpBtn)
        submitOtp = findViewById(R.id.submitOtp)
        txt_reset = findViewById(R.id.txt_reset)
        update_mob = findViewById(R.id.update_mob)
        generateOtp.isEnabled = false
        generateOtp.alpha = .5f
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        session_manger = UserSessionManager(this)

        verifyOtpViewModel = ViewModelProvider(
            this, VahanVerifyOTPViewModleFactory(VahanRepository(verifyOtpRetrofitService))
        ).get(VahanVerifyOtpViewModle::class.java)

        viewModel =
            ViewModelProvider(this, VahanViewMFactory(VahanRepository(retrofitService))).get(
                VahanViewM::class.java
            )

        off_code = intent.getStringExtra("off_code").toString()
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS,false)
        multiServiceobj = intent.getSerializableExtra(VContant.MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraft
        multiServiceList = intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?
        mobile_number = intent.getStringExtra("MobNo").toString()

        binding.topHolder.multiServiceLabel.visibility = View.VISIBLE
        binding.topHolder.multiServiceLabel.text = rc_number
        var strUnderLine =  SpannableString(rc_number)
        strUnderLine.setSpan(UnderlineSpan(),0,strUnderLine.length,0)


        if(multiServiceList!!.size<=1)
        {
            var languageKeySession:LanguageKeySession = LanguageKeySession(this)
            binding.topHolder.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.to_header,
                getString(R.string.vahan_transfer_of_ownership))
        }
        else
        {
            var ServicetitleUnderLine =  SpannableString("RC Services")
            ServicetitleUnderLine.setSpan(UnderlineSpan(),0,ServicetitleUnderLine.length,0)
            binding.topHolder.vahanServiceLable.text = ServicetitleUnderLine
        }

        binding.topHolder.vahanServiceLable.setOnClickListener(View.OnClickListener {
            try {
                MyCustomAlertDiaolg.myCustomAlert(this,multiServiceList)
            }
            catch (e:Exception)
            {

            }
        })


        rc_number = rcdetails.rc_regn_no.toString()
        if (!mobile_number.isNullOrEmpty() && !mobile_number.equals("null", true)) {
            edit_mobile_number.setText(mobile_number)
        }
        else
        {
            edit_mobile_number.setText("NA")
        }


        if (!rc_number.isNullOrEmpty())
        {
            txtVehicleNumber.text = rc_number.toString()
        }

        mvvm_back.setOnClickListener {
            finish()
        }

        nexGenHolder.setOnClickListener { openHomeActivity() }

        generateOtp.setOnClickListener {

            val mobile_number = edit_mobile_number.text.toString().trim()
            if (mobile_number.length < 10)
            {
                Toast.makeText(this, "Invalid mobile number", Toast.LENGTH_SHORT).show()
            }
            else
            {
                pDialog.show()
                val session = UserSessionManager(this)
                viewModel.getSendOtpResult(this,mobile_number, session.getID())
            }
        }
        reset.setOnClickListener {

            if (term_condition.isChecked)
            {
                term_condition.isChecked = false
            }
        }

        update_mob.setOnClickListener {
            val intent = Intent(this, VahanUpdateMobileActivity::class.java)
            startActivity(intent)
            finish()
        }

        term_condition.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                generateOtp.isEnabled = true
                generateOtp.alpha = 1f
            }
            else if (!isChecked) {
                generateOtp.isEnabled = false
                generateOtp.alpha = .5f
            }
        }

        viewModel.getCitizenDetails_livedata.observe(this) {
            try {
                if (it.statusCode.equals("CTZN001", ignoreCase = true))
                {

                    viewModel.getSendOtpResult(this,
                        it.mparCitizenUser.ctzMobile.toString(),
                        it.mparCitizenUser.ctzRecordId.toString()
                    )
                }
                else if (it.statusCode.equals("CTZN099", ignoreCase = true))
                {
                    pDialog.dismiss()
                }
                else
                {
                    pDialog.dismiss()
                    val toast = Toast.makeText(
                        applicationContext,
                        "Unable to send the OTP, Please try after some times!",
                        Toast.LENGTH_LONG
                    )
                    toast.show()

                }


            } catch (error: Exception) {
                error.printStackTrace()
                pDialog.dismiss()
                val toast = Toast.makeText(
                    applicationContext,
                    "Unable to send the OTP, Please try after some times",
                    Toast.LENGTH_LONG
                )
                toast.show()

            }
        }

        viewModel.getSendOtpResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    validate_otp(this, edit_mobile_number.text.toString())

                    otpId = it.recordId.toString()
                    rcNo = txtVehicleNumber.text.toString()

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

        viewModel.errorMessage.observe(this) {

            validate(this, getString(R.string.service_unavable_please_try))
        }


        agreeTermCond.setOnClickListener {
            val dialog = Dialog(this@VahanMultiGenerateOTPScreen)
            dialog.setContentView(R.layout.term_cond_dialog)
            dialog.let {
                val width = ViewGroup.LayoutParams.MATCH_PARENT
                val height = ViewGroup.LayoutParams.MATCH_PARENT
                it.window?.setLayout(width, height)
            }

            dialog.setCanceledOnTouchOutside(true)
            dialog.setCancelable(true)

            val aboutUsUrl: String =
                NapixCons.getNapixPages() +session.getlangCode()+ "/mparivahan-info-terms-of-use.html"

            val cancelIv: ImageView = dialog.findViewById(R.id.cancelIv)
            val termConditionWv: WebView = dialog.findViewById(R.id.termConditionWv)

            cancelIv.setOnClickListener {
                dialog.dismiss()
            }

            termConditionWv.loadUrl(aboutUsUrl)
            dialog.show()
        }


        // for resend the otp -- >
        resendOtp.setOnClickListener {
            pDialog.show()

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

        //observer for resend the OTP -- >
        verifyOtpViewModel.getresendotpResponse.observe(this) {

            try
            {
                when
                {
                    it.statusCode.equals("AL001", ignoreCase = true) -> {
                        pDialog.dismiss()

                        pop_up_msg(this,
                            session.getPrefsData(LanguageConstants.LABEL_LOG_RESEND_OTP,
                                "We have resent the OTP Verification to your mobile number"))
                    }
                    it.statusCode.equals("AL002", ignoreCase = true) -> {
                        pop_up_msg(this, it.statusDesc)
                    }
                    else -> {
                        pDialog.dismiss()
                        pop_up_msg(this, it.statusDesc)

                    }
                }

            }
            catch (error: Exception)
            {
                pDialog.dismiss()
                pop_up_msg(this, "Unable to Verify the OTP, Please try after some time")
            }

        }

        submitOtp.setOnClickListener {

            val otp = enterOtp.text.toString()
            when {
                otp.isEmpty() -> {
                    pop_up_msg(this,
                        session.getPrefsData(LanguageConstants.LABEL_LOG_ENTR_OTP,
                            "Please enter the OTP"))
                }
                otp.length < 6 -> {
                    pop_up_msg(this, session.getPrefsData(LanguageConstants.LABEL_LOG_ENTR_OTP,
                        "Please enter the valid OTP"))
                }
                else -> {
                    if (pDialog.isShowing)
                    {
                        pDialog.dismiss()
                    }
                    pDialog.show()
                    verifyOtpViewModel.otpVerfication(this,otp, otpId)
                }
            }

        }

        verifyOtpViewModel.otpverifyResult.observe(this) {

            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    if (pDialog.isShowing)
                    {
                        pDialog.dismiss()
                    }
                    var intent = Intent(this, AddressDetailTOOMobile::class.java)
                    intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY,multiServiceList)
                    intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiServiceobj)
                    intent.putExtra("stateCd",rcdetails.state_cd)
                    intent.putExtra("off_code",off_code)
                    intent.putExtra(VContant.NEXGEN_isFACELESS,isFaceless)
                    intent.putExtra("RcDetails", rcdetails)
                    intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
                    intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
                    startActivity(intent)

                }
                else
                {
                    if (pDialog.isShowing)
                    {
                        pDialog.dismiss()
                    }
                    pop_up_msg(this, it.statusDesc)
                }


            }
            catch (error: Exception)
            {
                if (pDialog.isShowing)
                {
                    pDialog.dismiss()
                }
                error.printStackTrace()

                pop_up_msg(this,
                    session.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                        "Unable to Verify the OTP, Please try after some time."))
            }
        }

        viewModel.errorMessage.observe(this) {

            pDialog.dismiss()
        }

        txt_reset.setOnClickListener {
            enterOtp.setText("")
        }

    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }


    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )


        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }

    fun redirect_services(
        rc_number: String,
        serviceSelection_HashMap: HashMap<String, String>,
        isFaceless: Boolean
    ) {
        var intent: Intent?
        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_RC))
        {
            intent = Intent(this, VahanDuplicateRcActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }







        if (serviceSelection_HashMap.containsKey(VContant.RC_CANCALATION))
        {
            intent = Intent(this, VahanRcCancellationActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }
        if (serviceSelection_HashMap.containsKey(VContant.RC_SURRENDER))
        {
            intent = Intent(this, VahanRcSurrenderActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_PERMIT))
        {
            intent = Intent(this, VahanDuplicatePermitActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.PAY_TAX))
        {
            intent = Intent(this, PayTaxActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("State", rcdetails.rc_c_state?.trim())
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra("chassis_no", rcdetails.rc_chasi_no?.substring(rcdetails.rc_chasi_no.toString().length-5))
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.PAY_TAXASS))
        {
            intent = Intent(this, PayTaxActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("State", rcdetails.rc_c_state?.trim())
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra("chassis_no", rcdetails.rc_chasi_no?.substring(rcdetails.rc_chasi_no.toString().length-5))
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }


        if (serviceSelection_HashMap.containsKey(VContant.RC_RELEASE))
        {
            intent = Intent(this, RCReleaseActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.Temp_Permit))
        {
            intent = Intent(this, TemporaryPermitActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }
        if (serviceSelection_HashMap.containsKey(VContant.TRANFER_OF_OWNERSHIP))
        {
            intent = Intent(this, VahanTransferOfOwnerShipActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }
        if (serviceSelection_HashMap.containsKey(VContant.NP_Permit))
        {
            intent = Intent(this, RenewalOfNPAuthorizationPermit::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.PERMIT_RENEWAL))
        {
            intent = Intent(this, RenewalOfPermitMainScreen::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }
        if (serviceSelection_HashMap.containsKey(VContant.COMPOUND_FEE))
        {
            intent = Intent(this, CompoundingFeeActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.Nominee_Addition))
        {
            intent = Intent(this, NomineeActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.MISELL_PAYMENT))
        {
            intent = Intent(this, MiscellaneousFeePayment::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }
        if (serviceSelection_HashMap.containsKey(VContant.MULTI_SELECT_SERVICE))
        {
            intent = Intent(this, VahanMultiSelectionScreen::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.ALTERATION))
        {
            intent = Intent(this, VahanAlterationOfVehicle::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        }

    }

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            // finish()
        }
        d.show()
    }


    // validate the otp -->
    @SuppressLint("SetTextI18n")
    fun validate_otp(context: Context, mobile_no: String) {
        val d = Dialog(context)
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
        val enter_otp_txt = d.findViewById(R.id.enter_otp_txt) as TextView
        val disPlay = d.findViewById(R.id.disPlay) as TextView


        var langSession = LanguageKeySession(context)
        enter_otp_txt.text = langSession.getPrefsData(LanguageConstants.EDIT_ENTER_OTP,context.getString(R.string.enter_otp))
        disPlay.text = langSession.getPrefsData(LanguageConstants.OTP_VERIFICATION,context.getString(R.string.otp_verification))
        submitOtp.text = langSession.getPrefsData(LanguageConstants.VAHAN_BTN_SUBMIT,context.getString(R.string.submit))
        txt_reset.text = langSession.getPrefsData(LanguageConstants.BTN_RESET, context.getString(R.string.reset))
        resendOtp.text = langSession.getPrefsData(LanguageConstants.LABEL_RESEND_OTP, context.getString(R.string.resend_otp))
        enterOtp.hint = langSession.getPrefsData(LanguageConstants.EDIT_ENTER_OTP,context.getString(R.string.enter_otp))

        var strPattern = "\\d(?=\\d{4})"
        var mobile_Sec = ""

        for (phoneNumber in mobile_no) {
            mobile_Sec =
                mobile_no.replace("[^0-9]".toRegex(), "").replace(strPattern.toRegex(), "X")
        }

       // disPlay_mobile.text = "OTP has been sent to your mobile \n+91 $mobile_Sec"
        disPlay_mobile.text =
            langSession.getPrefsData(
                LanguageConstants.label_otp_sent_to_mobile,
                context.getString(R.string.otp_sent)
            ) + "\n" + "+91 $mobile_Sec"



        object : CountDownTimer(30000, 1000) {
            @SuppressLint("SetTextI18n")
            override fun onTick(millisUntilFinished: Long) {
             //   Log.e("calling", "321")
               // time_text.text = "Time remaining : " + millisUntilFinished / 1000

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
            pDialog.show()

            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {

                  //  time_text.text = "Time remaining : " + millisUntilFinished / 1000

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

            verifyOtpViewModel.getOtpResend(this,otpId)

        }



        submitOtp.setOnClickListener {

            val otp = enterOtp.text.toString()
            when {
                otp.isEmpty() -> {

                    Toast.makeText(
                        context,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_OTP, context.getString(R.string.pls_enter_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                }
                otp.length < 6 -> {
                    Toast.makeText(
                        context,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_VAL_OTP, "Please enter the valid OTP"
                        ),
                        Toast.LENGTH_SHORT
                    ).show()

                }
                else ->
                {
                    if (pDialog.isShowing)
                    {
                        pDialog.dismiss()
                    }
                    pDialog.show()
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


}