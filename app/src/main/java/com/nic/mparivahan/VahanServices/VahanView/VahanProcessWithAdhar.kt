package com.nic.mparivahan.VahanServices.VahanView

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.media.AudioManager
import android.media.MediaPlayer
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
import java.io.IOException
import java.security.SecureRandom
import java.util.*


class VahanProcessWithAdhar : AppCompatActivity() {

    lateinit var binding: ActivityVahanProcessWithAdharBinding
    lateinit var mView: VahanEkycViewModle
    lateinit var pDialog: ProgressDialog
    lateinit var retrofitService_one:EkYCService
    var serviceSelection_HashMap: HashMap<String, String> = HashMap<String, String>()
    lateinit var off_code: String
    lateinit var rcdetails: NrvDetails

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
    var mediaPlayer: MediaPlayer? = null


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

        val rc_number = intent.getStringExtra("RC")
        off_code = intent.getStringExtra("off_code").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        session = VahanSession(this)



        if (!rc_number.isNullOrEmpty())
        {
            binding.txtVehicleNumber.text = rc_number.toString()
            serviceSelection_HashMap = (intent.getSerializableExtra("map") as HashMap<String, String>?)!!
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
        ).get(VahanEkycViewModle::class.java)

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
                mView.otpGenerateRequest(this,
                    binding.etOtp.text.toString(),
                    rcdetails.rc_regn_no.toString(),rcdetails,type,conForPurCode(serviceSelection_HashMap))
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
                            Log.e("aadhaar Request - ",gson.toJson(doAadhaarResponse))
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
                viewModelv1.doAadharFacelessAppCheck(this,rcdetails.state_cd.toString())
                viewModelv1.getcheckStateCost(this,rcdetails.state_cd.toString())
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
            try {
                if (!it.facelesswithaadharonly.isNullOrEmpty()) {
                    val faceLessPurCode = it.facelesswithaadharonly
                    val checkPur = faceLessPurCode.split(",").map { it.trim() }
                    if (checkPur.contains(VContant.conForPurCode(serviceSelection_HashMap))) {
                        redirect_services(
                            RC,
                            serviceSelection_HashMap,
                            true,
                            owner_name_addhaar,
                            address
                        )
                    } else {
                        redirect_services(
                            RC,
                            serviceSelection_HashMap,
                            true,
                            owner_name_addhaar,
                            address
                        )
                    }
                } else {
                    redirect_services(
                        RC,
                        serviceSelection_HashMap,
                        true,
                        owner_name_addhaar,
                        address
                    )
                }

            }
            catch (e: Exception)
            {
                redirect_services(RC, serviceSelection_HashMap, true, owner_name_addhaar, address)
                e.printStackTrace()
            }
        }
        viewModelv1.appFaceLessLiveError.observe(this, Observer {
            pDialog.dismiss()

            redirect_services(
                RC,
                serviceSelection_HashMap,
                true,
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
            mView.otpGenerateRequest(this,
                binding.etOtp.text.toString(),
                rcdetails.rc_regn_no.toString(),rcdetails,type,conForPurCode(serviceSelection_HashMap)
            )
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
        rc_number: String,
        serviceSelection_HashMap: HashMap<String, String>,
        isFaceless: Boolean,
        name: String,
        address: String
    ) {
        var intent: Intent?
        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_RC)) {
            intent = Intent(this, VahanDuplicateRcActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)

            startActivity(intent)
            finish()
        }
        if (serviceSelection_HashMap.containsKey(VContant.TRANFER_OF_OWNERSHIP)) {
            intent = Intent(this, TransferOwnerShipActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)


            startActivity(intent)
            finish()
        }
        if (serviceSelection_HashMap.containsKey(VContant.CHANGE_OF_ADDRESS)) {
            intent = Intent(this, VahanChangeOfAddress::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)


            startActivity(intent)
            finish()
        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHICATION_TERMINATION)) {
            intent = Intent(this, HypothecationTerminationActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)


            startActivity(intent)
            finish()
        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_CONTINUATION)) {
            intent = Intent(this, HypothecationContinuationActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)


            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_ADDITION)) {
            intent = Intent(this, HypothecationAdditionActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.RCPARTICULAR)) {
            intent = Intent(this, VahanDetailsForRcParticulara::class.java)
            intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.RCPARTICULAR_CODE)
            intent.putExtra(VContant.PURPOSE_CODE, "13")
            intent.putExtra("state_code", rcdetails.state_cd)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.SERVICE_NAME, "RC Particular")
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.NOC)) {
            intent = Intent(this, VahanNocActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_CONTINUATION)) {
            intent = Intent(this, HypothecationContinuationActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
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
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
            startActivity(intent)
            finish()
        }

        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_FITNESS))
        {
            intent = Intent(this, VahanDuplicateFitnessActivity::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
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
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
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
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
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
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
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
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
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
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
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
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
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
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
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
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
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
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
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
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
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
            intent.putExtra(VContant.NEXGEN_addahar_name, name)
            intent.putExtra(VContant.NEXGEN_addahar_address, address)
            startActivity(intent)
            finish()
        }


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
            mView.otpGenerateRequest(this,
                binding.etOtp.text.toString(),
                rcdetails.rc_regn_no.toString(),rcdetails,type,conForPurCode(serviceSelection_HashMap)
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
                    pDialog.show()
                    if(binding.vidRadio.isChecked)
                    {
                        type = "V"
                    }
                    var vahanSession = VahanSession(this)
                    vahanSession.getAadharTran()
                    mView.verifyOtpRequest(this,
                        binding.etOtp.text.toString(),
                        rcdetails.rc_regn_no.toString(),rcdetails,type,conForPurCode(serviceSelection_HashMap),otp,vahanSession.getAadharTran())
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