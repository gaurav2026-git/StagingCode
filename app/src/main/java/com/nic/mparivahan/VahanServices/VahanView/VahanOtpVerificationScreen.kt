package com.nic.mparivahan.VahanServices.VahanView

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
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository
import com.nic.mparivahan.VahanServices.VahanService.VahanServiceConnection
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.*
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanVerifyOTPViewModleFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanVerifyOtpViewModle

class VahanOtpVerificationScreen : AppCompatActivity()
{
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
    lateinit var resendOtp: TextView
    lateinit var viewModel: VahanVerifyOtpViewModle
    lateinit var retrofitService : VahanServiceConnection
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
    var serviceSelection_HashMap: HashMap<String, String> = HashMap()
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vahan_verify_otp_screen)
        verify_user = findViewById(R.id.verify_user)
        enterOtp = findViewById(R.id.enterOtp)
        disPlay = findViewById(R.id.disPlay)
        resendOtp = findViewById(R.id.resendOtp)
        showmpin = findViewById(R.id.showmpin);
        txt_reset = findViewById(R.id.txt_reset);
        time_text = findViewById(R.id.time_text);
        selectedServiceTv = findViewById(R.id.selectedServiceTv)
        txt_vehicle_number = findViewById(R.id.txt_vehicle_number);
        retrofitService = VahanServiceConnection.getInstance(this@VahanOtpVerificationScreen)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        userSessionManager = UserSessionManager(this)
        databaseHelper = DatabaseHelper.getInstance(this)
        backButton = findViewById(R.id.mvvm_back)
        nexGenHolder = findViewById(R.id.nexGenHolder)
        backButton.setOnClickListener {
            finish()
        }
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
                RC = intent.getStringExtra("RC").toString()
                param = intent.getStringExtra("Param").toString()
                otpId = intent.getStringExtra("otpId").toString()
                mobile_number = intent.getStringExtra("MobileNumber").toString()
                off_code = intent.getStringExtra("off_code").toString()
               // disPlay.setText("" + param)
                serviceSelection_HashMap = (intent.getSerializableExtra("map") as HashMap<String, String>?)!!
                rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
                txt_vehicle_number.text = RC.toString()
                conditionForLable(serviceSelection_HashMap)

                          }
            catch (error: Exception)
            {
                error.printStackTrace()
            }
        }
// for resend the otp -- >
        resendOtp.setOnClickListener {
            pDialog.show()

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
            viewModel.getOtpResend(this,otpId)
        }

        txt_reset.setOnClickListener {
            enterOtp.setText("")
        }

        viewModel = ViewModelProvider(
            this,  VahanVerifyOTPViewModleFactory(VahanRepository(retrofitService))
        ).get(VahanVerifyOtpViewModle::class.java)
        viewModel.otpverifyResult.observe(this) {
            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {

                    redirect_services(RC, serviceSelection_HashMap, false)
                } else {
                    pDialog.dismiss()
                    pop_up_msg(this, it.statusDesc)

                }


            } catch (error: Exception) {
                pDialog.dismiss()
                pop_up_msg(this, "Unable to Verify the OTP, Please try after some time")
            }
        }
        viewModel.errorMessage.observe(this) {

            pDialog.dismiss()
        }


        //observer for resend the OTP -- >
        viewModel.getresendotpResponse.observe(this) {

         //   Log.e("if", it.toString())
            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    pDialog.dismiss()

                    pop_up_msg(this, "We have resent the OTP to your Mobile Number")

                } else if (it.statusCode.equals("AL002", ignoreCase = true)) {
                    pop_up_msg(this, it.statusDesc)
                } else {
                    pDialog.dismiss()
                    pop_up_msg(this, it.statusDesc)

                }


            } catch (error: Exception) {
                pDialog.dismiss()
                pop_up_msg(this, "Unable to Verify the OTP, Please try after some time")
            }

        }

        verify_user.setOnClickListener {

            var otp = enterOtp.text.toString()
            if (otp.isNullOrEmpty()) {
                pop_up_msg(this, "Please enter the OTP")
            } else if (otp.length < 6) {
                pop_up_msg(this, "Please enter the valid OTP")
            } else {
                pDialog.show()
                viewModel.otpVerfication(this,otp, otpId)
            }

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


    public fun redirect_services(rc_number:String, serviceSelection_HashMap: HashMap<String, String>,isFaceless:Boolean)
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
            intent?.putExtra(VContant.NEXGEN_addahar_name, "NA");
            intent?.putExtra(VContant.NEXGEN_addahar_address, "NA");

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
            intent?.putExtra(VContant.NEXGEN_addahar_name, "NA");
            intent?.putExtra(VContant.NEXGEN_addahar_address, "NA");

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
            intent?.putExtra(VContant.NEXGEN_addahar_name, "NA");
            intent?.putExtra(VContant.NEXGEN_addahar_address, "NA");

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
            intent?.putExtra(VContant.NEXGEN_addahar_name, "NA");
            intent?.putExtra(VContant.NEXGEN_addahar_address, "NA");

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
            intent?.putExtra(VContant.NEXGEN_addahar_name, "NA");
            intent?.putExtra(VContant.NEXGEN_addahar_address, "NA");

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
            intent?.putExtra(VContant.NEXGEN_addahar_name, "NA");
            intent?.putExtra(VContant.NEXGEN_addahar_address, "NA");

            startActivity(intent)
            finish()

        }


        if (serviceSelection_HashMap.containsKey(VContant.RCPARTICULAR))
        {
            intent = Intent(this, VahanDetailsForRcParticulara::class.java)
            intent?.putExtra("RcDetails", rcdetails)
            intent?.putExtra("RC", rc_number)
            intent?.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, "NA");
            intent?.putExtra(VContant.NEXGEN_addahar_address, "NA");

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
            intent?.putExtra(VContant.NEXGEN_addahar_name, "NA");
            intent?.putExtra(VContant.NEXGEN_addahar_address, "NA");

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
            intent?.putExtra(VContant.NEXGEN_addahar_name, "NA");
            intent?.putExtra(VContant.NEXGEN_addahar_address, "NA");

            startActivity(intent)
            finish()

        }

    }



}