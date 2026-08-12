package com.nic.mparivahan.LLMainScreen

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
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.SarathiAdhrToken
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.DLServicesAuth.Wrapper.SarthiEkycRespository
import com.nic.mparivahan.DLServicesAuth.Wrapper.SarthiEkycViewFactory
import com.nic.mparivahan.DLServicesAuth.Wrapper.SarthiEkycViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.AadharInterface
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharFactory
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdhrViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdrFactory
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdrInterface
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdrRepo
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharRepo
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.DOEkycX
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails.FetchLlDetails
import com.nic.mparivahan.LLServices.UI.ChangeAddressLL
import com.nic.mparivahan.LLServices.UI.ChangeNameLL
import com.nic.mparivahan.LLServices.UI.DuplicateLL
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanEkyc.AadarkycVerify
import com.nic.mparivahan.VahanEkyc.EkYCService
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityLlAdharOtpBinding
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import java.security.SecureRandom
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Base64
import java.util.Date
import java.util.Random
import javax.crypto.Cipher
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

class LlAdharOtp : AppCompatActivity() {

    lateinit var binding: ActivityLlAdharOtpBinding
    lateinit var sarthiSession: SarthiSession
    lateinit var sessionManager: UserSessionManager
    lateinit var langSession: LanguageKeySession

    var mobNo: String = ""
    var txnNo: String? = null
    var owner_name_addhaar: String = MultiServiceConstants.NA
    var address: String = MultiServiceConstants.NA

    lateinit var llDetails: FetchLlDetails
    var whatServiceRequired: HashMap<String?, String?> = HashMap()

    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var mView: SarthiEkycViewModel
    lateinit var retrofitService_one: EkYCService

    lateinit var mAadharViewModel: AdharViewModel
    lateinit var mAadharInterface: AadharInterface
    var allowAddrChangeAtDlservReqst: String = MultiServiceConstants.allowAddrChange
    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var retrofitService: DlServiceInt

    lateinit var mAadharViewModel2: AdhrViewModel
    lateinit var mAadharInterface2: AdrInterface

    var type = MultiServiceConstants.A

    var eKYCId = MultiServiceConstants.NA
    var ePhoto = MultiServiceConstants.NA
    var eKYCGender: String = MultiServiceConstants.NA

    var serviceCode = 0
    lateinit var retrofitServiceVahan: VahanProService
    lateinit var viewModelv1: VahanProViewModle
    var dOAuthOTP: AadarkycVerify.dOEkyc? = null

    // new API changes
    private var tokenAdhar: String = ""
    private var traceId: String = ""
    private var tokenService: String = ""
    private var nk: String = ""
    private lateinit var adharData: DOEkycX

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_ll_adhar_otp)

        binding = ActivityLlAdharOtpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@LlAdharOtp

        sarthiSession = SarthiSession(mContext)
        sessionManager = UserSessionManager(mContext)
        langSession = LanguageKeySession(mContext)

        mAadharInterface2 = AdrInterface.getSarInstance(mContext)
        mAadharViewModel2 = ViewModelProvider(
            this,
            AdrFactory(AdrRepo(mAadharInterface2))
        )[AdhrViewModel::class.java]

        mAadharInterface = AadharInterface.getInstance(mContext)
        mAadharViewModel = ViewModelProvider(
            this,
            AdharFactory(AdharRepo(mAadharInterface))
        )[AdharViewModel::class.java]

        retrofitService_one = EkYCService.getInstance(this)
        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        if (intent != null) {
            llDetails = intent.getSerializableExtra("LLDetails") as FetchLlDetails
        }

        retrofitService = DlServiceInt.getDlInstance(mContext)

        dlServicesViewModel = ViewModelProvider(
            this, DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        )[DlServicesViewModel::class.java]

        mView = ViewModelProvider(
            this,
            SarthiEkycViewFactory(SarthiEkycRespository(retrofitService_one))
        )[SarthiEkycViewModel::class.java]

        retrofitServiceVahan = VahanProService.getInstance(this)
        viewModelv1 = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitServiceVahan))
        )[VahanProViewModle::class.java]

        binding.txtDlNumber.text = llDetails.learningLicence
        binding.mvvmId.serviceLabel.text = sarthiSession.getName()

        clickListner()
        observerValues()

    }

    private fun observerValues() {

        /*
                mAadharViewModel2.kyc.observe(this) {
                    Log.e("adhResp_kyc", it.toString())

                    pDialog.dismiss()


                    if (it != null) {
                        val aadhaarResponse = it.doAadhaarResponse


                        if (!aadhaarResponse?.status.toString().isNullOrEmpty()) {
                            try {
                                Log.e("CCTVlOGE", "1")

                                if (aadhaarResponse?.dOAuthOTP?.mobileverify == true &&
                                    !aadhaarResponse?.dOAuthOTP?.last_four_mobile.isNullOrEmpty() &&
                                    aadhaarResponse?.dOAuthOTP?.status.equals(
                                        MultiServiceConstants.success,
                                        true
                                    )
                                ) {
                                    Log.e("CCTVlOGE", "2")

                                    if (aadhaarResponse?.dOAuthOTP?.last_four_mobile?.length == 4) {

                                        txnNo = aadhaarResponse.txnNo.toString()
                                        Log.d("txnNo", txnNo!!)

                                        validate_otp(
                                            this,
                                            aadhaarResponse.dOAuthOTP?.last_four_mobile.toString()
                                        )

                                    }

                                } else {
                                    Log.e("CCTVlOGE", "3")

                                    if (!aadhaarResponse?.reason.isNullOrEmpty()) {
                                        Log.v("reason fail", aadhaarResponse?.reason.toString())
                                        if (aadhaarResponse?.reason.toString()
                                                .contains(MultiServiceConstants.Invalid_Auth_Xml, true)
                                        ) {
                                            pop_up_msg(this, MultiServiceConstants.invalid_adhar)
                                        } else {
                                            pop_up_msg(this, aadhaarResponse?.reason.toString())
                                        }

                                    } else {
                                        pop_up_msg(
                                            this,
                                            langSession.getPrefsData(
                                                LanguageConstants.SERVICE_NOT_AVAIL,
                                                getString(R.string.unable_to_get_details)
                                            )
                                        )
                                    }

                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }

                        }
                    }
                }

                mAadharViewModel2.kyc_Error.observe(this) {
                    Log.e("adhResp_kyc_err", it.toString())
                    pDialog.dismiss()

                }

        */
        /*

                mAadharViewModel2.kyc_request.observe(this) {
                    Log.e("adhResp_kyc_req", it.toString())
                    if (it != null) {
                        val aadhaarResponse = it.doAadhaarResponse
                        Log.d("status_response", aadhaarResponse?.status.toString())
                        if (!aadhaarResponse?.status.toString().isNullOrEmpty() &&
                            aadhaarResponse?.status.toString().equals("Y", true)
                        ) {
                            try {
                                if (!aadhaarResponse?.dOEkyc?.name.toString().isNullOrEmpty()) {
                                    owner_name_addhaar = aadhaarResponse?.dOEkyc?.name.toString()
                                }

                                eKYCGender = aadhaarResponse?.dOEkyc?.gender.toString().trim()
                                ePhoto = aadhaarResponse?.dOEkyc?.pht.toString().trim()

                                address = aadhaarResponse?.dOEkyc?.house.toString() + " " +
                                        aadhaarResponse?.dOEkyc?.street.toString() + " " +
                                        aadhaarResponse?.dOEkyc?.localityIfAny.toString() + " " +
                                        aadhaarResponse?.dOEkyc?.dist.toString() + " " +
                                        aadhaarResponse?.dOEkyc?.state.toString() + " " +
                                        aadhaarResponse?.dOEkyc?.pincode.toString()


                                when {
                                    sarthiSession.getCode() == MultiServiceConstants.ONE -> {
                                        serviceCode = 514
                                    }

                                    sarthiSession.getCode() == MultiServiceConstants.TWO -> {
                                        serviceCode = 513
                                    }

                                    sarthiSession.getCode() == MultiServiceConstants.THREE -> {
                                        serviceCode = 515
                                    }

                                    sarthiSession.getCode() == MultiServiceConstants.FOUR -> {
                                        serviceCode = 525
                                    }

                                    sarthiSession.getCode() == MultiServiceConstants.FIVE -> {
                                        serviceCode = 523
                                    }

                                    sarthiSession.getCode() == MultiServiceConstants.SIX -> {
                                        serviceCode = 516
                                    }

                                    else -> {
                                        serviceCode = sarthiSession.getCode().toInt()
                                    }
                                }

                                Log.d("files", "files")
                                mAadharViewModel.validateAdhar(

                                    binding.etOtp.text.toString().trim(),
                                    aadhaarResponse?.dOEkyc?.careOf.toString(),
                                    aadhaarResponse?.dOEkyc?.code.toString(),
                                    aadhaarResponse?.dOEkyc?.dist.toString(),
                                    aadhaarResponse?.dOEkyc?.dob.toString(),
                                    aadhaarResponse?.dOEkyc?.gender.toString(),
                                    aadhaarResponse?.dOEkyc?.house.toString(),
                                    aadhaarResponse?.dOEkyc?.landMark.toString(),
                                    aadhaarResponse?.dOEkyc?.localityIfAny.toString(),
                                    aadhaarResponse?.dOEkyc?.name.toString(),
                                    aadhaarResponse?.dOEkyc?.phone.toString(),
                                    aadhaarResponse?.dOEkyc?.pht.toString(),
                                    aadhaarResponse?.dOEkyc?.pincode.toString(),
                                    aadhaarResponse?.dOEkyc?.state.toString(),
                                    aadhaarResponse?.dOEkyc?.status.toString(),
                                    aadhaarResponse?.dOEkyc?.street.toString(),
                                    aadhaarResponse?.dOEkyc?.villageTownCity.toString(),
                                    aadhaarResponse?.dOEkyc?.xmlUID.toString(),

                                    llDetails.learningLicence.trim(),
                                    llDetails.FullName.trim(),
                                    formtDate(llDetails.DateOfBirth.trim())!!,
                                    llDetails.ApplicantAddress.swdFullName,
                                    serviceCode,
                                    "Y",
                                    txnNo!!,
                                    binding.etOtp.text.toString().trim(),
                                    llDetails.State.stCd
                                )

        //                        SaveKycReq.saveKycReqService(
        //                            this@SarthiProcessWithAdhar,
        //                            txnNo!!,
        //                            lastEndorseRtoCode,
        //                            txnNo!!,
        //                            "ekyc_R",
        //                            aadhaarResponse?.dOEkyc?.xmlUID.toString(),
        //                        200
        //                        )

                            } catch (e: Exception) {
                                pDialog.dismiss()
                                e.printStackTrace()
                            }

                        } else {
                            pDialog.dismiss()
                            if (!aadhaarResponse?.reason.isNullOrEmpty()) {
                                pop_up_msg(this, aadhaarResponse?.reason.toString())
                            } else {
                                pop_up_msg(
                                    this,
                                    langSession.getPrefsData(
                                        LanguageConstants.SERVICE_NOT_AVAIL,
                                        getString(R.string.unable_to_get_details)
                                    )
                                )
                            }
                        }
                    }
                }

                mAadharViewModel2.kyc_Error.observe(this) {
                    //Log.e("adhResp_kyc_req_err", it.toString())
                    pDialog.dismiss()
                }
        */

        /*
                mAadharViewModel.mSubmitAdharApi.observe(this) {
                    pDialog.dismiss()
                    try {
                        Log.e("adhResp_submit", it.toString())
                        if (it.statusCode.equals("EKYC001", true)) {
                            try {

                                eKYCId = it.ekycId.toString().trim()

                                if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                                    //serviceSelectionDialog()
                                } else {

                                    when {
                                        sarthiSession.getCode() == MultiServiceConstants.FSF -> {
                                            val intent = Intent(this, ChangeNameLL::class.java)
                                            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                                            intent.putExtra(
                                                MultiServiceConstants.Mobile_no,
                                                sessionManager.getMobileNo()
                                            )
                                            startActivity(intent)
                                            finish()
                                        }

                                        sarthiSession.getCode() == MultiServiceConstants.FZF -> {
                                            val intent = Intent(this, ChangeAddressLL::class.java)
                                            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                                            intent.putExtra(
                                                MultiServiceConstants.Mobile_no,
                                                sessionManager.getMobileNo()
                                            )
                                            startActivity(intent)
                                            startActivity(intent)
                                            finish()
                                        }

                                        sarthiSession.getCode() == MultiServiceConstants.FZT -> {
                                            val intent = Intent(this, DuplicateLL::class.java)
                                            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                                            intent.putExtra(
                                                MultiServiceConstants.Mobile_no,
                                                sessionManager.getMobileNo()
                                            )
                                            startActivity(intent)
                                            startActivity(intent)
                                            finish()
                                        }

                                        else -> {
                                        }
                                    }

                                    finish()
                                }
                            } catch (e: Exception) {
                                sarthiSession.saveKyc("NA", "N", "NA", "NA")
                            }
                        } else {
                            pop_up_msg(this, it.statusDesc)
                        }

                    } catch (e: Exception) {
                        sarthiSession.saveKyc("NA", "N", "NA", "NA")
                        pop_up_msg(
                            this,
                            langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                            )
                        )

                    }
                }

                mAadharViewModel.errorAdharApi.observe(this) {
                    pDialog.dismiss()
                    try {
                        Log.e("adhResp_submit_err", it.toString())
                        pop_up_msg(
                            this,
                            langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                            )
                        )

                    } catch (e: Exception) {
                    }

                }
        */

        dlServicesViewModel.getCustomStateVM(mContext, llDetails.State.stCd)

        dlServicesViewModel.mmState.observe(this, androidx.lifecycle.Observer {
            try {
                if (it.status_code.equals("00", ignoreCase = true)) {
                    allowAddrChangeAtDlservReqst = it.customSt[0].allowAddrChangeAtDlservReqst
                }
            } catch (e: Exception) {
            }
        })

        mView.ekycWrapperResponseSarathi.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            Log.d("adhar_resp", it.toString())
            try {
                if (it.apiMessage?.statusCode == 200) {

                    txnNo = it.data?.txNo.toString()


                    if (txnNo!!.length > 23 && txnNo!!.contains("T")) {

                        txnNo = txnNo!!.substring(0, 23)
                        txnNo = txnNo!!.replace("T", " ")

                        val formatter: SimpleDateFormat =
                            SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS")
                        val date = formatter.parse(txnNo) as Date
                        val output = date.time / 1000L
                        val str = java.lang.Long.toString(output)
                        val timestamp = str.toLong() * 1000

                        txnNo = timestamp.toString()

                        Log.e("time_Stamp_value", txnNo.toString())
                    }

                    var vahanSession = VahanSession(this)
                    vahanSession.saveAadhaarTraNo(it.data?.txNo.toString())
                    validate_otp(this, it.data?.lastFourMobileNumber.toString())
                } else {
                    pop_up_msg(this, it.apiMessage?.developerMessage.toString())
                }
            } catch (e: Exception) {
                pop_up_msg(
                    this,
                    MultiServiceConstants.unable
                )

            }
        })

        mView.ekycWrapperResponseErrorSarathi.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            pop_up_msg(
                this,
                MultiServiceConstants.unable
            )
        })
        /*

                mView.ekycVerifyResSarathi.observe(this, androidx.lifecycle.Observer {

                    try {
                        if (it != null) {
                            val aadhaarResponse = it.data?.dOAadhaarResponse
                            if (!aadhaarResponse?.status.toString().isNullOrEmpty() &&
                                aadhaarResponse?.status.toString().equals("Y", true)
                            ) {
                                try {
                                    var vahanSession = VahanSession(this)
                                    vahanSession.saveAadhaarTraNo(txnNo!!)

                                    if (!aadhaarResponse?.dOEkyc?.name.toString().isNullOrEmpty()) {
                                        owner_name_addhaar = aadhaarResponse?.dOEkyc?.name.toString()
                                    }

                                    if (!aadhaarResponse?.dOEkyc?.gender.toString().isNullOrEmpty()) {
                                        eKYCGender = aadhaarResponse?.dOEkyc?.gender.toString()
                                    }

                                    address = aadhaarResponse?.dOEkyc?.house.toString() + " " +
                                            aadhaarResponse?.dOEkyc?.street.toString() + " " +
                                            aadhaarResponse?.dOEkyc?.localityIfAny.toString() + " " +
                                            aadhaarResponse?.dOEkyc?.dist.toString() + " " +
                                            aadhaarResponse?.dOEkyc?.state.toString() + " " +
                                            aadhaarResponse?.dOEkyc?.pincode.toString()



                                    mAadharViewModel.validateAdhar(

                                        binding.etOtp.text.toString().trim(),
                                        aadhaarResponse?.dOEkyc?.careOf.toString(),
                                        aadhaarResponse?.dOEkyc?.code.toString(),
                                        aadhaarResponse?.dOEkyc?.dist.toString(),
                                        aadhaarResponse?.dOEkyc?.dob.toString(),
                                        aadhaarResponse?.dOEkyc?.gender.toString(),
                                        aadhaarResponse?.dOEkyc?.house.toString(),
                                        aadhaarResponse?.dOEkyc?.landMark.toString(),
                                        aadhaarResponse?.dOEkyc?.localityIfAny.toString(),
                                        aadhaarResponse?.dOEkyc?.name.toString(),
                                        aadhaarResponse?.dOEkyc?.phone.toString(),
                                        "NA",
                                        //aadhaarResponse?.dOEkyc?.pht.toString(),
                                        aadhaarResponse?.dOEkyc?.pincode.toString(),
                                        aadhaarResponse?.dOEkyc?.state.toString(),
                                        aadhaarResponse?.dOEkyc?.status.toString(),
                                        aadhaarResponse?.dOEkyc?.street.toString(),
                                        aadhaarResponse?.dOEkyc?.villageTownCity.toString(),
                                        aadhaarResponse?.dOEkyc?.xmlUID.toString(),

                                        llDetails.learningLicence.trim(),
                                        llDetails.FullName.trim(),
                                        formtDate(llDetails.DateOfBirth.trim())!!,
                                        llDetails.ApplicantAddress.swdFullName,
                                        serviceCode,
                                        "Y",
                                        txnNo!!,
                                        binding.etOtp.text.toString().trim(),
                                        llDetails.State.stCd
                                    )


                                } catch (e: Exception) {
                                    pDialog.dismiss()
                                    e.printStackTrace()
                                }

                            } else {
                                pDialog.dismiss()
                                if (!aadhaarResponse?.reason.isNullOrEmpty()) {
                                    pop_up_msg(this, aadhaarResponse?.reason.toString())
                                } else {
                                    pop_up_msg(
                                        this,
                                        "Unable to verify the request, Please try after some time"
                                    )
                                }
                            }
                        }
                    } catch (e: Exception) {

                    }

                })

                mView.ekycVerifyResErrorSarathi.observe(this, androidx.lifecycle.Observer {
                    pDialog.dismiss()
                })

        */
        // new API changes
        /*
                mAadharViewModel2.token.observe(this) {

                    try {
                        if (it.status.equals("Success", true)) {
                            tokenAdhar = it.authorization
                            traceId = it.traceId
                            tokenService = it.serviceId
                        }
                    } catch (e: Exception) {
                    }
                }
        */

        // new API changes
        mAadharViewModel2.getOtp.observe(this) {
            pDialog.cancel()
            try {
                if (it.status.equals("Success", true)) {
                    txnNo = it.txnNo.trim()
                    eKYCId = it.ekyid.toString().trim()
                    validate_otp(this, it.dOAuthOTP.last_four_mobile)
                } else {
                    pop_up_msg(this, "Unable to process the request, Please try after some time")
                }
            } catch (e: Exception) {
                pop_up_msg(this, "Unable to process the request, Please try after some time")
            }
        }

        // new API changes
        mAadharViewModel2.getOtpError.observe(this) {
            pDialog.cancel()
            pop_up_msg(this, "Unable to process the request, Please try after some time")
        }

        // new API changes
        mAadharViewModel2.userDetails.observe(this) {
            try {
                Log.d("userDetails_api", it.toString())

                if (it.status.equals("Y", true)) {

                    val aadhaarResponse = it.dOEkyc
                    adharData = aadhaarResponse


                    val careOf = (it.dOEkyc.careOf as? String)?.trim() ?: ""
                    var house = (it.dOEkyc.house as? String)?.trim() ?: ""
                    var landMark = (it.dOEkyc.landMark as? String)?.trim() ?: ""
                    var localityIfAny = (it.dOEkyc.localityIfAny as? String)?.trim() ?: ""
                    var name = (it.dOEkyc.name as? String)?.trim() ?: ""
                    var phone = it.dOEkyc.phone?.toString()?.trim() ?: ""
                    var ePhoto = (it.dOEkyc.pht as? String)?.trim() ?: ""
                    var pincode = (it.dOEkyc.pincode as? String)?.trim() ?: ""
                    var state = (it.dOEkyc.state as? String)?.trim() ?: ""
                    var street = (it.dOEkyc.street as? String)?.trim() ?: ""
                    var status = (it.dOEkyc.status as? String)?.trim() ?: ""
                    var villageTownCity = (it.dOEkyc.villageTownCity as? String)?.trim() ?: ""
                    var xmlUID = (it.dOEkyc.xmlUID as? String)?.trim() ?: ""
                    var dist = (it.dOEkyc.dist as? String)?.trim() ?: ""
                    var dob = (it.dOEkyc.dob as? String)?.trim() ?: ""
                    var gender = (it.dOEkyc.gender as? String)?.trim() ?: ""
                    var code = (it.dOEkyc.code as? String)?.trim() ?: ""

                    if (it.dOEkyc.gender != null && it.dOEkyc.gender.equals("M", true)) {
                        eKYCGender = "M"
                    }

                    if (eKYCGender == "M".trim()) {
                        sarthiSession.saveKyc(eKYCId, "Y", "1", ePhoto)
                    } else {
                        sarthiSession.saveKyc(eKYCId, "Y", "2", ePhoto)
                    }

                    when {
                        sarthiSession.getCode() == "1" -> {
                            serviceCode = 514
                        }

                        sarthiSession.getCode() == "2" -> {
                            serviceCode = 513
                        }

                        sarthiSession.getCode() == "3" -> {
                            serviceCode = 515
                        }

                        sarthiSession.getCode() == "4" -> {
                            serviceCode = 525
                        }

                        sarthiSession.getCode() == "5" -> {
                            serviceCode = 523
                        }

                        sarthiSession.getCode() == "6" -> {
                            serviceCode = 516
                        }

                        else -> {
                            serviceCode = sarthiSession.getCode().toInt()
                        }
                    }


                    if(Contstant.Nexgendebug){
                        proceedFunction()
                    }else{
                        mAadharViewModel.validateAdharNew(
                            binding.etOtp.text.toString().trim(),
                            careOf,
                            code,
                            dist,
                            dob,
                            gender,
                            house,
                            landMark,
                            localityIfAny,
                            name,
                            phone,
                            ePhoto,
                            pincode,
                            state,
                            status,
                            street,
                            villageTownCity,
                            xmlUID,
                            llDetails.learningLicence.trim(),
                            llDetails.FullName.trim(),
                            formtDate(llDetails.DateOfBirth.trim())!!,
                            llDetails.ApplicantAddress.swdFullName,
                            serviceCode,
                            "Y",
                            txnNo!!,
                            binding.etOtp.text.toString().trim(),
                            llDetails.State.stCd
                        )

                    }
                } else {
                    pDialog.dismiss()
                    pop_up_msg(
                        this@LlAdharOtp,
                        "Unable to proceed your request, Please try after some time"
                    )
                }

            } catch (e: Exception) {
                pDialog.dismiss()
                pop_up_msg(
                    this@LlAdharOtp,
                    "Unable to proceed your request, Please try after some time"
                )
            }
        }

        // new API changes
        mAadharViewModel2.mUserDetails.observe(this) {
            pDialog.dismiss()
            pop_up_msg(
                this@LlAdharOtp,
                "Unable to proceed your request, Please try after some time"
            )
        }

        mAadharViewModel.mSubmitNewAdharApi.observe(this) {
            pDialog.dismiss()
            try {
                Log.e("validateAdharNew", it.toString())
                if (it.statusCode.equals("EKYC001", true)) {
                    proceedFunction()
                } else {
                    pop_up_msg(this, it.statusDesc)
                }

            } catch (e: Exception) {
                sarthiSession.saveKyc("NA", "N", "NA", "NA")
                pop_up_msg(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }
    }

    private fun proceedFunction() {

        if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
        } else {
            when {
                sarthiSession.getCode() == MultiServiceConstants.FSF -> {
                    val intent = Intent(this, ChangeNameLL::class.java)
                    intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                    intent.putExtra(MultiServiceConstants.Mobile_no, sessionManager.getMobileNo())
                    startActivity(intent)
                    finish()
                }

                sarthiSession.getCode() == MultiServiceConstants.FZF -> {
                    val intent = Intent(this, ChangeAddressLL::class.java)
                    intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                    intent.putExtra(MultiServiceConstants.Mobile_no, sessionManager.getMobileNo())
                    startActivity(intent)
                    finish()
                }

                sarthiSession.getCode() == MultiServiceConstants.FZT -> {
                    val intent = Intent(this, DuplicateLL::class.java)
                    intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                    intent.putExtra(MultiServiceConstants.Mobile_no, sessionManager.getMobileNo())
                    startActivity(intent)
                    finish()
                }

                else -> {
                }
            }
            finish()
        }
    }


    private fun clickListner() {

        binding.txtReset.setOnClickListener {
            binding.etOtp.text.clear()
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
                pDialog.show()

                val rnd = Random()
                val number: Int = rnd.nextInt(9999999999.toInt())

                /*
                                mView.otpGenerateRequestSarathi(
                                    sarthiSession.getStateCode(),
                                    binding.etOtp.text.toString(),
                                    dlNo!!, type, serviceCode.toString()
                                )
                */

                // new API changes
                nk = SarathiAdhrToken.generateToken(this@LlAdharOtp)!!
                mAadharViewModel2.newRepo(
                    encryptAadhaar(binding.etOtp.text.toString().trim()),
                    LanguageConstants.adharKey,
                    nk,
//                    traceId,
//                    tokenService,
//                    tokenAdhar,
                    number.toString(),
                    sarthiSession.getStateCode(),
                    sarthiSession.getCode()
                )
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

            val clNumber = binding.etOtp.text.toString().trim().toByteArray(charset("UTF-8"))
            val aadharBase64 =
                android.util.Base64.encodeToString(clNumber, android.util.Base64.DEFAULT)

            val rnd = SecureRandom()
            val number: Int = rnd.nextInt(9999999999.toInt())

            // new API changes
            nk = SarathiAdhrToken.generateToken(this@LlAdharOtp)!!
            mAadharViewModel2.newRepo(
                encryptAadhaar(binding.etOtp.text.toString().trim()),
                LanguageConstants.adharKey,
                nk,
//                traceId,
//                tokenService,
//                tokenAdhar,
                number.toString(),
                sarthiSession.getStateCode(),
                sarthiSession.getCode()
            )

            /*
                        mAadharViewModel2.doAadhaarRequest(
                            aadharBase64,
                            false,
                            false,
                            false,
                            true,
                            number.toString(),
                            "",
                            "",
                            false
                        )
            */


        }

        submitOtp.setOnClickListener {
            val otp = enterOtp.text.toString()

            when {
                otp.isEmpty() -> {

                    Toast.makeText(
                        this,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_OTP, getString(R.string.pls_enter_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()

                }

                otp.length < 6 -> {
                    Toast.makeText(
                        this,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_VAL_OTP,
                            getString(R.string.pls_enter_valid_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()

                }

                else -> {

                    pDialog.show()

                    // new API changes
                    mAadharViewModel2.userDetails(
                        encryptAadhaar(binding.etOtp.text.toString().trim()),
                        LanguageConstants.adharKey,
//                        traceId,
//                        tokenService,
//                        tokenAdhar,
                        enterOtp.text.toString(),
                        txnNo.toString(),
                        nk,
                        sarthiSession.getStateCode(),
                        sarthiSession.getCode(), eKYCId
                    )
                }
            }

            txt_reset.setOnClickListener {
                enterOtp.setText("")
            }

            ok_button.setOnClickListener {
                d.dismiss()
            }
        }
        d.show()
    }

    fun formtDate(fdate: String?): String? {
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat("yyyy-MM-dd")
        val d = SimpleDateFormat("dd-MMM-yyyy")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }

    @Throws(Exception::class)
    fun encryptAadhaar(aadhaarNumber: String): String {
        val keyBytes = Base64.getDecoder().decode("mUI66/XQZ0KfpKwbfh3/LYcFTM1nnHl8kV0+PkD40fw=")
        val key = SecretKeySpec(keyBytes, "AES")

        val iv = ByteArray(16)
        SecureRandom().nextBytes(iv)

        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        val gcmSpec = GCMParameterSpec(128, iv)
        cipher.init(Cipher.ENCRYPT_MODE, key, gcmSpec)

        val plaintext = aadhaarNumber.toByteArray(Charsets.UTF_8)
        val cipherText = cipher.doFinal(plaintext)

        val encryptedData = ByteArray(iv.size + cipherText.size)
        System.arraycopy(iv, 0, encryptedData, 0, iv.size)
        System.arraycopy(cipherText, 0, encryptedData, iv.size, cipherText.size)

        return Base64.getEncoder().encodeToString(encryptedData)
    }
}