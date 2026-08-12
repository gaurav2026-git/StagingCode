package com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.Verify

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
import android.text.InputFilter
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_process_with_adhar
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.Tax.PayTaxActivity
import com.nic.mparivahan.VahanEkyc.*
import com.nic.mparivahan.VahanEkyc.AadharModle.DoAadhaarResponse
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.VahanAlterationOfVehicle
import com.nic.mparivahan.VahanServices.CompoundingFee.CompoundingFeeActivity
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MiscellaneousFeePayment
import com.nic.mparivahan.VahanServices.Nominee.NomineeActivity
import com.nic.mparivahan.VahanServices.ParcelableData.GenrateDataClass
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RenewalOfPermitMainScreen
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.conForPurCode
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.VahanMultiSelectionScreen
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.*
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityVahanProcessWithAdharBinding
import java.security.SecureRandom
import java.util.*

class AahaarVerification : AppCompatActivity() {

    lateinit var binding: ActivityVahanProcessWithAdharBinding
    lateinit var mView: VahanEkycViewModle
    lateinit var pDialog: ProgressDialog
    lateinit var retrofitService_one:EkYCService
    var serviceSelection_HashMap: HashMap<String, String> = HashMap<String, String>()
    lateinit var off_code: String

    //Changes regarding aadhar otp changes
    private var adahar_no: String = ""
    private var txnNo: String = ""

    lateinit var viewModelv1: VahanProViewModle
    lateinit var retrofitService: VahanProService
    var owner_name_addhaar: String = "NA"
    var address: String = "NA"
    private var RC: String = ""
    var dOAuthOTP: AadarkycVerify.dOEkyc? = null
    lateinit var langSession:LanguageKeySession

    lateinit var session: VahanSession
    var purCode:String = ""
    var d: Dialog? = null
    var type = "A"
    var flage:String = ""
    lateinit var stateCode: String
    lateinit var chassiNo: String
    var rc_number:String = ""

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vahan_process_with_adhar)
        binding = ActivityVahanProcessWithAdharBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_process_with_adhar(this,binding)
        langSession = LanguageKeySession(this)
        retrofitService_one = EkYCService.getInstance(this)
        retrofitService = VahanProService.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        val rnd = SecureRandom()
        val number: Int = rnd.nextInt(9999999999.toInt())
        session = VahanSession(this)
        if(intent!=null)
        {
            val aadhaarAuth = intent.getParcelableExtra<GenrateDataClass>(VContant.AAHARAUTH)
            rc_number = aadhaarAuth!!.rc
            serviceSelection_HashMap = aadhaarAuth.serHashMap
            off_code = aadhaarAuth.offCode
            purCode = aadhaarAuth.purCode
            stateCode = aadhaarAuth.stateCode
            chassiNo = aadhaarAuth.chassiNo
            flage = aadhaarAuth.flag
        }
        if (!rc_number.isNullOrEmpty())
        {
            binding.txtVehicleNumber.text = rc_number.toString()
        }

        if (serviceSelection_HashMap.size > 0)
        {
            binding.topHolder.vahanServiceLable.text = VContant.displayServiceName(this, session)
        }

        binding.topHolder.mvvmBack.setOnClickListener { onBackPressed() }
        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }

        mView = ViewModelProvider(
            this,
            VahaneEkycViewFactory(VahanEkycRespository(retrofitService_one))
        )[VahanEkycViewModle::class.java]

        viewModelv1 = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService))).get(
            VahanProViewModle::class.java)
        binding.txtServiceSubmit.setOnClickListener {

            if (binding.etOtp.text.isEmpty() && binding.adharRadio.isChecked)
            {
                pop_up_msg(this, "Please enter the Aadhaar Number")
            }
            else if (binding.etOtp.text.length<12 && binding.adharRadio.isChecked)
            {
                pop_up_msg(this, "Please enter the valid Aadhaar Number")
            }
            else if (binding.etOtp.text.length>12 && binding.adharRadio.isChecked)
            {
                pop_up_msg(this, "Please enter the valid Aadhaar Number")
            }
            else if (binding.etOtp.text.isEmpty() && binding.vidRadio.isChecked)
            {
                pop_up_msg(this, "Please enter the Virtual Id")
            }
            else if (binding.etOtp.text.length<16 && binding.vidRadio.isChecked)
            {
                pop_up_msg(this, "Please enter the valid Virtual Id")
            }
            else if (!binding.decKyc.isChecked && binding.vidRadio.isChecked)
            {
                pop_up_msg(this, "Please agree with VID based e-KYC consent")
            }
            else if (!binding.decKyc.isChecked && binding.adharRadio.isChecked)
            {
                pop_up_msg(this, "Please agree with Aadhaar based e-KYC consent")
            }
            else
            {
                var type = "A"
                if(binding.vidRadio.isChecked)
                {
                    type = "V"
                }
                pDialog.show()
                mView.otpGenerateRequestv1(this,
                    binding.etOtp.text.toString(),
                    rc_number,chassiNo,type,conForPurCode(serviceSelection_HashMap),stateCode)
            }
        }

        binding.txtReset.setOnClickListener {
            binding.etOtp.text.clear()
        }

        binding.termsConditions.setOnClickListener {
            val dialog = Dialog(this)
            dialog.setContentView(R.layout.term_cond_aadhar_dialog)
            dialog.let {
                val width = ViewGroup.LayoutParams.MATCH_PARENT
                val height = ViewGroup.LayoutParams.MATCH_PARENT
                it.window?.setLayout(width, height)
            }

            dialog.setCanceledOnTouchOutside(true)
            dialog.setCancelable(true)

            val cancelIv: ImageView = dialog.findViewById(R.id.cancelIv)
            val termConditionWv: WebView = dialog.findViewById(R.id.termConditionWv)
            val title : TextView = dialog.findViewById(R.id.title)

            if (binding.vidRadio.isChecked)
            {
                title.text = "VID based e-KYC consent"
            }
            else
            {
                title.text = "Aadhaar based e-KYC consent"
            }
            cancelIv.setOnClickListener {
                dialog.dismiss()
            }
            val aboutUsUrl: String = NapixCons.getNapixPages() + langSession.getlangCode().toString() + "/mparivahan-info-terms-of-use-aadhaar.html"
            termConditionWv.loadUrl(
                aboutUsUrl
            )
            termConditionWv.clearCache(true)
            dialog.show()
        }


        binding.adharRadio.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked)
            {
                binding.vidRadio.isChecked = false
                binding.adharRadio.isChecked = true
                binding.etOtp.hint = "Enter Aadhaar Number"
                binding.etOtp.filters = arrayOf(InputFilter.LengthFilter(12))
            }
        }

        binding.vidRadio.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                binding.adharRadio.isChecked = false
                binding.vidRadio.isChecked = true
                binding.etOtp.hint = "Enter VID Number"
                binding.etOtp.filters = arrayOf(InputFilter.LengthFilter(16))
            }
        }

        //Changes for otp verification
        binding.showmpin.setOnClickListener {

            if (binding.enterOtp.transformationMethod
                    .equals(PasswordTransformationMethod.getInstance())
            ) {
                binding.showmpin.setImageResource(R.drawable.pass_visible);
                binding.enterOtp.transformationMethod =
                    HideReturnsTransformationMethod.getInstance();
            } else {
                binding.showmpin.setImageResource(R.drawable.mvvm_visibility);
                binding.enterOtp.transformationMethod = PasswordTransformationMethod.getInstance();

            }
        }

        binding.txtResetOtp.setOnClickListener {
            binding.enterOtp.setText("")
        }

        //--test---
        mView.ekycVerifyRes.observe(this) {
            pDialog.dismiss()
            if (it != null)
            {
                if (it.apiMessage?.statusCode == 200)
                {
                    val aadhaarResponse = it.data?.dOAadhaarResponse
                    if (!aadhaarResponse?.status.toString()
                            .isNullOrEmpty() && aadhaarResponse?.status.toString().equals("Y", true))
                    {
                        try
                        {
                            var vahanSession = VahanSession(this)
                            vahanSession.saveAadhaarTraNo(txnNo)
                            if (!aadhaarResponse?.dOEkyc?.name.toString().isNullOrEmpty())
                            {
                                owner_name_addhaar = aadhaarResponse?.dOEkyc?.name.toString()
                            }

                            address = aadhaarResponse?.dOEkyc?.house.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.street.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.localityIfAny.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.dist.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.state.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.pincode.toString()

                            var doeKyc  = it.data?.dOAadhaarResponse?.dOEkyc!!
                            var aadhaar_no:Long = binding.etOtp.text.toString().toLong()
                            var addAddhaar = doeKyc.copy(aadhaarNo = aadhaar_no, pht = " ")

                            var gson: Gson = Gson()
                            var doAadhaarResponse = DoAadhaarResponse(
                                dOAuthOTP,
                                addAddhaar,
                                aadhaarResponse?.finalxml,
                                it.data?.regNo.toString(),
                                aadhaarResponse?.status,
                                txnNo, purCode.toInt())
                            RC = it.data?.regNo.toString()
                            //   Log.e("aadhaar Request - ",gson.toJson(doAadhaarResponse))
                            viewModelv1.getValidateAddhaar(this,gson.toJson(doAadhaarResponse))
                        }
                        catch (e: Exception)
                        {
                            pDialog.dismiss()
                            e.printStackTrace()
                        }
                    }
                }
                else
                {
                    Log.e("Calling Otp","calling otp")
                    pop_up_msg(this, it.apiMessage?.developerMessage.toString())
                }
            }
            else
            {
                pDialog.dismiss()
                pop_up_msg(this, "Unable to verify the request, Please try after some time")

            }
        }

        mView.ekycVerifyResError.observe(this) {
            pDialog.dismiss()
            pop_up_msg(this, "Unable to verify the request, Please try after some time")

        }
        viewModelv1.valAadhaarStatus.observe(this)
        {
            if(pDialog.isShowing)
            {
                pDialog.dismiss()
            }
            if(it)
            {
                viewModelv1.doAadharFacelessAppCheck(this,stateCode)
                viewModelv1.getcheckStateCost(this,stateCode)
            }
            else
            {
                pop_up_msg(this, "Unable to verify the Aadhaar, Please try after some time")
            }

        }

        viewModelv1.valAadhaarStatusError.observe(this)
        {
            if(pDialog.isShowing)
            {
                pDialog.dismiss()
            }
            if(it.equals("Error",true))
            {
                pop_up_msg(this, "Unable to verify the Aadhaar, Please try after some time")
            }
            else
            {
                //test123
                if(d!=null)
                {
                    d?.dismiss()
                }
                pop_up_msg(this, it.toString())
            }
        }

        viewModelv1.appFaceLessLive.observe(this) {
            pDialog.dismiss()
            try
            {
                if (!it.facelesswithaadharonly.isNullOrEmpty()) {
                    val faceLessPurCode = it.facelesswithaadharonly
                    val checkPur = faceLessPurCode.split(",").map { it.trim() }
                    if (checkPur.contains(VContant.conForPurCode(serviceSelection_HashMap)))
                    {
                        redirect_services(
                            true,
                            owner_name_addhaar,
                            address)
                    }
                    else
                    {
                        redirect_services(
                            true,
                            owner_name_addhaar,
                            address)
                    }
                }
                else
                {
                    redirect_services(true,
                        owner_name_addhaar,
                        address)
                }

            }
            catch (e: Exception)
            {
                redirect_services(true, owner_name_addhaar, address)
                e.printStackTrace()
            }
        }
        viewModelv1.appFaceLessLiveError.observe(this, Observer {
            pDialog.dismiss()
            redirect_services(true,
                owner_name_addhaar,
                address
            )
        })

        binding.resendOtp.setOnClickListener {

            if(binding.vidRadio.isChecked)
            {
                type = "V"
            }
            pDialog.show()
            mView.otpGenerateRequestv1(this,
                binding.etOtp.text.toString(),
                rc_number,chassiNo,type,conForPurCode(serviceSelection_HashMap),stateCode)

        }
        // for otp send request --
        mView.ekycWrapperResponse.observe(this, Observer {
            pDialog.dismiss()

            try
            {
                if(it.apiMessage?.statusCode ==200)
                {
                    txnNo = it.data?.txNo.toString()
                    var vahanSession = VahanSession(this)
                    vahanSession.saveAadhaarTraNo(it.data?.txNo.toString())
                    validate_otp(this, it.data?.lastFourMobileNumber.toString())
                }
                else
                {
                    pop_up_msg(this, it.apiMessage?.developerMessage.toString())
                }
            }
            catch (e:Exception)
            {
                pop_up_msg(
                    this,
                    "Unable to process the request, Please try after some time"
                )

            }
        })

        mView.ekycWrapperResponseError.observe(this, Observer {
            pDialog.dismiss()
            pop_up_msg(
                this,
                "Unable to process the request, Please try after some time"
            )
        })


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

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }
    // for rediect --
    fun redirect_services(
        isFaceless: Boolean,
        name: String,
        address: String
    ) {

        if(d!=null)
        {
            d?.dismiss()
        }
        var vahanIntent = Intent(this,AahaarVerification::class.java)
        vahanIntent.putExtra(VContant.AUTHMODE,"A")
        vahanIntent.putExtra(VContant.ACTIVITY,flage)
        vahanIntent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
        vahanIntent.putExtra(VContant.NEXGEN_addahar_name, name)
        vahanIntent.putExtra(VContant.NEXGEN_addahar_address, address)
        if(serviceSelection_HashMap.containsKey(VContant.M_VALUE))
        {
            vahanIntent.putExtra(VContant.M_VALUE,serviceSelection_HashMap.get(VContant.M_VALUE))
        }
        setResult(RESULT_OK,vahanIntent)
        finish()
    }

    //validate otp -->
    fun validate_otp(context: Context, mobile_no: String) {
        d = Dialog(context)
        d?.setContentView(R.layout.aadhaar_diloge)
        d?.setCanceledOnTouchOutside(false)
        d?.setCancelable(false)
        d?.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val ok_button = d?.findViewById(R.id.pop_up_close) as LinearLayout
        val resendOtp = d?.findViewById(R.id.resendOtp) as TextView
        val shownPin = d?.findViewById(R.id.showmpin) as ImageView
        val submitOtp = d?.findViewById(R.id.submitOtp) as TextView
        val enterOtp = d?.findViewById(R.id.enterOtp) as EditText
        val time_text = d?.findViewById(R.id.time_text) as TextView
        val txt_reset = d?.findViewById(R.id.txt_reset) as TextView
        val disPlay_mobile = d?.findViewById(R.id.disPlay_mobile) as TextView

        //  android:text="Enter the otp sent to +91 87890000089"
        disPlay_mobile.text =
            "OTP has been sent on your aadhar linked mobile number  \n+91 XXXXXX" + mobile_no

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

            val rnd = SecureRandom()
            val number: Int = rnd.nextInt(9999999999.toInt())

            pDialog.show()
            mView.otpGenerateRequestv1(this,
                binding.etOtp.text.toString(),
                rc_number,chassiNo,type,conForPurCode(serviceSelection_HashMap),stateCode)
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
                    pDialog.show()
                    if(binding.vidRadio.isChecked)
                    {
                        type = "V"
                    }
                    var vahanSession = VahanSession(this)
                    vahanSession.getAadharTran()
                    mView.verifyOtpRequestV1(this,
                        binding.etOtp.text.toString(),
                        rc_number,chassiNo,type,conForPurCode(serviceSelection_HashMap),otp,vahanSession.getAadharTran(),stateCode)
                }

            }
        }

        txt_reset.setOnClickListener {
            enterOtp.setText("")
        }

        ok_button.setOnClickListener {
            d?.dismiss()
            // d?.hide()
            // finish()
        }
        d?.show()
    }
}