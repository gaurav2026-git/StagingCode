package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.AadhaarVerification

import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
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
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_process_with_adhar
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanEkyc.AadarkycVerify
import com.nic.mparivahan.VahanEkyc.AadharModle.DoAadhaarResponse
import com.nic.mparivahan.VahanEkyc.EkYCService
import com.nic.mparivahan.VahanEkyc.VahanEkycRespository
import com.nic.mparivahan.VahanEkyc.VahanEkycViewModle
import com.nic.mparivahan.VahanEkyc.VahaneEkycViewFactory
import com.nic.mparivahan.VahanServices.AadharFaceVerification.AadharFaceApiInterface
import com.nic.mparivahan.VahanServices.AadharFaceVerification.AadharFaceRequest
import com.nic.mparivahan.VahanServices.AadharFaceVerification.AadharFaceRespository
import com.nic.mparivahan.VahanServices.AadharFaceVerification.AadharFaceViewModal
import com.nic.mparivahan.VahanServices.AadharFaceVerification.AadharFaceViewModalFactory
import com.nic.mparivahan.VahanServices.ParcelableData.GenrateDataClass
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.TO_BUYER_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.conForPurCode
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.eAadhaar.Cryptographybean
import com.nic.mparivahan.databinding.ActivityVahanProcessWithAdharBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import org.w3c.dom.Element
import org.xml.sax.InputSource
import java.io.BufferedWriter
import java.io.File
import java.io.FileWriter
import java.io.IOException
import java.io.StringReader
import java.nio.charset.StandardCharsets
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException
import java.util.Base64
import javax.xml.parsers.DocumentBuilderFactory

class ToAadharVerification : AppCompatActivity() {

    lateinit var binding: ActivityVahanProcessWithAdharBinding
    lateinit var mView: VahanEkycViewModle
    lateinit var pDialog: ProgressDialog
    lateinit var retrofitService_one: EkYCService
    var serviceSelection_HashMap: HashMap<String, String> = HashMap<String, String>()
    lateinit var off_code: String

    //Changes regarding aadhar otp changes
    //private var adahar_no: String = ""
    private var txnNo: String = ""

    lateinit var viewModelv1: VahanProViewModle
    lateinit var retrofitService: VahanProService
    var owner_name_addhaar: String = "NA"
    var address: String = "NA"
    private var RC: String = ""
    var dOAuthOTP: AadarkycVerify.dOEkyc? = null
    lateinit var langSession: LanguageKeySession

    lateinit var session: VahanSession
    var purCode: String = ""
    var d: Dialog? = null
    var type = "A"
    var flage: String = ""
    lateinit var stateCode: String
    lateinit var chassiNo: String
    var rc_number: String = ""
    var doAadhaarResponse: DoAadhaarResponse? = null

    //Aadhar Face Auth Changes
    private val faceRDService = "in.gov.uidai.rdservice.face.CAPTURE"
    private val CAMERA_REQUEST_CODE: Int = 100
    var paramOK: Boolean = false
    var dataType: String? = null
    var certIdentifier: String? = null
    var dc: String? = null
    var dpId: String? = null
    var hmac: String? = null
    var mc: String? = null
    var mId: String? = null
    var rdId: String? = null
    var rdVer: String? = null
    var pId: String? = null
    var skey: String? = null
    var respErrorCode: String? = null
    var respFType: String? = null
    var respFCount: String? = null
    var respICount: String? = null
    var respIType: String? = null
    var respPCount: String? = null
    var respPType: String? = null
    var respNmPoint: String? = null
    var respQScore: String? = null
    var customerOptResCode: String? = null
    var customerOptTxnStatus: String? = null
    var customerOptResTxnId: String? = null
    lateinit var aadharFaceViewModal: AadharFaceViewModal
    lateinit var aadharFaceApiService: AadharFaceApiInterface
    var applicationNo: String = ""

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vahan_process_with_adhar)
        binding = ActivityVahanProcessWithAdharBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_process_with_adhar(this, binding)
        langSession = LanguageKeySession(this)
        retrofitService_one = EkYCService.getInstance(this)
        retrofitService = VahanProService.getInstance(this)
        aadharFaceApiService = AadharFaceApiInterface.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        //val rnd = SecureRandom()
        //val number: Int = rnd.nextInt(9999999999.toInt())
        session = VahanSession(this)

        if (intent != null) {
            val aadhaarAuth = intent.getParcelableExtra<GenrateDataClass>(VContant.AAHARAUTH)
            rc_number = aadhaarAuth!!.rc
            serviceSelection_HashMap = aadhaarAuth.serHashMap
            off_code = aadhaarAuth.offCode
            purCode = aadhaarAuth.purCode
            stateCode = aadhaarAuth.stateCode
            chassiNo = aadhaarAuth.chassiNo
            flage = aadhaarAuth.flag
            applicationNo = intent.getStringExtra(VContant.APP_NO)!!
        }
        if (!rc_number.isNullOrEmpty()) {
            binding.txtVehicleNumber.text = rc_number.toString()
        }

        binding.aadherTitle.text = "Aadhar based eKYC of New Owner (Buyer)"
        binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
            LanguageConstants.toBuyerHeader,
            "Transfer of Ownership" +
                    "(Buyer)"
        ).toString()

        binding.topHolder.mvvmBack.setOnClickListener { onBackPressed() }
        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }

        mView = ViewModelProvider(
            this,
            VahaneEkycViewFactory(VahanEkycRespository(retrofitService_one))
        )[VahanEkycViewModle::class.java]

        viewModelv1 = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitService))
        )[VahanProViewModle::class.java]
        aadharFaceViewModal = ViewModelProvider(
            this,
            AadharFaceViewModalFactory(AadharFaceRespository(aadharFaceApiService))
        )[AadharFaceViewModal::class.java]
        if (Utility.isNotNullEmpty(stateCode) && (stateCode.equals("AP", true))) {
            binding.txtServiceSubmit.text = "Face Authentication"
        }
        binding.txtServiceSubmit.setOnClickListener {
            if (binding.etOtp.text.isEmpty() && binding.adharRadio.isChecked) {
                pop_up_msg(this, "Please enter the Aadhaar Number")
            } else if (binding.etOtp.text.length < 12 && binding.adharRadio.isChecked) {
                pop_up_msg(this, "Please enter the valid Aadhaar Number")
            } else if (binding.etOtp.text.length > 12 && binding.adharRadio.isChecked) {
                pop_up_msg(this, "Please enter the valid Aadhaar Number")
            } else if (binding.etOtp.text.isEmpty() && binding.vidRadio.isChecked) {
                pop_up_msg(this, "Please enter the Virtual Id")
            } else if (binding.etOtp.text.length < 16 && binding.vidRadio.isChecked) {
                pop_up_msg(this, "Please enter the valid Virtual Id")
            } else if (!binding.decKyc.isChecked && binding.vidRadio.isChecked) {
                pop_up_msg(this, "Please agree with VID based e-KYC consent")
            } else if (!binding.decKyc.isChecked && binding.adharRadio.isChecked) {
                pop_up_msg(this, "Please agree with Aadhaar based e-KYC consent")
            } else {
                if (Utility.isNotNullEmpty(stateCode) && (stateCode.equals("AP", true))) {
                    Log.d(
                        "Install",
                        isAppInstalled(
                            "in.gov.uidai.facerd.preprod",
                            this@ToAadharVerification
                        ).toString()
                    )
                    if (isAppInstalled("in.gov.uidai.facerd.preprod", this@ToAadharVerification)) {
                        checkCameraPermission()
                    } else {
                        popUpMsgForPlayStore(
                            this@ToAadharVerification,
                            "Aadhaar Face Application is not install in your phone. Please download from play store."
                        )
                    }
                } else {
                    var type = "A"
                    if (binding.vidRadio.isChecked) {
                        type = "V"
                    }
                    pDialog.show()
                    mView.otpGenerateRequestv1(
                        this,
                        binding.etOtp.text.toString(),
                        rc_number,
                        chassiNo,
                        type,
                        VContant.TO_BUYER_PURPOSE_CODE,
                        stateCode
                    )
                }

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
            val title: TextView = dialog.findViewById(R.id.title)

            if (binding.vidRadio.isChecked) {
                title.text = "VID based e-KYC consent"
            } else {
                title.text = "Aadhaar based e-KYC consent"
            }
            cancelIv.setOnClickListener {
                dialog.dismiss()
            }
            val aboutUsUrl: String = NapixCons.getNapixPages() + langSession.getlangCode()
                .toString() + "/mparivahan-info-terms-of-use-aadhaar.html"
            termConditionWv.loadUrl(
                aboutUsUrl
            )
            termConditionWv.clearCache(true)
            dialog.show()
        }


        binding.adharRadio.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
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
                binding.showmpin.setImageResource(R.drawable.pass_visible)
                binding.enterOtp.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
            } else {
                binding.showmpin.setImageResource(R.drawable.mvvm_visibility)
                binding.enterOtp.transformationMethod = PasswordTransformationMethod.getInstance()

            }
        }

        binding.txtResetOtp.setOnClickListener {
            binding.enterOtp.setText("")
        }

        //--test---
        mView.ekycVerifyRes.observe(this) {
            pDialog.dismiss()
            if (it != null) {
                if (it.apiMessage?.statusCode == 200) {

                    val aadhaarResponse = it.data?.dOAadhaarResponse
                    if (!aadhaarResponse?.status.toString()
                            .isNullOrEmpty() && aadhaarResponse?.status.toString().equals("Y", true)
                    ) {
                        try {
                            val vahanSession = VahanSession(this)
                            vahanSession.saveAadhaarTraNo(txnNo)
                            if (!aadhaarResponse?.dOEkyc?.name.toString().isNullOrEmpty()) {
                                owner_name_addhaar = aadhaarResponse?.dOEkyc?.name.toString()
                            }

                            address = aadhaarResponse?.dOEkyc?.house.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.street.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.localityIfAny.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.dist.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.state.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.pincode.toString()

                            val doeKyc = it.data?.dOAadhaarResponse?.dOEkyc!!
                            val aadhaar_no: Long = binding.etOtp.text.toString().toLong()
                            val addAddhaar = doeKyc.copy(aadhaarNo = aadhaar_no, pht = " ")

                            val gson: Gson = Gson()
                            doAadhaarResponse = DoAadhaarResponse(
                                dOAuthOTP,
                                addAddhaar,
                                aadhaarResponse?.finalxml,
                                it.data.regNo.toString(),
                                aadhaarResponse?.status,
                                txnNo, TO_BUYER_PURPOSE_CODE.toInt()
                            )
                            RC = it.data.regNo.toString()
                            //   Log.e("aadhaar Request - ",gson.toJson(doAadhaarResponse))
                            viewModelv1.getValidateAddhaar(this, gson.toJson(doAadhaarResponse))
                        } catch (e: Exception) {
                            pDialog.dismiss()
                            e.printStackTrace()
                        }
                    }
                } else {
                    Log.e("Calling Otp", "calling otp")
                    pop_up_msg(this, it.apiMessage?.developerMessage.toString())
                }
            } else {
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
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            if (it) {
                viewModelv1.doAadharFacelessAppCheck(this, stateCode)
                viewModelv1.getcheckStateCost(this, stateCode)
            } else {
                pop_up_msg(this, "Unable to verify the Aadhaar, Please try after some time")
            }

        }

        viewModelv1.valAadhaarStatusError.observe(this)
        {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            if (it.equals("Error", true)) {
                pop_up_msg(this, "Unable to verify the Aadhaar, Please try after some time")
            } else {
                //test123
                if (d != null) {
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
                    if (checkPur.contains(conForPurCode(serviceSelection_HashMap))) {
                        redirect_services(
                            true,
                            owner_name_addhaar,
                            address
                        )
                    } else {
                        redirect_services(
                            true,
                            owner_name_addhaar,
                            address
                        )
                    }
                } else {
                    redirect_services(
                        true,
                        owner_name_addhaar,
                        address
                    )
                }

            } catch (e: Exception) {
                redirect_services(true, owner_name_addhaar, address)
                e.printStackTrace()
            }
        }
        viewModelv1.appFaceLessLiveError.observe(this) {
            pDialog.dismiss()
            redirect_services(
                true,
                owner_name_addhaar,
                address
            )
        }

        binding.resendOtp.setOnClickListener {

            if (binding.vidRadio.isChecked) {
                type = "V"
            }
            pDialog.show()
            /*mView.otpGenerateRequestv1(
                this,
                binding.etOtp.text.toString(),
                rc_number, chassiNo, type, conForPurCode(serviceSelection_HashMap), stateCode
            )*/
            mView.otpGenerateRequestv1(
                this,
                binding.etOtp.text.toString(),
                rc_number, chassiNo, type, TO_BUYER_PURPOSE_CODE, stateCode
            )

        }
        // for otp send request --
        mView.ekycWrapperResponse.observe(this) {
            pDialog.dismiss()

            try {
                if (it.apiMessage?.statusCode == 200) {
                    txnNo = it.data?.txNo.toString()
                    val vahanSession = VahanSession(this)
                    vahanSession.saveAadhaarTraNo(it.data?.txNo.toString())
                    validate_otp(this, it.data?.lastFourMobileNumber.toString())
                } else {
                    pop_up_msg(this, it.apiMessage?.developerMessage.toString())
                }
            } catch (e: Exception) {
                pop_up_msg(
                    this,
                    "Unable to process the request, Please try after some time"
                )

            }
        }

        mView.ekycWrapperResponseError.observe(this) {
            pDialog.dismiss()
            pop_up_msg(
                this,
                "Unable to process the request, Please try after some time"
            )
        }

        //Aadhar Face Generate API Response
        aadharFaceViewModal.faceSuccessResponse.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
            if (it.doAadhaarResponse != null) {
                val aadharRes = it.doAadhaarResponse
                if (aadharRes?.status != null && aadharRes.status == "Success") {
                    val doEkyRes = aadharRes.dOEkyc
                    if (doEkyRes !== null) {
                        address = doEkyRes.house.toString() + " " +
                                doEkyRes.street.toString() + " " +
                                doEkyRes.villageTownCity.toString() + " " +
                                doEkyRes.dist.toString() + " " +
                                doEkyRes.state.toString() + " " +
                                doEkyRes.pincode.toString()

                        val gson: Gson = Gson()
                        val doeKyc = it.doAadhaarResponse?.dOEkyc!!
                        val addAddhaar = doeKyc.copy(pht = "pht")
                        val addAddhaarResponse =
                            com.nic.mparivahan.VahanEkyc.Wrapper.EkycResponse.DOEkyc(
                                aadhaarNo = doeKyc.aadhaarNo!!.toLong(),
                                address = doeKyc.address,
                                careOf = doeKyc.careOf,
                                code = doeKyc.code,
                                dist = doeKyc.dist,
                                dob = doeKyc.dob,
                                email = doeKyc.email,
                                errorCode = doeKyc.errorCode,
                                gender = doeKyc.gender,
                                house = doeKyc.house,
                                landMark = doeKyc.landMark,
                                localityIfAny = doeKyc.localityIfAny,
                                name = doeKyc.name,
                                phone = doeKyc.phone!!.toInt(),
                                pht = doeKyc.pht,
                                pincode = doeKyc.pincode!!.toInt(),
                                postOffice = doeKyc.postOffice,
                                reason = doeKyc.reason,
                                state = doeKyc.state,
                                status = doeKyc.status,
                                street = doeKyc.street,
                                subDist = doeKyc.subDist,
                                villageTownCity = doeKyc.villageTownCity,
                                vtcCode = doeKyc.vtcCode,
                                xmlUID = doeKyc.xmlUID,
                            )
                        var statusValue = "N"
                        if (aadharRes.status == "Success") {
                            statusValue = "Y"
                        }

                        doAadhaarResponse = DoAadhaarResponse(
                            dOAuthOTP,
                            addAddhaarResponse,
                            "",
                            rc_number.toString(),
                            statusValue,
                            customerOptResTxnId, TO_BUYER_PURPOSE_CODE.toInt()
                        )

                        val doAadhaarRequest = AadharFaceRequest(
                            addAddhaar,
                            "",
                            rc_number.toString(),
                            statusValue,
                            customerOptResTxnId,
                            "",
                            TO_BUYER_PURPOSE_CODE.toInt(), applicationNo
                        )
                        viewModelv1.getValidateAddhaar(this, gson.toJson(doAadhaarRequest))
                    }

                }
            } else {
                pop_up_msg(
                    this@ToAadharVerification,
                    "There is some issue in aadhar verification.Please try again."
                )
            }
        }

        aadharFaceViewModal.faceErrorResponse.observe(this) {
            Log.d("Error", it)
            if (pDialog.isShowing)
                pDialog.dismiss()

            showAlert("Error", it)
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

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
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

        if (d != null) {
            d?.dismiss()
        }
        val vahanIntent = Intent(this, ToAadharVerification::class.java)
        vahanIntent.putExtra(VContant.AUTHMODE, "A")
        vahanIntent.putExtra(VContant.ACTIVITY, flage)
        vahanIntent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
        vahanIntent.putExtra(VContant.NEXGEN_addahar_name, name)
        vahanIntent.putExtra(VContant.NEXGEN_addahar_address, address)
        vahanIntent.putExtra("AadhaarDetails", doAadhaarResponse)
        if (serviceSelection_HashMap.containsKey(VContant.M_VALUE)) {
            vahanIntent.putExtra(VContant.M_VALUE, serviceSelection_HashMap.get(VContant.M_VALUE))
        }
        setResult(RESULT_OK, vahanIntent)
        finish()
    }

    //validate otp -->
    @SuppressLint("SetTextI18n")
    fun validate_otp(context: Context, mobile_no: String) {
        d = Dialog(context)
        d?.setContentView(R.layout.aadhaar_diloge)
        d?.setCanceledOnTouchOutside(false)
        d?.setCancelable(false)
        d?.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val ok_button: LinearLayout = d?.findViewById(R.id.pop_up_close)!!
        val resendOtp: TextView = d?.findViewById(R.id.resendOtp)!!
        val shownPin: ImageView = d?.findViewById(R.id.showmpin)!!
        val submitOtp: TextView = d?.findViewById(R.id.submitOtp)!!
        val enterOtp: EditText = d?.findViewById(R.id.enterOtp)!!
        val time_text: TextView = d?.findViewById(R.id.time_text)!!
        val txt_reset: TextView = d?.findViewById(R.id.txt_reset)!!
        val disPlay_mobile: TextView = d?.findViewById(R.id.disPlay_mobile)!!

        //  android:text="Enter the otp sent to +91 87890000089"
        disPlay_mobile.text =
            "OTP has been sent on your aadhar linked mobile number  \n+91 XXXXXX$mobile_no"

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

            pDialog.show()
            /*mView.otpGenerateRequestv1(
                this,
                binding.etOtp.text.toString(),
                rc_number, chassiNo, type, conForPurCode(serviceSelection_HashMap), stateCode
            )*/
            mView.otpGenerateRequestv1(
                this,
                binding.etOtp.text.toString(),
                rc_number, chassiNo, type, TO_BUYER_PURPOSE_CODE, stateCode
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
                    if (binding.vidRadio.isChecked) {
                        type = "V"
                    }
                    val vahanSession = VahanSession(this)
                    vahanSession.getAadharTran()
                    /*mView.verifyOtpRequestV1(
                        this,
                        binding.etOtp.text.toString(),
                        rc_number,
                        chassiNo,
                        type,
                        conForPurCode(serviceSelection_HashMap),
                        otp,
                        vahanSession.getAadharTran(),
                        stateCode
                    )*/
                    mView.verifyOtpRequestV1(
                        this,
                        binding.etOtp.text.toString(),
                        rc_number,
                        chassiNo,
                        type,
                        TO_BUYER_PURPOSE_CODE,
                        otp,
                        vahanSession.getAadharTran(),
                        stateCode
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
    }

    //Aadhar Face Auth Changes
    @SuppressLint("NewApi")
    private fun checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(
                this@ToAadharVerification,
                android.Manifest.permission.CAMERA
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf<String>(android.Manifest.permission.CAMERA),
                CAMERA_REQUEST_CODE
            )
        } else {
            openCameraForFaceCapture()
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun openCameraForFaceCapture() {
        try {
            val txnIdsss = System.currentTimeMillis()

            /*var pidOptions =
                "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + "<PidOptions ver=\"2.0\" env=\"PP\">\n" + "<Opts fCount=\"0\" fType=\"1\" iCount=\"1\" iType=\"1\" pCount=\"1\" pType=\"0\" format=\"\" pidVer=\"2.0\" wadh= \"sgydIC09zzy6f8Lb3xaAqzKquKe9lFcNR9uTvYxFp+A=\" />\n" + "<CustOpts>\n" + "<Param name=\"txnId\" value=\"txnvalue\"/>\n" + "</CustOpts>\n" + "</PidOptions>"
*/
            val wadhss: String = mywadh()

            val pidOptions =
                "<?xml version=\"1.0\" encoding=\"UTF-8\"?><PidOptions ver=\"2.0\" env=\"PP\"><Opts fCount=\"0\" fType=\"0\" iCount=\"0\" iType=\"0\" pCount=\"1\" pType=\"0\" format=\"\" pidVer=\"2.0\" wadh= \"$wadhss\" /><CustOpts><Param name=\"txnId\" value=\"$txnIdsss\"/></CustOpts></PidOptions>"
            val intent = Intent(faceRDService)
            intent.putExtra("request", pidOptions)
            startForResult.launch(intent)
        } catch (ex: Exception) {
            showAlert("Error", ex.toString())
        }
    }

    fun appendLogForXML(text: String?) {
        val bufferedWriter: BufferedWriter? = null
        val logFile = File(getExternalFilesDir(null), "app_log.txt")
        //val logFile = File(Environment.getExternalStorageDirectory(), "/Download/app_log.txt")

        //File logFile = new File("Download/regauth_xml189.txt");
        if (!logFile.exists()) {
            try {
                logFile.createNewFile()
            } catch (e: IOException) {
                // TODO Auto-generated catch block
                //  Global.devicesVal = "E";
            }
        }
        try {
            //BufferedWriter for performance, true to set append to file flag
            val buf = BufferedWriter(FileWriter(logFile, true))
            buf.append(text)
            buf.newLine()
            buf.close()
        } catch (e: IOException) {
            // TODO Auto-generated catch block
            // Global.devicesVal = "E";
        } finally {
            if (bufferedWriter != null) {
                try {
                    bufferedWriter.close()
                } catch (e: java.lang.Exception) { //Global.devicesVal = "E";
                }
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun mywadh(): String {
        val ra = "P"
        val rc = "Y"
        val lr = "N"
        val de = "N"
        val pfr = "N"
        val kycVer = "2.5"
        val text = kycVer + ra + rc + lr + de + pfr
        try {
            val digest = MessageDigest.getInstance("SHA-256")
            val hash = digest.digest(text.toByteArray(StandardCharsets.UTF_8))
            return Base64.getEncoder().encodeToString(hash)
        } catch (e: NoSuchAlgorithmException) {
            e.printStackTrace()
            return ""
        }
    }

    private fun showAlert(title: String, message: String) {
        val dlg: AlertDialog.Builder = AlertDialog.Builder(this)
        dlg.setCancelable(false)
        dlg.setTitle(title)
        dlg.setMessage(message)
        dlg.setPositiveButton("Ok") { dialogInterface, _ -> dialogInterface.cancel() }
        dlg.show()
    }

    /*@SuppressLint("NewApi")
    val startForResult =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result: ActivityResult ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data: Intent? = result.data
                appendLogForXML("Raw intent: $data")
                appendLogForXML(data.toString())
                //println("data<><><><><>$data")
                var pidDataXML: String? = ""
                try {
                    if (data != null) {
                        pidDataXML = data.getStringExtra("response")
                        appendLogForXML("PidData Response: $pidDataXML")
                        Log.e("pid", pidDataXML!!)

                        if (pidDataXML.isNullOrEmpty()) {
                            appendLogForXML("PidData is empty or null")
                            paramOK = false
                            return@registerForActivityResult
                        }

                        if (pidDataXML.startsWith("ERROR:-")) {
                            appendLogForXML("PidData ERROR: $pidDataXML")
                            paramOK = false
                            return@registerForActivityResult
                        }

                        if (pidDataXML == "" || pidDataXML.isEmpty()) {
                            paramOK = false
                            return@registerForActivityResult
                        }
                        if (pidDataXML.startsWith("ERROR:-")) {
                            paramOK = false
                            return@registerForActivityResult
                        } else {
                            Log.d("Inside", "Else condition")
                            val db = DocumentBuilderFactory.newInstance()
                            val inputDocument: Document
                            try {
                                inputDocument =
                                    db.newDocumentBuilder()
                                        .parse(InputSource(StringReader(pidDataXML)))
                                val nodes = inputDocument.getElementsByTagName("PidData")
                                if (nodes != null) {
                                    val respNode = inputDocument.getElementsByTagName("Resp")
                                    if (respNode != null) {
                                        val element2: Element = respNode.item(0) as Element
                                        val errcode: String = element2.getAttribute("errCode")

                                        if (errcode != "0") {
                                            paramOK = false
                                        } else {
                                            respErrorCode = element2.getAttribute("errCode")
                                            respFCount = element2.getAttribute("fCount")
                                            respFType = element2.getAttribute("fType")
                                            respICount = element2.getAttribute("iCount")
                                            respIType = element2.getAttribute("iType")
                                            respPCount = element2.getAttribute("pCount")
                                            respPType = element2.getAttribute("pType")
                                            respNmPoint = element2.getAttribute("nmPoints")
                                            respQScore = element2.getAttribute("qScore")

                                            val customer =
                                                inputDocument.getElementsByTagName("CustOpts")
                                                    .item(0) as Element
                                            val paramNodes = customer.getElementsByTagName("Param")
                                            for (i in 0 until paramNodes.length) {
                                                val node = paramNodes.item(i)
                                                if (node is Element) {
                                                    val name = node.getAttribute("name")
                                                    val value = node.getAttribute("value")
                                                    if (name.equals("txnId")) {
                                                        customerOptResTxnId = value
                                                    }
                                                    if (name.equals("txnStatus")) {
                                                        customerOptTxnStatus = value
                                                    }
                                                    if (name.equals("responseCode")) {
                                                        customerOptResCode = value
                                                    }
                                                }
                                            }
                                            val dataTypeNode =
                                                inputDocument.getElementsByTagName("Data")
                                            if (dataTypeNode != null) {
                                                val element1: Element =
                                                    dataTypeNode.item(0) as Element
                                                pId = element1.textContent
                                                dataType = element1.getAttribute("type")
                                            }

                                            val hmacNode =
                                                inputDocument.getElementsByTagName("Hmac")
                                            if (hmacNode != null) {
                                                val element1: Element = hmacNode.item(0) as Element
                                                hmac = element1.textContent
                                            }
                                            val ciNode = inputDocument.getElementsByTagName("Skey")
                                            if (ciNode != null) {
                                                val element1: Element = ciNode.item(0) as Element
                                                skey = element1.textContent
                                                certIdentifier = element1.getAttribute("ci")
                                            }
                                            val devInfoNode =
                                                inputDocument.getElementsByTagName("DeviceInfo")
                                            if (devInfoNode != null) {
                                                val element1: Element =
                                                    devInfoNode.item(0) as Element
                                                dpId = element1.getAttribute("dpId")
                                                rdId = element1.getAttribute("rdsId")
                                                rdVer = element1.getAttribute("rdsVer")
                                                dc = element1.getAttribute("dc")
                                                mc = element1.getAttribute("mc")
                                                mId = element1.getAttribute("mi")
                                            }
                                            paramOK = true
                                        }
                                    }
                                    if (paramOK) {
                                        callGenerateResponseApi()
                                    }

                                }
                            } catch (e: IOException) {
                                e.printStackTrace()
                            } catch (e: ParserConfigurationException) {
                                e.printStackTrace()
                            } catch (e: SAXException) {
                                e.printStackTrace()
                            }
                        }
                    }
                } catch (e: Exception) {
                    Log.d("Exception", e.message!!)
                }
            }
        }*/

    @SuppressLint("NewApi")
    val startForResult =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result: ActivityResult ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data: Intent? = result.data
                appendLogForXML("Raw intent: $data")

                var pidDataXML: String? = null
                try {
                    pidDataXML = data?.getStringExtra("response")
                    appendLogForXML("PidData Response: $pidDataXML")

                    if (pidDataXML.isNullOrEmpty()) {
                        appendLogForXML("PidData is empty or null")
                        paramOK = false
                        return@registerForActivityResult
                    }

                    if (pidDataXML.startsWith("ERROR:-")) {
                        appendLogForXML("PidData ERROR: $pidDataXML")
                        paramOK = false
                        return@registerForActivityResult
                    }

                    // --- Parse XML ---
                    val db = DocumentBuilderFactory.newInstance()
                    val inputDocument = db.newDocumentBuilder()
                        .parse(InputSource(StringReader(pidDataXML)))

                    val respNode = inputDocument.getElementsByTagName("Resp")
                    if (respNode != null && respNode.length > 0) {
                        val element2 = respNode.item(0) as? Element
                        if (element2 != null) {
                            val errcode: String = element2.getAttribute("errCode")
                                .ifEmpty { element2.getAttribute("_errCode") }

                            appendLogForXML("Parsed errCode=$errcode from Resp")

                            if (errcode != "0") {
                                paramOK = false
                                return@registerForActivityResult
                            }

                            respErrorCode = errcode
                            respFCount = element2.getAttribute("fCount")
                                .ifEmpty { element2.getAttribute("_fCount") }
                            respFType = element2.getAttribute("fType")
                                .ifEmpty { element2.getAttribute("_fType") }
                            respICount = element2.getAttribute("iCount")
                                .ifEmpty { element2.getAttribute("_iCount") }
                            respIType = element2.getAttribute("iType")
                                .ifEmpty { element2.getAttribute("_iType") }
                            respPCount = element2.getAttribute("pCount")
                                .ifEmpty { element2.getAttribute("_pCount") }
                            respPType = element2.getAttribute("pType")
                                .ifEmpty { element2.getAttribute("_pType") }
                            respNmPoint = element2.getAttribute("nmPoints")
                                .ifEmpty { element2.getAttribute("_nmPoints") }
                            respQScore = element2.getAttribute("qScore")
                                .ifEmpty { element2.getAttribute("_qScore") }
                        } else {
                            appendLogForXML("Resp element is null")
                            return@registerForActivityResult
                        }
                    } else {
                        appendLogForXML("No Resp node found in PidData")
                        return@registerForActivityResult
                    }

                    // --- Parse CustOpts ---
                    val customer =
                        inputDocument.getElementsByTagName("CustOpts").item(0) as? Element
                    customer?.let {
                        val paramNodes = it.getElementsByTagName("Param")
                        for (i in 0 until paramNodes.length) {
                            val node = paramNodes.item(i)
                            if (node is Element) {
                                val name =
                                    node.getAttribute("name").ifEmpty { node.getAttribute("_name") }
                                val value = node.getAttribute("value")
                                    .ifEmpty { node.getAttribute("_value") }
                                appendLogForXML("CustOpts param: $name=$value")
                                when (name) {
                                    "txnId" -> customerOptResTxnId = value
                                    "txnStatus" -> customerOptTxnStatus = value
                                    "responseCode" -> customerOptResCode = value
                                }
                            }
                        }
                    }

                    // --- Parse Data ---
                    val dataTypeNode = inputDocument.getElementsByTagName("Data")
                    if (dataTypeNode != null && dataTypeNode.length > 0) {
                        val element1 = dataTypeNode.item(0) as? Element
                        element1?.let {
                            pId = it.textContent
                            dataType = it.getAttribute("type")
                                .ifEmpty { it.getAttribute("_type") }
                        }
                    }

                    // --- Parse Hmac ---
                    val hmacNode = inputDocument.getElementsByTagName("Hmac")
                    if (hmacNode != null && hmacNode.length > 0) {
                        val element1 = hmacNode.item(0) as? Element
                        hmac = element1?.textContent
                    }

                    // --- Parse Skey ---
                    val ciNode = inputDocument.getElementsByTagName("Skey")
                    if (ciNode != null && ciNode.length > 0) {
                        val element1 = ciNode.item(0) as? Element
                        skey = element1?.textContent
                        certIdentifier = element1?.getAttribute("ci")
                            ?.ifEmpty { element1.getAttribute("_ci") }
                    }

                    // --- Parse DeviceInfo ---
                    val devInfoNode = inputDocument.getElementsByTagName("DeviceInfo")
                    if (devInfoNode != null && devInfoNode.length > 0) {
                        val element1 = devInfoNode.item(0) as? Element
                        element1?.let {
                            dpId = it.getAttribute("dpId").ifEmpty { it.getAttribute("_dpId") }
                            rdId = it.getAttribute("rdsId").ifEmpty { it.getAttribute("_rdsId") }
                            rdVer = it.getAttribute("rdsVer").ifEmpty { it.getAttribute("_rdsVer") }
                            dc = it.getAttribute("dc").ifEmpty { it.getAttribute("_dc") }
                            mc = it.getAttribute("mc").ifEmpty { it.getAttribute("_mc") }
                            mId = it.getAttribute("mi").ifEmpty { it.getAttribute("_mi") }
                        }
                    }

                    paramOK = true
                    if (paramOK) {
                        appendLogForXML("Calling GenerateResponse API with parsed values")
                        callGenerateResponseApi()
                    }

                } catch (e: Exception) {
                    appendLogForXML("Exception during parse: ${e.message}")
                    Log.e("FaceRD", "Exception in startForResult", e)
                    paramOK = false
                }
            }
        }


    @RequiresApi(Build.VERSION_CODES.O)
    private fun callGenerateResponseApi() {
        try {
            pDialog.show()
            var pIdDataValue = ""
            var pIDTypeValue = ""
            var hmacValue = ""
            var sKeyValue = ""
            var sKeyCINo = ""
            var respErrorCodeValue = ""
            var respFCountValue = ""
            var respFTypeValue = ""
            var respICountValue = ""
            var respITypeValue = ""
            var respPCountValue = ""
            var respPTypeValue = ""
            var respNmPointValue = ""
            var respQScoreValue = ""
            var deviceRsdIdValue = ""
            var deviceRsdVarValue = ""
            var deviceDpIdValue = ""
            var deviceDcIdValue = ""
            var deviceMiIdValue = ""
            var deviceMcIdValue = ""
            var customerOptResCodeValue = ""
            var customerOptTxnStatusValue = ""
            var customerOptResTxnIdValue = ""
            appendLogForXML(
                """
            callGenerateResponseApi input values:
            pId=$pId
            dataType=$dataType
            hmac=$hmac
            skey=$skey
            certIdentifier=$certIdentifier
            respErrorCode=$respErrorCode
            respFCount=$respFCount
            respFType=$respFType
            respICount=$respICount
            respIType=$respIType
            respPCount=$respPCount
            respPType=$respPType
            respNmPoint=$respNmPoint
            respQScore=$respQScore
            dpId=$dpId
            rdId=$rdId
            rdVer=$rdVer
            dc=$dc
            mc=$mc
            mId=$mId
            customerOptResTxnId=$customerOptResTxnId
            customerOptTxnStatus=$customerOptTxnStatus
            customerOptResCode=$customerOptResCode
        """.trimIndent()
            )
            if (pId != null) {
                pIdDataValue = pId as String
            }
            if (dataType != null) {
                pIDTypeValue = dataType as String
            }
            if (hmac != null) {
                hmacValue = hmac as String
            }
            if (skey != null) {
                sKeyValue = skey as String
            }
            if (certIdentifier != null) {
                sKeyCINo = certIdentifier as String
            }
            if (respErrorCode != null) {
                respErrorCodeValue = respErrorCode as String
            }
            if (respFCount != null) {
                respFCountValue = respFCount as String
            }
            if (respFType != null) {
                respFTypeValue = respFType as String
            }
            if (respICount != null) {
                respICountValue = respICount as String
            }
            if (respIType != null) {
                respITypeValue = respIType as String
            }
            if (respPCount != null) {
                respPCountValue = respPCount as String
            }
            if (respPType != null) {
                respPTypeValue = respPType as String
            }
            if (respNmPoint != null) {
                respNmPointValue = respNmPoint as String
            }
            if (respQScore != null) {
                respQScoreValue = respQScore as String
            }
            if (rdId != null) {
                deviceRsdIdValue = rdId as String
            }
            if (rdVer != null) {
                deviceRsdVarValue = rdVer as String
            }
            if (dpId != null) {
                deviceDpIdValue = dpId as String
            }
            if (dc != null) {
                deviceDcIdValue = dc as String
            }
            if (mId != null) {
                deviceMiIdValue = mId as String
            }
            if (mc != null) {
                deviceMcIdValue = mc as String
            }
            if (customerOptResCode != null) {
                customerOptResCodeValue = customerOptResCode as String
            }
            if (customerOptTxnStatus != null) {
                customerOptTxnStatusValue = customerOptTxnStatus as String
            }
            if (customerOptResTxnId != null) {
                customerOptResTxnIdValue = customerOptResTxnId as String
            }
            val encryptedAadharNo = try {
                val otp = binding.etOtp?.text?.toString()?.trim().orEmpty()
                if (otp.isEmpty()) {
                    appendLogForXML("OTP/Aadhaar input is empty")
                    ""
                } else {
                    Cryptographybean.encrypt(otp)
                }
            } catch (e: Exception) {
                appendLogForXML("Exception encrypting Aadhaar: ${Log.getStackTraceString(e)}")
                ""
            }
            //val encryptedAadharNo = Cryptographybean.encrypt(binding.etOtp.text.toString())
            Log.d("Encry Aadhar", encryptedAadharNo)

            aadharFaceViewModal.doAadhaarRequest(
                encryptedAadharNo,
                pIdDataValue,
                pIDTypeValue,
                hmacValue,
                sKeyValue,
                sKeyCINo,
                respErrorCodeValue,
                "",
                respFCountValue,
                respFTypeValue,
                respICountValue,
                respITypeValue,
                respPCountValue,
                respPTypeValue,
                respNmPointValue,
                respQScoreValue,
                "",
                deviceRsdIdValue,
                deviceRsdVarValue,
                deviceDpIdValue,
                deviceDcIdValue,
                deviceMiIdValue,
                deviceMcIdValue,
                customerOptResTxnIdValue,
                customerOptTxnStatusValue,
                customerOptResCodeValue
            )
        } catch (e: Exception) {
            e.printStackTrace()
            appendLogForXML("Exception in callGenerateResponseApi: ${Log.getStackTraceString(e)}")
        } finally {
            if (pDialog.isShowing) pDialog.dismiss()
        }
    }

    @SuppressLint("NewApi")
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == CAMERA_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCameraForFaceCapture()
            } else {
                Toast.makeText(
                    this,
                    "Camera permission is required to use this feature",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    fun popUpMsgForPlayStore(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            try {
                startActivity(
                    Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("market://details?id=in.gov.uidai.facerd.preprod")
                    )
                )
            } catch (e: ActivityNotFoundException) {
                startActivity(
                    Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://play.google.com/store/apps/details?id=in.gov.uidai.facerd.preprod")
                    )
                )
            }
        }
        d.show()
    }

    fun isAppInstalled(packageName: String, context: Context): Boolean {
        return try {
            //context.packageManager.getPackageInfo(packageName, 0)
            packageManager.getPackageGids(packageName)
            true // If no exception is thrown, the app is installed
        } catch (e: PackageManager.NameNotFoundException) {
            false // The app is not installed
        }
    }
}