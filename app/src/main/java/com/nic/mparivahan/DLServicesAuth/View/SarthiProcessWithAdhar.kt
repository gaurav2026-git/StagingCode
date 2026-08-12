package com.nic.mparivahan.DLServicesAuth.View

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.preference.PreferenceManager
import android.text.Html
import android.text.InputFilter
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.webkit.WebView
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.Nexgendebug
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormElRepo
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormEligFactory
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormEligVM
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FromEligCheck
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.SarathiAdhrToken
import com.nic.mparivahan.DLServicesAuth.SarathiAdhrToken.Companion.encryptAadhaar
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
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.CombineReq
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants.Companion.DL_RENEWAL_EXPIRED
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Sarathi.ChangePhotoSignature.PhotoSign
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.VahanEkyc.AadarkycVerify
import com.nic.mparivahan.VahanEkyc.EkYCService
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.Welcome.NapixService
import com.nic.mparivahan.Welcome.Repository.NapixRepoitory
import com.nic.mparivahan.Welcome.ViewModel.NapixViewModel
import com.nic.mparivahan.Welcome.ViewModel.NapixViewModelFactory
import com.nic.mparivahan.databinding.SarthiAdharLayoutBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.ui.changeName.ChangeOfName
import com.nic.mparivahan.dlservices.ui.coa.ChangeOfAddressActivity
import com.nic.mparivahan.dlservices.ui.dlextract.DLExtractActivity
import com.nic.mparivahan.dlservices.ui.dobChange.DobChangeActivity
import com.nic.mparivahan.dlservices.ui.dublicatedl.DLDuplicateActivity
import com.nic.mparivahan.dlservices.ui.hillService.HillReligion
import com.nic.mparivahan.dlservices.ui.idp.DLIdpActivity
import com.nic.mparivahan.dlservices.ui.renewalofdl.RenewalOfDLActivity
import com.nic.mparivahan.dlservices.ui.replacementdl.DLReplecementActivity
import com.nic.mparivahan.dlservices.utilities.CHANGE_PHOTO_SIGNATURE
import com.nic.mparivahan.dlservices.utilities.DOB_CHANGE_DL
import com.nic.mparivahan.dlservices.utilities.DOB_CHANGE_Name
import com.nic.mparivahan.dlservices.utilities.HILL_REGION_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_ABS_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_CHANGE_OF_ADDRESS_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_DUBLICATE_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_IDP_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_RENEWAL_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_REPLACE_OF_DL
import com.nic.mparivahan.dlservices.widget.CustomWegetLayout
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Random

class SarthiProcessWithAdhar : BaseActivity() {

    lateinit var binding: SarthiAdharLayoutBinding
    lateinit var sarthiSession: SarthiSession
    lateinit var sessionManager: UserSessionManager
    lateinit var langSession: LanguageKeySession

    var bioRecGenesis: String = ""
    var lastEndorseRtoCode: String = ""
    var lastEndorseStateCode: String = ""
    var lastEndorsedState: String = ""
    var lastEndorsedRTO: String = ""
    var state_value: String = ""
    var dlNo: String? = null
    var dob: String? = null
    var txnNo: String? = null
    var owner_name_addhaar: String = MultiServiceConstants.NA
    var address: String = MultiServiceConstants.NA


    lateinit var dlDetails: DldetobjX
    var whatServiceRequired: HashMap<String?, String?> = HashMap()

    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var mView: SarthiEkycViewModel
    lateinit var retrofitService_one: EkYCService

    lateinit var mAadharViewModel: AdharViewModel
    lateinit var mAadharViewModel2: AdhrViewModel

    lateinit var mAadharInterface: AadharInterface
    lateinit var mAadharInterface2: AdrInterface

    var allowAddrChangeAtDlservReqst: String = MultiServiceConstants.allowAddrChange

    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var retrofitService: DlServiceInt

    var type = MultiServiceConstants.A

    var eKYCId = MultiServiceConstants.NA
    var ePhoto = MultiServiceConstants.NA
    var eKYCGender: String = MultiServiceConstants.NA

    var serviceCode = 0
    lateinit var retrofitServiceVahan: VahanProService
    lateinit var viewModelv1: VahanProViewModle
    var dOAuthOTP: AadarkycVerify.dOEkyc? = null

    // Multi service changes
    lateinit var multiList: ArrayList<String>
    lateinit var multiListName: ArrayList<String>
    lateinit var multiListCode: ArrayList<String>
    var serviceSelect = ""
    var COA = false
    lateinit var mFormEligVM: FormEligVM
    lateinit var mFormsInterface: FromEligCheck
    lateinit var Proceed: CustomWegetLayout
    var multiCheck = MultiServiceConstants.valid
    var flag = ""
    lateinit var listHeaderSteps: ArrayList<String>

    // List changes
    //lateinit var enabledServiceList: ArrayList<Enabledservice>

    lateinit var eService: ArrayList<String>
    lateinit var finalList: ArrayList<String>

    lateinit var aadhaarData: Aadarkyc.DOEkyc

    // new API changes
    private var tokenAdhar: String = ""
    private var traceId: String = ""
    private var tokenService: String = ""
    private var nk: String = ""
    private lateinit var adharData: DOEkycX

    lateinit var napixViewModel: NapixViewModel
    private val napixService = NapixService.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.sarthi_adhar_layout)
        binding = SarthiAdharLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sarthiSession = SarthiSession(this)

        // Multi Service Changes
        multiListName = ArrayList<String>()
        listHeaderSteps = ArrayList<String>()
        multiListCode = ArrayList<String>()

        mFormsInterface = FromEligCheck.instServiceCheck(this@SarthiProcessWithAdhar)

        mFormEligVM = ViewModelProvider(
            this,
            FormEligFactory(FormElRepo(mFormsInterface))
        ).get(FormEligVM::class.java)

        /*
                mNewServiceInterface = NewServiceInterface.getInstance(this@SarthiProcessWithAdhar)

                mNewServModel = ViewModelProvider(
                    this,
                    NewServFactory(NewServRepo(mNewServiceInterface))
                )[NewServModel::class.java]
        */

        initFun()
        clickListner()
        observerValues()

        binding.mvvmId.mvvmBack.setOnClickListener {
            finish()
        }

        binding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        binding.adharRadio.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                binding.vidRadio.isChecked = false
                binding.adharRadio.isChecked = true
                binding.etOtp.hint = "Enter Aadhaar Number"
                binding.etOtp.filters = arrayOf(InputFilter.LengthFilter(12))

                val first = "I have read and agree to "
                val next =
                    "<font color=\"#008ed8\"><b><u>Aadhaar based e-KYC consent</u></b></font>"
                binding.adharTerm.text = Html.fromHtml(first + next)
                type = "A"
            }
        }

        binding.vidRadio.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                binding.adharRadio.isChecked = false
                binding.vidRadio.isChecked = true
                binding.etOtp.hint = "Enter VID Number"
                binding.etOtp.filters = arrayOf(InputFilter.LengthFilter(16))
                val first = "I have read and agree to "
                val next = "<font color=\"#008ed8\"><b><u>VID based e-KYC consent</u></b></font>"
                binding.adharTerm.text = Html.fromHtml(first + next)

                type = "V"
            }
        }

        binding.adharTerm.setOnClickListener {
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
                title.text = langSession.getPrefsData(
                    LanguageConstants.vid_based_consent,
                    MultiServiceConstants.vid_based_consent
                )
            } else {
                title.text = langSession.getPrefsData(
                    LanguageConstants.aadhar_based_consent,
                    MultiServiceConstants.aadhar_based_consent
                )
            }
            cancelIv.setOnClickListener {
                dialog.dismiss()
            }
            val aboutUsUrl: String =
                NapixCons.getNapixPages() + langSession.getlangCode().toString() +
                        MultiServiceConstants.mparivahan_info
            termConditionWv.loadUrl(
                aboutUsUrl
            )
            termConditionWv.clearCache(true)
            dialog.show()
        }

        if (sarthiSession.getCode() == "950") {
            binding.multiHead.serviceLabel.text = langSession.getPrefsData(
                LanguageConstants.dl_services,
                getString(R.string.dl_services)
            )!!
            binding.multiHead.plusIcons.visibility = View.GONE
            binding.multiHead.serviceLabel.paintFlags = binding.multiHead.serviceLabel.paintFlags or
                    Paint.UNDERLINE_TEXT_FLAG
        } else {
            binding.multiHead.serviceLabel.text = sarthiSession.getName()
            binding.multiHead.plusIcons.visibility = View.GONE
        }

        binding.multiHead.serviceLabel.setOnClickListener {

            if (sarthiSession.getCode() == "950") {
                try {
                    val d = Dialog(this)
                    d.setContentView(R.layout.layout_multi)
                    d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


                    val service_label_cross: ImageView = d.findViewById(R.id.service_label_cross)
                    val pop_up_close: TextView = d.findViewById(R.id.pop_up_close)
                    val service_label_list: TextView = d.findViewById(R.id.service_label_list)
                    val service_label_list_serial: TextView =
                        d.findViewById(R.id.service_label_list_serial)

                    val dl_services: TextView = d.findViewById(R.id.dl_services)

                    pop_up_close.text = langSession.getPrefsData(
                        LanguageConstants.BTN_OK, "OK"
                    )

                    dl_services.text = langSession.getPrefsData(
                        LanguageConstants.TITLE_DL_SERVICES, "Driving Licence Services"
                    )

                    service_label_cross.setOnClickListener {
                        d.dismiss()
                    }

                    service_label_list_serial.setText(R.string.multi_string_serial)

                    var str = langSession.getPrefsData(

                        LanguageConstants.CHECK_DL_SERV_DUPL_DL,
                        MultiServiceConstants.DL_DUPLICATE_NEW
                    ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                            ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                                MultiServiceConstants.DL_REPLACEMENT_NEW
                            ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.hill_region_title,
                                MultiServiceConstants.DL_HILL_REGION_NEW
                            ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.change_name_dl,
                                MultiServiceConstants.DL_CHANGE_NAME_NEW
                            ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.change_birth_dl,
                                MultiServiceConstants.DL_CHANGE_DOB_NEW
                            ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_INTERNATIONAL_DRIV_PERMIT,
                                MultiServiceConstants.DL_IDP_NEW
                            )

                    //service_label_list.setText(R.string.multi_string)
                    service_label_list.text = str
                    pop_up_close.setOnClickListener {
                        d.dismiss()
                    }

                    val window: Window = d.window!!
                    window.setGravity(Gravity.TOP)

                    window.setLayout(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    )
                    d.show()

                } catch (e: Exception) {
                }
            }
        }

        binding.showmpin.setOnClickListener {
            if (binding.etOtp.transformationMethod.equals(PasswordTransformationMethod.getInstance())) {
                binding.showmpin.setImageResource(R.drawable.pass_visible)
                binding.etOtp.transformationMethod = HideReturnsTransformationMethod.getInstance()
            } else {
                binding.showmpin.setImageResource(R.drawable.mvvm_visibility)
                binding.etOtp.transformationMethod = PasswordTransformationMethod.getInstance()
            }
        }

        napixViewModel = ViewModelProvider(
            this,
            NapixViewModelFactory(NapixRepoitory(napixService))
        )[NapixViewModel::class.java]
        napixViewModel.getNapixSarathi()

        napixViewModel.getTokenLiveData.observe(this, Observer {
            try {
                LanguageConstants.sarathi_aadhar_token = it.access_token
            } catch (e: Exception) {
            }
        })
    }

    //Multi Service Change
    override fun onResume() {
        super.onResume()

        val appSharedPrefs = PreferenceManager.getDefaultSharedPreferences(this.applicationContext)
        val gson = Gson()
        val json = appSharedPrefs.getString("MultiService", "")
        val getObj = gson.fromJson(json, CombineReq::class.java)

        var obj = CombineReq()

        val prefsEditor = appSharedPrefs.edit()
        val savejson = gson.toJson(obj)
        prefsEditor.putString("MultiService", savejson)
        prefsEditor.commit()

        val preferences = getSharedPreferences("MultiService", MODE_PRIVATE)
        val editor = preferences.edit()
        editor.clear()
        editor.apply()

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
                                    !aadhaarResponse.dOAuthOTP?.last_four_mobile.isNullOrEmpty() &&
                                    aadhaarResponse.dOAuthOTP?.status.equals(
                                        "success",
                                        true
                                    )
                                ) {
                                    Log.e("CCTVlOGE", "2")

                                    if (aadhaarResponse.dOAuthOTP?.last_four_mobile?.length == 4) {

                                        txnNo = aadhaarResponse.txnNo.toString()
                                        Log.d("txnNo", txnNo!!)

                                        validate_otp(
                                            this,
                                            aadhaarResponse.dOAuthOTP?.last_four_mobile.toString()
                                        )

        //                                SaveOtpReq.saveOtpReqService(
        //                                    this@SarthiProcessWithAdhar,
        //                                    txnNo!!, lastEndorseRtoCode.trim(), txnNo!!, 200
        //                                )
                                    }

                                } else {
                                    Log.e("CCTVlOGE", "3")

                                    if (!aadhaarResponse?.reason.isNullOrEmpty()) {
                                        Log.v("reason fail", aadhaarResponse?.reason.toString())
                                        if (aadhaarResponse?.reason.toString()
                                                .equals("Invalid Auth Xml Format.", true)
                                        ) {
                                            pop_up_msg(this, "Invalid Aadhaar No.\nPlease try again")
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

        //                            SaveOtpRes.saveOtpResService(
        //                                this@SarthiProcessWithAdhar,
        //                                txnNo!!, lastEndorseRtoCode.trim(), txnNo!!, "otp_Fail", 200
        //                            )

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

                                Log.d("files", "files")
                                */
        /*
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

                                                            dlNo!!, dlDetails.bioObj.bioFullName,
                                                            formtDate(dlDetails.bioObj.bioDob)!!, dlDetails.bioObj.bioSwdFullName,
                                                            serviceCode, "Y", txnNo!!, binding.etOtp.text.toString().trim(),
                                                            lastEndorseStateCode
                                                        )

                                                        aadhaarData = aadhaarResponse!!.dOEkyc!!

                                //                        SaveKycReq.saveKycReqService(
                                //                            this@SarthiProcessWithAdhar,
                                //                            txnNo!!,
                                //                            lastEndorseRtoCode,
                                //                            txnNo!!,
                                //                            "ekyc_R",
                                //                            aadhaarResponse?.dOEkyc?.xmlUID.toString(),
                                //                        200
                                //                        )
                                *//*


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

                                if (sarthiSession.getCode() == "950") {
                                    serviceSelectionDialog()
                                } else {
                                    if (whatServiceRequired["537"].equals(DL_RENEWAL_EXPIRED)) {

                                        if (eKYCGender == "M".trim()) {
                                            sarthiSession.saveKyc(eKYCId, "Y", "1", ePhoto)
                                        } else {
                                            sarthiSession.saveKyc(eKYCId, "Y", "2", ePhoto)
                                        }


                                        intent = Intent(this, RenewalOfDLActivity::class.java)

                                        intent.putExtra("DL", dlNo)
                                        intent.putExtra("dob", dob)
                                        intent.putExtra("DLDetails", dlDetails)
                                        intent.putExtra("Mobile_no", sessionManager.getMobileNo())
                                        intent.putExtra("lastEndorsedRTO", lastEndorsedRTO)
                                        intent.putExtra("lastEndorsedState", lastEndorsedState)
                                        intent.putExtra("lastEndorsedRTOCode", lastEndorseRtoCode)
                                        intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)
                                        intent.putExtra("whatServiceRequired", whatServiceRequired)
                                        intent.putExtra("state_value", "same")
                                        intent.putExtra("purCode", "537")
                                        intent.putExtra("bioRecGenesis", "S")
                                        intent.putExtra("allowAddrChangeAtDlservReqst", "N")

                                        intent.putExtra("eKYCId", eKYCId)
                                        intent.putExtra("eKYCOpted", "Y")
                                        intent.putExtra("eKYCGender", eKYCGender)
                                        intent.putExtra("eKYCapplicantPhoto", ePhoto)

                                        startActivity(intent)

                                        finish()

                                    } else if (whatServiceRequired["526"].equals(DOB_CHANGE_Name)) {

                                        intent = Intent(this, ChangeOfName::class.java)
                                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "526")
                                        finish()

                                    } else if (whatServiceRequired["548"].equals(DOB_CHANGE_DL)) {

                                        intent = Intent(this, DobChangeActivity::class.java)
                                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "548")
                                        finish()


                                    } else if (whatServiceRequired["524"].equals(HILL_REGION_DL)) {

                                        intent = Intent(this, HillReligion::class.java)
                                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "524")
                                        finish()


                                    } else if (whatServiceRequired["514"].equals(SERVICE_RENEWAL_OF_DL)) {

                                        if (state_value.equals("same", true)) {

                                            if (bioRecGenesis.equals(
                                                    "S",
                                                    true
                                                ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                            ) {
                                                intent = Intent(this, ChangeOfAddressActivity::class.java)
                                                intentVal(intent, lastEndorsedRTO, lastEndorsedState, "514")
                                                finish()
                                            } else {
                                                intent = Intent(this, RenewalOfDLActivity::class.java)
                                                intentVal(intent, lastEndorsedRTO, lastEndorsedState, "514")
                                                finish()
                                            }
                                        } else {
                                            intent = Intent(this, ChangeOfAddressActivity::class.java)
                                            intentVal(intent, lastEndorsedRTO, lastEndorsedState, "514")
                                            finish()
                                        }
                                    } else if (whatServiceRequired["515"].equals(
                                            SERVICE_CHANGE_OF_ADDRESS_DL
                                        )
                                    ) {

                                        intent = Intent(this, ChangeOfAddressActivity::class.java)
                                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "515")
                                        finish()

                                    } else if (whatServiceRequired["513"].equals(SERVICE_DUBLICATE_OF_DL)) {

                                        if (state_value.equals("same", true)) {

                                            if (bioRecGenesis.equals(
                                                    "S",
                                                    true
                                                ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                            ) {
                                                intent = Intent(this, ChangeOfAddressActivity::class.java)
                                                intentVal(intent, lastEndorsedRTO, lastEndorsedState, "513")
                                                finish()
                                            } else {
                                                intent = Intent(this, DLDuplicateActivity::class.java)
                                                intentVal(intent, lastEndorsedRTO, lastEndorsedState, "513")
                                                finish()
                                            }

                                        } else {
                                            intent = Intent(this, ChangeOfAddressActivity::class.java)
                                            intentVal(intent, lastEndorsedRTO, lastEndorsedState, "513")
                                            finish()

                                        }
                                    } else if (whatServiceRequired["516"].equals(SERVICE_REPLACE_OF_DL)) {

                                        if (state_value.equals("same", true)) {

                                            if (bioRecGenesis.equals(
                                                    "S",
                                                    true
                                                ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                            ) {
                                                intent = Intent(this, ChangeOfAddressActivity::class.java)
                                                intentVal(intent, lastEndorsedRTO, lastEndorsedState, "516")
                                                finish()
                                            } else {
                                                intent = Intent(this, DLReplecementActivity::class.java)
                                                intentVal(intent, lastEndorsedRTO, lastEndorsedState, "516")
                                                finish()
                                            }
                                        } else {
                                            intent = Intent(this, ChangeOfAddressActivity::class.java)
                                            intentVal(intent, lastEndorsedRTO, lastEndorsedState, "516")
                                            finish()
                                        }
                                    } else if (whatServiceRequired["523"].equals(SERVICE_ABS_OF_DL)) {

                                        if (bioRecGenesis.equals(
                                                "S",
                                                true
                                            ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                        ) {
                                            intent = Intent(this, ChangeOfAddressActivity::class.java)
                                            intentVal(intent, lastEndorsedRTO, lastEndorsedState, "523")
                                            finish()
                                        } else {
                                            intent = Intent(this, DLExtractActivity::class.java)
                                            intentVal(intent, lastEndorsedRTO, lastEndorsedState, "523")
                                            finish()
                                        }
                                    } else if (whatServiceRequired["525"].equals(SERVICE_IDP_OF_DL)) {

                                        if (bioRecGenesis.equals(
                                                "S",
                                                true
                                            ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                        ) {
                                            intent = Intent(this, ChangeOfAddressActivity::class.java)
                                            intentVal(intent, lastEndorsedRTO, lastEndorsedState, "525")
                                            finish()
                                        } else {
                                            intent = Intent(this, DLIdpActivity::class.java)
                                            intentVal(intent, lastEndorsedRTO, lastEndorsedState, "525")
                                            finish()
                                        }
                                    } else {
                                        showSnackBar(
                                            langSession.getPrefsData(
                                                LanguageConstants.SERVICE_NOT_AVAIL,
                                                getString(R.string.unable_to_get_details)
                                            ), binding.root
                                        )
                                    }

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

        dlServicesViewModel.getCustomStateVM(this@SarthiProcessWithAdhar, lastEndorseStateCode)

        dlServicesViewModel.mmState.observe(this, Observer {
            try {
                if (it.status_code.equals("00", ignoreCase = true)) {
                    allowAddrChangeAtDlservReqst = it.customSt[0].allowAddrChangeAtDlservReqst
                }
            } catch (e: Exception) {
            }
        })

        mView.ekycWrapperResponseSarathi.observe(this, Observer {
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
                    "Unable to process the request, Please try after some time"
                )

            }
        })

        mView.ekycWrapperResponseErrorSarathi.observe(this, Observer {
            pDialog.dismiss()
            pop_up_msg(
                this,
                "Unable to process the request, Please try after some time"
            )
        })

        mView.ekycVerifyResSarathi.observe(this, Observer {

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

                            /*
                                                        try {
                                                            if (whatServiceRequired["537"].equals(RE_VALIDATION_OF_DL)) {

                                                                intent = Intent(this, RenewalOfDLActivity::class.java)

                                                                intent.putExtra("DL", dlNo)
                                                                intent.putExtra("dob", dob)
                                                                intent.putExtra("DLDetails", dlDetails)
                                                                intent.putExtra("Mobile_no", mobNo)
                                                                intent.putExtra("lastEndorsedRTO", lastEndorsedRTO)
                                                                intent.putExtra("lastEndorsedState", lastEndorsedState)
                                                                intent.putExtra("lastEndorsedRTOCode", lastEndorseRtoCode)
                                                                intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)
                                                                intent.putExtra("whatServiceRequired", whatServiceRequired)
                                                                intent.putExtra("state_value", "same")
                                                                intent.putExtra("purCode", "537")
                                                                intent.putExtra("bioRecGenesis", "S")
                                                                intent.putExtra("allowAddrChangeAtDlservReqst", "N")

                                                                startActivity(intent)

                                                                finish()

                                                            } else if (whatServiceRequired["526"].equals(DOB_CHANGE_Name)) {

                                                                intent = Intent(this, ChangeOfName::class.java)
                                                                intentVal(intent, lastEndorsedRTO, lastEndorsedState, "526")
                                                                finish()

                                                            } else if (whatServiceRequired["548"].equals(DOB_CHANGE_DL)) {

                                                                intent = Intent(this, DobChangeActivity::class.java)
                                                                intentVal(intent, lastEndorsedRTO, lastEndorsedState, "548")
                                                                finish()


                                                            } else if (whatServiceRequired["524"].equals(HILL_REGION_DL)) {

                                                                intent = Intent(this, HillReligion::class.java)
                                                                intentVal(intent, lastEndorsedRTO, lastEndorsedState, "524")
                                                                finish()


                                                            } else if (whatServiceRequired["514"].equals(SERVICE_RENEWAL_OF_DL)) {

                                                                if (state_value.equals("same", true)) {

                                                                    if (bioRecGenesis.equals(
                                                                            "S",
                                                                            true
                                                                        ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                                                    ) {
                                                                        intent = Intent(this, ChangeOfAddressActivity::class.java)
                                                                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "514")
                                                                        finish()
                                                                    } else {
                                                                        intent = Intent(this, RenewalOfDLActivity::class.java)
                                                                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "514")
                                                                        finish()
                                                                    }
                                                                } else {
                                                                    intent = Intent(this, ChangeOfAddressActivity::class.java)
                                                                    intentVal(intent, lastEndorsedRTO, lastEndorsedState, "514")
                                                                    finish()
                                                                }
                                                            } else if (whatServiceRequired["515"].equals(SERVICE_CHANGE_OF_ADDRESS_DL)) {

                                                                intent = Intent(this, ChangeOfAddressActivity::class.java)
                                                                intentVal(intent, lastEndorsedRTO, lastEndorsedState, "515")
                                                                finish()

                                                            } else if (whatServiceRequired["513"].equals(SERVICE_DUBLICATE_OF_DL)) {

                                                                if (state_value.equals("same", true)) {

                                                                    if (bioRecGenesis.equals(
                                                                            "S",
                                                                            true
                                                                        ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                                                    ) {
                                                                        intent = Intent(this, ChangeOfAddressActivity::class.java)
                                                                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "513")
                                                                        finish()
                                                                    } else {
                                                                        intent = Intent(this, DLDuplicateActivity::class.java)
                                                                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "513")
                                                                        finish()
                                                                    }

                                                                } else {
                                                                    intent = Intent(this, ChangeOfAddressActivity::class.java)
                                                                    intentVal(intent, lastEndorsedRTO, lastEndorsedState, "513")
                                                                    finish()

                                                                }
                                                            } else if (whatServiceRequired["516"].equals(SERVICE_REPLACE_OF_DL)) {

                                                                if (state_value.equals("same", true)) {

                                                                    if (bioRecGenesis.equals(
                                                                            "S",
                                                                            true
                                                                        ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                                                    ) {
                                                                        intent = Intent(this, ChangeOfAddressActivity::class.java)
                                                                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "516")
                                                                        finish()
                                                                    } else {
                                                                        intent = Intent(this, DLReplecementActivity::class.java)
                                                                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "516")
                                                                        finish()
                                                                    }
                                                                } else {
                                                                    intent = Intent(this, ChangeOfAddressActivity::class.java)
                                                                    intentVal(intent, lastEndorsedRTO, lastEndorsedState, "516")
                                                                    finish()
                                                                }
                                                            } else if (whatServiceRequired["523"].equals(SERVICE_ABS_OF_DL)) {

                                                                if (bioRecGenesis.equals(
                                                                        "S",
                                                                        true
                                                                    ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                                                ) {
                                                                    intent = Intent(this, ChangeOfAddressActivity::class.java)
                                                                    intentVal(intent, lastEndorsedRTO, lastEndorsedState, "523")
                                                                    finish()
                                                                } else {
                                                                    intent = Intent(this, DLExtractActivity::class.java)
                                                                    intentVal(intent, lastEndorsedRTO, lastEndorsedState, "523")
                                                                    finish()
                                                                }
                                                            } else if (whatServiceRequired["525"].equals(SERVICE_IDP_OF_DL)) {

                                                                if (bioRecGenesis.equals(
                                                                        "S",
                                                                        true
                                                                    ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                                                ) {
                                                                    intent = Intent(this, ChangeOfAddressActivity::class.java)
                                                                    intentVal(intent, lastEndorsedRTO, lastEndorsedState, "525")
                                                                    finish()
                                                                } else {
                                                                    intent = Intent(this, DLIdpActivity::class.java)
                                                                    intentVal(intent, lastEndorsedRTO, lastEndorsedState, "525")
                                                                    finish()
                                                                }
                                                            } else {
                                                                showSnackBar(
                                                                    langSession.getPrefsData(
                                                                        LanguageConstants.SERVICE_NOT_AVAIL,
                                                                        getString(R.string.unable_to_get_details)
                                                                    ), binding.root
                                                                )
                                                            }

                                                        } catch (e: Exception) {
                                                        }
                            */


                            /*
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

                                                            dlNo!!,
                                                            dlDetails.bioObj.bioFullName,
                                                            formtDate(dlDetails.bioObj.bioDob)!!,
                                                            dlDetails.bioObj.bioSwdFullName,
                                                            serviceCode,
                                                            "Y",
                                                            txnNo!!,
                                                            binding.etOtp.text.toString().trim(),
                                                            lastEndorseStateCode
                                                        )
                            */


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

        mView.ekycVerifyResErrorSarathi.observe(this, Observer {
            pDialog.dismiss()
        })

        mFormEligVM.mServiceCheckPojo.observe(this, Observer {
            Proceed.setInProgress(false)
            try {
                if (it.status_code == "00") {
                    if (multiListName.isNullOrEmpty() || multiListName.size == 0) {
                        Toast.makeText(
                            mContext, "Please select at least one service",
                            Toast.LENGTH_LONG
                        ).show()
                    } else {
                        when {
                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_DUPL_DL,
                                MultiServiceConstants.DL_DUPLICATE_NEW
                            ) -> {
                                intent = Intent(this, DLDuplicateActivity::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "513",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            ) -> {
                                intent = Intent(this, RenewalOfDLActivity::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "514",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                DL_RENEWAL_EXPIRED
                            ) -> {
                                intent = Intent(this, RenewalOfDLActivity::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "537",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                            ) -> {

                                if (flag == "0") {
                                    listHeaderSteps.remove(
                                        langSession.getPrefsData(
                                            LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                            MultiServiceConstants.DL_COA_NEW
                                        )
                                    )
                                }

                                intent = Intent(this, ChangeOfAddressActivity::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "515",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                                MultiServiceConstants.DL_REPLACEMENT_NEW
                            ) -> {

                                intent = Intent(this, DLReplecementActivity::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "516",
                                    multiListName,
                                    1
                                )
                                finish()
                            }


                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.hill_region_title,
                                MultiServiceConstants.DL_HILL_REGION_NEW
                            ) -> {

                                intent = Intent(this, HillReligion::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "524",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.change_name_dl,
                                MultiServiceConstants.DL_CHANGE_NAME_NEW
                            ) -> {

                                intent = Intent(this, ChangeOfName::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "526",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.PHOTO_SIGNATURE,
                                MultiServiceConstants.CHANGE_PHOTO_SIGNATURE
                            ) -> {

                                intent = Intent(this, PhotoSign::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "528",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.change_birth_dl,
                                MultiServiceConstants.DL_CHANGE_DOB_NEW
                            ) -> {
                                intent = Intent(this, DobChangeActivity::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "548",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_EXTRACT_DL,
                                MultiServiceConstants.DL_EXTRACT_NEW
                            ) -> {
                                intent = Intent(this, DLExtractActivity::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "523",
                                    multiListName,
                                    1
                                )
                            }

                            else -> {

                            }
                        }
                    }
                } else {
                    pop_up_msg(mContext, it.Result)
                }
            } catch (e: Exception) {
            }
        })

        mFormEligVM.errorMessage.observe(this, Observer {
            Toast.makeText(this@SarthiProcessWithAdhar, "hello", Toast.LENGTH_SHORT).show()
            Proceed.setInProgress(false)
            pop_up_msg(
                this@SarthiProcessWithAdhar,
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )
        })

        // new API changes
        mAadharViewModel2.getOtp.observe(this) {
            pDialog.cancel()
//            try {
            if (it.status.equals("Success", true)) {
                txnNo = it.txnNo.trim()
                eKYCId = it.ekyid.toString()
                validate_otp(this, it.dOAuthOTP.last_four_mobile)
            } else {
                pop_up_msg(this, "Unable to process the request, Please try after some time")
            }
//            } catch (e: Exception) {
//                pop_up_msg(this, "Unable to process the request, Please try after some time")
//            }
        }

        // new API changes
        mAadharViewModel2.getOtpError.observe(this) {
            pDialog.cancel()
            pop_up_msg(this, "Unable to process the request, Please try after some time")
        }

        // new API changes
        mAadharViewModel2.userDetails.observe(this) {
            try {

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

                    if(Nexgendebug){
                        proceedFunction(eKYCId)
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
                            dlNo!!,
                            dlDetails.bioObj.bioFullName,
                            formtDate(dlDetails.bioObj.bioDob)!!,
                            dlDetails.bioObj.bioSwdFullName,
                            serviceCode,
                            "Y",
                            txnNo!!,
                            binding.etOtp.text.toString().trim(),
                            lastEndorseStateCode
                        )
                    }
                } else {
                    pDialog.dismiss()
                    pop_up_msg(
                        this@SarthiProcessWithAdhar,
                        "Unable to proceed your request, Please try after some time"
                    )
                }

            } catch (e: Exception) {
                pDialog.dismiss()
                pDialog.dismiss()
                pop_up_msg(
                    this@SarthiProcessWithAdhar,
                    "Unable to proceed your request, Please try after some time"
                )
            }
        }

        // new API changes
        mAadharViewModel2.mUserDetails.observe(this) {
            pDialog.dismiss()
            pop_up_msg(
                this@SarthiProcessWithAdhar,
                "Unable to proceed your request, Please try after some time"
            )
        }

        // new API changes
        mAadharViewModel.mSubmitNewAdharApi.observe(this) {
            pDialog.dismiss()
            try {
                Log.e("validateAdharNew", it.toString())
                if (it.statusCode.equals("EKYC001", true)) {
                    proceedFunction(eKYCId)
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

        mAadharViewModel.errorAdharApi.observe(this){
            pDialog.dismiss()
            pop_up_msg(
                this,
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )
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
//                val clNumber = binding.etOtp.text.toString().trim().toByteArray(charset("UTF-8"))
//                val aadharBase64 = android.util.Base64.encodeToString(clNumber, android.util.Base64.DEFAULT)

//                mAadharViewModel2.doAadhaarRequest(
//                    aadharBase64,
//                    isAuth = false,
//                    isDemo = false,
//                    isEkyc = false,
//                    isOTP = true,
//                    random_number = number.toString(),
//                    trans_no = "",
//                    otp = "",
//                    is_verify = false
//                )

                // new API changes
                nk = SarathiAdhrToken.generateToken(this@SarthiProcessWithAdhar)!!

                mAadharViewModel2.newRepo(
                    encryptAadhaar(binding.etOtp.text.toString().trim()),
                    LanguageConstants.adharKey,
                    nk,
                    number.toString(),
                    sarthiSession.getStateCode(),
                    serviceCode.toString()
                )
            }
        }
    }

    private fun initFun() {

        mContext = this@SarthiProcessWithAdhar

        sessionManager = UserSessionManager(this)
        langSession = LanguageKeySession(this)
        retrofitService_one = EkYCService.getInstance(this)
        retrofitServiceVahan = VahanProService.getInstance(this)

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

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

        if (intent != null) {

            bioRecGenesis = intent.getStringExtra("bioRecGenesis").toString()
            lastEndorseRtoCode = intent.getStringExtra("lastEndorsedRTOCode").toString()
            lastEndorseStateCode = intent.getStringExtra("lastEndorseStateCode").toString()
            lastEndorsedState = intent.getStringExtra("lastEndorsedState").toString()
            lastEndorsedRTO = intent.getStringExtra("lastEndorsedRTO").toString()
            state_value = intent.getStringExtra("state_value").toString()

            dob = intent.getStringExtra("dob").toString()
            dlNo = intent.getStringExtra("DL").toString()
            dlDetails = intent.getSerializableExtra("DLDetails") as DldetobjX
            whatServiceRequired =
                intent.getSerializableExtra("whatServiceRequired") as HashMap<String?, String?>

            // Multi service changes
            multiList = intent.getSerializableExtra("multiList") as ArrayList<String>
            multiCheck = intent.getStringExtra("multiCheck").toString()

//            Log.d("lastEndorsedRTO", lastEndorsedRTO)
//            Log.d("lastEndorsedState", lastEndorsedState)

        }

        retrofitService = DlServiceInt.getDlInstance(this@SarthiProcessWithAdhar)
        dlServicesViewModel = ViewModelProvider(
            this, DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        )[DlServicesViewModel::class.java]

        /*
                mView = ViewModelProvider(
                    this,
                    VahaneEkycViewFactory(VahanEkycRespository(retrofitService_one))
                ).get(VahanEkycViewModle::class.java)
        */

        mView = ViewModelProvider(
            this,
            SarthiEkycViewFactory(SarthiEkycRespository(retrofitService_one))
        )[SarthiEkycViewModel::class.java]

        viewModelv1 = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitServiceVahan))
        )[VahanProViewModle::class.java]


        mAadharInterface = AadharInterface.getInstance(this@SarthiProcessWithAdhar)
        mAadharViewModel = ViewModelProvider(
            this,
            AdharFactory(AdharRepo(mAadharInterface))
        )[AdharViewModel::class.java]

        mAadharInterface2 = AdrInterface.getSarInstance(this@SarthiProcessWithAdhar)
        mAadharViewModel2 = ViewModelProvider(
            this,
            AdrFactory(AdrRepo(mAadharInterface2))
        )[AdhrViewModel::class.java]

        binding.txtDlNumber.text = dlNo
        binding.mvvmId.serviceLabel.text = sarthiSession.getName()


        //pDialog.show()

        finalList = ArrayList<String>()

        if (sarthiSession.getCode() == "950") {

            try {
                val appSharedPrefs =
                    PreferenceManager.getDefaultSharedPreferences(this.applicationContext)
                val json = appSharedPrefs.getString("enabledServiceList", "")
                val gson = GsonBuilder().create()
                val theList = gson.fromJson<ArrayList<String>>(json, object :
                    TypeToken<ArrayList<String>>() {}.type)


                for (item in theList!!.indices) {
                    var posValue = theList[item]

                    if (multiList.contains(posValue)) {

                        when (posValue) {
                            "513" -> {
                                finalList.add(MultiServiceConstants.DL_DUPLICATE_NEW)
                            }

                            "514" -> {
                                finalList.add(MultiServiceConstants.DL_RENEWAL_NEW)
                            }

                            "515" -> {
                                finalList.add(MultiServiceConstants.DL_COA_NEW)
                            }

                            "516" -> {
                                finalList.add(MultiServiceConstants.DL_REPLACEMENT_NEW)
                            }

                            "524" -> {
                                finalList.add(MultiServiceConstants.DL_HILL_REGION_NEW)
                            }

                            "526" -> {
                                finalList.add(MultiServiceConstants.DL_CHANGE_NAME_NEW)
                            }

                            "528" -> {
                                finalList.add(MultiServiceConstants.CHANGE_PHOTO_SIGNATURE)
                            }

                            "537" -> {
                                finalList.add(DL_RENEWAL_EXPIRED)
                            }

                            "548" -> {
                                finalList.add(MultiServiceConstants.DL_CHANGE_DOB_NEW)
                            }
                        }
                    }

                    if (multiCheck == DL_RENEWAL_EXPIRED) {
                        if (!finalList.contains(DL_RENEWAL_EXPIRED)) {
                            finalList.add(DL_RENEWAL_EXPIRED)
                        }
                        if (finalList.contains(MultiServiceConstants.DL_RENEWAL_NEW)) {
                            finalList.remove(MultiServiceConstants.DL_RENEWAL_NEW)
                        }
                    }
                }

            } catch (e: Exception) {
            }
        }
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


    fun validate_otp(context: Context, mobile_no: String) {

        val d = Dialog(context)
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
        val pop_up_close: ImageView = d.findViewById(R.id.pop_up_close)

        pop_up_close.setOnClickListener {
            d.dismiss()
        }
        try {
            disPlay_mobile.text =
                langSession.getPrefsData(
                    LanguageConstants.label_otp_sent_to_mobile,
                    context.getString(R.string.otp_sent)
                ) + "\n" + "+91-XXXXXX$mobile_no"
        } catch (e: Exception) {
            disPlay_mobile.text =
                langSession.getPrefsData(
                    LanguageConstants.label_otp_sent_to_mobile,
                    context.getString(R.string.otp_sent)
                )

        }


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

            /*
                        mView.otpGenerateRequestSarathi(
                            lastEndorseStateCode,
                            binding.etOtp.text.toString(),
                            dlNo!!, type, serviceCode.toString()
                        )
            */

            val clNumber = binding.etOtp.text.toString().trim().toByteArray(charset("UTF-8"))
            val aadharBase64 =
                android.util.Base64.encodeToString(clNumber, android.util.Base64.DEFAULT)

            val rnd = Random()
            val number: Int = rnd.nextInt(9999999999.toInt())

//            mAadharViewModel2.doAadhaarRequest(
//                aadharBase64,
//                false,
//                false,
//                false,
//                true,
//                number.toString(),
//                "",
//                "",
//                false
//            )

            // new API changes
            nk = SarathiAdhrToken.generateToken(this@SarthiProcessWithAdhar)!!
            mAadharViewModel2.newRepo(
                encryptAadhaar(binding.etOtp.text.toString().trim()),
                LanguageConstants.adharKey,
                nk,
                number.toString(),
                sarthiSession.getStateCode(),
                serviceCode.toString()
            )
        }

        txt_reset.setOnClickListener {
            enterOtp.setText("")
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

                    /*
                                        var vahanSession = VahanSession(this)
                                        mView.verifyOtpRequestSarathi(
                                            binding.etOtp.text.toString(),
                                            dlNo!!,
                                            type,
                                            serviceCode.toString(),
                                            otp,
                                            vahanSession.getAadharTran(),
                                            sarthiSession.getStateCode()
                                        )
                    */

                    val clNumber =
                        binding.etOtp.text.toString().trim().toByteArray(charset("UTF-8"))
                    val aadharBase64 = android.util.Base64.encodeToString(
                        clNumber,
                        android.util.Base64.DEFAULT
                    )

                    /*
                                       mAadharViewModel2.doAadhaarRequest(
                                            aadharBase64, false, false, true, true,
                                            "987612345", txnNo!!, enterOtp.text.toString(), true
                                        )
                    */

                    // new API changes
                    mAadharViewModel2.userDetails(
                        encryptAadhaar(binding.etOtp.text.toString().trim()),
                        LanguageConstants.adharKey,
                        enterOtp.text.toString(),
                        txnNo.toString(),
                        nk,
                        sarthiSession.getStateCode(),
                        serviceCode.toString(),
                        eKYCId
                    )
                }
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

    private fun intentVal(
        intent: Intent,
        lastEndRTO: String,
        lastEndState: String,
        purCode: String
    ) {

        if (eKYCGender == "M".trim()) {
            sarthiSession.saveKyc(eKYCId, "Y", "1", ePhoto)
        } else {
            sarthiSession.saveKyc(eKYCId, "Y", "2", ePhoto)
        }

        try {
            intent.putExtra("DL", dlNo)
            intent.putExtra("dob", dob)
            intent.putExtra("DLDetails", dlDetails)
            intent.putExtra("Mobile_no", sessionManager.getMobileNo())
            intent.putExtra("lastEndorsedRTO", lastEndRTO)
            intent.putExtra("lastEndorsedState", lastEndState)
            intent.putExtra("lastEndorsedRTOCode", lastEndorseRtoCode)
            intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)
            intent.putExtra("whatServiceRequired", whatServiceRequired)
            intent.putExtra("state_value", state_value)
            intent.putExtra("purCode", purCode)
            intent.putExtra("bioRecGenesis", bioRecGenesis)
            intent.putExtra("allowAddrChangeAtDlservReqst", allowAddrChangeAtDlservReqst)

            intent.putExtra("eKYCId", eKYCId)
            intent.putExtra("eKYCOpted", "Y")
            intent.putExtra("eKYCGender", eKYCGender)
            intent.putExtra("eKYCapplicantPhoto", ePhoto)

            //intent.putExtra("aadharData", aadhaarData)
            // new API changes
            intent.putExtra("aadharData", adharData)


            startActivity(intent)

        } catch (e: Exception) {

        }
    }

    // Multi service changes
    private fun serviceSelectionDialog() {

        val d =
            Dialog(this@SarthiProcessWithAdhar, android.R.style.Theme_Black_NoTitleBar_Fullscreen)

        d.setContentView(R.layout.service_selection)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.WHITE))
        d.setCanceledOnTouchOutside(false)

        val serviceSelection: RecyclerView = d.findViewById(R.id.service_selection)
        Proceed = d.findViewById<CustomWegetLayout>(R.id.pop_up_proceed)!!

        Proceed.text =
            langSession.getPrefsData(LanguageConstants.BUTTON_PROCEED, getString(R.string.proceed))

        val dlNumber: TextView = d.findViewById(R.id.dl_number_new)
        val cancelIv: ImageView = d.findViewById(R.id.cancelIv)

        val pop_up_reset: CustomWegetLayout = d.findViewById(R.id.pop_up_reset)
        pop_up_reset.text =
            langSession.getPrefsData(LanguageConstants.BUTTON_CANCEL, getString(R.string.cancel))

        pop_up_reset.setOnClickListener {
            d.dismiss()
        }


        val select_Service_apply: TextView = d.findViewById(R.id.select_Service_apply)
        select_Service_apply.text = langSession.getPrefsData(
            LanguageConstants.select_service_to_apply,
            "Select the service to apply"
        )

        val service_label: TextView = d.findViewById(R.id.service_label)
        val service_label_dl: TextView = d.findViewById(R.id.service_label_dl)
        service_label_dl.paintFlags = service_label_dl.paintFlags or
                Paint.UNDERLINE_TEXT_FLAG


        service_label_dl.text = dlNo.toString().trim()
        service_label.paintFlags = service_label.paintFlags or
                Paint.UNDERLINE_TEXT_FLAG

        service_label.setOnClickListener {

            pop_up_dialog()
        }

        service_label_dl.setOnClickListener {
            try {
                val intent = Intent(this, DlServiceDetailsActivity::class.java)
                intent.putExtra("DL", dlNo)
                intent.putExtra("dob", dob)
                intent.putExtra("DLDetails", dlDetails)
                intent.putExtra("Mobile_no", sessionManager.getMobileNo())
                intent.putExtra("lastEndorsedRTO", lastEndorsedRTO)
                intent.putExtra("lastEndorsedState", lastEndorsedState)
                intent.putExtra("lastEndorsedRTOCode", lastEndorsedRTO)
                intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)
                intent.putExtra("whatServiceRequired", whatServiceRequired)
                intent.putExtra("multiList", multiListName)
                startActivity(intent)

            } catch (e: Exception) {
            }
        }
        cancelIv.setOnClickListener {
            d.dismiss()
            finish()
        }

        dlNumber.text = langSession.getPrefsData(LanguageConstants.DL_NO, "DL No. : ") + " " +
                dlNo!!.trim()

        Proceed.setOnClickListener {

            Proceed.setInProgress(true)

            mFormEligVM.serviceCheckPojo(multiListCode, sarthiSession.getStateCode())

        }

        serviceSelection.layoutManager = GridLayoutManager(this@SarthiProcessWithAdhar, 3)
        serviceSelection.adapter = null

        multiList.sort()

        if (sarthiSession.getCode() == "950") {
            var adapter = ServiceListAdapter(mList = finalList)
            serviceSelection.adapter = adapter
        } else {
            var adapter = ServiceListAdapter(mList = multiList)
            serviceSelection.adapter = adapter
        }
        d.show()
    }

    // Multi service changes
    private fun intentValNew(
        intent: Intent,
        lastEndRTO: String,
        lastEndState: String,
        purCode: String,
        multiList: ArrayList<String>, serialNo: Int

    ) {
        if (multiListCode.size > 1) {
            sarthiSession.savePage(
                langSession.getPrefsData(
                    LanguageConstants.dl_services,
                    getString(R.string.dl_services)
                )!!, "950"
            )
        }

        if (eKYCGender == "M".trim()) {
            sarthiSession.saveKyc(eKYCId, "Y", "1", ePhoto)
        } else {
            sarthiSession.saveKyc(eKYCId, "Y", "2", ePhoto)
        }


        try {
            intent.putExtra("DL", dlNo)
            intent.putExtra("dob", dob)
            intent.putExtra("DLDetails", dlDetails)
            intent.putExtra("Mobile_no", sessionManager.getMobileNo())
            intent.putExtra("lastEndorsedRTO", lastEndRTO)
            intent.putExtra("lastEndorsedState", lastEndState)
            intent.putExtra("lastEndorsedRTOCode", lastEndorseRtoCode)
            intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)
            intent.putExtra("whatServiceRequired", whatServiceRequired)
            intent.putExtra("state_value", state_value)
            intent.putExtra("purCode", purCode)
            intent.putExtra("bioRecGenesis", bioRecGenesis)
            intent.putExtra("allowAddrChangeAtDlservReqst", allowAddrChangeAtDlservReqst)

            intent.putExtra("multiList", multiList)
            intent.putExtra("serialNo", serialNo)
            intent.putExtra("COA", COA)
            intent.putExtra("metaflag", flag)
            intent.putExtra("listHeaderSteps", listHeaderSteps)


            intent.putExtra("eKYCId", eKYCId)
            intent.putExtra("eKYCOpted", "Y")
            intent.putExtra("eKYCGender", eKYCGender)
            intent.putExtra("eKYCapplicantPhoto", ePhoto)

            intent.putExtra("aadharData", aadhaarData)

            startActivity(intent)

        } catch (e: Exception) {
            Log.d("error_gr", e.localizedMessage)
        }
    }

    // Multi service changes
    private fun pop_up_dialog() {
        val d = Dialog(this)
        d.setContentView(R.layout.layout_multi)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


        val service_label_cross: ImageView = d.findViewById(R.id.service_label_cross)
        val pop_up_close: TextView = d.findViewById(R.id.pop_up_close)
        val service_label_list: TextView = d.findViewById(R.id.service_label_list)
        val service_label_list_serial: TextView = d.findViewById(R.id.service_label_list_serial)

        val dl_services: TextView = d.findViewById(R.id.dl_services)

        pop_up_close.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK, "OK"
        )

        dl_services.text = langSession.getPrefsData(
            LanguageConstants.TITLE_DL_SERVICES, "Driving Licence Services"
        )

        service_label_cross.setOnClickListener {
            d.dismiss()
        }

        //service_label_list.setText(R.string.multi_string)

        var str = langSession.getPrefsData(
            LanguageConstants.CHECK_DL_SERV_DUPL_DL, MultiServiceConstants.DL_DUPLICATE_NEW
        ) + "\n" +
                langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_RENEWAL_DL, MultiServiceConstants.DL_RENEWAL_NEW
                ) + "\n" +
                langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR, MultiServiceConstants.DL_COA_NEW
                ) + "\n" +
                langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                    MultiServiceConstants.DL_REPLACEMENT_NEW
                ) + "\n" +
                langSession.getPrefsData(
                    LanguageConstants.hill_region_title, MultiServiceConstants.DL_HILL_REGION_NEW
                ) + "\n" +
                langSession.getPrefsData(
                    LanguageConstants.change_name_dl, MultiServiceConstants.DL_CHANGE_NAME_NEW
                ) + "\n" +
                langSession.getPrefsData(
                    LanguageConstants.change_birth_dl, MultiServiceConstants.DL_CHANGE_DOB_NEW
                ) + "\n" +
                langSession.getPrefsData(
                    LanguageConstants.LABEL_INTERNATIONAL_DRIV_PERMIT,
                    MultiServiceConstants.DL_IDP_NEW
                )

        service_label_list.text = str

        service_label_list_serial.setText(R.string.multi_string_serial)

        pop_up_close.setOnClickListener {
            d.dismiss()
        }

        val window: Window = d.window!!
        window.setGravity(Gravity.TOP)

        window.setLayout(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        d.show()
    }

    // new API changes
    private fun proceedFunction(eKYCId: String) {
        try {
            if (sarthiSession.getCode() == "950") {
                serviceSelectionDialog()
            } else {
                if (whatServiceRequired["537"].equals(DL_RENEWAL_EXPIRED)) {

                    if (eKYCGender == "M".trim()) {
                        sarthiSession.saveKyc(eKYCId, "Y", "1", ePhoto)
                    } else {
                        sarthiSession.saveKyc(eKYCId, "Y", "2", ePhoto)
                    }


                    intent = Intent(this, RenewalOfDLActivity::class.java)

                    intent.putExtra("DL", dlNo)
                    intent.putExtra("dob", dob)
                    intent.putExtra("DLDetails", dlDetails)
                    intent.putExtra("Mobile_no", sessionManager.getMobileNo())
                    intent.putExtra("lastEndorsedRTO", lastEndorsedRTO)
                    intent.putExtra("lastEndorsedState", lastEndorsedState)
                    intent.putExtra("lastEndorsedRTOCode", lastEndorseRtoCode)
                    intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)
                    intent.putExtra("whatServiceRequired", whatServiceRequired)
                    intent.putExtra("state_value", "same")
                    intent.putExtra("purCode", "537")
                    intent.putExtra("bioRecGenesis", "S")
                    intent.putExtra("allowAddrChangeAtDlservReqst", "N")

                    intent.putExtra("eKYCId", eKYCId)
                    intent.putExtra("eKYCOpted", "Y")
                    intent.putExtra("eKYCGender", eKYCGender)
                    intent.putExtra("eKYCapplicantPhoto", ePhoto)

                    startActivity(intent)

                    finish()

                } else if (whatServiceRequired["526"].equals(DOB_CHANGE_Name)) {

                    intent = Intent(this, ChangeOfName::class.java)
                    intentVal(intent, lastEndorsedRTO, lastEndorsedState, "526")
                    finish()

                } else if (whatServiceRequired["528"].equals(CHANGE_PHOTO_SIGNATURE)) {

                    intent = Intent(this, PhotoSign::class.java)
                    intentVal(intent, lastEndorsedRTO, lastEndorsedState, "528")
                    finish()

                }
                else if (whatServiceRequired["548"].equals(DOB_CHANGE_DL)) {

                    intent = Intent(this, DobChangeActivity::class.java)
                    intentVal(intent, lastEndorsedRTO, lastEndorsedState, "548")
                    finish()


                } else if (whatServiceRequired["524"].equals(HILL_REGION_DL)) {

                    intent = Intent(this, HillReligion::class.java)
                    intentVal(intent, lastEndorsedRTO, lastEndorsedState, "524")
                    finish()


                } else if (whatServiceRequired["514"].equals(SERVICE_RENEWAL_OF_DL)) {

                    if (state_value.equals("same", true)) {

                        if (bioRecGenesis.equals(
                                "S",
                                true
                            ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                        ) {
                            intent = Intent(this, ChangeOfAddressActivity::class.java)
                            intentVal(intent, lastEndorsedRTO, lastEndorsedState, "514")
                            finish()
                        } else {
                            intent = Intent(this, RenewalOfDLActivity::class.java)
                            intentVal(intent, lastEndorsedRTO, lastEndorsedState, "514")
                            finish()
                        }
                    } else {
                        intent = Intent(this, ChangeOfAddressActivity::class.java)
                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "514")
                        finish()
                    }
                } else if (whatServiceRequired["515"].equals(
                        SERVICE_CHANGE_OF_ADDRESS_DL
                    )
                ) {

                    intent = Intent(this, ChangeOfAddressActivity::class.java)
                    intentVal(intent, lastEndorsedRTO, lastEndorsedState, "515")
                    finish()

                } else if (whatServiceRequired["513"].equals(SERVICE_DUBLICATE_OF_DL)) {

                    if (state_value.equals("same", true)) {

                        if (bioRecGenesis.equals(
                                "S",
                                true
                            ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                        ) {
                            intent = Intent(this, ChangeOfAddressActivity::class.java)
                            intentVal(intent, lastEndorsedRTO, lastEndorsedState, "513")
                            finish()
                        } else {
                            intent = Intent(this, DLDuplicateActivity::class.java)
                            intentVal(intent, lastEndorsedRTO, lastEndorsedState, "513")
                            finish()
                        }

                    } else {
                        intent = Intent(this, ChangeOfAddressActivity::class.java)
                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "513")
                        finish()

                    }
                } else if (whatServiceRequired["516"].equals(SERVICE_REPLACE_OF_DL)) {

                    if (state_value.equals("same", true)) {

                        if (bioRecGenesis.equals(
                                "S",
                                true
                            ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                        ) {
                            intent = Intent(this, ChangeOfAddressActivity::class.java)
                            intentVal(intent, lastEndorsedRTO, lastEndorsedState, "516")
                            finish()
                        } else {
                            Log.d("_28", "_28-$eKYCGender-$eKYCId")
                            intent = Intent(this, DLReplecementActivity::class.java)
                            intentVal(intent, lastEndorsedRTO, lastEndorsedState, "516")
                            finish()
                        }
                    } else {
                        intent = Intent(this, ChangeOfAddressActivity::class.java)
                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "516")
                        finish()
                    }
                } else if (whatServiceRequired["523"].equals(SERVICE_ABS_OF_DL)) {

                    if (bioRecGenesis.equals(
                            "S",
                            true
                        ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                    ) {
                        intent = Intent(this, ChangeOfAddressActivity::class.java)
                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "523")
                        finish()
                    } else {
                        intent = Intent(this, DLExtractActivity::class.java)
                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "523")
                        finish()
                    }
                } else if (whatServiceRequired["525"].equals(SERVICE_IDP_OF_DL)) {

                    if (bioRecGenesis.equals(
                            "S",
                            true
                        ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                    ) {
                        intent = Intent(this, ChangeOfAddressActivity::class.java)
                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "525")
                        finish()
                    } else {
                        intent = Intent(this, DLIdpActivity::class.java)
                        intentVal(intent, lastEndorsedRTO, lastEndorsedState, "525")
                        finish()
                    }
                } else {
                    showSnackBar(
                        langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            getString(R.string.unable_to_get_details)
                        ), binding.root
                    )
                }

            }
        } catch (e: Exception) {
            sarthiSession.saveKyc("NA", "N", "NA", "NA")
        }
    }

    // Multi service changes
    inner class ServiceListAdapter(
        private var mList: ArrayList<String>
    ) : RecyclerView.Adapter<ServiceListAdapter.ViewHolder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.multi_service, parent, false)

            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val mModel = mList.get(position)

            seticon(mModel, holder)

            if (mModel != null) {
                holder.service.text = mModel
            }


            if (multiCheck == holder.service.text) {

                holder.multi_layout.setBackgroundResource(R.drawable.sign_in_new)
                holder.service.setTextColor(Color.WHITE)
                holder.rightStatePin.setImageDrawable(null)

                if (multiCheck == langSession.getPrefsData(
                        LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                        MultiServiceConstants.DL_RENEWAL_NEW
                    )
                ) {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.renmulti))

                    if (!multiListCode.contains(
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            )
                        )
                    ) {
                        multiListCode.add("514")
                    }

                    if (!multiListName.contains(
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            )
                        )
                    ) {
                        multiListName.add(
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            )!!
                        )
                        listHeaderSteps.add(
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            )!!
                        )
                    }

                }

                if (multiCheck == langSession.getPrefsData(
                        LanguageConstants.revalidtion_expired_dl,
                        DL_RENEWAL_EXPIRED
                    )
                ) {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.iclearnermulti))
                    if (!multiListCode.contains(
                            langSession.getPrefsData(
                                LanguageConstants.revalidtion_expired_dl,
                                DL_RENEWAL_EXPIRED
                            )
                        )
                    ) {
                        multiListCode.add("537")
                    }

                    if (!multiListName.contains(
                            langSession.getPrefsData(
                                LanguageConstants.revalidtion_expired_dl,
                                DL_RENEWAL_EXPIRED
                            )
                        )
                    ) {
                        multiListName.add(
                            langSession.getPrefsData(
                                LanguageConstants.revalidtion_expired_dl,
                                DL_RENEWAL_EXPIRED
                            )!!
                        )
                        listHeaderSteps.add(
                            langSession.getPrefsData(
                                LanguageConstants.revalidtion_expired_dl,
                                DL_RENEWAL_EXPIRED
                            )!!
                        )
                    }
                }
            }

            if (state_value == "differ") {
                if (holder.service.text == langSession.getPrefsData(
                        LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                        MultiServiceConstants.DL_COA_NEW
                    )
                ) {
                    COA = true
                    /*holder.checkBox.isChecked = true*/
                    multiListName.add(mModel)
                    listHeaderSteps.add(mModel)

                    holder.multi_layout.setBackgroundResource(R.drawable.sign_in_new)
                    holder.service.setTextColor(Color.WHITE)
                    holder.rightStatePin.setImageDrawable(null)

                    if (!multiListCode.contains(
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                            )
                        )
                    ) {
                        multiListCode.add("515")
                    }

                    setSelectedIcon(mModel, holder)
                }
            }



            if (bioRecGenesis == "S" && allowAddrChangeAtDlservReqst == "Y" &&
                holder.service.text == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR, MultiServiceConstants.DL_COA_NEW
                )
            ) {
                if (!COA) {
                    multiListName.add(
                        langSession.getPrefsData(
                            LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                            MultiServiceConstants.DL_COA_NEW
                        )!!
                    )
                    listHeaderSteps.add(
                        langSession.getPrefsData(
                            LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                            MultiServiceConstants.DL_COA_NEW
                        )!!
                    )
                    flag = "0"
                }
            }

            // Check service by default which is selected by user
            /*
                        if (sarthiSession.getName() == holder.service.text) {
                            holder.checkBox.isChecked = true
                            serviceSelect = sarthiSession.getName()
                            multiListName.add(mModel)
                            holder.checkBox.buttonTintList = ColorStateList.valueOf(Color.GRAY)
                        }
            */

            holder.multi_layout.setOnClickListener {
                Log.d("values", "$bioRecGenesis-$allowAddrChangeAtDlservReqst")
                /*
                                if (mModel == MultiServiceConstants.DL_COA_NEW && state_value == "same") {
                                    if (holder.checkBox.isChecked) {
                                        COA = true
                                    } else {
                                        COA = false
                                    }
                                }
                */
                if (multiCheck == holder.service.text) {
                    Toast.makeText(
                        this@SarthiProcessWithAdhar, "You can not deselect the "
                                + holder.service.text.toString() + " Service", Toast.LENGTH_LONG
                    ).show()
                } else if (state_value == "differ" && holder.service.text == langSession.getPrefsData(
                        LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                        MultiServiceConstants.DL_COA_NEW
                    )
                ) {

                    COA = true
                    Toast.makeText(
                        this@SarthiProcessWithAdhar, "You can not deselect the "
                                + holder.service.text.toString() + " Service", Toast.LENGTH_LONG
                    ).show()
                } else {

                    if (!listHeaderSteps.contains(holder.service.text.toString())) {
                        listHeaderSteps.add(holder.service.text.toString())
                    } else {
                        if (bioRecGenesis == "S" && allowAddrChangeAtDlservReqst == "Y" &&
                            holder.service.text == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                            )
                        ) {
                            if (holder.service.currentTextColor == Color.WHITE) {
                                flag = "0"
                            } else {
                                flag = "1"
                            }
                        } else {
                            listHeaderSteps.remove(holder.service.text.toString())
                        }
                    }

                    if (!multiListName.contains(holder.service.text.toString())) {

                        holder.multi_layout.setBackgroundResource(R.drawable.sign_in_new)
                        holder.service.setTextColor(Color.WHITE)
                        holder.rightStatePin.setImageDrawable(null)

                        setSelectedIcon(mModel, holder)

                        multiListName.add(holder.service.text.toString())

                        when {
                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_DUPL_DL,
                                MultiServiceConstants.DL_DUPLICATE_NEW
                            ) -> {
                                multiListCode.add("513")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            ) -> {
                                multiListCode.add("514")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.revalidtion_expired_dl,
                                DL_RENEWAL_EXPIRED
                            ) -> {
                                multiListCode.add("537")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                            ) -> {
                                multiListCode.add("515")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                                MultiServiceConstants.DL_REPLACEMENT_NEW
                            ) -> {
                                multiListCode.add("516")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_EXTRACT_DL,
                                MultiServiceConstants.DL_EXTRACT_NEW
                            ) -> {
                                multiListCode.add("523")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.hill_region_title,
                                MultiServiceConstants.DL_HILL_REGION_NEW
                            ) -> {
                                multiListCode.add("524")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.change_name_dl,
                                MultiServiceConstants.DL_CHANGE_NAME_NEW
                            ) -> {
                                multiListCode.add("526")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.PHOTO_SIGNATURE,
                                MultiServiceConstants.CHANGE_PHOTO_SIGNATURE
                            ) -> {
                                multiListCode.add("528")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.change_birth_dl,
                                MultiServiceConstants.DL_CHANGE_DOB_NEW
                            ) -> {
                                multiListCode.add("548")
                            }
                        }
                    } else {

                        when {
                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_DUPL_DL,
                                MultiServiceConstants.DL_DUPLICATE_NEW
                            ) -> {
                                multiListCode.remove("513")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            ) -> {
                                multiListCode.remove("514")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.revalidtion_expired_dl,
                                DL_RENEWAL_EXPIRED
                            ) -> {
                                multiListCode.remove("537")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                            ) -> {
                                multiListCode.remove("515")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                            ) -> {
                                multiListCode.remove("516")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_EXTRACT_DL,
                                MultiServiceConstants.DL_EXTRACT_NEW
                            ) -> {
                                multiListCode.remove("523")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.hill_region_title,
                                MultiServiceConstants.DL_HILL_REGION_NEW
                            ) -> {
                                multiListCode.remove("524")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.change_name_dl,
                                MultiServiceConstants.DL_CHANGE_NAME_NEW
                            ) -> {
                                multiListCode.remove("526")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.PHOTO_SIGNATURE,
                                MultiServiceConstants.CHANGE_PHOTO_SIGNATURE
                            ) -> {
                                multiListCode.remove("528")
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.change_birth_dl,
                                MultiServiceConstants.DL_CHANGE_DOB_NEW
                            ) -> {
                                multiListCode.remove("548")
                            }
                        }

                        if (bioRecGenesis == "S" && allowAddrChangeAtDlservReqst == "Y" &&
                            multiListName.contains(
                                langSession.getPrefsData(
                                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                    MultiServiceConstants.DL_COA_NEW
                                )
                            )
                        ) {

                            if (holder.service.text.toString() == langSession.getPrefsData(
                                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                    MultiServiceConstants.DL_COA_NEW
                                )
                            ) {
                                if (holder.service.currentTextColor == Color.WHITE) {
                                    holder.multi_layout.setBackgroundResource(R.drawable.multi_serv_background)
                                    holder.service.setTextColor(Color.BLACK)
                                    holder.rightStatePin.setImageDrawable(null)
                                    seticon(mModel, holder)

                                } else {
                                    holder.multi_layout.setBackgroundResource(R.drawable.sign_in_new)
                                    holder.service.setTextColor(Color.WHITE)
                                    holder.rightStatePin.setImageDrawable(null)
                                    setSelectedIcon(mModel, holder)
                                }

                            } else {
                                multiListName.remove(holder.service.text.toString())
                                holder.multi_layout.setBackgroundResource(R.drawable.multi_serv_background)
                                holder.service.setTextColor(Color.BLACK)
                                holder.rightStatePin.setImageDrawable(null)
                                seticon(mModel, holder)
                            }
                        } else {
                            multiListName.remove(holder.service.text.toString())
                            holder.multi_layout.setBackgroundResource(R.drawable.multi_serv_background)
                            holder.service.setTextColor(Color.BLACK)
                            holder.rightStatePin.setImageDrawable(null)
                            seticon(mModel, holder)
                        }
                    }

                }
            }

        }

        private fun setSelectedIcon(mModel: String, holder: ViewHolder) {

            when {
                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                    MultiServiceConstants.DL_DUPLICATE_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.icdlmulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_RENEWAL_DL, MultiServiceConstants.DL_RENEWAL_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.renmulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.revalidtion_expired_dl,
                    DL_RENEWAL_EXPIRED
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.iclearnermulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR, MultiServiceConstants.DL_COA_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.coamulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                    MultiServiceConstants.DL_REPLACEMENT_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.icrepmulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_EXTRACT_DL, MultiServiceConstants.DL_EXTRACT_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.icrepmulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.hill_region_title, MultiServiceConstants.DL_HILL_REGION_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.endormulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.change_name_dl, MultiServiceConstants.DL_CHANGE_NAME_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.iclearnermulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.change_birth_dl, MultiServiceConstants.DL_CHANGE_DOB_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.dobmulti))
                }
            }

        }

        private fun seticon(mModel: String, holder: ViewHolder) {

            when {
                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_DUPL_DL, MultiServiceConstants.DL_DUPLICATE_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_newdriving))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_RENEWAL_DL, MultiServiceConstants.DL_RENEWAL_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_learnerr))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.revalidtion_expired_dl,
                    DL_RENEWAL_EXPIRED
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_learnerr))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR, MultiServiceConstants.DL_COA_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.mvvm_ic_addres))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                    MultiServiceConstants.DL_REPLACEMENT_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_exxtract))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_EXTRACT_DL, MultiServiceConstants.DL_EXTRACT_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.mvvm_ic_addres))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.hill_region_title, MultiServiceConstants.DL_HILL_REGION_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.endorsedl))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.change_name_dl, MultiServiceConstants.DL_CHANGE_NAME_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.coname))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.change_birth_dl, MultiServiceConstants.DL_CHANGE_DOB_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.codob))
                }
            }
        }

        override fun getItemCount(): Int {
            return mList.size
        }

        inner class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
            val checkBox: CheckBox = itemView.findViewById(R.id.service_check_box)
            val service: TextView = itemView.findViewById(R.id.service_txt)
            val rightStatePin: ImageView = itemView.findViewById(R.id.rightStatePin)
            val multi_layout: LinearLayout = itemView.findViewById(R.id.multi_layout)

        }
    }


}