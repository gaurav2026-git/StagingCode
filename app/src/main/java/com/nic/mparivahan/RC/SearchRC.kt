package com.nic.mparivahan.RC

import ai.protectt.app.security.main.AppProtecttInteractor
import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.provider.Settings
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.core.content.ContextCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.gson.Gson
import com.nic.mparivahan.Account.CitizenLogin
import com.nic.mparivahan.Account.GenerateSecurity
import com.nic.mparivahan.Account.Model.SecurityViewModal
import com.nic.mparivahan.Account.Model.State
import com.nic.mparivahan.Account.Model.StateMaster
import com.nic.mparivahan.Account.NewUserIdRequest
import com.nic.mparivahan.Account.Repository.SecurityRepo
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.SecurityFactory
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.ViewModel.SignInModleFactory
import com.nic.mparivahan.Account.ViewModel.SignInViewModel
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.MPARIVAHAN_DOC
import com.nic.mparivahan.Conts.Contstant.Companion.logout_msg
import com.nic.mparivahan.Conts.Contstant.Companion.randomString
import com.nic.mparivahan.Conts.LanguageChange.Companion.search_rc
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dl.SearchDL
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.PushNotification.NaxpToKenService
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Alert_Box_WBtn.Alert_Box_Without_Button
import com.nic.mparivahan.RC.Model.RcModelsDet
import com.nic.mparivahan.RC.Model.RecentSearch
import com.nic.mparivahan.RC.RConstant.RContants
import com.nic.mparivahan.RC.RConstant.RContants.Companion.RC_SERVICE_INTENT
import com.nic.mparivahan.RC.RConstant.RContants.Companion.validateOtpRc
import com.nic.mparivahan.RC.RcInterface.AllIndiaPermit
import com.nic.mparivahan.RC.RcInterface.CellClickListener
import com.nic.mparivahan.RC.RcInterface.RcImpoundService
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.Repository.PermitRepository
import com.nic.mparivahan.RC.Repository.RcImpoundRepository
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.ViewModel.PermitViewModel
import com.nic.mparivahan.RC.ViewModel.PermitViewModelFactory
import com.nic.mparivahan.RC.ViewModel.RcImpoundModel
import com.nic.mparivahan.RC.ViewModel.RcImpoundViewModelFactory
import com.nic.mparivahan.RC.ViewModel.RcViewModel
import com.nic.mparivahan.RC.ViewModel.RcViewModelFactory
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.PaggingSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivitySearchRcBinding
import org.json.JSONObject
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date

class SearchRC : AppCompatActivity(), CellClickListener {
    lateinit var mRcViewModel: RcViewModel
    lateinit var mRcService: RcService
    lateinit var rcImpoundModel: RcImpoundModel
    private lateinit var rcImpoundService: RcImpoundService
    private lateinit var permitService: AllIndiaPermit
    lateinit var rcPermitModel: PermitViewModel
    lateinit var mContext: Context
    lateinit var etSearchRC: EditText
    lateinit var llSearchRC: LinearLayout
    lateinit var ll_rc: LinearLayout
    lateinit var txtOwnerName: TextView
    lateinit var title_name: TextView
    lateinit var insurance_title: TextView
    lateinit var pucc_title: TextView
    lateinit var txtRegAuthority: TextView
    lateinit var txtVehicleClass: TextView
    lateinit var txtFuelType: TextView
    lateinit var txtVehicleAge: TextView
    lateinit var txtVeicleStatus: TextView
    lateinit var txtRegDate: TextView
    lateinit var txtFitnessUpTo: TextView
    lateinit var txtInsuranceUpTo: TextView
    lateinit var txtTaxValidUpTo: TextView
    lateinit var txtPuccUpTo: TextView
    lateinit var txtBlackListStatus: TextView

    lateinit var LayoutBlackListStatus: LinearLayout
    lateinit var pDialog: ProgressDialog
    lateinit var nexgenarrow: LinearLayout
    lateinit var createvirtualrc: LinearLayout
    lateinit var viewChallan: LinearLayout
    private lateinit var bottomSheetBehavior: BottomSheetBehavior<CoordinatorLayout>
    lateinit var bottom: CoordinatorLayout
    lateinit var createvirtualrcbutton: TextView
    lateinit var closebutton: TextView
    lateinit var rc: String
    lateinit var databaseHelper: DatabaseHelper
    lateinit var sessionManager: UserSessionManager
    lateinit var rcdetails: RcModelsDet
    lateinit var linear_menu_bar: LinearLayout
    lateinit var redirect_DashBoard: LinearLayout
    lateinit var redirect_Rcdashboard: LinearLayout
    lateinit var dl_dashboard: LinearLayout
    lateinit var chassis_no_txt: TextView
    lateinit var engine_no_txt: TextView
    lateinit var chassino: String
    lateinit var enginno: String
    lateinit var chassis_no_et: EditText
    lateinit var engine_no_et: EditText
    lateinit var llRecentRC: LinearLayout
    lateinit var recentSearchList: ArrayList<RecentSearch>
    lateinit var doc_id: String
    lateinit var vehicle_number: TextView
    lateinit var linear_permit_number: LinearLayout
    lateinit var linear_permit_validUpto: LinearLayout
    lateinit var national_permit_no: TextView
    lateinit var national_permit_no_valid_upto: TextView
    lateinit var service: String
    private var isViewChallanToOpen: Int = 0

    lateinit var txt_check_impound: TextView
    lateinit var vehicleImpoundLl: LinearLayout
    lateinit var txt_vehicle_impound_value: TextView
    lateinit var seizureImpoundLl: LinearLayout
    lateinit var txt_seizure_impound_value: LinearLayout
    lateinit var var_rc_value: String

    private lateinit var binding: ActivitySearchRcBinding
    lateinit var session: LanguageKeySession
    lateinit var tv_chassis_no: TextView
    lateinit var tv_engine_no: TextView
    lateinit var viewModel: SignInViewModel
    private lateinit var retrofitService: SignService
    var diloge: Dialog? = null

    val impoundListtitleArray: ArrayList<String> = ArrayList<String>()
    val impoundListdescArray: ArrayList<String> = ArrayList<String>()

    lateinit var viewModelAddMob: VahanProViewModle
    lateinit var retrofitServiceAddMob: VahanProService
    var stateCode = " "
    var offCode = " "
    var mobile_no = " "
    lateinit var pSession: PaggingSession

    //Protect AI change
    private lateinit var mSecurityViewModal: SecurityViewModal
    private lateinit var mGenerateSecurity: GenerateSecurity
    var apiNumber = 0

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchRcBinding.inflate(layoutInflater)
        setContentView(binding.root)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        mContext = this@SearchRC
        search_rc(mContext, binding)
        sessionManager = UserSessionManager(this)
        pSession = PaggingSession(this)

        session = LanguageKeySession(this)
        rcImpoundService = RcImpoundService.getInstanceForImpound(mContext)
        mRcService = RcService.getInstance(this@SearchRC)
        permitService = AllIndiaPermit.getInstance(this@SearchRC)

        retrofitServiceAddMob = VahanProService.getInstance(this)
        viewModelAddMob = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitServiceAddMob))
        ).get(VahanProViewModle::class.java)
        rcPermitModel =
            ViewModelProvider(this, PermitViewModelFactory(PermitRepository(permitService))).get(
                PermitViewModel::class.java
            )

        databaseHelper = DatabaseHelper.getInstance(mContext)
        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        var_rc_value = intent.getStringExtra("RC_Number").toString()
        mRcViewModel = ViewModelProvider(
            this,
            RcViewModelFactory(RcRepository(mRcService))
        ).get(RcViewModel::class.java)
        rcImpoundModel = ViewModelProvider(
            this,
            RcImpoundViewModelFactory(RcImpoundRepository(rcImpoundService))
        ).get(RcImpoundModel::class.java)

        retrofitService = SignService.getInstance(this)
        viewModel =
            ViewModelProvider(this, SignInModleFactory(SignInRepository(retrofitService))).get(
                SignInViewModel::class.java
            )
        getID()
        service = intent.getStringExtra(RC_SERVICE_INTENT).toString()
        if (service.equals(RContants.INSURANCE)) {
            title_name.text =
                session.getPrefsData(LanguageConstants.insurance_search, "Insurance Search")
        }
        if (service.equals(RContants.PUCC)) {
            title_name.text = session.getPrefsData(LanguageConstants.pucc_Search, "PUCC Search")
        }


        if (!var_rc_value.isNullOrEmpty()) {
            //Protect AI change
            pDialog.show()
            //mRcViewModel.getRcDetails(var_rc_value, sessionManager.getID(),this)
        }

        //Protect AI change
        mGenerateSecurity = GenerateSecurity.getInstance(this@SearchRC)
        mSecurityViewModal = ViewModelProvider(
            this,
            SecurityFactory(SecurityRepo(mGenerateSecurity))
        )[SecurityViewModal::class.java]

        apiNumber = 1
        createRequest()

        //Protect AI change
        mSecurityViewModal.mUpdateApiResponse.observe(this) {
            Log.d("security_response_body4", it.toString())
            try {
                if (it.statusCode == "TSSP001") {
                    Contstant.keyAfterLogin = AppProtecttInteractor.getProtecttTrust(
                        it.data.toString(),
                        applicationContext,
                        "prod"
                    )

                    when (apiNumber) {
                        1 -> {
                            mRcViewModel.getRcDetails(var_rc_value, sessionManager.getID(), this)
                        }

                        2 -> {
                            mRcViewModel.getVirtualRcDetails(sessionManager.getID(), mContext)
                        }

                        3 -> {
                            mRcViewModel.doUpdatelRC(
                                sessionManager.getID(),
                                doc_id.toString(),
                                this
                            )
                        }
                    }

                } else {
                    msgFinish(this@SearchRC, it.statusDesc)
                }
            } catch (e: Exception) {
                msgFinish(this@SearchRC, getString(R.string.something_please_try_after_some_time))
            }

        }

        mSecurityViewModal.errorM.observe(this) {
            pDialog.dismiss()
            Log.d("security_response_body4", it.toString())
            msgFinish(this@SearchRC, "Unable to process your request, Please try later.")
        }


        mRcViewModel.rclist.observe(this) {
            ll_rc.visibility = View.VISIBLE
            llRecentRC.visibility = View.GONE
            closeKeyboard()
            try {
                if (it.statusCode.equals("NP001")) {
                    var jsonRequest = JSONObject()
                    jsonRequest.put("regnNo", var_rc_value)
                    rcPermitModel.getAllIndiaPermit(jsonRequest)
                    if (it.nrvDetails != null) {
                        if (it != null) {
                            rcdetails = it
                        }
                        if (it.toString().contains("rc_owner_name")) {
                            if (it.nrvDetails.rc_owner_name != null) {
                                txtOwnerName.text = it.nrvDetails.rc_owner_name.toString()
                                chassino = it.nrvDetails.rc_chasi_no.toString()
                                enginno = it.nrvDetails.rc_eng_no.toString()
                                vehicle_number.text = it.nrvDetails.rc_regn_no
                            } else {
                                txtOwnerName.text = "NA"
                            }
                        } else {
                            txtOwnerName.text = "NA"
                        }

                        if (it.toString().contains("rc_regn_dt")) {
                            if (it.nrvDetails.rc_regn_dt != null) {
                                txtRegDate.text = it.nrvDetails.rc_regn_dt
                            } else {
                                txtRegDate.text = "NA"
                            }
                        } else {
                            txtRegDate.text = "NA"
                        }

                        if (it.toString().contains("rc_vh_class_desc")) {
                            if (it.nrvDetails.rc_vh_class_desc != null) {
                                txtVehicleClass.text = it.nrvDetails.rc_vh_class_desc
                            } else {
                                txtVehicleClass.text = "NA"
                            }
                        } else {
                            txtVehicleClass.text = "NA"
                        }

                        if (it.toString().contains("rc_fuel_desc")) {
                            if (it.nrvDetails.rc_fuel_desc != null) {
                                txtFuelType.text = it.nrvDetails.rc_fuel_desc
                            } else {
                                txtFuelType.text = "NA"
                            }
                        } else {
                            txtFuelType.text = "NA"
                        }

                        if (it.toString().contains("rc_regn_dt")) {
                            if (it.nrvDetails.rc_regn_dt != null) {
                                txtRegDate.text = it.nrvDetails.rc_regn_dt
                            } else {
                                txtRegDate.text = "NA"
                            }
                        } else {
                            txtRegDate.text = "NA"
                        }

                        if (it.toString().contains("rc_fit_upto")) {
                            if (it.nrvDetails.rc_fit_upto != null) {
                                txtFitnessUpTo.text = it.nrvDetails.rc_fit_upto
                            } else {
                                txtFitnessUpTo.text = "NA"
                            }
                        } else {
                            txtFitnessUpTo.text = "NA"
                        }

                        if (it.toString().contains("rc_insurance_upto")) {
                            if (!DashUtils.is_Null(it.nrvDetails.rc_insurance_upto)) {
                                if (service.equals(RContants.INSURANCE)) {
                                    txtInsuranceUpTo.text = it.nrvDetails.rc_insurance_upto
                                    txtInsuranceUpTo.setTextColor(
                                        ContextCompat.getColor(
                                            this,
                                            R.color.wear_helmet
                                        )
                                    )
                                } else {
                                    txtInsuranceUpTo.text = it.nrvDetails.rc_insurance_upto
                                }
                            } else {
                                txtInsuranceUpTo.text = "NA"
                            }
                        } else {
                            txtInsuranceUpTo.text = "NA"
                        }

                        if (it.toString().contains("rc_tax_upto")) {
                            if (!DashUtils.is_Null(it.nrvDetails.rc_tax_upto)) {
                                txtTaxValidUpTo.text = it.nrvDetails.rc_tax_upto
                            } else {
                                binding.taxlinear.visibility = View.GONE
                                txtTaxValidUpTo.text = "NA"
                            }
                        } else {
                            binding.taxlinear.visibility = View.GONE
                            txtTaxValidUpTo.text = "NA"
                        }

                        if (it.toString().contains("rc_blacklist_status")) {
                            if (!DashUtils.is_Null(it.nrvDetails.rc_blacklist_status)) {
                                LayoutBlackListStatus.visibility = View.VISIBLE
                                txtBlackListStatus.text = it.nrvDetails.rc_blacklist_status
                            } else {
                                LayoutBlackListStatus.visibility = View.GONE
                            }
                        } else {
                            LayoutBlackListStatus.visibility = View.GONE
                        }

                        if (it.toString().contains("rc_np_no")) {
                            if (!DashUtils.is_Null(it.nrvDetails.rc_np_no) && !it.nrvDetails.rc_np_no.equals(
                                    "NA",
                                    true
                                )
                            ) {
                                national_permit_no.text = it.nrvDetails.rc_np_no
                            } else {
                                linear_permit_number.visibility = View.GONE
                            }
                        } else {
                            linear_permit_number.visibility = View.GONE
                        }

                        //for rc permit upto -- >
                        if (it.toString().contains("rc_permit_valid_upto")) {
                            if (!DashUtils.is_Null(it.nrvDetails.rc_permit_valid_upto)) {
                                binding.permitValidUpto.text = it.nrvDetails.rc_permit_valid_upto
                            } else {
                                binding.linearPermit.visibility = View.GONE
                            }
                        } else {
                            binding.linearPermit.visibility = View.GONE
                        }
                        //for nationalPermit validupto -- >
                        if (it.toString().contains("rc_np_upto")) {
                            if (!DashUtils.is_Null(it.nrvDetails.rc_np_upto) && !it.nrvDetails.rc_np_upto.equals(
                                    "NA",
                                    true
                                )
                            ) {
                                national_permit_no_valid_upto.text = it.nrvDetails.rc_np_upto
                            } else {
                                linear_permit_validUpto.visibility = View.GONE
                            }
                        } else {
                            linear_permit_validUpto.visibility = View.GONE
                        }

                        //for RC Norms --
                        if (it.toString().contains("rc_norms_desc")) {
                            if (!DashUtils.is_Null(it.nrvDetails.rc_norms_desc) && !it.nrvDetails.rc_norms_desc.equals(
                                    "NA",
                                    true
                                )
                            ) {
                                binding.rcNormsDecVal.text = it.nrvDetails.rc_norms_desc
                            } else {
                                binding.rcNormsDesLinear.visibility = View.VISIBLE
                                binding.rcNormsDecVal.text = "Not Available|Applicable"
                            }
                        } else {
                            binding.rcNormsDesLinear.visibility = View.GONE
                        }

                        if (it.toString().contains("rc_pucc_upto")) {
                            if (!DashUtils.is_Null(it.nrvDetails.rc_pucc_upto)) {
                                if (service.equals(RContants.PUCC)) {
                                    txtPuccUpTo.text = it.nrvDetails.rc_pucc_upto
                                    txtPuccUpTo.setTextColor(
                                        ContextCompat.getColor(
                                            this,
                                            R.color.wear_helmet
                                        )
                                    )
                                } else {
                                    txtPuccUpTo.text = it.nrvDetails.rc_pucc_upto
                                }
                            } else {
                                txtPuccUpTo.text = "NA"
                            }

                        } else {
                            txtPuccUpTo.text = "NA"
                        }

                        if (it.toString().contains("rc_status")) {
                            if (it.nrvDetails.rc_status != null) {
                                txtVeicleStatus.text = it.nrvDetails.rc_status

                                if (it.nrvDetails.rc_status.toString().equals("Fitness Expired")) {
                                    txtVeicleStatus.setTextColor(Color.RED)
                                }
                            } else {
                                txtVeicleStatus.text = "NA"
                            }
                        } else {
                            txtVeicleStatus.text = "NA"
                        }

                        //for hpt->
                        if (it.toString().contains("rc_financer")) {
                            if (!DashUtils.is_Null(it.nrvDetails.rc_financer) && !it.nrvDetails.rc_norms_desc.equals(
                                    "No",
                                    true
                                )
                            ) {
                                binding.hptTxtVal.text = "Yes"
                            } else {
                                binding.hptTxtVal.text = "No"
                            }
                        } else {
                            binding.hptTxtVal.text = "No"
                        }

                        if (it.toString().contains("rc_registered_at")) {
                            if (it.nrvDetails.rc_registered_at != null) {
                                txtRegAuthority.text = it.nrvDetails.rc_registered_at
                            } else {
                                txtRegAuthority.text = "NA"
                            }
                        } else {
                            txtRegAuthority.text = "NA"
                        }

                        val dtStart: String = it.nrvDetails.rc_regn_dt.toString()
                        val format = SimpleDateFormat("dd-MMM-yyyy")
                        try {
                            val date = format.parse(dtStart)
                            val difference: Int = monthsBetweenDates(date)
                            // Log.e("differnce", "" + difference)
                            var years = difference / 12
                            var months = difference % 12
                            txtVehicleAge.text =
                                years.toString() + " Years " + " & " + months + " months"
                            if (databaseHelper.checkRecentSearchAvailableDetails(it.nrvDetails.rc_regn_no) === 0) {
                                databaseHelper.saveRecentSearch(
                                    it.nrvDetails.rc_regn_no,
                                    it.nrvDetails.rc_owner_name,
                                    "RC",
                                    SimpleDateFormat("yyyyMMddHHmmss").format(Date()),
                                    it.nrvDetails.rc_vh_class_desc
                                )
                            } else {
                                databaseHelper.recentSearchNumber(
                                    it.nrvDetails.rc_regn_no,
                                    SimpleDateFormat("yyyyMMddHHmmss").format(
                                        Date()
                                    ),
                                    it.nrvDetails.rc_owner_name
                                )
                            }

                        } catch (e: ParseException) {
                            // TODO Auto-generated catch block
                            e.printStackTrace()
                        }

                        stateCode = it.nrvDetails.state_cd.toString()

                        if (it.nrvDetails.rc_regn_no?.take(2) == "JH" && it.nrvDetails.rc_status.toString()
                                .equals("Fitness Expired")
                        ) {
                            binding.llPly.visibility = View.VISIBLE
                        } else {
                            binding.llPly.visibility = View.GONE
                        }

                    } else {
                        ll_rc.visibility = View.INVISIBLE
                        pop_up_msg(mContext, it.statusDesc)
                    }
                } else if (it.statusCode.equals("NR090")) {
                    pDialog.cancel()
                    ll_rc.visibility = View.INVISIBLE
                    logout_msg(
                        mContext,
                        "Vehicle Number: " + var_rc_value + " \n\n" + it.statusDesc,
                        1
                    )
                } else if (it.statusCode.equals("NR091")) {
                    pDialog.cancel()

                    ll_rc.visibility = View.INVISIBLE
                    logout_msg(
                        mContext,
                        "Vehicle Number: " + var_rc_value + " \n" + it.statusDesc,
                        2
                    )
                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    pDialog.cancel()

                    ll_rc.visibility = View.INVISIBLE
                    pop_up_msg(mContext, "Vehicle Number: " + var_rc_value + " \n" + it.statusDesc)
                } else {
                    pDialog.cancel()

                    ll_rc.visibility = View.INVISIBLE
                    pop_up_msg(mContext, "Vehicle Number: " + var_rc_value + " \n" + it.statusDesc)
                }
            } catch (e: Exception) {
                pDialog.cancel()
            }
        }

        mRcViewModel.errorMessage.observe(this) {
            // Log.e("error", it.toString())
            pop_up_msg(mContext, "Vehicle Number: " + var_rc_value + " \n" + "Try after some time")
            pDialog.cancel()
        }


        rcPermitModel.permitLiveData.observe(this) {
            pDialog.cancel()
            try {
                var hashkeys = it
                if (hashkeys != null) {
                    binding.linearAitpLayout.visibility = View.VISIBLE
                    binding.linearAitpnumberLayout.visibility = View.GONE

                    binding.aitpPermitNumberTxt.text = hashkeys.get("permitNo")
                    binding.aitpPermitValidUpto.text = hashkeys.get("permitUpto")
                }
            } catch (e: Exception) {
                binding.linearAitpLayout.visibility = View.GONE
                binding.linearAitpnumberLayout.visibility = View.GONE

            }
        }

        rcPermitModel.permitLiveDataError.observe(this) {
            pDialog.cancel()
        }

        mRcViewModel.virtualRcError.observe(this, Observer
        {
            //  Log.e("error", it.toString())
            pop_up_msg(
                mContext, session.getPrefsData(
                    LanguageConstants.unable_to_crate_virtual_rc,
                    "Unable to create the virtual RC, Please try after some time"
                )
            )

            pDialog.cancel()
        })

        //get state code-->
        viewModelAddMob.getStateCode.observe(this) {
            Log.d("getStateCode__", it.toString())
            if (it != null) {
                try {
                    if (!DashUtils.is_Null(it.stateCd)) {
                        stateCode = it.stateCd
                        offCode = it.offCd.toString()
                        val enter_chassi = chassis_no_et.text.toString()
                        val enter_engin = engine_no_et.text.toString()
                        mRcViewModel.doRcValidate(
                            rcdetails.nrvDetails.rc_regn_no.toString(),
                            sessionManager.getID().toString(),
                            enter_chassi,
                            enter_engin, this, MPARIVAHAN_DOC
                        )
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }

        viewModelAddMob.getStateCodeError.observe(this) {

            pop_up_msg(this@SearchRC, "Service is temporary unavailable.\n" +
                    "Try After some time")
            pDialog.dismiss()
        }

        viewModel.getSendOTPRes.observe(this, Observer {

            try {
                pDialog.dismiss()
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    var sessionManager = UserSessionManager(this)

                    var stateMast = PaggingSession(this)
                    val gson = Gson()
                    val mStateMaster: StateMaster = gson.fromJson(
                        stateMast.getStateMaster(),
                        com.nic.mparivahan.Account.Model.StateMaster::class.java
                    )
                    var stateList: ArrayList<State> = mStateMaster.states
                    val matchesstates = stateList.filter {
                        it.stateCode == stateCode && it.isNgmp == 2
                    }
                    if (!matchesstates.isEmpty()) {

                    } else {
                        mobile_no = sessionManager.getMobileNo()
                    }
                    diloge = validateOtpRc(
                        this,
                        this,
                        mobile_no,
                        viewModel,
                        it.recordId.toString(),
                        rcdetails.nrvDetails.rc_regn_no.toString(),
                        "RC",
                        " ",
                        pDialog
                    )
                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    pop_up_msg(this, it.statusDesc)
                }
            } catch (error: Exception) {
                pDialog.dismiss()
            }

        })

        viewModel.getOTPSendResERROE.observe(this, Observer {

        })


        viewModel.otpDocverifyResult.observe(this, Observer {
            try {
                if (it.statusCode.equals("AL001")) {
                    if (DashUtils.is_Null(it.param)) {
                        if (diloge != null) {
                            diloge!!.dismiss()
                            doc_id = it.citizenDocInfo?.docId.toString()
                            //Protect AI change
                            //mRcViewModel.getVirtualRcDetails(sessionManager.getID(), mContext)
                            apiNumber = 2
                            createRequest()
                        }
                    } else {
                        if (pDialog.isShowing) {
                            pDialog.dismiss()
                        }

                        if (!DashUtils.is_Null(it.param)) {
                            if (diloge != null) {
                                diloge!!.dismiss()
                            }
                            pop_up_msg(this, it.param)
                        } else {
                            if (pDialog.isShowing) {
                                pDialog.dismiss()
                            }
                            pop_up_msg(
                                mContext, session.getPrefsData(
                                    LanguageConstants.unable_to_crate_virtual_rc,
                                    "Unable to create the virtual RC, Please try after some time"
                                )
                            )

                        }
                    }

                } else {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }

                    Toast.makeText(this, it.statusDesc, Toast.LENGTH_LONG).show()
                }


            } catch (error: Exception) {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                if (diloge != null) {
                    diloge!!.dismiss()
                }

                pop_up_msg(
                    mContext, session.getPrefsData(
                        LanguageConstants.unable_to_crate_virtual_rc,
                        "Unable to create the virtual RC, Please try after some time"
                    )
                )

            }
        })

        viewModel.errDocMessResult.observe(this, Observer {

            pDialog.dismiss()
            if (diloge != null) {
                diloge!!.dismiss()
            }
            pop_up_msg(
                mContext, session.getPrefsData(
                    LanguageConstants.unable_to_crate_virtual_rc,
                    "Unable to create the virtual RC, Please try after some time"
                )
            )
        })



        viewModel.resendotpResponse.observe(this) {
            pDialog.dismiss()
            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    Toast.makeText(
                        this,
                        "We have resent the OTP to your Mobile Number",
                        Toast.LENGTH_LONG
                    ).show()
                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    Toast.makeText(this, it.statusDesc, Toast.LENGTH_LONG).show()
                } else {
                    pDialog.dismiss()
                    pop_up_msg(
                        this,
                        "The OTP you entered is invalid, Please enter the correct OTP"
                    )
                }
            } catch (error: Exception) {
                pDialog.dismiss()
                pop_up_msg(
                    this,
                    "Unable to resend the OTP, Please try after some time"
                )
            }

        }


        viewModel.resendotpError.observe(this) {
            pDialog.dismiss()
            pop_up_msg(this, "Unable to Resend the OTP, Please try after some times")
        }

        //for virtual doc observer -- >
        mRcViewModel.getVirtualDocResult.observe(this, Observer
        {
            pDialog.dismiss()
            if (it.statusCode.equals("VTLD005", true)) {
                pop_up_msg(mContext, it.statusDesc.toString())
            } else if (it.statusCode.equals("VTLD001", true)) {
                if (bottomSheetBehavior.state == BottomSheetBehavior.STATE_EXPANDED)
                    bottomSheetBehavior.state = BottomSheetBehavior.STATE_COLLAPSED
                val mparCitizenDocInfo = it.mparCitizenDocInfo
                for (i in 0 until mparCitizenDocInfo.size) {
                    if (mparCitizenDocInfo[i].docNumber.toString().trim()
                            .equals(rcdetails.nrvDetails.rc_regn_no?.trim(), true)
                    ) {
                        doc_id = mparCitizenDocInfo[i].docId.toString()
                        break
                    }
                }
                if (!DashUtils.is_Null(doc_id)) {
                    if (!DashUtils.is_Null(doc_id)) {
                        //Protect AI change
                        apiNumber = 3
                        createRequest()
                    }
                    //mRcViewModel.doUpdatelRC(sessionManager.getID(), doc_id.toString(),this)
                }

            } else if (!DashUtils.is_Null(it.statusDesc)) {
                pDialog.dismiss()
                pop_up_msg(mContext, it.statusDesc.toString())
            } else {
                pDialog.dismiss()
                pop_up_msg(
                    mContext,
                    "Unable to create the Virtual RC, Please try after some time!"
                )
            }
        })

        //forUpdateing the RC --
        mRcViewModel.UpdateRC.observe(this, Observer
        {

            if (pDialog.isShowing) {
                pDialog.cancel()
            }
            try {
                if (it.statusCode.equals("NP001", true)) {
                    rcdetails = it
                    confirmation(
                        mContext,
                        "Virtual RC Successfully Created!",
                        rcdetails,
                        doc_id.toString()
                    )
                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    pop_up_msg(
                        mContext,
                        it.statusDesc
                    )
                } else {

                }


            } catch (e: Exception) {

            }

        })

        mRcViewModel.UpdateRCError.observe(this, Observer
        {
            pDialog.cancel()
            try {
                pop_up_msg(
                    mContext,
                    "Unable to create the Virtual RC, Please try after some time!"
                )


            } catch (e: Exception) {

            }

        })

        mRcViewModel.getVirtualDocResultError.observe(this, Observer
        {
            //Log.e("getVirtualDoc", it.toString())
            pop_up_msg(mContext, "Unable to create the Virtual RC, Please try after some time!")
            pDialog.cancel()
        })

        rcImpoundModel.rcImpoundSuccess.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()

            }
            txt_check_impound.visibility = View.VISIBLE
            vehicleImpoundLl.visibility = View.GONE
            seizureImpoundLl.visibility = View.GONE
            for (i in it.result.indices) {
                if (it.result[i].impound_type.equals("document", true)) {
                    seizureImpoundLl.visibility = View.GONE
                    val textValue = TextView(this@SearchRC)
                    textValue.setTextColor(ContextCompat.getColor(this, R.color.red_new))
                    textValue.textSize = 13f
                    textValue.layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                    )
                    textValue.gravity = Gravity.END
                    textValue.text = it.result[i].document
                    //   Log.e("impoundData",it.result[i].document)
                    txt_seizure_impound_value.addView(textValue)
                    impoundListtitleArray.add(it.result[i].document)
                    impoundListdescArray.add(it.result[i].doc_impound_type)
                }

                if (it.result[i].impound_type.equals("vehicle", true)) {
                    vehicleImpoundLl.visibility = View.GONE
                    impoundListtitleArray.add(it.result[i].impound_type)
                    impoundListdescArray.add("Yes")
                }
            }
            Alert_Box_Without_Button.myCustomAlert(
                this,
                impoundListtitleArray,
                impoundListdescArray
            )
        }


        rcImpoundModel.rcImpoundError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()

            }
            txt_check_impound.visibility = View.VISIBLE
            vehicleImpoundLl.visibility = View.GONE
            seizureImpoundLl.visibility = View.GONE
            popUpMsgImpound(
                this@SearchRC,
                "No Vehicle or Seizure Document impound against the searched RC number."
            )
        }
        // for --validateVirtual RC--
        mRcViewModel.validateRcSucessLiveData.observe(this) {

            if (it.statusCode.equals("NP001", true)) {
                if (isViewChallanToOpen == 0) {
                    val stateMast = PaggingSession(this)
                    val gson = Gson()
                    val mStateMaster: StateMaster = gson.fromJson(
                        stateMast.getStateMaster(),
                        StateMaster::class.java
                    )
                    val stateList: ArrayList<State> = mStateMaster.states
                    val matchesstates = stateList.filter {
                        it.stateCode == stateCode && it.isNgmp == 2
                    }

                    val sessionUser = UserSessionManager(this)
                    //viewModel.sendOtpForRCVerify(this,sessionUser.getMobileNo(),2)

                    if (!matchesstates.isEmpty()) {
                        viewModelAddMob.getOwnerdetails(
                            this,
                            var_rc_value,
                            stateCode,
                            chassis_no_et.text.toString(),
                            offCode,
                            ""
                        )


                    }/* else if(pSession.getIngmp()==1)
                     {
                         var sessionUser = UserSessionManager(this)
                         viewModel.sendOtpForRCVerify(this,sessionUser.getMobileNo(),2)
                     }*/
                    else {
                        // var sessionUser = UserSessionManager(this)
                        viewModel.sendOtpForRCVerify(this, sessionUser.getMobileNo(), 2)
                    }
                } else {
                    pDialog.dismiss()
                    val intent = Intent(this@SearchRC, ViewRcChallanActivity::class.java)
                    intent.putExtra("rcNo", rcdetails.nrvDetails.rc_regn_no.toString())
                    intent.putExtra("type", "RC")
                    intent.putExtra("engineNo", engine_no_et.text.toString())
                    intent.putExtra("chassisNo", chassis_no_et.text.toString())
                    startActivity(intent)
                }
            } else {
                pDialog.dismiss()
                Toast.makeText(
                    applicationContext, it.statusDesc, Toast.LENGTH_LONG
                ).show()
            }
        }

        mRcViewModel.validateRcSucessLiveDataError.observe(this, Observer {
            pDialog.dismiss()

            Toast.makeText(
                applicationContext,
                "Unable to create the virtual Rc, Please try after sometime!",
                Toast.LENGTH_LONG
            ).show()
        })

        viewModelAddMob.ownerDetails_Livedata.observe(this, Observer {
            try {
                if (!DashUtils.is_Null(it)) {
                    mobile_no = it.toString()
                    viewModel.sendOtpForRCVerify(this, mobile_no, 1)
                } else {
                    pDialog.dismiss()
                    var langSession = LanguageKeySession(this)
                    var validString = langSession.getPrefsData(
                        LanguageConstants.validateMobile,
                        getString(R.string.validate1)
                    )
                    RContants.dilogeToUpdate(this, validString)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        })

        //Error-- >
        viewModelAddMob.ownerDetails_LivedataError.observe(this, Observer {
            pDialog.dismiss()

            if (it.equals("Error", true)) {
                Toast.makeText(
                    applicationContext,
                    "Unable to create the virtual Rc, Please try after sometime!",
                    Toast.LENGTH_LONG
                ).show()

            } else {
                var langSession = LanguageKeySession(this)
                var validString = langSession.getPrefsData(
                    LanguageConstants.validateMobile,
                    getString(R.string.validate1)
                )
                RContants.dilogeToUpdate(this, validString)
            }

        })

    }


    fun popUpMsgImpound(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView

        // parivahan.text = session.getPrefsData( LanguageKey.label_log_mparivahan,"mParivahan")
        // ok_button.text = session.getPrefsData( LanguageKey.btn_ok,"OK")

        txt_dialog.text = message

        /* when (message) {
            "No Vehicle or Seizure Document impound against the searched RC number." -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_seiz_doc_impod, "No Vehicle or Seizure Document impound against the searched RC number.")
            }

        }*/

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    override fun onResume() {
        super.onResume()
        try {
            if (CheckConnection.checkForInternet(this)) {
                NaxpToKenService.NapixToken(this)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        if (getCount()!! > 0) {
            linear_menu_bar.visibility = View.GONE
        } else {
            linear_menu_bar.visibility = View.GONE

        }


    }

    @SuppressLint("SetTextI18n")
    private fun getID() {
        txtOwnerName = findViewById(R.id.owner_name_txt)
        txtRegAuthority = findViewById(R.id.registering_auth_txt)
        txtVehicleClass = findViewById(R.id.vehicle_class_txt)
        txtFuelType = findViewById(R.id.fuel_type_txt)
        txtVehicleAge = findViewById(R.id.vehicle_age_txt)
        txtVeicleStatus = findViewById(R.id.rc_status_text)
        txtRegDate = findViewById(R.id.registration_dt_txt)
        txtFitnessUpTo = findViewById(R.id.fitness_txt)
        txtPuccUpTo = findViewById(R.id.pucc_txt)
        txtBlackListStatus = findViewById(R.id.txt_rc_black_list)
        LayoutBlackListStatus = findViewById(R.id.ll_black_list)
        txtTaxValidUpTo = findViewById(R.id.tax_txt_valid)
        txtInsuranceUpTo = findViewById(R.id.insurance_txt)
        etSearchRC = findViewById(R.id.et_search_rc)
        llSearchRC = findViewById(R.id.ll_search_rc)
        nexgenarrow = findViewById(R.id.nexgenarrow)
        createvirtualrc = findViewById(R.id.createvirtualrc)
        viewChallan = findViewById(R.id.viewChallan)
        bottom = findViewById(R.id.bottom)
        createvirtualrcbutton = findViewById(R.id.createvirtualrcbutton)
        closebutton = findViewById(R.id.closebutton)
        linear_menu_bar = findViewById(R.id.linear_menu_bar)
        redirect_DashBoard = findViewById(R.id.redirect_DashBoard)
        redirect_Rcdashboard = findViewById(R.id.redirect_Rcdashboard)
        dl_dashboard = findViewById(R.id.dl_dashboard)
        chassis_no_txt = findViewById(R.id.chassis_no_txt)
        engine_no_txt = findViewById(R.id.engine_no_txt)
        chassis_no_et = findViewById(R.id.chassis_no_et)
        engine_no_et = findViewById(R.id.engine_no_et)
        tv_chassis_no = findViewById(R.id.tv_chassi_no)
        tv_engine_no = findViewById(R.id.tv_engine_no)
        llRecentRC = findViewById(R.id.ll_rec_search)
        vehicle_number = findViewById(R.id.vehicle_number)
        linear_permit_number = findViewById(R.id.linear_permit_number)
        linear_permit_validUpto = findViewById(R.id.linear_permit_validUpto)
        national_permit_no = findViewById(R.id.national_permit_no)
        national_permit_no_valid_upto = findViewById(R.id.national_permit_no_valid_upto)
        ll_rc = findViewById(R.id.ll_rc)
        title_name = findViewById(R.id.title_name)
        insurance_title = findViewById(R.id.insurance_title)
        pucc_title = findViewById(R.id.pucc_title)
        txt_check_impound = findViewById(R.id.txt_check_impound)
        vehicleImpoundLl = findViewById(R.id.vehicleImpoundLl)
        txt_vehicle_impound_value = findViewById(R.id.txt_vehicle_impound_value)
        seizureImpoundLl = findViewById(R.id.seizureImpoundLl)
        txt_seizure_impound_value = findViewById(R.id.txt_seizure_impound_value)
        ll_rc.visibility = View.GONE

        /////Language Key add
        tv_chassis_no.text = session.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_CHASSIS_NO,
            "Chassis No. ( Enter last five digits )"
        )
        /*
                tv_engine_no.text = session.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_CHASSIS_NO,
                    getString(R.string.enter_five_engine_no))
        */

        tv_engine_no.text = session.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_ENGINE_NO,
            getString(R.string.enter_five_engine_no)
        )


        closebutton.text = session.getPrefsData(LanguageConstants.BTN_DL_SERV_CLOSE, "Close")


        nexgenarrow.setOnClickListener {

            finish()
        }

        txt_check_impound.setOnClickListener {
            try {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                pDialog.show()
                val mId = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID)
                val UserSessionManager = UserSessionManager(this@SearchRC)
                val jsonObject = JSONObject()
                jsonObject.put("rc_no", rcdetails.nrvDetails.rc_regn_no.toString())
                jsonObject.put("did", mId)
                jsonObject.put("mid", UserSessionManager.getMobileNo())
                jsonObject.put("tid", UserSessionManager.getCitizenToken())
                jsonObject.put("recordId", UserSessionManager.getID().toLong())
                rcImpoundModel.getRcImpound(jsonObject)
            } catch (e: Exception) {
                e.printStackTrace()
            }
            impoundListdescArray.clear()
            impoundListtitleArray.clear()

        }

        chassis_no_et.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                if (s.toString().length == 5) {
                    engine_no_et.requestFocus()
                }
            }
        })




        redirect_Rcdashboard.setOnClickListener {

            val intent = Intent(this, RCDashBoard::class.java)
            startActivity(intent)
            finish()
        }

        dl_dashboard.setOnClickListener(View.OnClickListener {

            val intent = Intent(this, SearchDL::class.java)
            startActivity(intent)
            finish()
        })



        if (getCount()!! > 0) {
            linear_menu_bar.visibility = View.GONE
        } else {
            linear_menu_bar.visibility = View.GONE

        }
        bottomSheetBehavior = BottomSheetBehavior.from(bottom)
        bottomSheetBehavior.addBottomSheetCallback(object :
            BottomSheetBehavior.BottomSheetCallback() {

            override fun onSlide(bottomSheet: View, slideOffset: Float) {


            }

            override fun onStateChanged(bottomSheet: View, newState: Int) {
                when (newState) {
                    BottomSheetBehavior.STATE_EXPANDED -> txt_check_impound.isEnabled = false
                    BottomSheetBehavior.STATE_COLLAPSED -> txt_check_impound.isEnabled = true
                    else -> ""

                }
            }
        })

        ll_rc = findViewById(R.id.ll_rc)
        ll_rc.visibility = View.INVISIBLE

//create virtual rc button-->
        createvirtualrcbutton.setOnClickListener {

            val enter_chassi = chassis_no_et.text.toString()
            val enter_engin = engine_no_et.text.toString()

            if (enter_chassi.length < 5) {
                Toast.makeText(
                    applicationContext,

                    session.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_VALID_CHASSIS_NO,
                        "Please enter the valid last 5 digit of chassis no."
                    ),
                    Toast.LENGTH_LONG
                ).show()


            } else if (enter_engin.length < 5) {
                Toast.makeText(
                    applicationContext,
                    session.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_VALID_ENGINE_NO,
                        "Please enter the valid last 5 digit of engine no"
                    ),
                    Toast.LENGTH_LONG
                ).show()


            } else {
                pDialog.show()
                //001234
                var stateMast = PaggingSession(this)
                val gson = Gson()
                val mStateMaster: StateMaster = gson.fromJson(
                    stateMast.getStateMaster(),
                    com.nic.mparivahan.Account.Model.StateMaster::class.java
                )
                var stateList: ArrayList<State> = mStateMaster.states
                val matchesstates = stateList.filter {
                    it.stateCode == stateCode && it.isNgmp == 2
                }
                if (!matchesstates.isEmpty()) {
                    viewModelAddMob.doStateCode(this, var_rc_value)
                } else {
                    mRcViewModel.doRcValidate(
                        rcdetails.nrvDetails.rc_regn_no.toString(),
                        sessionManager.getID().toString(),
                        enter_chassi,
                        enter_engin, this, MPARIVAHAN_DOC
                    )
                }
            }
        }
        redirect_DashBoard.setOnClickListener {

            finish()
        }

        nexgenarrow.setOnClickListener {
            finish()
        }

        closebutton.setOnClickListener {
            if (bottomSheetBehavior.state == BottomSheetBehavior.STATE_EXPANDED)
                bottomSheetBehavior.state = BottomSheetBehavior.STATE_COLLAPSED
            else
                bottomSheetBehavior.state = BottomSheetBehavior.STATE_EXPANDED


        }

        createvirtualrc.setOnClickListener {
            try {
                chassis_no_txt.text = chassino.subSequence(0, chassino.length - 5)
                engine_no_txt.text = enginno.subSequence(0, enginno.length - 5)
            } catch (error: Exception) {

            }

            if (bottomSheetBehavior.state == BottomSheetBehavior.STATE_EXPANDED) {

            } else {
                if (!databaseHelper.getDocIdByRc(rcdetails.nrvDetails.rc_regn_no.toString())
                        .equals("0")
                ) {
                    validation_msg(
                        this, session.getPrefsData(
                            LanguageConstants.create_vir_rc_already,
                            "You have already created the Virtual RC"
                        )
                    )
                } else if (rcdetails.nrvDetails.rc_status!!.contains("SCRAPPED", true)) {
                    validation_msg(
                        this, session.getPrefsData(
                            LanguageConstants.scrappedkey,
                            "Virtual RC is not allowed for scrapped vehicle"
                        )
                    )
                } else {
                    createvirtualrcbutton.text =
                        session.getPrefsData(LanguageConstants.create_vir_rc, "Create Virtual RC")
                    bottomSheetBehavior.state = BottomSheetBehavior.STATE_EXPANDED
                    createvirtualrc.isEnabled = true
                    isViewChallanToOpen = 0
                }

            }
        }

        //View Challan Click implemented

        viewChallan.setOnClickListener {

            try {
                chassis_no_txt.text = chassino.subSequence(0, chassino.length - 5)
                engine_no_txt.text = enginno.subSequence(0, enginno.length - 5)
            } catch (error: Exception) {
                error.printStackTrace()
            }

            if (bottomSheetBehavior.state == BottomSheetBehavior.STATE_EXPANDED) {
                // bottomSheetBehavior.state = BottomSheetBehavior.STATE_COLLAPSED
            } else {
                if (!databaseHelper.getDocIdByRc(rcdetails.nrvDetails.rc_regn_no.toString())
                        .equals("0")
                ) {
                    var nrvDetails =
                        databaseHelper.getRCDetails(rcdetails.nrvDetails.rc_regn_no.toString())
                    var chassiNo = nrvDetails.rc_chasi_no?.substring(
                        nrvDetails.rc_chasi_no?.length!!.minus(5),
                        nrvDetails.rc_chasi_no?.length!!
                    )
                    var enginNo = nrvDetails.rc_eng_no?.substring(
                        nrvDetails.rc_eng_no?.length!!.minus(5),
                        nrvDetails.rc_eng_no?.length!!
                    )

                    val intent = Intent(this@SearchRC, ViewRcChallanActivity::class.java)
                    intent.putExtra("rcNo", rcdetails.nrvDetails.rc_regn_no.toString())
                    intent.putExtra("type", "RC")
                    intent.putExtra("engineNo", enginNo.toString())
                    intent.putExtra("chassisNo", chassiNo.toString())
                    startActivity(intent)
                } else {
                    createvirtualrcbutton.text =
                        session.getPrefsData(LanguageConstants.label_view_challan, "View Challan")
                    bottomSheetBehavior.state = BottomSheetBehavior.STATE_EXPANDED
                    viewChallan.isEnabled = true
                    isViewChallanToOpen = 1
                }
            }
        }

        llSearchRC.setOnClickListener {

            if (!var_rc_value.isNullOrEmpty()) {
                pDialog.show()
                mRcViewModel.getRcDetails(etSearchRC.text.toString(), sessionManager.getID(), this)
            }

        }

    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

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
            chassis_no_et.text = null
            engine_no_et.text = null
            chassis_no_et.requestFocus()
            if (bottomSheetBehavior.state == BottomSheetBehavior.STATE_EXPANDED)
                bottomSheetBehavior.state = BottomSheetBehavior.STATE_COLLAPSED

            //  finish()

        }
        d.show()
    }

    fun confirmation(context: Context?, message: String?, details: RcModelsDet, doc_id: String) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.setCancelable(false)
        d.setCanceledOnTouchOutside(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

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
            try {
                databaseHelper.saveRCDetails(
                    details.nrvDetails.rc_regn_no,
                    doc_id,
                    details.nrvDetails,
                    0
                )
                val intent = Intent(this, VirtualRcScreen::class.java)
                intent.putExtra("RcNumber", details.nrvDetails.rc_regn_no)
                startActivity(intent)

            } catch (error: Exception) {
                error.printStackTrace()
            }
        }
        d.show()
    }


    fun monthsBetweenDates(startDate: Date?): Int {
        val start = Calendar.getInstance()
        start.time = startDate
        val end = Calendar.getInstance()
        val todayDate = Date()
        end.time = todayDate
        var monthsBetween = 0
        var dateDiff = end[Calendar.DAY_OF_MONTH] - start[Calendar.DAY_OF_MONTH]
        if (dateDiff < 0) {
            val borrrow = end.getActualMaximum(Calendar.DAY_OF_MONTH)
            //  dateDiff = (end.get(Calendar.DAY_OF_MONTH) + borrrow) - start.get(Calendar.DAY_OF_MONTH);
            dateDiff = end[Calendar.DAY_OF_MONTH] - start[Calendar.DAY_OF_MONTH]
            monthsBetween--
            if (dateDiff > 0) {
                monthsBetween++
            }
        } else {
            //  monthsBetween++;
        }
        monthsBetween += end[Calendar.MONTH] - start[Calendar.MONTH]
        monthsBetween += (end[Calendar.YEAR] - start[Calendar.YEAR]) * 12
        return monthsBetween
    }

    fun getCount(): Int? {
        var totalrccount: Int
        try {
            totalrccount = databaseHelper.getRCCount()

        } catch (error: Exception) {
            totalrccount = 0
        }


        return totalrccount;

    }


    @SuppressLint("MissingSuperCall")
    override fun onBackPressed() {
        finish()
    }


    override fun onCellClickListener(searchNumber: String?) {
        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )

        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        pDialog.show()
        if (searchNumber != null) {
            mRcViewModel.getRcDetails(searchNumber, sessionManager.getID(), this)
        }


    }

    override fun onDeletRecentSearch(searchNumber: String?) {

    }

    private fun closeKeyboard() {
        val view = this.currentFocus
        if (view != null) {
            val imm: InputMethodManager =
                getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }


    fun validation_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.setCancelable(false)
        d.setCanceledOnTouchOutside(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message


        ok_button.setOnClickListener {
            d.dismiss()

        }
        d.show()
    }

    private fun createRequest() {
        Contstant.keySet = randomString(10)
        var request = generateRequest()
        mSecurityViewModal.generateUserIdApi(request)
    }

    private fun generateRequest(): NewUserIdRequest {
        val mm = UserSessionManager(this@SearchRC)
        return NewUserIdRequest(
            citizenLogin = CitizenLogin(
                ctzRecordId = mm.getID().toInt(), ctzMobile = mm.getMobileNo()
            ), recordId = mm.getID().toInt(), mid = mm.getMobileNo(), cgid = Contstant.keySet
        )
    }

    fun msgFinish(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txtDialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok: TextView = d.findViewById(R.id.pop_up_close)
        txtDialog.text = message

        val title: TextView = d.findViewById(R.id.tv_title)

        title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan"
        )
        ok.text = session.getPrefsData(
            LanguageConstants.BTN_OK, "OK"
        )

        ok.setOnClickListener {
            d.dismiss()
            finish()
        }
        d.show()
    }

}
