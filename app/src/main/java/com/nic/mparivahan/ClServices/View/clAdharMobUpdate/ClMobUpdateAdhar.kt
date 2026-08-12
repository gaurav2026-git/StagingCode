package com.nic.mparivahan.ClServices.View.clAdharMobUpdate

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.text.Html
import android.text.InputFilter
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatTextView
import androidx.cardview.widget.CardView
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.SarathiAdhrToken
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.DLServicesAuth.Wrapper.SarthiEkycRespository
import com.nic.mparivahan.DLServicesAuth.Wrapper.SarthiEkycViewFactory
import com.nic.mparivahan.DLServicesAuth.Wrapper.SarthiEkycViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdhrViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdrFactory
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdrInterface
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdrRepo
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.DOEkycX
import com.nic.mparivahan.R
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
import com.nic.mparivahan.databinding.ActivityClMobUpdateAdharBinding
import com.nic.mparivahan.databinding.ActivityClMobileUpdateBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.CustomWegetLayout
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Random
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants.Companion.DL_RENEWAL_EXPIRED
import com.nic.mparivahan.dlservices.ui.changeName.ChangeOfName
import com.nic.mparivahan.dlservices.ui.coa.ChangeOfAddressActivity
import com.nic.mparivahan.dlservices.ui.dlextract.DLExtractActivity
import com.nic.mparivahan.dlservices.ui.dobChange.DobChangeActivity
import com.nic.mparivahan.dlservices.ui.dublicatedl.DLDuplicateActivity
import com.nic.mparivahan.dlservices.ui.hillService.HillReligion
import com.nic.mparivahan.dlservices.ui.idp.DLIdpActivity
import com.nic.mparivahan.dlservices.ui.renewalofdl.RenewalOfDLActivity
import com.nic.mparivahan.dlservices.ui.replacementdl.DLReplecementActivity
import com.nic.mparivahan.dlservices.utilities.DOB_CHANGE_DL
import com.nic.mparivahan.dlservices.utilities.DOB_CHANGE_Name
import com.nic.mparivahan.dlservices.utilities.HILL_REGION_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_ABS_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_CHANGE_OF_ADDRESS_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_DUBLICATE_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_IDP_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_RENEWAL_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_REPLACE_OF_DL
import java.security.SecureRandom
import java.util.Base64
import javax.crypto.Cipher
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

class ClMobUpdateAdhar : BaseActivity() {

    lateinit var binding: ActivityClMobUpdateAdharBinding

    private lateinit var dial: Dialog
    lateinit var sarthiSession: SarthiSession
    lateinit var sessionManager: UserSessionManager
    lateinit var langSession: LanguageKeySession

    var type = MultiServiceConstants.A
    var txnNo: String? = null
    var address: String = MultiServiceConstants.NA
    var eKYCId = MultiServiceConstants.NA
    var ePhoto = MultiServiceConstants.NA
    var eKYCGender: String = MultiServiceConstants.NA
    var clNo: String? = null
    var dob: String? = null
    lateinit var rtoCode: String
    lateinit var rtoName: String
    lateinit var stateCode: String
    lateinit var stateName: String
    var owner_name_addhaar: String = MultiServiceConstants.NA

    var whatServiceRequired: HashMap<String?, String?> = HashMap()

    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var mView: SarthiEkycViewModel
    lateinit var retrofitService_one: EkYCService

    lateinit var mAadharViewModel2: AdhrViewModel
    lateinit var mAadharInterface2: AdrInterface

    lateinit var retrofitServiceVahan: VahanProService
    lateinit var viewModelv1: VahanProViewModle
    var dOAuthOTP: AadarkycVerify.dOEkyc? = null

    lateinit var Proceed: CustomWegetLayout

    lateinit var aadhaarData: Aadarkyc.DOEkyc
    var aadhaarLastFourDigitMobileNo = ""
    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var retrofitService: DlServiceInt

    // new API changes
    private var tokenAdhar: String = ""
    private var traceId: String = ""
    private var tokenService: String = ""
    private var nk: String = ""
    private lateinit var adharData: DOEkycX

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_cl_mob_update_adhar)

        binding = ActivityClMobUpdateAdharBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@ClMobUpdateAdhar

        langSession = LanguageKeySession(mContext)
        sarthiSession = SarthiSession(mContext)

        binding.multiHead.serviceLabel.text = langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_UPDATE_MOB, "Update Mobile Number")
        binding.multiHead.serviceLabelDl.visibility = View.GONE
        binding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        initFun()
        clickListner()
        observerValues()

        binding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        binding.adharRadio.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                binding.vidRadio.isChecked = false
                binding.adharRadio.isChecked = true
                binding.etOtp.hint = MultiServiceConstants.enter_aadhar_number
                binding.etOtp.filters = arrayOf(InputFilter.LengthFilter(12))

                val first = MultiServiceConstants.i_have_rad
                val next =  MultiServiceConstants.next_adhar
                binding.adharTerm.text = Html.fromHtml(first + next)
                type = MultiServiceConstants.A
            }
        }

        binding.vidRadio.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                binding.adharRadio.isChecked = false
                binding.vidRadio.isChecked = true
                binding.etOtp.hint = MultiServiceConstants.enter_vid
                binding.etOtp.filters = arrayOf(InputFilter.LengthFilter(16))
                val first = MultiServiceConstants.i_have_rad
                val next = MultiServiceConstants.next_vid
                binding.adharTerm.text = Html.fromHtml(first + next)

                type = MultiServiceConstants.V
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
    }

    private fun observerValues() {

        mAadharViewModel2.kyc.observe(this) {
            Log.e("response_1", it.toString())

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
                                aadhaarLastFourDigitMobileNo = aadhaarResponse.dOAuthOTP?.last_four_mobile.toString()

                                validate_otp(
                                        this,
                                        aadhaarResponse.dOAuthOTP?.last_four_mobile.toString()
                                )

                            }

                        } else {
                            Log.e("CCTVlOGE", "3")

                            if (!aadhaarResponse?.reason.isNullOrEmpty()) {
                                Log.v("reason fail", aadhaarResponse?.reason.toString())
                                //if (aadhaarResponse?.reason.toString().equals("Invalid Auth Xml Format.", true)) {
                                if (aadhaarResponse?.reason.toString().contains(MultiServiceConstants.Invalid_Auth_Xml_Format, true)) {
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
            Log.e("response_2", it.toString())
            pDialog.dismiss()

        }

        mAadharViewModel2.kyc_request.observe(this) {

            Log.e("response_3", it.toString())
            pDialog.dismiss()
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

                        aadhaarData = aadhaarResponse!!.dOEkyc!!

                        if (dial.isShowing) {
                            dial.dismiss()
                        }

                        aadharDetails()

                    } catch (e: Exception) {
                        pDialog.dismiss()
                        e.printStackTrace()
                    }
                } else {
                    pDialog.dismiss()
                    if (dial.isShowing) {
                        dial.dismiss()
                    }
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
            } else {
                dial.dismiss()
                pop_up_msg(this, langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                )
                )

            }
        }

        mAadharViewModel2.kyc_Error.observe(this) {
            //Log.e("adhResp_kyc_req_err", it.toString())
            pDialog.dismiss()
//            if(dial.isShowing){
//                dial.dismiss()
//            }
            pop_up_msg(this, langSession.getPrefsData(LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)))
        }


//        dlServicesViewModel.getCustomStateVM(this@MobUpdateAdhar, lastEndorseStateCode)
//
//        dlServicesViewModel.mmState.observe(this, androidx.lifecycle.Observer {
//            try {
//                if (it.status_code.equals("00", ignoreCase = true)) {
//                    allowAddrChangeAtDlservReqst = it.customSt[0].allowAddrChangeAtDlservReqst
//                }
//            } catch (e: Exception) {
//            }
//        })

        mView.ekycWrapperResponseSarathi.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            Log.d("adhar_resp", it.toString())
            try {
                if (it.apiMessage?.statusCode == 200) {

                    txnNo = it.data?.txNo.toString()


                    if (txnNo!!.length > 23 && txnNo!!.contains("T")) {

                        txnNo = txnNo!!.substring(0, 23)
                        txnNo = txnNo!!.replace("T", " ")

                        val formatter: SimpleDateFormat = SimpleDateFormat(MultiServiceConstants.yy_mm_dd_hh)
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

        mView.ekycVerifyResSarathi.observe(this, androidx.lifecycle.Observer {
            Log.d("ekycVerifyResSarathi", it.toString())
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
                                    MultiServiceConstants.unable_to_verify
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

        // new API changes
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

        // new API changes
        mAadharViewModel2.getOtp.observe(this) {
            pDialog.cancel()
            try {
                if (it.status.equals("Success", true)) {
                    txnNo = it.txnNo.trim()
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

                if (dial.isShowing) {
                    dial.dismiss()
                }

                val aadhaarResponse = it.dOEkyc
                adharData = aadhaarResponse

                adharDetails()

            } catch (e: Exception) {
                pDialog.dismiss()
                pop_up_msg(
                    this@ClMobUpdateAdhar,
                    "Unable to proceed your request, Please try after some time"
                )
            }
        }

        // new API changes
        mAadharViewModel2.mUserDetails.observe(this) {
            pDialog.dismiss()
            pop_up_msg(
                this@ClMobUpdateAdhar,
                "Unable to proceed your request, Please try after some time"
            )
        }
    }

    // new API changes
    private fun adharDetails() {

        val d = Dialog(mContext)
        d.setContentView(R.layout.user_adhar_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txtDlHolderName: AppCompatTextView = d.findViewById(R.id.txt_dl_holder_name)
        val txtDob: AppCompatTextView = d.findViewById(R.id.txt_dob_value)
        val txtRelation: AppCompatTextView = d.findViewById(R.id.txt_relation)
        val txtGender: AppCompatTextView = d.findViewById(R.id.txt_gender)
        val close: CustomWegetLayout = d.findViewById(R.id.close_request)
        val next: CustomWegetLayout = d.findViewById(R.id.next_request)
        val imageView: ImageView = d.findViewById(R.id.iv_report_traffic_violation_icon_in)
        val roundCardViewIn: CardView = d.findViewById(R.id.round_card_view_in)
        val txtDlNo: TextView = d.findViewById(R.id.txt_dl_no)

        try {
            txtDlHolderName.text = adharData.name!!.trim()
            txtDob.text = adharData.dob
            txtRelation.text = adharData.careOf.trim()

            if (adharData.gender.trim() == MultiServiceConstants.M) {
                txtGender.text = MultiServiceConstants.Male
            } else {
                txtGender.text = MultiServiceConstants.Female
            }

            txtDlNo.text = MultiServiceConstants.CL_No + " " + clNo!!.trim()
            if (adharData.pht.isNullOrEmpty() || adharData.pht == "") {
                roundCardViewIn.visibility =
                    View.GONE
            } else {
                roundCardViewIn.visibility =
                    View.VISIBLE
                imageView.setImageBitmap(
                    Utility.decodeBase64Bitmap(adharData.pht)
                )
            }


        } catch (e: Exception) {
        }

        next.setOnClickListener {
            d.dismiss()
            val intent = Intent(mContext, ClConfirmMobNo::class.java)
            intent.putExtra(MultiServiceConstants.aadharData, adharData)
            intent.putExtra(MultiServiceConstants.DL, clNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.aadhaarLastFourDigitMobileNo, aadhaarLastFourDigitMobileNo)
            startActivity(intent)
            finish()
        }

        close.setOnClickListener {
            d.dismiss()
        }

        d.show()

    }

    private fun aadharDetails() {

        val d = Dialog(mContext)
        d.setContentView(R.layout.user_adhar_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txtDlHolderName: AppCompatTextView = d.findViewById(R.id.txt_dl_holder_name)
        val txtDob: AppCompatTextView = d.findViewById(R.id.txt_dob_value)
        val txtRelation: AppCompatTextView = d.findViewById(R.id.txt_relation)
        val txtGender: AppCompatTextView = d.findViewById(R.id.txt_gender)
        val close: CustomWegetLayout = d.findViewById(R.id.close_request)
        val next: CustomWegetLayout = d.findViewById(R.id.next_request)
        val imageView: ImageView = d.findViewById(R.id.iv_report_traffic_violation_icon_in)
        val roundCardViewIn: CardView = d.findViewById(R.id.round_card_view_in)
        val txtDlNo: TextView = d.findViewById(R.id.txt_dl_no)

        try {
            txtDlHolderName.text = aadhaarData.name!!.trim()
            txtDob.text = aadhaarData.dob
            txtRelation.text = aadhaarData.careOf.trim()

            if (aadhaarData.gender.trim() == MultiServiceConstants.M) {
                txtGender.text = MultiServiceConstants.Male
            } else {
                txtGender.text = MultiServiceConstants.Female
            }

            txtDlNo.text = MultiServiceConstants.CL_No + " " + clNo!!.trim()
            if (aadhaarData.pht.isNullOrEmpty() || aadhaarData.pht == "") {
                roundCardViewIn.visibility =
                        View.GONE
            } else {
                roundCardViewIn.visibility =
                        View.VISIBLE
                imageView.setImageBitmap(
                        Utility.decodeBase64Bitmap(aadhaarData.pht)
                )
            }


        } catch (e: Exception) {
        }

        next.setOnClickListener {
            d.dismiss()
                val intent = Intent(mContext, ClConfirmMobNo::class.java)
                intent.putExtra(MultiServiceConstants.aadharData, aadhaarData)
                //intent.putExtra("DLDetails", dlDetails)
                intent.putExtra(MultiServiceConstants.DL, clNo)
                intent.putExtra(MultiServiceConstants.dob, dob)
                intent.putExtra(MultiServiceConstants.aadhaarLastFourDigitMobileNo, aadhaarLastFourDigitMobileNo)
                startActivity(intent)
                finish()
        }

        close.setOnClickListener {
            d.dismiss()
        }

        d.show()

    }

    private fun clickListner() {

        binding.txtReset.setOnClickListener {
            binding.etOtp.text.clear()
        }

        binding.txtServiceSubmit.setOnClickListener {
            if (binding.etOtp.text.isEmpty() && binding.adharRadio.isChecked) {
                pop_up_msg(this, MultiServiceConstants.enter_adhar_number)
            } else if (binding.etOtp.text.length < 12 && binding.adharRadio.isChecked) {
                pop_up_msg(this, MultiServiceConstants.enter_valid_adhar_number)
            } else if (binding.etOtp.text.length > 12 && binding.adharRadio.isChecked) {
                pop_up_msg(this, MultiServiceConstants.enter_valid_adhar_number)
            } else if (binding.etOtp.text.isEmpty() && binding.vidRadio.isChecked) {
                pop_up_msg(this, MultiServiceConstants.valid_enter_vid)
            } else if (binding.etOtp.text.length < 16 && binding.vidRadio.isChecked) {
                pop_up_msg(this, MultiServiceConstants.enter_virtual_number)
            } else if (!binding.decKyc.isChecked && binding.vidRadio.isChecked) {
                pop_up_msg(this, MultiServiceConstants.valid_enter_vid_ekyc)
            } else if (!binding.decKyc.isChecked && binding.adharRadio.isChecked) {
                pop_up_msg(this, MultiServiceConstants.valid_enter_adhar_ekyc)
            } else {
                pDialog.show()

                val rnd = Random()
                val number: Int = rnd.nextInt(9999999999.toInt())

/*                val clNumber = binding.etOtp.text.toString().trim().toByteArray(charset(MultiServiceConstants.UTF8))
                val aadharBase64 = android.util.Base64.encodeToString(clNumber, android.util.Base64.DEFAULT)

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

                // new API changes
                nk = SarathiAdhrToken.generateToken(this@ClMobUpdateAdhar)!!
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

    private fun initFun() {

        sessionManager = UserSessionManager(this)
        langSession = LanguageKeySession(this)
        retrofitService_one = EkYCService.getInstance(this)
        retrofitServiceVahan = VahanProService.getInstance(this)

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
                langSession.getPrefsData(
                        LanguageConstants.label_challan_please_wait, MultiServiceConstants.pls_wait
                )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)


        if (intent != null) {
            dob = intent.getStringExtra(MultiServiceConstants.dobValue).toString()
            clNo = intent.getStringExtra(MultiServiceConstants.dlValue).toString()
        }

        binding.txtDlNumber.text = clNo!!.trim()

        retrofitService = DlServiceInt.getDlInstance(mContext)
        dlServicesViewModel = ViewModelProvider(this, DlServiceViewModelFactory(DlServicesRepository(retrofitService, this)))[DlServicesViewModel::class.java]

        mView = ViewModelProvider(this, SarthiEkycViewFactory(SarthiEkycRespository(retrofitService_one)))[SarthiEkycViewModel::class.java]

        viewModelv1 = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitServiceVahan)))[VahanProViewModle::class.java]

        mAadharInterface2 = AdrInterface.getSarInstance(mContext)
        mAadharViewModel2 = ViewModelProvider(this, AdrFactory(AdrRepo(mAadharInterface2)))[AdhrViewModel::class.java]

        binding.txtDlNumber.text = clNo!!.trim()
        binding.mvvmId.serviceLabel.text = sarthiSession.getName()

        // new API changes
        //mAadharViewModel2.newToken()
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

        dial = Dialog(context)
        dial.setContentView(R.layout.validateotp)
        dial.setCanceledOnTouchOutside(false)
        dial.setCancelable(false)
        dial.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val ok_button: ImageView = dial.findViewById(R.id.pop_up_close)
        val resendOtp: TextView = dial.findViewById(R.id.resendOtp)
        val shownPin: ImageView = dial.findViewById(R.id.showmpin)
        val submitOtp: TextView = dial.findViewById(R.id.submitOtp)
        val enterOtp: EditText = dial.findViewById(R.id.enterOtp)
        val time_text: TextView = dial.findViewById(R.id.time_text)
        val txt_reset: TextView = dial.findViewById(R.id.txt_reset)
        val disPlay_mobile: TextView = dial.findViewById(R.id.disPlay_mobile)
        val pop_up_close: ImageView = dial.findViewById(R.id.pop_up_close)

        pop_up_close.setOnClickListener {
            dial.dismiss()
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
                time_text.text = MultiServiceConstants.Time_remaining + millisUntilFinished / 1000
                resendOtp.visibility = View.GONE
                time_text.visibility = View.VISIBLE
            }

            override fun onFinish() {
                resendOtp.visibility = View.VISIBLE
                time_text.text = MultiServiceConstants.ZERO
                time_text.visibility = View.GONE
            }
        }.start()


        shownPin.setOnClickListener {

            if (enterOtp.transformationMethod.equals(PasswordTransformationMethod.getInstance())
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
                    time_text.text = MultiServiceConstants.Time_remaining + millisUntilFinished / 1000
                    resendOtp.visibility = View.GONE
                    time_text.visibility = View.VISIBLE
                }

                override fun onFinish() {
                    resendOtp.visibility = View.VISIBLE
                    time_text.text = MultiServiceConstants.ZERO
                    time_text.visibility = View.GONE
                }
            }.start()


            val clNumber = binding.etOtp.text.toString().trim().toByteArray(charset(MultiServiceConstants.UTF8))
            val aadharBase64 =  android.util.Base64.encodeToString(clNumber, android.util.Base64.DEFAULT)

            val rnd = SecureRandom()
            val number: Int = rnd.nextInt(9999999999.toInt())

            // new API changes
            nk = SarathiAdhrToken.generateToken(this@ClMobUpdateAdhar)!!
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

                    val clNumber =  binding.etOtp.text.toString().trim().toByteArray(charset(MultiServiceConstants.UTF8))
                    val aadharBase64 = android.util.Base64.encodeToString(
                            clNumber,
                            android.util.Base64.DEFAULT
                    )

/*
                     mAadharViewModel2.doAadhaarRequest(
                        aadharBase64,
                        isAuth = false,
                        isDemo = false,
                        isEkyc = true,
                        isOTP = true,
                        random_number = MultiServiceConstants.Random_number,
                        trans_no = txnNo!!,
                        otp = enterOtp.text.toString(),
                        is_verify = true
                    )
*/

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
                dial.dismiss()
            }
        }
        dial.show()
    }

    fun formtDate(fdate: String?): String? {
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat(MultiServiceConstants.yyyyMMdd)
        val d = SimpleDateFormat(MultiServiceConstants.DD_MMM_YYYY)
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