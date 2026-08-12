package com.nic.mparivahan.VahanServices.VahanView

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.os.CountDownTimer
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageView
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanEkyc.EkYCService
import com.nic.mparivahan.VahanEkyc.VahanEkycRespository
import com.nic.mparivahan.VahanEkyc.VahanEkycViewModle
import com.nic.mparivahan.VahanEkyc.VahaneEkycViewFactory
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.*
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanVerifyOtpViewModle
import java.util.*
import kotlin.collections.HashMap

class VahanAdharOtpVerificationScreen : AppCompatActivity() {
    lateinit var verify_user: TextView
    lateinit var fullname_text: String
    lateinit var mobile_number_text: String
    lateinit var mpin_text: String
    lateinit var email_text: String
    lateinit var param: String
    lateinit var RC: String
    lateinit var default_otp: TextView
    lateinit var enterOtp: EditText
    lateinit var otpId: String
    lateinit var mobile_number: String
    lateinit var viewModelv1: VahanProViewModle
    lateinit var retrofitService : VahanProService


    lateinit var txnNo: String
    lateinit var adahar_no: String
    lateinit var mView: VahanEkycViewModle

    lateinit var resendOtp: TextView
    lateinit var viewModel: VahanVerifyOtpViewModle
    lateinit var disPlay: TextView
    lateinit var pDialog: ProgressDialog
    lateinit var backButton: AppCompatImageView
    lateinit var nexGenHolder: RelativeLayout
    lateinit var showmpin: ImageView
    lateinit var databaseHelper: DatabaseHelper
    lateinit var userSessionManager: UserSessionManager
    lateinit var txt_vehicle_number: TextView
    lateinit var txt_reset: TextView
    lateinit var time_text: TextView
    lateinit var selectedServiceTv: TextView
    lateinit var off_code: String
    lateinit var rcdetails: NrvDetails
    val retrofitService_one = EkYCService.getInstance(this)
    var serviceSelection_HashMap: HashMap<String, String> = HashMap<String, String>()
    var owner_name_addhaar:String = "NA"
    var address:String = "NA"


    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vahan_adahar_otp_verification_screen)
        verify_user = findViewById(R.id.verify_user)
        // default_otp = findViewById(R.id.default_otp)
        enterOtp = findViewById(R.id.enterOtp)
        disPlay = findViewById(R.id.disPlay)
        resendOtp = findViewById(R.id.resendOtp)
        showmpin = findViewById(R.id.showmpin);
        txt_reset = findViewById(R.id.txt_reset);
        time_text = findViewById(R.id.time_text);
        selectedServiceTv = findViewById(R.id.selectedServiceTv);
        txt_vehicle_number = findViewById(R.id.txt_vehicle_number);
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        userSessionManager = UserSessionManager(this)
        databaseHelper = DatabaseHelper.getInstance(this)
         retrofitService = VahanProService.getInstance(this)

        viewModelv1 = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService))).get(VahanProViewModle::class.java)

        backButton = findViewById(R.id.mvvm_back)
        nexGenHolder = findViewById(R.id.nexGenHolder)
        backButton.setOnClickListener {

            finish()
        }

        mView = ViewModelProvider(
            this,
            VahaneEkycViewFactory(VahanEkycRespository(retrofitService_one))
        ).get(VahanEkycViewModle::class.java)


        nexGenHolder.setOnClickListener { openHomeActivity() }

        object : CountDownTimer(30000, 1000) {
            @SuppressLint("SetTextI18n")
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


        showmpin.setOnClickListener {

            if (enterOtp.transformationMethod
                    .equals(PasswordTransformationMethod.getInstance())
            ) {
                showmpin.setImageResource(R.drawable.pass_visible);
                enterOtp.transformationMethod = HideReturnsTransformationMethod.getInstance();
            } else {
                showmpin.setImageResource(R.drawable.mvvm_visibility);
                enterOtp.transformationMethod = PasswordTransformationMethod.getInstance();

            }
        }

        var sessionManager = UserSessionManager(this)
        var intent = intent
        if (intent != null) {
            try {
                off_code = intent.getStringExtra("off_code").toString()
                rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
                RC = intent.getStringExtra("RC").toString()
                param = intent.getStringExtra("Mobile_No").toString()
                disPlay.setText("OTP has been sent on your aadhar linked mobile number xxxxxx$param")
                serviceSelection_HashMap =
                    (intent.getSerializableExtra("map") as HashMap<String, String>?)!!
                txnNo = intent.getStringExtra("txnNo").toString()
                adahar_no = intent.getStringExtra("adahar_no").toString()
                txt_vehicle_number.text = RC.toString()
                conditionForLable(serviceSelection_HashMap)
            } catch (error: Exception) {
                error.printStackTrace()
            }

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
            viewModel.getOtpResend(this,otpId)

        }

        txt_reset.setOnClickListener {
            enterOtp.setText("")
        }


        verify_user.setOnClickListener {

            var otp = enterOtp.text.toString()
            if (otp.isNullOrEmpty())
            {
                pop_up_msg(this, "Please enter the OTP")
            }
            else if (otp.length < 6)
            {
                pop_up_msg(this, "Please enter the valid OTP")
            }
            else
            {
                pDialog.show()
                var base64String = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                {
                    Base64.getEncoder().encodeToString(adahar_no.toByteArray())
                }
                else
                {
                    android.util.Base64.encode(adahar_no.toByteArray(), android.util.Base64.DEFAULT)
                }

            }
        }
        //Implement 11-05-2022 --
        viewModelv1.getstateCostLiveData.observe(this)
        {
            pDialog.dismiss()
            try
            {
                if(!it.faceless_service_purcd.isNullOrEmpty())
                {
                    var faceLessPurCode = it.faceless_service_purcd
                    val checkPur = faceLessPurCode.split(",").map { it.trim() }
                    if(checkPur.contains(VContant.conForPurCode(serviceSelection_HashMap)))
                    {
                        redirect_services(RC,serviceSelection_HashMap,true,owner_name_addhaar,address)
                    }
                    else
                    {
                        redirect_services(RC,serviceSelection_HashMap,false,owner_name_addhaar,address)
                    }
                }
                else
                {
                    redirect_services(RC,serviceSelection_HashMap,false,owner_name_addhaar,address)
                }

            }
            catch (e: Exception)
            {
                redirect_services(RC,serviceSelection_HashMap,false,owner_name_addhaar,address)
                e.printStackTrace()
            }
        }
        viewModelv1.getstateCostLiveDataError.observe(this) {
            pDialog.dismiss()
        }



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

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }


    @SuppressLint("SetTextI18n")
    fun conditionForLable(serviceSelection_HashMap: java.util.HashMap<String, String>)
    {
        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_RC)) {
            selectedServiceTv.text = "Issue of Duplicate RC"

        }
        if (serviceSelection_HashMap.containsKey(VContant.TRANFER_OF_OWNERSHIP)) {
            selectedServiceTv.text = "Transfer of Ownership"

        }
        if (serviceSelection_HashMap.containsKey(VContant.CHANGE_OF_ADDRESS)) {
            selectedServiceTv.text = "Change of Address In RC"
        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHICATION_TERMINATION)) {
            selectedServiceTv.text = "Hypothecation Termination"

        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_CONTINUATION)) {
            selectedServiceTv.text = "Hypothecation Continuation"

        }

        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_ADDITION)) {
            selectedServiceTv.text = "Hypothecation Addition"

        }
        if (serviceSelection_HashMap.containsKey(VContant.RCPARTICULAR)) {
            selectedServiceTv.text = "RC Particular of Vehicle"
        }
    }
    // for rediect --
     fun redirect_services(rc_number:String, serviceSelection_HashMap: HashMap<String, String>,isFaceless:Boolean, name:String,address:String)
    {
        var intent: Intent? = null
        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_RC))
        {
            intent = Intent(this, VahanDuplicateRcActivity::class.java)
            intent?.putExtra("RC", rc_number)
            intent?.putExtra("RcDetails", rcdetails)
            intent?.putExtra("map", serviceSelection_HashMap);
            intent?.putExtra("off_code", off_code)
            intent?.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, address);

            startActivity(intent)
            finish()
        }
        if (serviceSelection_HashMap.containsKey(VContant.TRANFER_OF_OWNERSHIP))
        {
            intent = Intent(this, TransferOwnerShipActivity::class.java)
            intent?.putExtra("RC", rc_number)
            intent?.putExtra("RcDetails", rcdetails)
            intent?.putExtra("map", serviceSelection_HashMap);
            intent?.putExtra("off_code", off_code)
            intent?.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, address);


            startActivity(intent)
            finish()
        }
        if (serviceSelection_HashMap.containsKey(VContant.CHANGE_OF_ADDRESS))
        {
            intent = Intent(this, VahanChangeOfAddress::class.java)
            intent?.putExtra("RC", rc_number)
            intent?.putExtra("RcDetails", rcdetails)
            intent?.putExtra("map", serviceSelection_HashMap);
            intent?.putExtra("off_code", off_code)
            intent?.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, address);
            startActivity(intent)
            finish()
        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHICATION_TERMINATION)) {
            intent = Intent(this, HypothecationTerminationActivity::class.java)
            intent?.putExtra("RC", rc_number)
            intent?.putExtra("RcDetails", rcdetails)
            intent?.putExtra("map", serviceSelection_HashMap);
            intent?.putExtra("off_code", off_code)
            intent?.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, address);
            startActivity(intent)
            finish()
        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_CONTINUATION)) {
            intent = Intent(this, HypothecationContinuationActivity::class.java)
            intent?.putExtra("RC", rc_number)
            intent?.putExtra("RcDetails", rcdetails)
            intent?.putExtra("map", serviceSelection_HashMap);
            intent?.putExtra("off_code", off_code)
            intent?.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, address);
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_ADDITION)) {
            intent = Intent(this, HypothecationAdditionActivity::class.java)
            intent?.putExtra("RC", rc_number)
            intent?.putExtra("RcDetails", rcdetails)
            intent?.putExtra("map", serviceSelection_HashMap);
            intent?.putExtra("off_code", off_code)
            intent?.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, address);
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.RCPARTICULAR))
        {
            intent = Intent(this, VahanDetailsForRcParticulara::class.java)
            intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.RCPARTICULAR_CODE)
            intent.putExtra(VContant.PURPOSE_CODE, "13")
            intent.putExtra("state_code", rcdetails.state_cd)
            intent?.putExtra("rc_number", rc_number)
            intent?.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.SERVICE_NAME, "RC Particular")
            intent?.putExtra("off_code", off_code)
            intent?.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, address);
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.NOC))
        {
            intent = Intent(this, VahanNocActivity::class.java)
            intent?.putExtra("RC", rc_number)
            intent?.putExtra("RcDetails", rcdetails)
            intent?.putExtra("map", serviceSelection_HashMap);
            intent?.putExtra("off_code", off_code)
            intent?.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, address);
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_CONTINUATION))
        {
            intent = Intent(this, HypothecationContinuationActivity::class.java)
            intent?.putExtra("RC", rc_number)
            intent?.putExtra("RcDetails", rcdetails)
            intent?.putExtra("map", serviceSelection_HashMap);
            intent?.putExtra("off_code", off_code)
            intent?.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, address);
            startActivity(intent)
            finish()
        }
    }

}