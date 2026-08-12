package com.nic.mparivahan.Dashboard.ui.Home


import ai.protectt.app.security.main.AppProtecttInteractor
import android.Manifest
import android.app.Activity
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.content.IntentSender
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.location.Address
import android.location.Geocoder
import android.location.LocationManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.widget.AppCompatEditText
import androidx.browser.customtabs.CustomTabsIntent
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.denzcoskun.imageslider.ImageSlider
import com.denzcoskun.imageslider.models.SlideModel
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import com.google.android.gms.location.SettingsClient
import com.google.gson.Gson
import com.nic.mparivahan.Account.Adapter.StateAdapter
import com.nic.mparivahan.Account.CitizenLogin
import com.nic.mparivahan.Account.GenerateSecurity
import com.nic.mparivahan.Account.Model.SecurityViewModal
import com.nic.mparivahan.Account.Model.State
import com.nic.mparivahan.Account.Model.StateMaster
import com.nic.mparivahan.Account.NewUserIdRequest
import com.nic.mparivahan.Account.Repository.SecurityRepo
import com.nic.mparivahan.Account.SecurityFactory
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Citizen.Activities.AccidentHistoryActivity
import com.nic.mparivahan.Citizen.Activities.AccidentReportActivity
import com.nic.mparivahan.Citizen.Activities.TrafficHistoryHomeActivity
import com.nic.mparivahan.Citizen.Activities.TrafficReportVioActivity
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.LocationPermissionHelper
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.UpdatedAPI.HosptialNears
import com.nic.mparivahan.Citizen.UpdatedAPI.ReportedHistory
import com.nic.mparivahan.Citizen.UpdatedAPI.TmsStatus
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.isMemoryUsageHigh
import com.nic.mparivahan.Conts.Contstant.Companion.randomString
import com.nic.mparivahan.Conts.LanguageChange.Companion.multiLanguageHome
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.DLServicesAuth.View.DlServicesMainScreen
import com.nic.mparivahan.Dashboard.Adapter.HomeAlertsAdapter
import com.nic.mparivahan.Dashboard.Adapter.VirtualRcAdapter
import com.nic.mparivahan.Dashboard.ChallanViewMoreActivity
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils.Companion.checkForUpdate
import com.nic.mparivahan.Dashboard.EnabledServices.Adapters.EsChallanAdapter
import com.nic.mparivahan.Dashboard.EnabledServices.Adapters.EsNoticeAdapter
import com.nic.mparivahan.Dashboard.EnabledServices.Adapters.EsSarathiAdapter
import com.nic.mparivahan.Dashboard.EnabledServices.Adapters.EsVahanAdapter
import com.nic.mparivahan.Dashboard.EnabledServices.Adapters.OtherServiceAdapter
import com.nic.mparivahan.Dashboard.EnabledServices.EsActivity
import com.nic.mparivahan.Dashboard.EnabledServices.Interfaces.ESInterface
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Dashboard.EnabledServices.Repository.ESRepository
import com.nic.mparivahan.Dashboard.EnabledServices.ViewModel.ESFactory
import com.nic.mparivahan.Dashboard.EnabledServices.ViewModel.ESViewModel
import com.nic.mparivahan.Dashboard.Interface.BannerClick
import com.nic.mparivahan.Dashboard.Interface.UpdateDL
import com.nic.mparivahan.Dashboard.Interface.UpdateDashboardRc
import com.nic.mparivahan.Dashboard.Interface.UpdateRC
import com.nic.mparivahan.Dashboard.OtherServices
import com.nic.mparivahan.Dashboard.UtlityFieldsDashBoard.Companion.getVahanSarthiEnableState
import com.nic.mparivahan.Dashboard.VehicleServiceHome
import com.nic.mparivahan.Dashboard.ui.DLServiceHome
import com.nic.mparivahan.Dashboard.ui.VehicleServiceHomeNew
import com.nic.mparivahan.Dashboard.ui.VirtualDocScreen
import com.nic.mparivahan.Dl.Adapter.DlExpiryAdapter
import com.nic.mparivahan.Dl.DlInterface.DlService
import com.nic.mparivahan.Dl.Model.DLDocument
import com.nic.mparivahan.Dl.NewDlSearch
import com.nic.mparivahan.Dl.Repository.DlRepository
import com.nic.mparivahan.Dl.SearchDL
import com.nic.mparivahan.Dl.ViewModel.DlViewModel
import com.nic.mparivahan.Dl.ViewModel.DlViewModelFactory
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.PaymentSearchChallan
import com.nic.mparivahan.Echallan.SearchChallanOnlineActivity
import com.nic.mparivahan.Echallan.VerifyPaymentChallan
import com.nic.mparivahan.InformationService.InformationalWebView
import com.nic.mparivahan.NewDesignActivity.MyDocActivity
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.CreateRCAlertsScreen
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.RC.RConstant.RContants.Companion.INSURANCE
import com.nic.mparivahan.RC.RConstant.RContants.Companion.PUCC
import com.nic.mparivahan.RC.RConstant.RContants.Companion.RC_SERVICE_INTENT
import com.nic.mparivahan.RC.RConstant.RContants.Companion.doRcRefresh
import com.nic.mparivahan.RC.RcInterface.DeletMyRcRcDeletListner
import com.nic.mparivahan.RC.RcInterface.DeletSharedRcDeletListner
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.SearchRC
import com.nic.mparivahan.RC.ViewModel.RcViewModel
import com.nic.mparivahan.RC.ViewModel.RcViewModelFactory
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.PaggingSession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusActivity
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyNumberStatus
import com.nic.mparivahan.VahanServices.FancyServices.FancyFeeReceipt
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanView.VahanMainViewScreen
import com.nic.mparivahan.Welcome.NapixService
import com.nic.mparivahan.Welcome.Repository.NapixRepoitory
import com.nic.mparivahan.Welcome.Repository.VersionRepoitory
import com.nic.mparivahan.Welcome.VersionService
import com.nic.mparivahan.Welcome.VersionUpdateDiloge
import com.nic.mparivahan.Welcome.ViewModel.MyViewModelFactory
import com.nic.mparivahan.Welcome.ViewModel.NapixViewModel
import com.nic.mparivahan.Welcome.ViewModel.NapixViewModelFactory
import com.nic.mparivahan.Welcome.ViewModel.WelcomeViewModel
import com.nic.mparivahan.bulkChallan.MobSearch
import com.nic.mparivahan.dlservices.utilities.bitmap
import com.nic.mparivahan.dlservices.widget.CircleImageView
import com.nic.mparivahan.pmRahatPack.views.GroDetails
import com.nic.mparivahan.pmRahatPack.views.ListDistrict
import com.nic.mparivahan.pmRahatPack.views.NodalOfficer
import com.nic.mparivahan.pmRahatPack.views.PmRahatViewMoreActivity
import com.nic.mparivahan.pmRahatPack.views.PmRahatWebView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Collections
import java.util.Locale


class HomeFragment : Fragment(), DeletSharedRcDeletListner, DeletMyRcRcDeletListner,
    UpdateDashboardRc,
    UpdateRC, UpdateDL, BannerClick {

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    var stat_Name: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        sessionManager = UserSessionManager(activity)
        pDialog = ProgressDialog(activity)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        try {
            locationHelper = LocationHelper(requireActivity())
        } catch (e: Exception) {

        }

    }

    /*PM RAHAT 2026 Changes*/
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        mOffenceViewModel.getAccStates.observe(viewLifecycleOwner) {
            citProg.visibility = View.GONE
            hideProgress()
            if (pmRahat) {
                try {
                    var statesList = it.states

                    val stateValue = statesList.find {
                        it.name.trim().equals(stateResult.trim(), ignoreCase = true)
                    }

                    if (stateValue != null && stateValue.isSentinal && stateValue.isAccident) {
                        pmRahatFunction()
                    } else {
                        pop_up_msg(
                            requireActivity(),
                            "Currently PM Rahat Service is not available in " + stateResult + " State"
                        )
                    }

                } catch (e: Exception) {
                    pop_up_msg(
                        requireActivity(),
                        "Service is temporary unavailable.\nTry After some time"
                    )
                }
            } else {
                Log.d("value_getAccStates", it.toString())
                try {
                    Log.d("value_click", clickable.toString())

                    if (clickable) {
                        val isSentinal = it.states
                            .firstOrNull { it.stateCode == selectedStateCode }
                            ?.isSentinal ?: false

                        Log.d("value_sentinal_cl", " $selectedStateCode - $isSentinal")

                        if (isSentinal) {
                            val isTraffic = it.states
                                .firstOrNull { it.stateCode == selectedStateCode }
                                ?.isTraffic ?: false

                            Log.d("value_traffic_cl", " $selectedStateCode - $isTraffic")

                            if (isTraffic) {
                                viewTrafficHistory.visibility = View.VISIBLE
                                reportTrafficViolationFragment.visibility = View.GONE
                            } else {
                                reportTrafficViolationFragment.visibility = View.GONE
                                viewTrafficHistory.visibility = View.VISIBLE
                            }

                            /*
                                                        val isAccident = it.states
                                                            .firstOrNull { it.stateCode == selectedStateCode }
                                                            ?.isAccident ?: false

                                                        Log.d("value_Accident_cl", " $selectedStateCode - $isAccident")

                                                        if (isAccident) {
                                                            Log.d("value_Accident_cl", "enter")
                                                            report_accident.visibility = View.GONE
                                                            cashless_status.visibility = View.GONE
                                                            hosp_near_by.visibility = View.GONE
                                                            reportAccidentFile.visibility = View.VISIBLE

                                                        } else {
                                                            report_accident.visibility = View.GONE
                                                            cashless_status.visibility = View.GONE
                                                            hosp_near_by.visibility = View.GONE
                                                            reportAccidentFile.visibility = View.GONE
                                                            reportAccidentFile.visibility = View.VISIBLE
                                                        }
                            */
                        } else {
                            /*
                                                        report_accident.visibility = View.GONE
                                                        cashless_status.visibility = View.GONE
                                                        hosp_near_by.visibility = View.GONE
                                                        reportAccidentFile.visibility = View.GONE
                                                        reportTrafficViolationFragment.visibility = View.GONE
                            */
                        }
                    } else {
                        val isSentinal = it.states
                            .firstOrNull { it.stateCode == locState }
                            ?.isSentinal ?: false

                        Log.d("value_sentinal", " $locState - $isSentinal")
                        if (isSentinal) {

                            val isTraffic = it.states
                                .firstOrNull { it.stateCode == locState }
                                ?.isTraffic ?: false

                            Log.d("value_traffic", " $locState - $isTraffic")
                            if (isTraffic) {
                                reportTrafficViolationFragment.visibility = View.VISIBLE
                                viewTrafficHistory.visibility = View.GONE
                            } else {
                                reportTrafficViolationFragment.visibility = View.GONE
                                viewTrafficHistory.visibility = View.VISIBLE
                            }

                            /*
                                                        val isAccident = it.states
                                                            .firstOrNull { it.stateCode == locState }
                                                            ?.isAccident ?: false
                                                        Log.d("value_Accident", " $locState - $isAccident")
                                                        if (isAccident) {
                                                            report_accident.visibility = View.VISIBLE
                                                            cashless_status.visibility = View.VISIBLE
                                                            hosp_near_by.visibility = View.VISIBLE
                                                            reportAccidentFile.visibility = View.GONE
                                                        } else {
                                                            report_accident.visibility = View.GONE
                                                            cashless_status.visibility = View.GONE
                                                            hosp_near_by.visibility = View.GONE
                                                            reportAccidentFile.visibility = View.VISIBLE
                                                        }
                            */
                        } else {
                            /*
                                                        report_accident.visibility = View.GONE
                                                        cashless_status.visibility = View.GONE
                                                        hosp_near_by.visibility = View.GONE
                                                        reportAccidentFile.visibility = View.GONE
                                                        reportTrafficViolationFragment.visibility = View.GONE
                            */
                        }
                    }


                } catch (error: Exception) {
                    report_accident.visibility = View.GONE
                    cashless_status.visibility = View.GONE
                    hosp_near_by.visibility = View.GONE
                    reportTrafficViolationFragment.visibility = View.GONE
//                    reportAccidentFile.visibility = View.VISIBLE
                    viewTrafficHistory.visibility = View.VISIBLE
                }
            }
        }

        mOffenceViewModel.errorStates.observe(viewLifecycleOwner) {

            if (!isAdded) return@observe
            hideProgress()

            if (pmRahat) {
                context?.let { ctx ->
                    pop_up_msg(
                        ctx,
                        "Service is temporary unavailable.\nTry After some time"
                    )
                }

            } else {
                citProg.visibility = View.GONE
                report_accident.visibility = View.GONE
                cashless_status.visibility = View.GONE
                hosp_near_by.visibility = View.GONE
                reportTrafficViolationFragment.visibility = View.GONE
                viewTrafficHistory.visibility = View.VISIBLE
            }
        }
    }

    /*PM RAHAT 2026 Changes*/

    private val requestLocation = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            // Permission granted, you can access the user's precise location
            try {
                checkSettings()
            } catch (e: Exception) {

            }
        } else {
            pop_up_msg_loc()
        }
    }

    private val lancherRahat =
        registerForActivityResult(ActivityResultContracts.StartIntentSenderForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                locationHelper.startLocationUpdates { latitude, longitude ->
                    stateResult = getAddressFromLocation(latitude, longitude)
                    if (!stateResult.isNullOrBlank()) {
                        showProgress()
                        mOffenceViewModel.getStatesAccident()
                    }
                }
            } else {
                buildAlertMessageNoGps()
                Log.e("UserEn", "user  not enable the location")
            }
        }

    private val requestLocationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            // Permission granted, you can access the user's precise location
            try {
                checkLocationSettings()
            } catch (e: Exception) {

            }
        } else {
            pop_up_msg_loc()
        }
    }
    lateinit var napixViewModel: NapixViewModel
    private val napixService = NapixService.getInstance()
    private lateinit var spinner: Spinner
    private lateinit var llSearh: ImageView
    private lateinit var citizen_image: ImageView
    private lateinit var citzen_sentinal_title: TextView
    private lateinit var report_traffic_violation: TextView
    private lateinit var road_accident: TextView
    private lateinit var citizenSpinnerLinear: FrameLayout
    private lateinit var llTax: LinearLayout
    private lateinit var hp_termintion: LinearLayout
    private lateinit var duplicate_rc: LinearLayout
    private lateinit var full_name: TextView
    private lateinit var Search_bar: AppCompatEditText
    private lateinit var txt_process: TextView
    private var spnValue: Int = 0
    lateinit var sessionManager: UserSessionManager
    var position: Int = 0
    var MyRcAdapterPosition: Int = 0
    lateinit var llTransportServices: LinearLayout
    lateinit var llMyDocs: LinearLayout
    lateinit var llInformation: LinearLayout
    lateinit var imgTrasnport: ImageView
    lateinit var imgDocs: ImageView
    lateinit var imgCitizen: ImageView
    lateinit var imgServices: ImageView
    lateinit var txtTrasnport: TextView
    lateinit var txtDocs: TextView
    lateinit var txtCitizen: TextView
    lateinit var txtServices: TextView
    lateinit var txt_citizen: TextView
    lateinit var rec_rc_recycler: RecyclerView
    lateinit var rec_dl_recycler: RecyclerView
    lateinit var alerst_recycle_view: RecyclerView
    lateinit var recyclerList: RecyclerView

    lateinit var virtual_rc_textview: TextView
    lateinit var virtual_dl_textview: TextView
    lateinit var selectedRcNumber: String
    lateinit var layout_options: LinearLayout
    lateinit var databaseHelper: DatabaseHelper
    lateinit var arrayList: ArrayList<Document>
    var arrayList1 = ArrayList<Document>()

    lateinit var dlNumber: TextView
    lateinit var dlOwnerName: TextView
    lateinit var dlOwnerAddress: TextView
    lateinit var dlIssuesDate: TextView
    lateinit var dlValidUpTo: TextView
    lateinit var nodocument: TextView
    lateinit var llDashboardDl: LinearLayout
    lateinit var home_alert_layout: LinearLayout
    lateinit var challan_status_linear: LinearLayout
    lateinit var challan_payment: LinearLayout
    lateinit var mRcViewModel: RcViewModel
    lateinit var mRcService: RcService
    lateinit var pDialog: ProgressDialog
    lateinit var myRcAdapter: VirtualRcAdapter
    lateinit var myvehicle: LinearLayout
    lateinit var mylicence: LinearLayout
    var updatePosition: Int = 0
    lateinit var llCitizen: LinearLayout
    lateinit var accident_layout: LinearLayout
    lateinit var reportTrafficViolationFragment: LinearLayout
    lateinit var report_accident: LinearLayout

    lateinit var info_layout: LinearLayout
    lateinit var alerts_title: TextView
    lateinit var dl_bar_edit: AppCompatEditText
    lateinit var mobile_edit: AppCompatEditText
    lateinit var challan_status_tv: TextView
    lateinit var notice_status_tv: TextView
    lateinit var vehicle_viewmore: LinearLayout
    lateinit var ll_citizen_sentinel: LinearLayout
    lateinit var challan_recyclerView: RecyclerView
    lateinit var new_learning_license: LinearLayout
    lateinit var new_driving_license: LinearLayout
    lateinit var duplicate_dl: LinearLayout
    lateinit var change_of_address_dl: LinearLayout
    lateinit var internationl_permit: LinearLayout
    lateinit var dl_extract: LinearLayout
    lateinit var viewless: LinearLayout
    lateinit var second_row_dlservice: LinearLayout
    lateinit var licence_viewmore: LinearLayout
    lateinit var sahi_session: SarthiSession
    private val LOCATION_PERMISSION_CODE = 23
    lateinit var callfrom: String
    lateinit var dlrenewal: LinearLayout
    lateinit var verify_payment_linear: LinearLayout
    lateinit var alert_mes_layout: LinearLayout
    lateinit var change_of_address_DLP: LinearLayout
    lateinit var dl_abstract: LinearLayout
    lateinit var dl_replacement: LinearLayout
    lateinit var hc: LinearLayout
    lateinit var d_ht: LinearLayout
    lateinit var d_to: LinearLayout
    lateinit var enrolled_state_vahan: TextView
    lateinit var enrolled_state_sarthi: TextView
    lateinit var state_change_title: TextView
    lateinit var state_change: Spinner
    lateinit var vahan_linear: LinearLayout
    lateinit var vehicle_title: TextView

    lateinit var sarthi_linear: LinearLayout
    lateinit var spinner_state_cust: FrameLayout
    lateinit var duplicate_dl_info: LinearLayout
    lateinit var rc_partucular: LinearLayout
    private lateinit var userIv: CircleImageView
    lateinit var alertsAdapter: HomeAlertsAdapter
    lateinit var viewModel: WelcomeViewModel
    lateinit var mESViewModel: ESViewModel
    private lateinit var mESInterface: ESInterface
    private lateinit var retrofitService: VersionService
    lateinit var recyclerView: RecyclerView
    lateinit var recyclerView_vahan: RecyclerView
    lateinit var recyclerView_Notice: RecyclerView
    lateinit var mContext: Context
    lateinit var mDlViewModel: DlViewModel
    lateinit var challanViewMore: LinearLayout
    lateinit var citizen_linear: LinearLayout
    lateinit var other_service_viewmore: LinearLayout
    lateinit var other_service_linear: LinearLayout
    lateinit var fancy_no_avaliable_status: LinearLayout
    lateinit var fancy_no_allocate_status: LinearLayout
    lateinit var downloadFancyReceipt: LinearLayout
    var isalert: Boolean = true
    lateinit var mDlService: DlService
    var adapter_dl: DlExpiryAdapter? = null
    lateinit var langSession: LanguageKeySession
    lateinit var txt_ht: TextView
    lateinit var txt_rc_pert: TextView
    lateinit var txt_hc: TextView

    lateinit var txt_dup_dl: TextView
    lateinit var txt_replace_dl: TextView
    lateinit var txt_coa_dl: TextView
    lateinit var txt_too: TextView
    lateinit var txt_dl_extract: TextView
    lateinit var state_change_title_citizen: TextView
    lateinit var otherService_textView: TextView
    lateinit var otherService_recyclerView: RecyclerView
    lateinit var otherConstraint: ConstraintLayout
    lateinit var challanConstraint: ConstraintLayout
    lateinit var noticeConstraint: ConstraintLayout
    lateinit var citizen_spinner: Spinner
    lateinit var sliderView: ImageSlider
    private lateinit var locationHelper: LocationHelper
    lateinit var reportOffence: LinearLayout

    /* Update Citizen 2026 Changes*/
    lateinit var hosp_near_by: LinearLayout
    lateinit var cashless_status: LinearLayout
    lateinit var mOffenceViewModel: OffenceViewModel
    private lateinit var mOffenceInterface: OffenceInterface
    private var locState = ""

    lateinit var reportAccidentFile: LinearLayout
    lateinit var viewTrafficHistory: LinearLayout
    lateinit var accArrlist: ArrayList<State>
    lateinit var citProg: ProgressBar
    var clickable = true
    var selectedStateCode = ""

    /*PM RAHAT 2026 Changes*/
    lateinit var pmRahatScreen: LinearLayout
    lateinit var llRahat: LinearLayout
    private lateinit var rahatImage: ImageView
    private lateinit var txtPmRahat: TextView
    lateinit var pmReportAccident: LinearLayout
    lateinit var pmCashlessStatus: LinearLayout
    lateinit var pmHospNear: LinearLayout
    lateinit var pmScheme: LinearLayout
    lateinit var pmSchemeGuide: LinearLayout
    lateinit var pmSop: LinearLayout
    lateinit var pmGro: LinearLayout
    lateinit var pmCollect: LinearLayout
    lateinit var pmNodal: LinearLayout
    lateinit var pmKf: LinearLayout
    lateinit var pmFaq: LinearLayout
    lateinit var sopOperatorLl: LinearLayout
    lateinit var sopViewMore: LinearLayout
    lateinit var pmRahatStateSpinner: Spinner
    lateinit var reportAccidentHistoryLl: LinearLayout
    lateinit var llSopPro: LinearLayout
    var pmRahat = false
    var stateResult = ""
    var progressDialog: Dialog? = null

    //Protect AI change
    private lateinit var mSecurityViewModal: SecurityViewModal
    private lateinit var mGenerateSecurity: GenerateSecurity

    override fun onResume() {
        super.onResume()
        try {
            try {
                if (sessionManager.getName().toString() != null) {
                    full_name.text = sessionManager.getName().toString()
                }
                var session = PaggingSession(activity)
                if (session.getPaging() == 0) {
                    showAlerts()
                }
                showImageSlider()
            } catch (e: Exception) {
                sliderView.visibility = View.GONE
            }
            try {
                val adapter1 =
                    ArrayAdapter(this.requireActivity(), R.layout.s2, DashUtils.arrayOff(activity))
                adapter1.setDropDownViewResource(R.layout.support_simple_spinner_dropdown_item)
                spinner.adapter = adapter1
            } catch (e: Exception) {

            }

            if (activity?.let { CheckConnection.checkForInternet(it) } == true) {
                var session = PaggingSession(activity)
                if (session.getPaging() != 1010) {
                    show_tranportService()
                }
            } else {
                Toast.makeText(
                    activity,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            }
            if (activity?.let { CheckConnection.checkForInternet(it) } == true) {

            }
            if (sessionManager.getProfileImg()
                    .isNotEmpty() && sessionManager.getProfileImg() != "0"
            ) {
                val imageBt = bitmap(sessionManager.getProfileImg())
                if (imageBt != null) {
                    try {
                        userIv.setImageBitmap(imageBt)
                    } catch (e: Exception) {

                    }
                }
            } else {
                userIv.setImageResource(R.drawable.avtar)
            }

            activity?.let {
                viewModel.getEnableStateLiveData.observe(it, androidx.lifecycle.Observer {

                    pDialog.dismiss()
                    if (it.statusCode.equals("MSTR001", true)) {
                        var enableStateList = it.states
                        getVahanSarthiEnableState(requireContext(), enableStateList)
                    } else {

                    }
                })
            }
            if (Search_bar.text!!.isNotEmpty()) {
                Search_bar.setText("")
            }
            if (dl_bar_edit.text!!.isNotEmpty()) {
                dl_bar_edit.setText("")
            }

            if (mobile_edit.text!!.isNotEmpty()) {
                mobile_edit.setText("")
            }

            try {
                locationHelper.startLocationUpdates { latitude, longitude ->
                    // Handle location updates here
                    if (isAdded) {
                        getAddressFromLocation(latitude, longitude)
                    }
                }
            } catch (e: Exception) {

            }

            if (isMemoryUsageHigh(requireActivity())) {
                // Stop the slider to free up memory
                sliderView.stopSliding() // Stop automatic sliding
                Log.d("SliderView", "Slider stopped due to high memory usage")
            } else {
                // Resume the slider if memory is under control
                sliderView.startSliding()
            }


        } catch (ERROE: Exception) {
            ERROE.printStackTrace()

        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_dashboard, container, false)
        try {
            var session = PaggingSession(activity)
            mContext = this.requireActivity()
            langSession = LanguageKeySession(mContext)
            databaseHelper = DatabaseHelper.getInstance(activity)
            mRcService = RcService.getInstance(requireContext())
            mESInterface = ESInterface.getInstance(requireContext())
            retrofitService = VersionService.getInstance(requireContext())
            mDlService = DlService.getInstance(requireContext())
            viewModel =
                ViewModelProvider(this, MyViewModelFactory(VersionRepoitory(retrofitService))).get(
                    WelcomeViewModel::class.java
                )
            napixViewModel =
                ViewModelProvider(this, NapixViewModelFactory(NapixRepoitory(napixService))).get(
                    NapixViewModel::class.java
                )
            mDlViewModel =
                ViewModelProvider(this, DlViewModelFactory(DlRepository(mDlService))).get(
                    DlViewModel::class.java
                )
            recyclerView = root.findViewById(R.id.es_sarathi_recyclerView)
            recyclerView_vahan = root.findViewById(R.id.es_vahan_recyclerView)
            recyclerView_Notice = root.findViewById(R.id.notice_recyclerView)
            citizen_linear = root.findViewById(R.id.citizen_linear)

            /*PM RAHAT 2026 Changes*/
            pmRahatScreen = root.findViewById(R.id.layout_pm_rahat)

            /* Update Citizen 2026 Changes*/
            mOffenceInterface = OffenceInterface.getInstance(requireContext())
            mOffenceViewModel = ViewModelProvider(
                this, OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
            )[OffenceViewModel::class.java]

            //Protect AI change
            mGenerateSecurity = GenerateSecurity.getInstance(requireContext())
            mSecurityViewModal = ViewModelProvider(
                this,
                SecurityFactory(SecurityRepo(mGenerateSecurity))
            )[SecurityViewModal::class.java]

            initId(root)
            init_Informational(root)
            activity?.let { multiLanguageHome(it, root) }
            /*
                        if(!Contstant.Nexgendebug)
                        {
                            other_service_linear.visibility = View.GONE
                        }
            */
            enrolled_state_vahan.text = "Enrolled States"
            enrolled_state_vahan.paintFlags =
                enrolled_state_vahan.paintFlags or Paint.UNDERLINE_TEXT_FLAG
            enrolled_state_sarthi.text = "Enrolled States"
            enrolled_state_sarthi.paintFlags =
                enrolled_state_sarthi.paintFlags or Paint.UNDERLINE_TEXT_FLAG

            if (sessionManager.getProfileImg()
                    .isNotEmpty() && sessionManager.getProfileImg() != "0"
            ) {
                val imageBt = bitmap(sessionManager.getProfileImg())
                if (imageBt != null) {
                    userIv.setImageBitmap(imageBt)
                }
            } else {
                userIv.setImageResource(R.drawable.avtar)
            }
            mESViewModel = ViewModelProvider(
                this,
                ESFactory(ESRepository(mESInterface))
            ).get(ESViewModel::class.java)

            activity?.let {
                //Protect AI Change
                mSecurityViewModal.mUpdateApiResponse.observe(it) {
                    try {
                        if (it.statusCode == "TSSP001") {
                            Contstant.keyAfterLogin = AppProtecttInteractor.getProtecttTrust(
                                it.data.toString(),
                                requireContext(),
                                "prod"
                            )
                            alertsAdapter = activity?.let {
                                HomeAlertsAdapter(
                                    arrayList1,
                                    it,
                                    this,
                                    this,
                                    this
                                )
                            }!!
                            alerst_recycle_view.adapter = alertsAdapter
                            alertsAdapter.notifyDataSetChanged()
                            alerts_title.visibility = View.VISIBLE
                            alert_mes_layout.visibility = View.GONE
                            alerst_recycle_view.visibility = View.VISIBLE
                        }
                    } catch (e: Exception) {
                    }
                }
            }

            activity?.let {
                viewModel.StateMaster.observe(it, androidx.lifecycle.Observer {
                    pDialog.dismiss()

                    try {
                        if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                            spinner_state_cust.visibility = View.VISIBLE
                            pDialog.dismiss()
                            state_change_title.text = langSession.getPrefsData(
                                LanguageConstants.follwoing_Services_allowed,
                                "Following services are allowed for your current state"
                            )
                            var state_list = it.states
                            Collections.sort(state_list)

                            if (!state_list[0].stateCode.equals("0")) {
                                state_list.add(0, State("Select State", "0", false, false, 1))
                                if (state_list.size > 1) {
                                    state_list.add(state_list.get(1))
                                }
                            }
                            val adapter = StateAdapter(activity, state_list as ArrayList<State?>?)
                            state_change.adapter = adapter
                            var stateCode: String = sessionManager.getStateCode()
                            for (counter in 0 until state_list.size) {
                                if (stateCode.equals(
                                        state_list[counter].stateCode,
                                        ignoreCase = true
                                    )
                                ) {
                                    state_change.setSelection(counter)
                                    break
                                }
                            }
                        } else {
                            spinner_state_cust.visibility = View.GONE
                            pDialog.dismiss()
                            var state_list = ArrayList<State>()
                            Collections.sort(state_list)
                            state_list.add(0, State("Select State", "0", false, false, 1))
                            val adapter = StateAdapter(activity, state_list as ArrayList<State?>?)
                            state_change.adapter = adapter
                        }
                    } catch (error: Exception) {
                        spinner_state_cust.visibility = View.GONE
                        pDialog.dismiss()
                        error.printStackTrace()
                        var state_list = ArrayList<State>()
                        state_list.add(0, State("Select State", "0", false, false, 1))
                        val adapter = StateAdapter(activity, state_list as ArrayList<State?>?)
                        state_change.adapter = adapter
                    }

                })
            }


            activity?.let {
                viewModel.StateMaster_Error.observe(it, androidx.lifecycle.Observer {
                    spinner_state_cust.visibility = View.GONE
                    vahan_linear.visibility = View.GONE
                    if (it.toString().equals(Contstant.SessionExpiredCode)) {
                        napixViewModel.getNapixToken()
                    } else {
                        pDialog.dismiss()

                    }
                })
            }
            activity?.let {
                mESViewModel.mGetEnableServiceVahan.observe(it, androidx.lifecycle.Observer {
                    try {
                        if (pDialog.isShowing) {
                            pDialog.dismiss()
                        }
                        if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                            vahan_linear.visibility = View.VISIBLE
                            vehicle_title.visibility = View.VISIBLE
                            var state = state_change.selectedItem as State
                            recyclerView_vahan.setLayoutManager(GridLayoutManager(mContext, 4))
                            var mList: ArrayList<Enabledservice> = it.enabledservice
                            Collections.sort(mList)

                            if (mList.size > 0) {
                                val esVahanAdapter =
                                    EsVahanAdapter(mList, mContext, state.stateCode)
                                recyclerView_vahan.adapter = esVahanAdapter
                                esVahanAdapter.notifyDataSetChanged()
                            } else {
                                vahan_linear.visibility = View.GONE
                                vehicle_title.visibility = View.GONE
                            }
                        } else {
                            vahan_linear.visibility = View.GONE
                            vehicle_title.visibility = View.GONE
                        }
                    } catch (error: Exception) {
                        error.printStackTrace()
                        vahan_linear.visibility = View.GONE
                        vehicle_title.visibility = View.GONE

                    }
                })
            }

            activity?.let {
                mESViewModel.mGetEnableServiceVahanError.observe(it, androidx.lifecycle.Observer {
                    try {
                        if (it.toString().equals(Contstant.SessionExpiredCode)) {
                            viewModel.getStateMaster()
                        } else {
                            if (pDialog.isShowing) {
                                pDialog.dismiss()
                                vahan_linear.visibility = View.GONE
                                vehicle_title.visibility = View.GONE
                            }
                        }
                    } catch (error: Exception) {
                        if (pDialog.isShowing) {
                            pDialog.dismiss()
                            vahan_linear.visibility = View.GONE
                            vehicle_title.visibility = View.GONE
                        }

                    }
                })
            }

            activity?.let {
                mESViewModel.mGetEnableService.observe(it, androidx.lifecycle.Observer {
                    try {

                        if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                            var state = state_change.selectedItem as State
                            sarthi_linear.visibility = View.VISIBLE
                            recyclerView.setLayoutManager(GridLayoutManager(mContext, 4))
                            var mList: ArrayList<Enabledservice> = it.enabledservice
                            Collections.sort(mList)

                            if (mList.size > 0) {
                                val esSarathiAdapter =
                                    EsSarathiAdapter(mList, mContext, state.stateCode)
                                recyclerView.adapter = esSarathiAdapter
                                esSarathiAdapter.notifyDataSetChanged()
                            } else {
                                sarthi_linear.visibility = View.GONE
                            }
                        } else {
                            sarthi_linear.visibility = View.GONE
                        }
                    } catch (error: Exception) {
                        sarthi_linear.visibility = View.GONE
                    }
                })
            }

            activity?.let {
                mESViewModel.mGetEnableServiceError.observe(it, androidx.lifecycle.Observer {
                    try {
                        sarthi_linear.visibility = View.VISIBLE
                    } catch (error: Exception) {
                    }
                })
            }

            activity?.let {
                mESViewModel.mGetEnableServiceChallan.observe(it, androidx.lifecycle.Observer {
                    try {
                        if (pDialog.isShowing) {
                            pDialog.dismiss()
                        }
                        if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                            challan_status_tv.visibility = View.VISIBLE
                            challan_recyclerView.visibility = View.VISIBLE
                            challanConstraint.visibility = View.VISIBLE
                            var state = state_change.selectedItem as State
                            challan_recyclerView.setLayoutManager(GridLayoutManager(mContext, 4))
                            otherService_recyclerView.setLayoutManager(
                                GridLayoutManager(
                                    mContext,
                                    4
                                )
                            )
                            var mList: ArrayList<Enabledservice> = it.enabledservice
                            Collections.sort(mList)
                            if (mList.size > 0) {
                                if (DashUtils.containsServCode(mList, "2001")) {
                                    if (DashUtils.getIndexServCode(mList, "2001") > -1) {
                                        var challanServiceList: List<Enabledservice> =
                                            mList.subList(
                                                0,
                                                DashUtils.getIndexServCode(mList, "2001")
                                            ).toList()
                                        var otherServiceList: List<Enabledservice> = mList.subList(
                                            DashUtils.getIndexServCode(mList, "2001"),
                                            mList.size
                                        ).toList()

                                        val esChallanAdapter = EsChallanAdapter(
                                            challanServiceList,
                                            mContext,
                                            state.stateCode
                                        )
                                        challan_recyclerView.adapter = esChallanAdapter
                                        esChallanAdapter.notifyDataSetChanged()

                                        if (otherServiceList.size > 0) {
                                            val otherSerAdapter = OtherServiceAdapter(
                                                otherServiceList,
                                                mContext,
                                                state.stateCode
                                            )
                                            otherService_recyclerView.adapter = otherSerAdapter
                                            otherSerAdapter.notifyDataSetChanged()
                                            otherService_textView.visibility = View.VISIBLE
                                            otherService_recyclerView.visibility = View.VISIBLE
                                            otherConstraint.visibility = View.VISIBLE
                                        }
                                    }
                                } else {
                                    otherService_textView.visibility = View.GONE
                                    otherService_recyclerView.visibility = View.GONE
                                    otherConstraint.visibility = View.GONE

                                    val esChallanAdapter =
                                        EsChallanAdapter(mList, mContext, state.stateCode)
                                    challan_recyclerView.adapter = esChallanAdapter
                                    esChallanAdapter.notifyDataSetChanged()
                                }
                            } else {
                                challan_status_tv.visibility = View.GONE
                                challan_recyclerView.visibility = View.GONE
                                challanConstraint.visibility = View.GONE

                                otherService_textView.visibility = View.GONE
                                otherService_recyclerView.visibility = View.GONE
                                otherConstraint.visibility = View.GONE

                            }
                        } else {
                            challan_status_tv.visibility = View.GONE
                            challan_recyclerView.visibility = View.GONE
                            challanConstraint.visibility = View.GONE


                            otherService_textView.visibility = View.GONE
                            otherService_recyclerView.visibility = View.GONE
                            otherConstraint.visibility = View.GONE

                        }
                    } catch (error: Exception) {
                        error.printStackTrace()
                        challan_status_tv.visibility = View.GONE
                        challan_recyclerView.visibility = View.GONE
                        challanConstraint.visibility = View.GONE


                        otherService_textView.visibility = View.GONE
                        otherService_recyclerView.visibility = View.GONE
                        otherConstraint.visibility = View.GONE

                    }
                })
            }

            activity?.let {
                mESViewModel.mGetEnableServiceChallanError.observe(it, androidx.lifecycle.Observer {
                    try {
                        if (it.toString().equals(Contstant.SessionExpiredCode)) {
                            viewModel.getStateMaster()
                        } else {
                            if (pDialog.isShowing) {
                                pDialog.dismiss()
                                challan_status_tv.visibility = View.GONE
                                challan_recyclerView.visibility = View.GONE
                                otherService_textView.visibility = View.GONE
                                otherService_recyclerView.visibility = View.GONE
                                challanConstraint.visibility = View.GONE
                                otherConstraint.visibility = View.GONE
                            }
                        }
                    } catch (error: Exception) {
                        if (pDialog.isShowing) {
                            pDialog.dismiss()
                            challan_status_tv.visibility = View.GONE
                            challan_recyclerView.visibility = View.GONE
                            challanConstraint.visibility = View.GONE

                            otherService_textView.visibility = View.GONE
                            otherService_recyclerView.visibility = View.GONE
                            otherConstraint.visibility = View.GONE

                        }

                    }
                })
            }

            activity?.let {
                mESViewModel.mGetEnableServiceNotice.observe(it, androidx.lifecycle.Observer {
                    try {
                        if (pDialog.isShowing) {
                            pDialog.dismiss()
                        }
                        if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                            notice_status_tv.visibility = View.VISIBLE
                            recyclerView_Notice.visibility = View.VISIBLE
                            noticeConstraint.visibility = View.VISIBLE
                            var state = state_change.selectedItem as State
                            recyclerView_Notice.setLayoutManager(GridLayoutManager(mContext, 4))
                            var mList: ArrayList<Enabledservice> = it.enabledservice
                            Collections.sort(mList)

                            if (mList.size > 0) {
                                val esNoticeAdapter =
                                    EsNoticeAdapter(mList, mContext, state.stateCode)
                                recyclerView_Notice.adapter = esNoticeAdapter
                                esNoticeAdapter.notifyDataSetChanged()
                            } else {
                                notice_status_tv.visibility = View.GONE
                                recyclerView_Notice.visibility = View.GONE
                                noticeConstraint.visibility = View.GONE

                            }
                        } else {
                            notice_status_tv.visibility = View.GONE
                            recyclerView_Notice.visibility = View.GONE
                            noticeConstraint.visibility = View.GONE

                        }
                    } catch (error: Exception) {
                        error.printStackTrace()
                        notice_status_tv.visibility = View.GONE
                        recyclerView_Notice.visibility = View.GONE
                        noticeConstraint.visibility = View.GONE

                    }
                })
            }

            activity?.let {
                mESViewModel.mGetEnableServiceNoticeError.observe(it, androidx.lifecycle.Observer {
                    try {
                        if (it.toString().equals(Contstant.SessionExpiredCode)) {
                            viewModel.getStateMaster()
                        } else {
                            if (pDialog.isShowing) {
                                pDialog.dismiss()
                                notice_status_tv.visibility = View.GONE
                                recyclerView_Notice.visibility = View.GONE
                                noticeConstraint.visibility = View.GONE

                            }
                        }
                    } catch (error: Exception) {
                        if (pDialog.isShowing) {
                            pDialog.dismiss()
                            notice_status_tv.visibility = View.GONE
                            recyclerView_Notice.visibility = View.GONE
                            noticeConstraint.visibility = View.GONE
                        }
                    }
                })
            }
            state_change.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                    if (i == 0) {
                        // state_code = "0"
                    } else {
                        var state = state_change.selectedItem as State
                        Contstant.ngec = state.isNgec

                        if (!DashUtils.is_Null(state.stateCode)) {
                            //  var state = state_change.selectedItem as State
                            pDialog.show()
                            sahi_session = SarthiSession(activity)
                            sahi_session.saveStateCode(state.stateCode.trim())
                            mESViewModel.getEnableServiceVahan(state.stateCode)
                            mESViewModel.getEnableServiceVM(state.stateCode)
                            mESViewModel.getEnableServicechall(state.stateCode)

                            if (state.stateCode.equals("DL", true)) {
                                mESViewModel.getEnableServiceNotice(state.stateCode)
                            } else {
                                notice_status_tv.visibility = View.GONE
                                recyclerView_Notice.visibility = View.GONE
                                noticeConstraint.visibility = View.GONE
                            }
                        }

                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }


            activity?.let {
                viewModel.getEnableStateLiveDataError.observe(it, androidx.lifecycle.Observer {
                    pDialog.dismiss()

                })
            }


// for napix token -- >
            activity?.let {
                napixViewModel.getTokenLiveData.observe(it, androidx.lifecycle.Observer {

                    try {
                        var userSessionManager = UserSessionManager(activity)
                        userSessionManager.saveToken(it.access_token)
                        viewModel.getStateMaster()

                    } catch (e: Exception) {

                    }

                })
            }

            activity?.let {
                napixViewModel.TokenerrorMessage.observe(it, androidx.lifecycle.Observer {

                })
            }

            //need to imporove -->
            activity?.let {
                viewModel.AlertUpdates.observe(it, androidx.lifecycle.Observer {

                    if (isalert) {
                        if (it.size > 0 && databaseHelper.getDLDetailsList() != null) {
                            showingVirtualDl()
                            arrayList1 = it
                            home_alert_layout.visibility = View.VISIBLE
                            layout_options.visibility = View.GONE
                            llTransportServices.setBackgroundResource(R.color.white)
                            imgTrasnport.setImageResource(R.drawable.drive)
                            txtTrasnport.setTextColor(Color.parseColor("#000000"))

                            //Protect AI change
                            Contstant.keySet = randomString(10)
                            var request = generateRequest()
                            mSecurityViewModal.generateUserIdApi(request)

                            /*
                                                        alertsAdapter = activity?.let {
                                                            HomeAlertsAdapter(
                                                                arrayList1,
                                                                it,
                                                                this,
                                                                this,
                                                                this
                                                            )
                                                        }!!
                                                        alerst_recycle_view.adapter = alertsAdapter
                                                        alertsAdapter.notifyDataSetChanged()
                                                        alerts_title.visibility = View.VISIBLE
                                                        alert_mes_layout.visibility = View.GONE
                                                        alerst_recycle_view.visibility = View.VISIBLE
                            */

                        } else if (it.size > 0) {
                            Log.e("Alerts", "Alerts--22")
                            arrayList1 = it
                            recyclerList.visibility = View.GONE
                            home_alert_layout.visibility = View.VISIBLE
                            layout_options.visibility = View.GONE
                            llTransportServices.setBackgroundResource(R.color.white)
                            imgTrasnport.setImageResource(R.drawable.drive)
                            txtTrasnport.setTextColor(Color.parseColor("#000000"))

                            //Protect AI change
                            Contstant.keySet = randomString(10)
                            var request = generateRequest()
                            mSecurityViewModal.generateUserIdApi(request)
                            /*
                                                        alertsAdapter = activity?.let {
                                                            HomeAlertsAdapter(
                                                                arrayList1,
                                                                it,
                                                                this,
                                                                this,
                                                                this
                                                            )
                                                        }!!
                                                        alerst_recycle_view.adapter = alertsAdapter
                                                        alertsAdapter.notifyDataSetChanged()
                                                        alerts_title.visibility = View.VISIBLE
                                                        alert_mes_layout.visibility = View.GONE
                                                        alerst_recycle_view.visibility = View.VISIBLE
                            */

                        } else {
                            Log.e("Alerts", "Alerts--20")
                            alerts_title.visibility = View.GONE
                            home_alert_layout.visibility = View.VISIBLE
                            layout_options.visibility = View.GONE
                            llTransportServices.setBackgroundResource(R.color.white)
                            imgTrasnport.setImageResource(R.drawable.drive)
                            txtTrasnport.setTextColor(Color.parseColor("#000000"))
                            alert_mes_layout.visibility = View.VISIBLE

                        }

                    }
                })
            }

            activity?.let {
                viewModel.AlertUpdates_Error.observe(it, androidx.lifecycle.Observer {
                    Log.e("Alerts", "Alerts--2")

                    if (isalert) {
                        if (databaseHelper.getDLDetailsList() != null) {
                            Log.e("Alerts", "Alerts--23")
                            showingVirtualDl()
                            alerst_recycle_view.visibility = View.GONE
                            recyclerList.visibility = View.VISIBLE
                            home_alert_layout.visibility = View.VISIBLE
                            layout_options.visibility = View.GONE
                            llTransportServices.setBackgroundResource(R.color.white)
                            imgTrasnport.setImageResource(R.drawable.drive)
                            txtTrasnport.setTextColor(Color.parseColor("#000000"))
                            alerts_title.visibility = View.VISIBLE
                            alert_mes_layout.visibility = View.GONE

                        } else {
                            Log.e("Alerts", "Alerts--24")

                            alerts_title.visibility = View.GONE
                            home_alert_layout.visibility = View.VISIBLE
                            layout_options.visibility = View.GONE
                            llTransportServices.setBackgroundResource(R.color.white)
                            imgTrasnport.setImageResource(R.drawable.drive)
                            txtTrasnport.setTextColor(Color.parseColor("#000000"))
                            alert_mes_layout.visibility = View.VISIBLE
                            alerst_recycle_view.visibility = View.GONE
                            recyclerList.visibility = View.GONE
                        }

                    }
                })
            }

            activity?.let {
                mDlViewModel.dlServiceMYDL3_Livedata.observe(it, androidx.lifecycle.Observer {
                    try {

                        databaseHelper.saveDLDetailsForVirtualDoc(
                            it.dldetobj[0].dlobj.dlLicno.trim(),
                            it.dldetobj[0]
                        )
                        adapter_dl?.notifyDataSetChanged()
                        activity?.let { it1 ->
                            shareDiloge(
                                it1,
                                langSession.getPrefsData(
                                    LanguageConstants.dl_alert_updated,
                                    "Driving Licence alert successfully updated!"
                                )
                            )
                        }
                    } catch (error: Exception) {
                        error.printStackTrace()


                    }

                })
            }

            activity?.let {
                mDlViewModel.dlServiceMYDL3_LivedataError.observe(it, androidx.lifecycle.Observer {
                })
            }

            other_service_viewmore.setOnClickListener(View.OnClickListener {
                var otherServiceViewMore = Intent(activity, OtherServices::class.java)
                startActivity(otherServiceViewMore)
            })

            fancy_no_avaliable_status.setOnClickListener(View.OnClickListener {

                var otherServiceViewMore = Intent(activity, AvailableFancyNumberStatus::class.java)
                otherServiceViewMore.putExtra("ServiceName", "Available Fancy No. Status")
                startActivity(otherServiceViewMore)
            })

            fancy_no_allocate_status.setOnClickListener(View.OnClickListener {

                var otherServiceViewMore = Intent(activity, AuctionStatusActivity::class.java)
                otherServiceViewMore.putExtra("ServiceName", "Auction Status")
                startActivity(otherServiceViewMore)
            })

            downloadFancyReceipt.setOnClickListener(View.OnClickListener {

                var otherServiceViewMore = Intent(activity, FancyFeeReceipt::class.java)
                otherServiceViewMore.putExtra("ServiceName", "View Fancy No. Fee Receipt")
                startActivity(otherServiceViewMore)
            })

            d_to.setOnClickListener {
                var url =
                    NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/rc-info-ownership.html"
                val builder = CustomTabsIntent.Builder()
                val customTabsIntent = builder.build()
                customTabsIntent.launchUrl(requireActivity(), Uri.parse(url))

            }


            d_ht.setOnClickListener {
                var url =
                    NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/rc-info-hp-termination.html"

                val builder = CustomTabsIntent.Builder()
                val customTabsIntent = builder.build()
                customTabsIntent.launchUrl(requireActivity(), Uri.parse(url))

            }

            duplicate_dl_info.setOnClickListener(View.OnClickListener {
                var url =
                    NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/dl-info-duplicate-dl.html"
                var intent = Intent(activity, InformationalWebView::class.java)
                intent.putExtra("title", txt_dup_dl.text.toString())
                intent.putExtra("URL", url)
                startActivity(intent)
            })

            rc_partucular.setOnClickListener {
                var url =
                    NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/rc-info-registration-particulars.html"
                var intent = Intent(activity, InformationalWebView::class.java)
                intent.putExtra("title", txt_rc_pert.text.toString())
                intent.putExtra("URL", url)
                startActivity(intent)
            }


            hc.setOnClickListener {
                var url =
                    NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/rc-info-hpt-continuation.html"
                var intent = Intent(activity, InformationalWebView::class.java)
                intent.putExtra("title", txt_hc.text.toString())
                intent.putExtra("URL", url)
                startActivity(intent)
            }

            dl_replacement.setOnClickListener {
                var url =
                    NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/dl-info-replacement.html"
                var intent = Intent(activity, InformationalWebView::class.java)
                intent.putExtra("title", txt_replace_dl.text.toString())
                intent.putExtra("URL", url)
                startActivity(intent)
            }

            change_of_address_DLP.setOnClickListener {
                var url =
                    NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/dl-info-change-of-address.html"
                var intent = Intent(activity, InformationalWebView::class.java)
                intent.putExtra("title", txt_coa_dl.text.toString())
                intent.putExtra("URL", url)
                startActivity(intent)
            }

            dl_abstract.setOnClickListener {
                var url =
                    NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/dl-info-extract.html"
                var intent = Intent(activity, InformationalWebView::class.java)
                intent.putExtra("URL", url)
                intent.putExtra("title", txt_dl_extract.text.toString())
                startActivity(intent)
            }

            dlrenewal.setOnClickListener {
                var challan = Intent(activity, DlServicesMainScreen::class.java)
                sahi_session = SarthiSession(activity)
                sahi_session.savePage("Renewal of DL", "1")
                startActivity(challan)
            }

            new_learning_license.setOnClickListener {
                var challan = Intent(activity, DlServicesMainScreen::class.java)
                sahi_session = SarthiSession(activity)
                sahi_session.savePage("Change of Address in DL", "3")
                startActivity(challan)
            }

            new_driving_license.setOnClickListener {
                var challan = Intent(activity, DlServicesMainScreen::class.java)
                sahi_session = SarthiSession(activity)
                sahi_session.savePage("Issue of Duplicate DL", "2")
                startActivity(challan)
            }

            duplicate_dl.setOnClickListener {
                var challan = Intent(activity, DlServicesMainScreen::class.java)
                sahi_session = SarthiSession(activity)
                sahi_session.savePage("Issue of Duplicate DL", "2")
                startActivity(challan)
            }

            change_of_address_dl.setOnClickListener {
                var challan = Intent(activity, DlServicesMainScreen::class.java)
                sahi_session = SarthiSession(activity)
                sahi_session.savePage("Change of Address in DL", "3")
                startActivity(challan)
            }

            internationl_permit.setOnClickListener {

            }
            dl_extract.setOnClickListener {
                var challan = Intent(activity, DlServicesMainScreen::class.java)
                sahi_session = SarthiSession(activity)

                sahi_session.savePage("DL Extract", "5")

                startActivity(challan)
            }
            licence_viewmore.setOnClickListener {

                var intent = Intent(activity, DLServiceHome::class.java)
                startActivity(intent)

            }

            viewless.setOnClickListener {

                second_row_dlservice.visibility = View.GONE
                licence_viewmore.visibility = View.VISIBLE
                duplicate_dl.visibility = View.GONE
            }
            llDashboardDl.visibility = View.GONE
            virtual_dl_textview.visibility = View.GONE
            virtual_rc_textview.visibility = View.GONE
            rec_rc_recycler.visibility = View.GONE
            nodocument.visibility = View.GONE

            vehicle_viewmore.setOnClickListener(View.OnClickListener {

                var challan = Intent(activity, VehicleServiceHome::class.java)
                startActivity(challan)
            })

            myvehicle.setOnClickListener(View.OnClickListener {

                var challan = Intent(activity, CreateRCAlertsScreen::class.java)
                startActivity(challan)

            })

            mylicence.setOnClickListener(View.OnClickListener {
                var license = Intent(activity, NewDlSearch::class.java)
                startActivity(license)

            })


            challan_status_linear.setOnClickListener(View.OnClickListener {

                var challan = Intent(activity, SearchChallanOnlineActivity::class.java)
                startActivity(challan)

            })


            challan_payment.setOnClickListener(View.OnClickListener {

                var challan = Intent(activity, PaymentSearchChallan::class.java)
                startActivity(challan)

            })

            challanViewMore.setOnClickListener {
                startActivity(Intent(activity, ChallanViewMoreActivity::class.java))
            }

            rec_rc_recycler.layoutManager =
                LinearLayoutManager(activity, LinearLayoutManager.HORIZONTAL, false)
            rec_dl_recycler.layoutManager =
                LinearLayoutManager(activity, LinearLayoutManager.HORIZONTAL, false)

            alerst_recycle_view.layoutManager =
                LinearLayoutManager(activity, LinearLayoutManager.HORIZONTAL, false)


            mRcViewModel =
                ViewModelProvider(this, RcViewModelFactory(RcRepository(mRcService))).get(
                    RcViewModel::class.java
                )
            activity?.let {
                mRcViewModel.AlertRC.observe(it, androidx.lifecycle.Observer {
                    pDialog.dismiss()
                    try {
                        if (it.statusCode.toString().equals("NP001", true)) {
                            if (doRcRefresh(requireActivity(), it.nrvDetails) > 0) {
                                alertsAdapter.notifyItemChanged(updatePosition)
                            }
                            activity?.let { it1 ->
                                shareDiloge(
                                    it1,
                                    langSession.getPrefsData(
                                        LanguageConstants.va_updated,
                                        "Vehicle alert successfully updated!"
                                    )
                                )
                            }


                        }
                    } catch (ERROR: Exception) {

                        pDialog.dismiss()
                    }
                })
            }
            activity?.let {
                mRcViewModel.getMyRcdeletResponse.observe(it, androidx.lifecycle.Observer {
                    try {
                        pDialog.dismiss()
                        if (it.statusCode.equals("VTLD001", ignoreCase = true)) {
                            try {
                                myRcAdapter.removeItem(MyRcAdapterPosition)
                                databaseHelper.deleteRCDetails(selectedRcNumber)
                                activity?.let { it1 ->
                                    shareDiloge(
                                        it1,
                                        "Virtual RC successfully deleted!"
                                    )
                                }

                            } catch (error: Exception) {
                                error.printStackTrace()

                                val toast = Toast.makeText(
                                    activity,
                                    "Unable to delet the Virtual RC, Please try after some times",
                                    Toast.LENGTH_LONG
                                )
                                toast.show()
                            }

                        } else if (it.statusCode.equals("VTLD007", ignoreCase = true)) {
                            val toast = Toast.makeText(
                                activity,
                                "Unable to delet the Virtual RC, Please try after some times",
                                Toast.LENGTH_LONG
                            )
                            toast.show()
                        } else {
                            val toast = Toast.makeText(
                                activity,
                                "Unable to delete the Virtual RC, Please try after some times",
                                Toast.LENGTH_LONG
                            )
                            toast.show()
                        }
                    } catch (error: Exception) {
                        pDialog.dismiss()

                        //  Log.e("error-1-", it.toString())
                        error.printStackTrace()

                        val toast = Toast.makeText(
                            activity,
                            "Unable to delet the Virtual RC, Please try after some times",
                            Toast.LENGTH_LONG
                        )
                        toast.show()

                    }
                })
            }


            activity?.let {
                mRcViewModel.getMyRcdeletResponseError.observe(it) {
                    pDialog.dismiss()

                    val toast = Toast.makeText(
                        activity,
                        "Unable to delet the Virtual RC, Please try after some times",
                        Toast.LENGTH_LONG
                    )
                    toast.show()


                }
            }
        } catch (error: Exception) {

            error.printStackTrace()
        }

        context?.let { languageChange(it, root) }

        //for vahan Banner ---
        activity?.let {
            mESViewModel.mGetEnableServiceVahanBanner.observe(it, androidx.lifecycle.Observer {
                try {

                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }
                    if (it.statusCode.equals("MSTR001", ignoreCase = true)) {

                        var viewmore = Intent(context, VehicleServiceHomeNew::class.java)
                        viewmore.putExtra("state_code", sessionManager.getStateCode())
                        startActivity(viewmore)
                    } else {

                    }
                } catch (error: Exception) {

                }
            })
        }

        activity?.let {
            mESViewModel.mGetEnableServiceVahanBannerError.observe(it, androidx.lifecycle.Observer {
                try {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }


                } catch (error: Exception) {

                }
            })
        }

        //sarthi banner - >

        activity?.let {
            mESViewModel.mGetEnableSarthiBanner.observe(it, androidx.lifecycle.Observer {
                try {
                    if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                        if (pDialog.isShowing) {
                            pDialog.dismiss()
                        }
                        var viewmore = Intent(context, EsActivity::class.java)
                        viewmore.putExtra("state_code", sessionManager.getStateCode())
                        startActivity(viewmore)
                    }
                } catch (error: Exception) {
                }
            })
        }

        activity?.let {
            mESViewModel.mGetEnableSarthiBannerError.observe(it, androidx.lifecycle.Observer {
                try {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }
                } catch (error: Exception) {

                }
            })
        }



        return root
    }

    private fun initId(root: View?) {
        if (root != null) {
            try {
                full_name = root.findViewById<View>(R.id.full_name) as TextView
                spinner = root.findViewById<View>(R.id.app_option) as Spinner
                llSearh = root.findViewById<View>(R.id.ll_search) as ImageView
                Search_bar = root.findViewById<View>(R.id.Search_bar) as AppCompatEditText
                info_layout = root.findViewById(R.id.info_layout)

                dl_bar_edit = root.findViewById(R.id.dl_bar_edit)!!
                mobile_edit = root.findViewById(R.id.mobile_edit)!!

                challan_status_tv = root.findViewById(R.id.challan_status_tv)!!
                notice_status_tv = root.findViewById(R.id.notice_status_tv)!!
                ll_citizen_sentinel = root.findViewById(R.id.ll_citizen_sentinel)!!
                citizen_image = root.findViewById<View>(R.id.citizen_image) as ImageView
                citzen_sentinal_title =
                    root.findViewById<View>(R.id.citzen_sentinal_title) as TextView
                report_traffic_violation =
                    root.findViewById<View>(R.id.report_traffic_violation) as TextView
                //  txtTrasnport = root.findViewById<View>(R.id.txtTrasnport) as TextView
                txtTrasnport = root.findViewById(R.id.txt_ts)
                llTax = root.findViewById<View>(R.id.pay_your_tax) as LinearLayout
                txt_process = root.findViewById<View>(R.id.txt_process) as TextView
                llTransportServices = root.findViewById(R.id.ll_transport_services)
                llMyDocs = root.findViewById(R.id.ll_my_docs)
                llCitizen = root.findViewById(R.id.ll_citizen)
                llInformation = root.findViewById(R.id.ll_info)

                imgTrasnport = root.findViewById(R.id.iv_ts)
                imgDocs = root.findViewById(R.id.iv_md)
                imgCitizen = root.findViewById(R.id.iv_cs)
                imgServices = root.findViewById(R.id.iv_is)

                txtDocs = root.findViewById(R.id.txt_md)
                txtCitizen = root.findViewById(R.id.txt_cs)
                txtServices = root.findViewById(R.id.txt_is)
                txt_citizen = root.findViewById(R.id.txt_citizen)
                layout_options = root.findViewById(R.id.transport_layout)
                verify_payment_linear = root.findViewById(R.id.verify_payment_linear)
                rec_rc_recycler = root.findViewById<View>(R.id.rec_rc_recycler) as RecyclerView
                virtual_rc_textview = root.findViewById<View>(R.id.virtual_rc_textview) as TextView
                rec_dl_recycler = root.findViewById<View>(R.id.rec_dl_recycler) as RecyclerView
                virtual_dl_textview = root.findViewById<View>(R.id.virtual_dl_textview) as TextView
                recyclerList = root.findViewById<View>(R.id.rc_new_design) as RecyclerView
                otherService_textView =
                    root.findViewById<View>(R.id.otherService_textView) as TextView
                otherService_recyclerView =
                    root.findViewById<View>(R.id.otherService_recyclerView) as RecyclerView
                otherConstraint = root.findViewById(R.id.other_constraint)
                challanConstraint = root.findViewById(R.id.challan_constraint)
                noticeConstraint = root.findViewById(R.id.notice_constraint)
                dlNumber = root.findViewById(R.id.dl_dash_number)
                dlOwnerName = root.findViewById(R.id.dl_dash_name)
                dlOwnerAddress = root.findViewById(R.id.dl_dash_address)
                dlIssuesDate = root.findViewById(R.id.dl_dash_issue)
                dlValidUpTo = root.findViewById(R.id.dl_dash_valid)
                llDashboardDl = root.findViewById(R.id.ll_dashboard_dl)
                home_alert_layout = root.findViewById(R.id.home_alert_layout)
                myvehicle = root.findViewById(R.id.myvehicle)
                mylicence = root.findViewById(R.id.mylicence)
                alerst_recycle_view = root.findViewById(R.id.alerst_recycle_view)
                challan_status_linear = root.findViewById(R.id.challan_status_linear)
                challan_payment = root.findViewById(R.id.challan_payment)
                nodocument = root.findViewById(R.id.nodocument)
                accident_layout = root.findViewById(R.id.accident_layout)
                alerts_title = root.findViewById(R.id.alerts_title)
                reportTrafficViolationFragment =
                    root.findViewById(R.id.reportTrafficViolationFragment)
                report_accident = root.findViewById(R.id.report_accident)
                vehicle_viewmore = root.findViewById(R.id.vehicle_viewmore)
                challan_recyclerView = root.findViewById<RecyclerView>(R.id.challan_recyclerView)!!
                new_learning_license = root.findViewById(R.id.new_learning_license)
                new_driving_license = root.findViewById(R.id.new_driving_license)
                duplicate_dl = root.findViewById(R.id.duplicate_dl)
                change_of_address_dl = root.findViewById(R.id.change_of_address_dl)
                internationl_permit = root.findViewById(R.id.internationl_permit)
                dl_extract = root.findViewById(R.id.dl_extract)
                second_row_dlservice = root.findViewById(R.id.second_row_dlservice)
                viewless = root.findViewById(R.id.viewless)
                licence_viewmore = root.findViewById(R.id.licence_viewmore)
                dlrenewal = root.findViewById(R.id.dlrenewal)
                alert_mes_layout = root.findViewById(R.id.alert_mes_layout)
                dl_abstract = root.findViewById(R.id.dl_abstract)
                dl_replacement = root.findViewById(R.id.dl_replacement)
                change_of_address_DLP = root.findViewById(R.id.change_of_address_DLP)
                rc_partucular = root.findViewById(R.id.rc_partucular)
                hc = root.findViewById(R.id.hc)
                d_ht = root.findViewById(R.id.d_ht)
                duplicate_dl_info = root.findViewById(R.id.duplicate_dl_info)
                d_to = root.findViewById(R.id.d_to)
                userIv = root.findViewById(R.id.userIv)
                enrolled_state_vahan = root.findViewById(R.id.enrolled_state_vahan)
                enrolled_state_sarthi = root.findViewById(R.id.enrolled_state_sarthi)
                state_change_title = root.findViewById(R.id.state_change_title)
                state_change = root.findViewById(R.id.select_spinner)
                vahan_linear = root.findViewById(R.id.elg_vahan_services)
                vehicle_title = root.findViewById(R.id.vehicle_title)
                sarthi_linear = root.findViewById(R.id.sarthi_linear)
                spinner_state_cust = root.findViewById(R.id.spinner_state_cust)
                challanViewMore = root.findViewById(R.id.challan_viewmore)
                other_service_viewmore = root.findViewById(R.id.other_service_viewmore)
                other_service_linear = root.findViewById(R.id.other_service_linear)
                fancy_no_avaliable_status = root.findViewById(R.id.fancy_no_avaliable_status)
                fancy_no_allocate_status = root.findViewById(R.id.fancy_no_allocate_status)
                downloadFancyReceipt = root.findViewById(R.id.downloadFancyReceipt)
                state_change_title_citizen = root.findViewById(R.id.state_change_title_citizen)
                citizen_spinner = root.findViewById(R.id.citizen_spinner)
                road_accident = root.findViewById(R.id.road_accident)
                citizenSpinnerLinear = root.findViewById(R.id.citizenSpinnerLinear)
                sliderView = root.findViewById(R.id.slider)
                reportOffence = root.findViewById(R.id.repoffenclinear)


                /* Update Citizen 2026 Changes*/
                hosp_near_by = root.findViewById(R.id.hosp_near_by)
                cashless_status = root.findViewById(R.id.cashless_status)
                citProg = root.findViewById(R.id.cit_prog)
                reportAccidentFile = root.findViewById(R.id.report_accident_file)
                viewTrafficHistory = root.findViewById(R.id.view_traffic_history)

                /* PM RAHAT 2026 Changes */
                llRahat = root.findViewById(R.id.ll_pm_rahat)
                rahatImage = root.findViewById(R.id.img_pm_rahat)
                txtPmRahat = root.findViewById(R.id.txt_pm_rahat)

                pmReportAccident = root.findViewById(R.id.pm_report_accident)
                pmCashlessStatus = root.findViewById(R.id.pm_cashless_status)
                pmHospNear = root.findViewById(R.id.pm_hosp_near_by)
                pmScheme = root.findViewById(R.id.pm_scheme)
                pmSchemeGuide = root.findViewById(R.id.pm_scheme_guide)
                pmSop = root.findViewById(R.id.pm_sop)
                pmGro = root.findViewById(R.id.pm_gro)
                pmCollect = root.findViewById(R.id.pm_collect)
                pmNodal = root.findViewById(R.id.pm_state_nodal)
                pmKf = root.findViewById(R.id.pm_kf)
                pmFaq = root.findViewById(R.id.pm_faq)
                sopOperatorLl = root.findViewById(R.id.sopOperatorLl)
                sopViewMore = root.findViewById(R.id.sopViewMore)
                llSopPro = root.findViewById(R.id.ll_sop_pro)
                pmRahatStateSpinner = root.findViewById(R.id.pmRahatStateSpinner)
                reportAccidentHistoryLl = root.findViewById(R.id.reportAccidentHistoryLl)

                pmReportAccident.setOnClickListener {
                    var saveValue = PaggingSession(activity)
                    saveValue.savePage(1010)
                    startActivity(Intent(activity, AccidentReportActivity::class.java))
                }
                pmCashlessStatus.setOnClickListener {
                    var saveValue = PaggingSession(activity)
                    saveValue.savePage(1010)
                    startActivity(Intent(activity, TmsStatus::class.java))
                }
                pmHospNear.setOnClickListener {
                    var saveValue = PaggingSession(activity)
                    saveValue.savePage(1010)
                    startActivity(Intent(activity, HosptialNears::class.java))
                }
                reportAccidentHistoryLl.setOnClickListener {
                    var saveValue = PaggingSession(activity)
                    saveValue.savePage(1010)
                    startActivity(Intent(activity, AccidentHistoryActivity::class.java))
                }
                pmScheme.setOnClickListener {
                    var saveValue = PaggingSession(activity)
                    saveValue.savePage(1010)
                    pmRahatClickIntent(getString(R.string.scheme_not), "Scheme_Notification")
                }
                pmSchemeGuide.setOnClickListener {
                    var saveValue = PaggingSession(activity)
                    saveValue.savePage(1010)
                    pmRahatClickIntent(getString(R.string.scheme_guide), "Scheme_Guideline")
                }
                pmSop.setOnClickListener {
                    pmRahatClickIntent(
                        getString(R.string.sop),
                        "SOP_DISTRICT_COLLECTOR"
                    )
                }
                pmGro.setOnClickListener {
                    var saveValue = PaggingSession(activity)
                    val intent = Intent(activity, GroDetails::class.java)
                    saveValue.savePage(1010)
                    startActivity(intent)
                }
                pmCollect.setOnClickListener {
                    var saveValue = PaggingSession(activity)
                    val intent = Intent(activity, ListDistrict::class.java)
                    saveValue.savePage(1010)
                    startActivity(intent)
                }
                pmNodal.setOnClickListener {
                    var saveValue = PaggingSession(activity)
                    val intent = Intent(activity, NodalOfficer::class.java)
                    saveValue.savePage(1010)
                    startActivity(intent)
                }
                pmKf.setOnClickListener {
                    pmRahatClickIntent(getString(R.string.kf_), "Key_Features")
                }
                pmFaq.setOnClickListener {
                    pmRahatClickIntent(getString(R.string.faqs), "FAQ")
                }
                sopOperatorLl.setOnClickListener {
                    pmRahatClickIntent(getString(R.string.sop_operator), "SOP_112_OPERATOR")
                }

                sopViewMore.setOnClickListener {
                    var saveValue = PaggingSession(activity)
                    val intent = Intent(activity, PmRahatViewMoreActivity::class.java)
                    saveValue.savePage(1010)
                    startActivity(intent)
                }
                llSopPro.setOnClickListener {
                    var saveValue = PaggingSession(activity)
                    val intent = Intent(activity, PmRahatViewMoreActivity::class.java)
                    saveValue.savePage(1010)
                    startActivity(intent)
                }

                /* PM RAHAT 2026 Changes */
                llRahat.setOnClickListener {

                    pmRahat = true
                    if (!LocationPermissionHelper.hasAccessFinePermission(requireActivity())) {
                        requestLocation.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                    } else {
                        try {
                            val locationManager =
                                requireContext().getSystemService(Context.LOCATION_SERVICE) as LocationManager
                            if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
                                if (stat_Name.isNotEmpty()) {
                                    stateResult = stat_Name
                                    if (!stateResult.isNullOrBlank()) {
                                        showProgress()
                                        mOffenceViewModel.getStatesAccident()
                                    }
                                } else {
                                    locationHelper.startLocationUpdates { latitude, longitude ->
                                        // Handle location updates here
                                        stateResult = getAddressFromLocation(latitude, longitude)
                                        if (!stateResult.isNullOrBlank()) {
                                            showProgress()
                                            mOffenceViewModel.getStatesAccident()
                                        }
                                    }
                                }

                            } else {
                                checkSettings()
                            }
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }

                /* PM RAHAT 2026 Changes */
                reportAccidentFile.setOnClickListener {
                    var intent = Intent(activity, ReportedHistory::class.java)
                    startActivity(intent)
                }

                hosp_near_by.setOnClickListener {
                    var intent = Intent(activity, HosptialNears::class.java)
                    startActivity(intent)
                }

                cashless_status.setOnClickListener {
                    var intent = Intent(activity, TmsStatus::class.java)
                    startActivity(intent)
                }

                viewTrafficHistory.setOnClickListener {
                    var intent = Intent(activity, TrafficHistoryHomeActivity::class.java)
                    startActivity(intent)
                }

                dl_bar_edit.hint = langSession.getPrefsData(
                    LanguageConstants.label_challan_enter_dl_no,
                    "Enter Driving Licence No"
                )
                mobile_edit.hint = langSession.getPrefsData(
                    LanguageConstants.EDIT_DL_SERV_MOB_NO,
                    "Enter Mobile No."
                )

                Search_bar.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_VEHICLE_NO,
                    "Enter Vehicle No"
                )
                citzen_sentinal_title.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_CITIZEN_SENTINEL,
                    getString(R.string.citizen_sentinel)
                )
                report_traffic_violation.text = langSession.getPrefsData(
                    LanguageConstants.report_traffic_violation,
                    "Report Traffic Violation"
                )
                road_accident.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_REPORT_ACCIDENT,
                    "Report Accident"
                )
                try {

                    val adapter1 = ArrayAdapter(
                        this.requireActivity(),
                        R.layout.s2,
                        DashUtils.arrayOff(activity)
                    )
                    adapter1.setDropDownViewResource(R.layout.support_simple_spinner_dropdown_item)
                    spinner.adapter = adapter1
                } catch (e: Exception) {

                }
                spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(
                        adapterView: AdapterView<*>?,
                        view: View,
                        i: Int,
                        l: Long
                    ) {
                        (adapterView?.getChildAt(0) as TextView).setTextColor(Color.WHITE)
                        if (view != null) {
                            spnValue = i
                            if (spnValue == 1) {
                                dl_bar_edit.visibility = View.VISIBLE
                                Search_bar.visibility = View.GONE
                                mobile_edit.visibility = View.GONE
                            } else if (spnValue == 4) {
                                dl_bar_edit.visibility = View.GONE
                                Search_bar.visibility = View.GONE
                                mobile_edit.visibility = View.VISIBLE
                            } else {
                                try {
                                    if (Search_bar.text!!.length > 0) {
                                        Search_bar.setText("")
                                    }
                                } catch (e: Exception) {

                                }

                                dl_bar_edit.visibility = View.GONE
                                mobile_edit.visibility = View.GONE
                                Search_bar.visibility = View.VISIBLE
                            }
                        } else {

                        }
                    }

                    override fun onNothingSelected(adapterView: AdapterView<*>?) {}
                }

                llSearh.setOnClickListener {
                    activity?.let { it1 -> DashUtils.hideKeyboard(it1) }
                    var Searched_data = Search_bar.text.toString()
                    if (activity?.let { it1 -> checkForUpdate(it1) } == true) {
                        VersionUpdateDiloge.showVersionUpdate(requireActivity())
                    } else {
                        if (spinner.selectedItemPosition == 1) {
                            if (activity?.let { CheckConnection.checkForInternet(it) } == true) {
                                redirect_to_Search(dl_bar_edit.text.toString(), 1)
                            } else {
                                Toast.makeText(
                                    activity,
                                    langSession.getPrefsData(
                                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                        getString(R.string.kindly_check_your_internet_connection)
                                    ),
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        } else if (spinner.selectedItemPosition == 4) {
                            if (activity?.let { CheckConnection.checkForInternet(it) } == true) {
                                redirect_to_Search(mobile_edit.text.toString(), 4)
                            } else {
                                Toast.makeText(
                                    activity,
                                    langSession.getPrefsData(
                                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                        getString(R.string.kindly_check_your_internet_connection)
                                    ),
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        } else {
                            if (activity?.let { CheckConnection.checkForInternet(it) } == true) {
                                redirect_to_Search(Searched_data, 2)
                            } else {
                                Toast.makeText(
                                    activity,
                                    langSession.getPrefsData(
                                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                        getString(R.string.kindly_check_your_internet_connection)
                                    ),
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    }
                }


                if (sessionManager.getName() != null) {
                    full_name.text = sessionManager.getName().toString()
                }
                llTransportServices.setOnClickListener {
                    isalert = false
                    if (activity?.let { CheckConnection.checkForInternet(it) } == true) {

                        if (activity?.let { it1 -> checkForUpdate(it1) } == true) {
                            VersionUpdateDiloge.showVersionUpdate(requireActivity())
                        } else {
                            nodocument.visibility = View.GONE
                            llDashboardDl.visibility = View.GONE
                            virtual_dl_textview.visibility = View.GONE
                            virtual_rc_textview.visibility = View.GONE
                            rec_rc_recycler.visibility = View.GONE
                            home_alert_layout.visibility = View.GONE
                            accident_layout.visibility = View.GONE
                            info_layout.visibility = View.GONE

                            llTransportServices.setBackgroundResource(R.drawable.corner_rectangle_bg_17)
                            llMyDocs.setBackgroundResource(R.color.white)
                            llCitizen.setBackgroundResource(R.color.white)
                            llInformation.setBackgroundResource(R.color.white)
                            ll_citizen_sentinel.setBackgroundResource(R.color.white)

                            txtTrasnport.setTextColor(Color.parseColor("#FFFFFF"))
                            txtDocs.setTextColor(Color.parseColor("#000000"))
                            txtCitizen.setTextColor(Color.parseColor("#000000"))
                            txtServices.setTextColor(Color.parseColor("#000000"))
                            txt_citizen.setTextColor(Color.parseColor("#000000"))

                            imgCitizen.setImageResource(R.drawable.dms_docs)
                            imgTrasnport.setImageResource(R.drawable.ic_transport_selected)
                            imgServices.setImageResource(R.drawable.ic_informational_services)
                            imgServices.colorFilter = null // White Tint
                            imgCitizen.colorFilter = null
                            citizen_image.colorFilter = null

                            layout_options.visibility = View.VISIBLE
                            txt_process.visibility = View.GONE
                            vehicle_title.visibility = View.GONE

                            /* PM RAHAT 2026 Changes */
                            pmRahatScreen.visibility = View.GONE
                            llRahat.setBackgroundResource(R.color.white)
                            rahatImage.setImageResource(R.drawable.pm_rahat)
                            txtPmRahat.setTextColor(Color.BLACK)

                            var stateMas = PaggingSession(activity)
                            var state = stateMas.getStateMaster()

                            if (state.equals("0")) {
                                Log.e("State", "1")
                                pDialog.show()
                                viewModel.getStateMaster()
                            } else {
                                try {
                                    Log.e("State", "2")
                                    val gson = Gson()
                                    val mStateMaster: StateMaster = gson.fromJson(
                                        state.toString(),
                                        StateMaster::class.java
                                    )
                                    setState(mStateMaster)
                                } catch (e: Exception) {

                                }
                            }
                        }
                    } else {
                        Toast.makeText(
                            activity,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                getString(R.string.kindly_check_your_internet_connection)
                            ),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                reportTrafficViolationFragment.setOnClickListener {

                    if (activity?.let { CheckConnection.checkForInternet(it) } == true) {
                        if (isLocationAllowed()) {
                            callfrom = "0"
                            //  TrafficReportVioActivity       TrafficDashboardActivity
                            val intent = Intent(activity, TrafficReportVioActivity::class.java)
                            startActivity(intent)
                        } else {
                            callfrom = "0"
                            // locationPermission()
                            pop_up_msg_Inform("jn")

                        }

                    } else {
                        Toast.makeText(
                            activity,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                getString(R.string.kindly_check_your_internet_connection)
                            ),
                            Toast.LENGTH_SHORT
                        ).show()

                    }
                }


                llMyDocs.setOnClickListener {

                    if (activity?.let { it1 -> checkForUpdate(it1) } == true) {
                        VersionUpdateDiloge.showVersionUpdate(requireActivity())
                    } else {
                        isalert = false
                        var intent = Intent(activity, MyDocActivity::class.java)
                        startActivity(intent)
                    }
                }


                verify_payment_linear.setOnClickListener(View.OnClickListener {

                    var intent = Intent(activity, VerifyPaymentChallan::class.java)
                    startActivity(intent)

                })

                llCitizen.setOnClickListener {
                    isalert = false

                    llMyDocs.setBackgroundResource(R.color.white)
                    llInformation.setBackgroundResource(R.color.white)
                    imgServices.setImageResource(R.drawable.ic_informational_services)
                    imgServices.colorFilter = null // White Tint
                    txtDocs.setTextColor(Color.parseColor("#000000"))
                    txtServices.setTextColor(Color.parseColor("#000000"))
                    var intent = Intent(activity, VirtualDocScreen::class.java)
                    startActivity(intent)
                }

                llInformation.setOnClickListener {

                    isalert = false
                    if (activity?.let { CheckConnection.checkForInternet(it) } == true) {
                        llDashboardDl.visibility = View.GONE
                        virtual_dl_textview.visibility = View.GONE
                        virtual_rc_textview.visibility = View.GONE
                        rec_rc_recycler.visibility = View.GONE
                        nodocument.visibility = View.GONE
                        home_alert_layout.visibility = View.GONE
                        accident_layout.visibility = View.GONE
                        info_layout.visibility = View.VISIBLE
                        txt_process.visibility = View.GONE


                        llTransportServices.setBackgroundResource(R.color.white)
                        llMyDocs.setBackgroundResource(R.color.white)
                        llCitizen.setBackgroundResource(R.color.white)
                        ll_citizen_sentinel.setBackgroundResource(R.color.white)
                        llInformation.setBackgroundResource(R.drawable.corner_rectangle_bg_17)
                        imgServices.setColorFilter(Color.argb(255, 255, 255, 255)) // White Tint
                        txtTrasnport.setTextColor(Color.parseColor("#000000"))
                        txtDocs.setTextColor(Color.parseColor("#000000"))
                        txtCitizen.setTextColor(Color.parseColor("#000000"))
                        txt_citizen.setTextColor(Color.parseColor("#000000"))
                        txtServices.setTextColor(Color.parseColor("#FFFFFF"))
                        imgCitizen.colorFilter = null
                        citizen_image.colorFilter = null

                        imgCitizen.setImageResource(R.drawable.dms_docs)
                        imgTrasnport.setImageResource(R.drawable.drive)
                        layout_options.visibility = View.GONE

                        /* PM RAHAT 2026 Changes */
                        pmRahatScreen.visibility = View.GONE
                        llRahat.setBackgroundResource(R.color.white)
                        rahatImage.setImageResource(R.drawable.pm_rahat)
                        txtPmRahat.setTextColor(Color.BLACK)
                    } else {
                        Toast.makeText(
                            activity,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                getString(R.string.kindly_check_your_internet_connection)
                            ),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                // citizen sentinal  -->
                ll_citizen_sentinel.setOnClickListener {

                    pmRahat = false /* PM RAHAT 2026 Changes */
                    isalert = false
                    if (activity?.let { CheckConnection.checkForInternet(it) } == true) {
                        if (activity?.let { it1 -> checkForUpdate(it1) } == true) {
                            VersionUpdateDiloge.showVersionUpdate(requireActivity())
                        } else {
                            if (!LocationPermissionHelper.hasAccessFinePermission(requireActivity())) {
                                requestLocationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                            } else {
                                //081024 need here to get the current location
                                try {
                                    val locationManager =
                                        requireContext().getSystemService(Context.LOCATION_SERVICE) as LocationManager
                                    if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
                                        if (stat_Name.isNotEmpty()) {
                                            loadCitizenSentinel(stat_Name)
                                        } else {
                                            locationHelper.startLocationUpdates { latitude, longitude ->
                                                // Handle location updates here
                                                var stateResult: String =
                                                    getAddressFromLocation(latitude, longitude)
                                                loadCitizenSentinel(stateResult)
                                            }
                                        }
                                    } else {
                                        checkLocationSettings()
                                    }
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                            }
                        }
                    } else {
                        Toast.makeText(
                            activity,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                getString(R.string.kindly_check_your_internet_connection)
                            ),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                duplicate_rc = root.findViewById<View>(R.id.duplicate_rc_lin) as LinearLayout
                hp_termintion = root.findViewById<View>(R.id.hp_termintion) as LinearLayout
                duplicate_rc.setOnClickListener {
                    var vahanSession = VahanSession(activity)
                    vahanSession.savePage(VContant.DUPLICATE_RC, VContant.DUPLICATE_RC_CODE)
                    var intent = Intent(activity, VahanMainViewScreen::class.java)
                    startActivity(intent)
                }

                hp_termintion.setOnClickListener {

                    var vahanSession = VahanSession(activity)
                    vahanSession.savePage(
                        VContant.HYPOTHICATION_TERMINATION,
                        VContant.HYPOTHICATION_TERMINATION_CODE
                    )
                    var intent = Intent(activity, VahanMainViewScreen::class.java)
                    startActivity(intent)
                }


                /* Update Citizen 2026 Changes*/
                report_accident.setOnClickListener {

                    if (activity?.let { CheckConnection.checkForInternet(it) } == true) {
                        if (isLocationAllowed()) {
                            callfrom = "0"
                            val intent = Intent(activity, AccidentReportActivity::class.java)
                            startActivity(intent)
                        } else {
                            callfrom = "0"
                            pop_up_msg_Inform("jn")
                        }

                    } else {
                        Toast.makeText(
                            activity,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                getString(R.string.kindly_check_your_internet_connection)
                            ),
                            Toast.LENGTH_SHORT
                        ).show()

                    }
                }


                citizen_spinner.onItemSelectedListener =
                    object : AdapterView.OnItemSelectedListener {
                        override fun onItemSelected(
                            parent: AdapterView<*>,
                            view: View,
                            position: Int,
                            id: Long
                        ) {
                            clickable = citizen_spinner.isEnabled
                            citProg.visibility = View.VISIBLE
                            try {
                                selectedStateCode = accArrlist[position].stateCode
                                mOffenceViewModel.getStatesAccident()
                            } catch (e: Exception) {
                                report_accident.visibility = View.GONE
                                cashless_status.visibility = View.GONE
                                hosp_near_by.visibility = View.GONE
                                reportTrafficViolationFragment.visibility = View.GONE
                                //reportAccidentFile.visibility = View.VISIBLE
                                viewTrafficHistory.visibility = View.VISIBLE
                            }

                        }

                        override fun onNothingSelected(parent: AdapterView<*>?) {

                        }
                    }

            } catch (error: Exception) {
                error.printStackTrace()
            }
        }
    }

    private fun pmRahatFunction() {
        try {
            home_alert_layout.visibility = View.GONE
            accident_layout.visibility = View.GONE
            info_layout.visibility = View.GONE
            txt_process.visibility = View.GONE
            layout_options.visibility = View.GONE

            llTransportServices.setBackgroundResource(R.color.white)
            llCitizen.setBackgroundResource(R.color.white)
            llMyDocs.setBackgroundResource(R.color.white)
            ll_citizen_sentinel.setBackgroundResource(R.color.white)
            llInformation.setBackgroundResource(R.color.white)

            txtTrasnport.setTextColor(Color.parseColor("#000000"))
            txtDocs.setTextColor(Color.parseColor("#000000"))
            txtCitizen.setTextColor(Color.parseColor("#000000"))
            txt_citizen.setTextColor(Color.parseColor("#000000"))
            txtServices.setTextColor(Color.parseColor("#000000"))

            imgServices.setImageResource(R.drawable.ic_informational_services)
            imgServices.colorFilter = null // White Tint

            citizen_image.colorFilter = null

            imgCitizen.setImageResource(R.drawable.dms_docs)
            imgTrasnport.setImageResource(R.drawable.drive)

            pmRahatScreen.visibility = View.VISIBLE
            nodocument.visibility = View.GONE
            llDashboardDl.visibility = View.GONE
            virtual_dl_textview.visibility = View.GONE
            virtual_rc_textview.visibility = View.GONE
            rec_rc_recycler.visibility = View.GONE

            llRahat.setBackgroundResource(R.drawable.corner_rectangle_bg_17)
            txtPmRahat.setTextColor(Color.WHITE)
            /*
                        rahatImage.setImageResource(R.drawable.pm_rahat_white)
                        val state_list = ArrayList<State>()
                        state_list.add(0, State("Select State", "0", false, false, 1))
                        val adapter = StateAdapter(activity, state_list as ArrayList<State?>?)
                        pmRahatStateSpinner.adapter = adapter
            */

        } catch (e: Exception) {
        }
    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(this.requireActivity())
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val tv_title: TextView = d.findViewById(R.id.tv_title)
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, "OK")
        txt_dialog.text = message

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }

    private fun pmRahatClickIntent(title: String, pdfName: String) {
        var saveValue = PaggingSession(activity)
        val intent = Intent(activity, PmRahatWebView::class.java)
        intent.putExtra("Title", title)
        intent.putExtra("PdfName", pdfName)
        saveValue.savePage(1010)
        startActivity(intent)
    }


    override fun onDeletListnerSharedRc(shared_id: String?, position: Int) {

    }

    override fun onUpateListner(rc: String?, position: Int) {

    }

    //for delet the Rc-->
    override fun onDeletListnerMyRc(rc_number: String?, position: Int) {
        this.MyRcAdapterPosition = position
        selectedRcNumber = rc_number.toString()
        if (databaseHelper.getDocIdByRc(rc_number) != null) {
            pDialog.show()
            var doc_id = databaseHelper.getDocIdByRc(rc_number)
            activity?.let { mRcViewModel.deletMYRc(doc_id, it) }
        } else {

        }
    }

    fun shareDiloge(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    // for alerts -- >
    fun showAlerts() {

        activity?.let { viewModel.getAlertData(it) }
    }

    fun show_tranportService() {
        var session = PaggingSession(activity)
        if (session.getPaging() == 1) {
            if (activity?.let { CheckConnection.checkForInternet(it) } == true) {
                session.savePage(0)
                nodocument.visibility = View.GONE
                llDashboardDl.visibility = View.GONE
                virtual_dl_textview.visibility = View.GONE
                virtual_rc_textview.visibility = View.GONE
                rec_rc_recycler.visibility = View.GONE
                home_alert_layout.visibility = View.GONE
                accident_layout.visibility = View.GONE
                info_layout.visibility = View.GONE

                llTransportServices.setBackgroundResource(R.drawable.corner_rectangle_bg_17)
                llMyDocs.setBackgroundResource(R.color.white)
                llCitizen.setBackgroundResource(R.color.white)
                llInformation.setBackgroundResource(R.color.white)

                txtTrasnport.setTextColor(Color.parseColor("#FFFFFF"))
                txtDocs.setTextColor(Color.parseColor("#000000"))
                txtCitizen.setTextColor(Color.parseColor("#000000"))
                txtServices.setTextColor(Color.parseColor("#000000"))

                imgCitizen.setImageResource(R.drawable.ic_citizen_sentinel)
                imgTrasnport.setImageResource(R.drawable.ic_transport_selected)
                imgServices.setImageResource(R.drawable.ic_informational_services)
                imgServices.colorFilter = null // White Tint

                layout_options.visibility = View.VISIBLE
                txt_process.visibility = View.GONE
                vehicle_title.visibility = View.GONE

                var stateMas = PaggingSession(activity)
                var state = stateMas.getStateMaster()

                if (state.equals("0")) {
                    Log.e("State", "1")
                    pDialog.show()
                    viewModel.getStateMaster()
                } else {
                    try {
                        val gson = Gson()
                        val mStateMaster: StateMaster = gson.fromJson(
                            state.toString(),
                            StateMaster::class.java
                        )
                        setState(mStateMaster)
                    } catch (e: Exception) {

                    }
                }
            } else {
                Toast.makeText(
                    activity,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }


    override fun onUpdateRecycleView(position: Int?) {
    }

    override fun deletRC(id: String?, position: Int) {
    }


    fun init_Informational(root: View?) {
        var licDetails = root?.findViewById<View>(R.id.lic_details) as LinearLayout
        licDetails.setOnClickListener {
        }
        var vehicleDetials = root.findViewById<View>(R.id.vehicle_details) as LinearLayout
        vehicleDetials.setOnClickListener {
        }

        var virtual_dl_textview =
            root.findViewById<View>(R.id.virtual_dl_textview) as TextView
        var txt_virtual_rc = root.findViewById<View>(R.id.txt_virtual_rc) as TextView
        var txt_shared_rc = root.findViewById<View>(R.id.txt_shared_rc) as TextView
        var txt_rcv_rc = root.findViewById<View>(R.id.txt_rcv_rc) as TextView
        var txt_rc_search = root.findViewById<View>(R.id.txt_rc_search) as TextView
        var txt_dl_search = root.findViewById<View>(R.id.txt_dl_search) as TextView
        var txt_dup_rc = root.findViewById<View>(R.id.txt_dup_rc) as TextView
        txt_ht = root.findViewById<View>(R.id.txt_ht) as TextView

        txt_too = root.findViewById<View>(R.id.txt_too) as TextView
        txt_rc_pert = root.findViewById<View>(R.id.txt_rc_pert) as TextView
        var txt_coa = root.findViewById<View>(R.id.txt_coa) as TextView
        var txt_hp_end = root.findViewById<View>(R.id.txt_hp_end) as TextView
        txt_hc = root.findViewById<View>(R.id.txt_hc) as TextView
        var txt_noc = root.findViewById<View>(R.id.txt_noc) as TextView
        var txt_renewal = root.findViewById<View>(R.id.txt_renewal) as TextView
        txt_dup_dl = root.findViewById<View>(R.id.txt_dup_dl) as TextView
        txt_coa_dl = root.findViewById<View>(R.id.txt_coa_dl) as TextView
        var txt_idp = root.findViewById<View>(R.id.txt_idp) as TextView
        txt_dl_extract = root.findViewById<View>(R.id.txt_dl_extract) as TextView
        txt_replace_dl = root.findViewById<View>(R.id.txt_replace_dl) as TextView

        var virtualRC = root.findViewById<View>(R.id.virtual_rc) as LinearLayout
        virtualRC.setOnClickListener {
            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/rc-info.html"
            var intent = Intent(activity, InformationalWebView::class.java)
            intent.putExtra("URL", url)
            intent.putExtra("title", txt_virtual_rc.text.toString())
            startActivity(intent)
        }

        var virtualDl = root.findViewById<View>(R.id.virtual_dl) as LinearLayout
        virtualDl.setOnClickListener {
            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/dl-info.html"
            var intent = Intent(activity, InformationalWebView::class.java)
            intent.putExtra("URL", url)
            intent.putExtra("title", virtual_dl_textview.text.toString())
            startActivity(intent)
        }

        var sharedRC = root.findViewById<View>(R.id.shared_rc) as LinearLayout
        sharedRC.setOnClickListener {
            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/shared-received-virtual-rc-info.html"
            var intent = Intent(activity, InformationalWebView::class.java)
            intent.putExtra("URL", url)
            intent.putExtra("title", txt_shared_rc.text.toString())
            startActivity(intent)
        }
        var receivedRC = root.findViewById<View>(R.id.recived_rc) as LinearLayout
        receivedRC.setOnClickListener {
            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/shared-received-virtual-rc-info.html"
            var intent = Intent(activity, InformationalWebView::class.java)
            intent.putExtra("URL", url)
            intent.putExtra("title", txt_rcv_rc.text.toString())
            startActivity(intent)
        }

        var searchRC = root.findViewById<View>(R.id.search_rc) as LinearLayout
        searchRC.setOnClickListener {
            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/search-rc-info.html"
            var intent = Intent(activity, InformationalWebView::class.java)
            intent.putExtra("URL", url)
            intent.putExtra("title", txt_rc_search.text.toString())
            startActivity(intent)
        }

        var searchDl = root.findViewById<View>(R.id.search_dl) as LinearLayout
        searchDl.setOnClickListener {
            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/search-dl-info.html"
            var intent = Intent(activity, InformationalWebView::class.java)
            intent.putExtra("URL", url)
            intent.putExtra("title", txt_dl_search.text.toString())
            startActivity(intent)
        }

        var learning_lic = root.findViewById<View>(R.id.learning_lic) as LinearLayout
        var permit_lic = root.findViewById<View>(R.id.permit_lic) as LinearLayout

        var renewal_dl = root.findViewById<View>(R.id.renewal_dl) as LinearLayout
        var duplicate_dl = root.findViewById<View>(R.id.duplicate_dl) as LinearLayout
        var add_lic = root.findViewById<View>(R.id.add_lic) as LinearLayout
        var permit_dl = root.findViewById<View>(R.id.permit_dl) as LinearLayout
        var dl_fees_charge = root.findViewById<View>(R.id.dl_fees_charge) as LinearLayout

        var duplicate_rc = root.findViewById<View>(R.id.duplicate_rc) as LinearLayout
        var no_object_certificate =
            root.findViewById<View>(R.id.no_object_certificate) as LinearLayout

        var change_of_address_rc =
            root.findViewById<View>(R.id.change_of_address_rc) as LinearLayout
        var hp_rc = root.findViewById<View>(R.id.hp_rc) as LinearLayout
        var notification = root.findViewById<View>(R.id.notification) as LinearLayout
        var advisory = root.findViewById<View>(R.id.advisory) as LinearLayout
        var draft_notification = root.findViewById<View>(R.id.draft_notification) as LinearLayout
        var allform = root.findViewById<View>(R.id.allform) as LinearLayout
        var driving_l = root.findViewById<View>(R.id.driving_l) as LinearLayout
        var motor_vehicle = root.findViewById<View>(R.id.motor_vehicle) as LinearLayout
        var txt_notification = root.findViewById<View>(R.id.txt_notification) as TextView

        learning_lic.setOnClickListener(View.OnClickListener {
            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/dl-info-learner-dl.html"
            var intent = Intent(activity, InformationalWebView::class.java)
            intent.putExtra("URL", url)
            intent.putExtra("title", txt_dl_search.text.toString())
            startActivity(intent)
        })

        permit_lic.setOnClickListener(View.OnClickListener {
            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/dl-info-permanent-dl.html"

            var intent = Intent(activity, InformationalWebView::class.java)
            intent.putExtra("URL", url)
            startActivity(intent)
        })


        renewal_dl.setOnClickListener(View.OnClickListener {
            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/dl-info-renewal-dl.html"

            /*var intent = Intent(activity, InformationalWebView::class.java)
            intent.putExtra("title", txt_renewal.text.toString())
            intent.putExtra("URL", url)
            startActivity(intent)
*/
            val builder = CustomTabsIntent.Builder()
            val customTabsIntent = builder.build()
            customTabsIntent.launchUrl(requireActivity(), Uri.parse(url))

        })

        add_lic.setOnClickListener(View.OnClickListener {

            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/dl-info-additional-class.html"

            var intent = Intent(activity, InformationalWebView::class.java)
            intent.putExtra("URL", url)
            intent.putExtra("title", txt_dup_dl.text.toString())
            startActivity(intent)
        })


        permit_dl.setOnClickListener(View.OnClickListener {

            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/dl-info-international.html"
            /*  var intent = Intent(activity, InformationalWebView::class.java)
              intent.putExtra("title", txt_idp.text.toString())
              intent.putExtra("URL", url)
              startActivity(intent)
  */
            val builder = CustomTabsIntent.Builder()
            val customTabsIntent = builder.build()
            customTabsIntent.launchUrl(requireActivity(), Uri.parse(url))
        })


        dl_fees_charge.setOnClickListener(View.OnClickListener {

            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/dl-info-fees.html"

            var intent = Intent(activity, InformationalWebView::class.java)
            intent.putExtra("URL", url)
            startActivity(intent)


        })

        duplicate_rc.setOnClickListener {

            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/rc-info-duplicate-rc.html"

            val builder = CustomTabsIntent.Builder()
            val customTabsIntent = builder.build()
            customTabsIntent.launchUrl(requireActivity(), Uri.parse(url))

        }

        no_object_certificate.setOnClickListener(View.OnClickListener {

            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/rc-info-no-objection.html"


            val builder = CustomTabsIntent.Builder()
            val customTabsIntent = builder.build()
            customTabsIntent.launchUrl(requireActivity(), Uri.parse(url))

        })


        change_of_address_rc.setOnClickListener(View.OnClickListener {

            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/rc-info-address-change.html"


            val builder = CustomTabsIntent.Builder()
            val customTabsIntent = builder.build()
            customTabsIntent.launchUrl(requireActivity(), Uri.parse(url))

        })


        hp_rc.setOnClickListener(View.OnClickListener {

            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/rc-info-hp-endorsement.html"

            val builder = CustomTabsIntent.Builder()
            val customTabsIntent = builder.build()
            customTabsIntent.launchUrl(requireActivity(), Uri.parse(url))

        })


        notification.setOnClickListener(View.OnClickListener {

/*
            var url =  NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/ministry-advisory.html"
            var intent = Intent(activity, InformationalWebView::class.java)
            intent.putExtra("URL", url)
            intent.putExtra("title", txt_notification.text.toString())
            startActivity(intent)
*/
            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/ministry-advisory.html"
            val builder = CustomTabsIntent.Builder()
            val customTabsIntent = builder.build()
            customTabsIntent.launchUrl(requireActivity(), Uri.parse(url))

        })

        allform.setOnClickListener(View.OnClickListener {
            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/dl-info-additional-class.html"

            val builder = CustomTabsIntent.Builder()
            val customTabsIntent = builder.build()
            customTabsIntent.launchUrl(requireActivity(), Uri.parse(url))

        })


        driving_l.setOnClickListener(View.OnClickListener {
            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/dl-info-additional-class.html"


            val builder = CustomTabsIntent.Builder()
            val customTabsIntent = builder.build()
            customTabsIntent.launchUrl(requireActivity(), Uri.parse(url))

        })


        motor_vehicle.setOnClickListener(View.OnClickListener {
            var url =
                NapixCons.getNapixPages() + Contstant.getLanguageCode(activity) + "/dl-info-additional-class.html"
            var intent = Intent(activity, InformationalWebView::class.java)
            intent.putExtra("URL", url)
            startActivity(intent)
        })
    }


    private fun pop_up_msg_loc() {
        val d = Dialog(this.requireActivity())
        d.setContentView(R.layout.location_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val pop_up_allow: TextView = d.findViewById(R.id.pop_up_allow)
        val pop_up_close: TextView = d.findViewById(R.id.pop_up_close)

        pop_up_close.setOnClickListener {
            d.dismiss()
        }

        pop_up_allow.setOnClickListener {
            //  requestLocationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            LocationPermissionHelper.launchPermissionSettings(requireActivity())
            d.dismiss()

        }
        d.show()
    }


    fun redirect_to_Search(value: String, service_type: Int) {
        var value: String = value
        if (service_type == 1) {
            if (value.length < 10) {
                Toast.makeText(
                    activity,
                    langSession.getPrefsData(
                        LanguageConstants.dl_validation,
                        "Please enter minimum 10 & maximum 18 characters.Only hyphen(-), forward slash(/) & space is allowed"
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (value.toString().length >= 10) {
                if (allowOnlyoneHypen(value.trim { it <= ' ' })) {

                    if (!getOccuringChar(
                            value.trim { it <= ' ' })
                    ) {
                        if (value.substring(2, 3).contains("-") || value.substring(2, 3)
                                .contains(" ")
                        ) {
                            val d_number1 = value.replaceFirst("-".toRegex(), "")
                            value = d_number1.replaceFirst(" ".toRegex(), "")
                        } else {
                        }
                        var intent = Intent(activity, SearchDL::class.java)
                        intent.putExtra("DLNumber", value)
                        startActivity(intent)
                    }
                }
            }
        }else if(service_type == 4){
            if(value.length < 10){
                Toast.makeText(activity,"Please enter valid Mobile No.", Toast.LENGTH_SHORT).show()
            }else{
                var intent = Intent(activity, MobSearch::class.java)
                intent.putExtra("MobSearch", value)
                startActivity(intent)
            }
        } else {
            if (value.length == 0 || value.length < 4) {

                Toast.makeText(
                    activity,
                    langSession.getPrefsData(
                        LanguageConstants.label_challan_rc_validation,
                        "Please enter vehicle number.Minimum 4 & maximum 10 characters with no special character"
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (!value.matches("[a-zA-Z0-9]*".toRegex())) {
                // etSearchRC.requestFocus()
                Toast.makeText(
                    activity,
                    langSession.getPrefsData(
                        LanguageConstants.label_challan_rc_validation,
                        "Please enter vehicle number.Minimum 4 & maximum 10 characters with no special character"
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (value.length >= 4) {
                if (!value.matches("^[0-9]*$".toRegex()) && !value.matches("[a-zA-Z]+".toRegex())) {
                    var intent = Intent(activity, SearchRC::class.java)
                    intent.putExtra("RC_Number", value)
                    if (spinner.selectedItemPosition == 2) {
                        intent.putExtra(RC_SERVICE_INTENT, INSURANCE)
                    }

                    if (spinner.selectedItemPosition == 3) {
                        intent.putExtra(RC_SERVICE_INTENT, PUCC)
                    }
                    startActivity(intent)
                } else {
                    Toast.makeText(
                        activity,
                        langSession.getPrefsData(
                            LanguageConstants.label_challan_rc_validation,
                            "Please enter vehicle number.Minimum 4 & maximum 10 characters with no special character"
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }


    private fun allowOnlyoneHypen(str: String): Boolean {
        var nDashes = 0
        for (i in 0 until str.length) {
            if (str.get(i) == '-') nDashes++
        }
        return nDashes <= 4
    }


    fun getOccuringChar(str: String): Boolean {
        val count = IntArray(256)
        val len = str.length
        for (i in 0 until len) count[str[i].code]++
        val ch = CharArray(str.length)
        for (i in 0 until len) {
            ch[i] = str[i]
            var find = 0
            for (j in 0..i) {

                if (str[i] == ch[j]) find++
            }
            if (find > 12) {
                pop_up_msg(
                    activity,
                    "Please enter minimum 10 & maximum 18 characters.Only hyphen(-), forward slash(/) & space is allowed"
                )

                return true
            }
        }
        return false
    }


    fun showingVirtualDl() {

        if (databaseHelper.getDLDetailsList() != null) {
            try {
                recyclerList.visibility = View.VISIBLE
                var dlList: java.util.ArrayList<DLDocument> = databaseHelper.getDLDetailsList()
                recyclerList.layoutManager =
                    LinearLayoutManager(activity, LinearLayoutManager.HORIZONTAL, false)
                adapter_dl = activity?.let { DlExpiryAdapter(it, dlList, this) }
                recyclerList.adapter = adapter_dl
                adapter_dl?.notifyDataSetChanged()
            } catch (error: Exception) {
                error.printStackTrace()
                recyclerList.visibility = View.GONE
            }
        } else {
            recyclerList.visibility = View.GONE
        }
    }

    //cw
    fun setState(it: StateMaster) {

        try {
            if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                spinner_state_cust.visibility = View.VISIBLE
                pDialog.dismiss()
                state_change_title.text = langSession.getPrefsData(
                    LanguageConstants.follwoing_Services_allowed,
                    "Following services are allowed for your current state"
                )
                var state_list = it.states
                Collections.sort(state_list)
                if (!state_list[0].stateCode.equals("0")) {
                    state_list.add(0, State("Select State", "0", false, false, 1))
                    // state_list.add( State(" ", " "))

                    if (state_list.size > 1) {
                        state_list.add(state_list.get(1))

                    }


                }
                val adapter = StateAdapter(activity, state_list as ArrayList<State?>?)
                state_change.adapter = adapter
                var stateCode: String = sessionManager.getStateCode()
                for (counter in 0 until state_list.size) {
                    if (stateCode.equals(state_list[counter].stateCode, ignoreCase = true)) {
                        state_change.setSelection(counter)
                        break
                    }
                }
            } else {
                spinner_state_cust.visibility = View.GONE
                pDialog.dismiss()
                var state_list = ArrayList<State>()
                Collections.sort(state_list)

                state_list.add(0, State("Select State", "0", false, false, 1))

                if (state_list.size > 1) {
                    state_list.add(state_list.get(1))

                }

                val adapter = StateAdapter(activity, state_list as ArrayList<State?>?)
                state_change.adapter = adapter
            }
        } catch (error: Exception) {
            spinner_state_cust.visibility = View.GONE
            pDialog.dismiss()
            error.printStackTrace()
            var state_list = ArrayList<State>()
            state_list.add(0, State("Select State", "0", false, false, 1))
            if (state_list.size > 1) {
                state_list.add(state_list.get(1))
            }
            val adapter = StateAdapter(activity, state_list as ArrayList<State?>?)
            state_change.adapter = adapter
        }

    }

    // for citizen sentinal --->
    //091024
    fun setStateCitizen(it: StateMaster, stateRes: String) {
        Log.d("setStateCitizen", it.toString())
        try {
            if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                pDialog.dismiss()

                var state_list = it.states
                var state_list_final: ArrayList<State> = ArrayList<State>()

                state_list.sort()

                if (state_list[0].stateCode != "0") {
                    state_list.add(0, State("Select State", "0", false, false, 1))
                    if (state_list.size > 1) {
                        state_list.add(state_list[1])
                    }

                    for (item in state_list.indices) {
                        if (state_list[item].isSentinal) {
                            state_list_final.add(state_list[item])
                        }
                    }
                }

                accArrlist = state_list_final
                Log.d("State Lis", state_list_final.size.toString())
                if (state_list_final.size > 0) {
                    state_change_title_citizen.visibility = View.VISIBLE
                    state_change_title_citizen.text = langSession.getPrefsData(
                        LanguageConstants.Citizen_Services,
                        "Citizen Sentinel service are allowed for current states"
                    )

                    val adapter = StateAdapter(activity, state_list_final as ArrayList<State?>?)
                    citizen_spinner.adapter = adapter
                    // sessionManager.saveState(Contstant.getStatecodeByStateName(stateRes))
                    var stateCode: String = sessionManager.getStateCode()
                    locState = Contstant.getStatecodeByStateName(stateRes)

                    /* Update Citizen 2026 Changes*/

                    citProg.visibility = View.VISIBLE
                    mOffenceViewModel.getStatesAccident()

                    if (stateRes.isNullOrBlank()) {
                        citizen_spinner.isEnabled = false
                        reportOffence.visibility = View.VISIBLE
                        if (state_list_final.size > 1) {
                            citizen_spinner.setSelection(1)
                        }
                    }

                    if (locState.isBlank() || locState.equals("NA", true)) {
                        locState = stateCode
                    }
                    Log.e("Track--", locState)
                    for (counter in 0 until state_list_final.size) {
                        if (locState.equals(
                                state_list_final[counter].stateCode,
                                ignoreCase = true
                            )
                        ) {

                            citizen_spinner.setSelection(counter)
                            citizen_spinner.isEnabled = false
                            reportOffence.visibility = View.VISIBLE
                            break
                        }
                    }
                } else {
                    state_change_title_citizen.text = langSession.getPrefsData(
                        LanguageConstants.citizenMessage,
                        "Currently Citizen Sentinel Service is not available"
                    )
                    citizen_linear.visibility = View.GONE
                    citizenSpinnerLinear.visibility = View.GONE
                }
            } else {
                Log.e("Track--ex1", stateRes)

                pDialog.dismiss()
                var state_list = ArrayList<State>()
                state_list.sort()
                state_list.add(0, State("Select State", "0", false, false, 1))
                if (state_list.size > 1) {
                    state_list.add(state_list.get(1))
                }
                val adapter = StateAdapter(activity, state_list as ArrayList<State?>?)
                citizen_spinner.adapter = adapter
            }
        } catch (error: Exception) {
            Log.e("Track--ex11", stateRes)

            spinner_state_cust.visibility = View.GONE
            pDialog.dismiss()
            error.printStackTrace()
            var state_list = ArrayList<State>()
            state_list.add(0, State("Select State", "0", false, false, 1))
            if (state_list.size > 1) {
                state_list.add(state_list.get(1))
            }
            val adapter = StateAdapter(activity, state_list as ArrayList<State?>?)
            citizen_spinner.adapter = adapter

        }


    }


    override fun onUpdateRc(rc: String, position: Int?) {
        try {
            CoroutineScope(Dispatchers.IO).launch {
                updatePosition = position!!
                val docId = databaseHelper.getDocIdByRc(rc)
                activity?.let { mRcViewModel.doAlertRC(rc, it) }
            }
        } catch (e: Exception) {

        }
    }

    override fun onUpdateDL(dl: String, position: Int?) {
        try {
            val dl_data = databaseHelper.dlDetailsList[0].dldetails!!
            val str: String = dl_data.dlobj.dlLicno.trim()
            var docId = databaseHelper.getDocIdByDL(str)
            if (docId.equals("0")) {
                docId = databaseHelper.getDocIdByDL(str.replace("\\s".toRegex(), ""))
            }
            activity?.let {
                mDlViewModel.getDlDetailsServiceV3(
                    dl_data.dlobj.dlLicno.toString().trim(),
                    sutils.changedateformat1(dl_data.bioObj.bioDob.toString().trim()),
                    it
                )
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun languageChange(context: Context, root: View) {

        /* PM RAHAT 2026 Changes */
        txtPmRahat.text = langSession.getPrefsData(
            LanguageConstants.pm_rahat,
            context.getString(R.string.pm_rahat)
        )

        txtTrasnport.text = langSession.getPrefsData(
            LanguageConstants.trans_services,
            context.getString(R.string.trans_services)
        )

        txtTrasnport.text = langSession.getPrefsData(
            LanguageConstants.trans_services,
            context.getString(R.string.trans_services)
        )
        txtCitizen.text =
            langSession.getPrefsData(LanguageConstants.my_docs, context.getString(R.string.my_docs))
        txtServices.text = langSession.getPrefsData(
            LanguageConstants.inf_Serv,
            context.getString(R.string.inf_Serv)
        )

        txtDocs.text = langSession.getPrefsData(
            LanguageConstants.txt_md,
            context.getString(R.string.txt_md)
        )
        txt_citizen.text = langSession.getPrefsData(
            LanguageConstants.LABEL_CITIZEN_SENTINEL,
            context.getString(R.string.citizen_sentinel)
        )
        var label_pull_rc_and_dl = root.findViewById<View>(R.id.label_pull_rc_and_dl) as TextView
        var label_vrc_and_dl = root.findViewById<View>(R.id.label_vrc_and_dl) as TextView
        label_pull_rc_and_dl.text = langSession.getPrefsData(
            LanguageConstants.LABEL_PULL_RC_AND_DL,
            "Please use the facility available in this app to pull your RC/DL from Transport Repository."
        )
        label_vrc_and_dl.text = langSession.getPrefsData(
            LanguageConstants.LABEL_VRC_AND_DL,
            "You can place your Vehicle Registration Certificates and Driving Licence."
        )

        var welcome = root.findViewById<View>(R.id.welcome) as TextView
        var dl_related_service = root.findViewById<View>(R.id.dl_related_service) as TextView
        welcome.text = langSession.getPrefsData(LanguageConstants.welcome, "Welcome")
        vehicle_title.text =
            langSession.getPrefsData(LanguageConstants.LABEL_VEHICLE_RELATED, "Vehicle Services")
        challan_status_tv.text =
            langSession.getPrefsData(LanguageConstants.LABEL_CHALLAN_RELATED, "Challan Services")
        dl_related_service.text = langSession.getPrefsData(
            LanguageConstants.LABEL_DRIVING_LICENCE_RELATED,
            "Driving Licence Services"
        )
    }

    fun showImageSlider() {
        try {
            /*    var bannerName:ArrayList<Int> = ArrayList()
                bannerName.clear()
                bannerName.add(R.drawable.b)
                bannerName.add(R.drawable.b1)
                bannerName.add(R.drawable.b2)
                bannerName.add(R.drawable.b3)
                bannerName.add(R.drawable.b4)
                bannerName.add(R.drawable.b5)
    */
            val slideModels = listOf(
                SlideModel(R.drawable.b),
                SlideModel(R.drawable.b1),
                SlideModel(R.drawable.b2),
                SlideModel(R.drawable.b3),
                SlideModel(R.drawable.b4),
                SlideModel(R.drawable.b5)
            )

            sliderView.setImageList(slideModels)
            /*  var sliderAdapter = SliderAdapter(requireActivity(),bannerName,this,this)
              sliderView.setSliderAdapter(sliderAdapter)
              sliderView.setIndicatorAnimation (IndicatorAnimationType.WORM)
              sliderView.setSliderTransformAnimation (SliderAnimations.SIMPLETRANSFORMATION)
              sliderView.startAutoCycle()
  */
        } catch (e: Exception) {
            sliderView.visibility = View.GONE
        }

    }

    override fun onBannerClick(bannerName: String) {
        if (bannerName.equals("Bannner 4", true)) {
            //vahan
            pDialog.show()
            var sessionManager = UserSessionManager(context)
            mESViewModel.getEnableServiceVahanBanner(sessionManager.getStateCode())
        }
        if (bannerName.equals("Bannner 5", true)) {
            // sarthai
            pDialog.show()
            var sessionManager = UserSessionManager(context)
            mESViewModel.getSathiServiceBanner(sessionManager.getStateCode())
        }
        if (bannerName.equals("Bannner 6", true)) {
            isalert = false
            if (activity?.let { CheckConnection.checkForInternet(it) } == true) {
                nodocument.visibility = View.GONE
                llDashboardDl.visibility = View.GONE
                virtual_dl_textview.visibility = View.GONE
                virtual_rc_textview.visibility = View.GONE
                rec_rc_recycler.visibility = View.GONE
                home_alert_layout.visibility = View.GONE
                accident_layout.visibility = View.GONE
                info_layout.visibility = View.GONE

                llTransportServices.setBackgroundResource(R.drawable.corner_rectangle_bg_17)
                llMyDocs.setBackgroundResource(R.color.white)
                llCitizen.setBackgroundResource(R.color.white)
                llInformation.setBackgroundResource(R.color.white)
                ll_citizen_sentinel.setBackgroundResource(R.color.white)

                txtTrasnport.setTextColor(Color.parseColor("#FFFFFF"))
                txtDocs.setTextColor(Color.parseColor("#000000"))
                txtCitizen.setTextColor(Color.parseColor("#000000"))
                txtServices.setTextColor(Color.parseColor("#000000"))
                txt_citizen.setTextColor(Color.parseColor("#000000"))

                imgCitizen.setImageResource(R.drawable.dms_docs)
                imgTrasnport.setImageResource(R.drawable.ic_transport_selected)
                imgServices.setImageResource(R.drawable.ic_informational_services)
                imgServices.colorFilter = null // White Tint
                imgCitizen.colorFilter = null
                citizen_image.colorFilter = null

                layout_options.visibility = View.VISIBLE
                txt_process.visibility = View.GONE
                vehicle_title.visibility = View.GONE

                var stateMas = PaggingSession(activity)
                var state = stateMas.getStateMaster()

                if (state.equals("0")) {
                    Log.e("State", "1")
                    pDialog.show()
                    viewModel.getStateMaster()
                } else {
                    try {
                        Log.e("State", "2")
                        val gson = Gson()
                        val mStateMaster: StateMaster = gson.fromJson(
                            state.toString(),
                            StateMaster::class.java
                        )
                        setState(mStateMaster)
                    } catch (e: Exception) {

                    }
                }
            } else {
                Toast.makeText(
                    activity,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            }

        }
    }

    private fun getAddressFromLocation(lat: Double, lang: Double): String {
        if (lat != null || lang != null) {
            val geocoder = Geocoder(requireActivity(), Locale.getDefault())
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                // New API (since Android 13 / API 33)
                geocoder.getFromLocation(lat, lang, 1, object : Geocoder.GeocodeListener {
                    override fun onGeocode(addresses: List<Address>) {
                        if (addresses.isNotEmpty()) {
                            val address = addresses[0]
                            stat_Name = address.adminArea
                            // Log.e("Location -- ", "State Name: $stat_Name")
                        }
                    }

                    override fun onError(errorMessage: String?) {
                        Log.e("Geocode Error", "Failed to get location: $errorMessage")
                    }
                })
            } else {
                // Old API for compatibility with older versions
                try {
                    val addresses: List<Address>? = geocoder.getFromLocation(lat, lang, 1)
                    if (!addresses.isNullOrEmpty()) {
                        stat_Name = addresses[0].adminArea
                        Log.e("Location -- ", "State Name: $stat_Name")
                    }
                } catch (e: Exception) {
                    Log.e("Geocode Error", "Error occurred: ${e.message}")
                }
            }
        }
        return stat_Name
    }

    fun loadCitizenSentinel(stateRes: String) {
        if (sliderView != null) {
            sliderView.stopSliding()
        }
        llDashboardDl.visibility = View.GONE
        virtual_dl_textview.visibility = View.GONE
        virtual_rc_textview.visibility = View.GONE
        rec_rc_recycler.visibility = View.GONE
        nodocument.visibility = View.GONE
        home_alert_layout.visibility = View.GONE
        accident_layout.visibility = View.VISIBLE
        info_layout.visibility = View.GONE
        txt_process.visibility = View.GONE

        /* PM RAHAT 2026 Changes */
        pmRahatScreen.visibility = View.GONE
        llRahat.setBackgroundResource(R.color.white)
        rahatImage.setImageResource(R.drawable.pm_rahat)
        txtPmRahat.setTextColor(Color.BLACK)

        llTransportServices.setBackgroundResource(R.color.white)
        llMyDocs.setBackgroundResource(R.color.white)
        llCitizen.setBackgroundResource(R.color.white)
        llInformation.setBackgroundResource(R.color.white)
        ll_citizen_sentinel.setBackgroundResource(R.drawable.corner_rectangle_bg_17)

        citizen_image.setColorFilter(
            Color.argb(
                255,
                255,
                255,
                255
            )
        ) // White Tint
        txtTrasnport.setTextColor(Color.parseColor("#000000"))
        txtDocs.setTextColor(Color.parseColor("#000000"))
        txtCitizen.setTextColor(Color.parseColor("#000000"))
        txtServices.setTextColor(Color.parseColor("#000000"))
        txt_citizen.setTextColor(Color.parseColor("#FFFFFF"))
        imgCitizen.colorFilter = null
        imgServices.colorFilter = null

        imgCitizen.setImageResource(R.drawable.dms_docs)
        imgTrasnport.setImageResource(R.drawable.drive)
        layout_options.visibility = View.GONE

        var stateMas = PaggingSession(activity)
        var state = stateMas.getStateMaster()

        if (state == "0") {
            state_change_title_citizen.visibility = View.INVISIBLE
            citizen_spinner.visibility = View.INVISIBLE
        } else {
            try {
                val gson = Gson()
                val mStateMaster: StateMaster = gson.fromJson(
                    state.toString(),
                    StateMaster::class.java
                )
                setStateCitizen(mStateMaster, stateRes)
            } catch (e: Exception) {

            }
        }
    }

    private fun isLocationAllowed(): Boolean {
        val result: Int = androidx.core.content.ContextCompat.checkSelfPermission(
            this.requireActivity(),
            Manifest.permission.ACCESS_FINE_LOCATION
        )
        return result == PackageManager.PERMISSION_GRANTED
    }

    private fun pop_up_msg_Inform(message: String?) {
        val d = activity?.let { Dialog(it) }
        d?.setContentView(R.layout.informlocation)
        d?.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)!!
        val ok_button: TextView = d.findViewById(R.id.accept)!!
        val deny: TextView = d.findViewById(R.id.deny)!!

        // txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            // locationPermission()
        }

        deny.setOnClickListener {
            d.dismiss()
            // locationPermission()
        }
        d.show()
    }


    // check the location launcher
    private val locationSettingsLauncher =
        registerForActivityResult(ActivityResultContracts.StartIntentSenderForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                locationHelper.startLocationUpdates { latitude, longitude ->
                    var stateResult = getAddressFromLocation(latitude, longitude)
                    loadCitizenSentinel(stateResult)
                }
            } else {
                buildAlertMessageNoGps()
                Log.e("UserEn", "user  not enable the location")
            }
        }

    fun checkLocationSettings() {
        val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 1000L)
            .setWaitForAccurateLocation(true)
            .build()

        // Create the LocationSettingsRequest using the location request
        val builder = LocationSettingsRequest.Builder()
            .addLocationRequest(locationRequest)

        // Get the SettingsClient from Google Play Services
        val settingsClient: SettingsClient = LocationServices.getSettingsClient(requireActivity())
        val task = settingsClient.checkLocationSettings(builder.build())

        task.addOnSuccessListener {
            // Location settings are satisfied, you can now start requesting location updates

            if (isAdded) {
                locationHelper.startLocationUpdates { latitude, longitude ->
                    var stateResult = getAddressFromLocation(latitude, longitude)
                    loadCitizenSentinel(stateResult)
                }
            }
        }

        task.addOnFailureListener { exception ->
            if (exception is ResolvableApiException) {
                try {
                    // Show the dialog using the Activity Result API
                    val intentSenderRequest =
                        IntentSenderRequest.Builder(exception.resolution).build()
                    locationSettingsLauncher.launch(intentSenderRequest)
                } catch (sendEx: IntentSender.SendIntentException) {
                    // Handle the error
                }
            }
        }
    }

    private fun buildAlertMessageNoGps() {
        val d = Dialog(requireActivity())
        d.setContentView(R.layout.enable_gps_location)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val pop_up_allow: TextView = d.findViewById(R.id.pop_up_allow)
        val pop_up_close: TextView = d.findViewById(R.id.pop_up_close)

        pop_up_close.setOnClickListener {
            d.dismiss()
        }

        pop_up_allow.setOnClickListener {
            d.dismiss()
            checkLocationSettings()
        }
        d.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        locationHelper.stopLocationUpdates()
        sliderView.stopSliding()
    }

    override fun onStop() {
        super.onStop()
        sliderView.stopSliding()  // Stop auto-cycle when not visible
    }

    fun checkSettings() {

        if (!isAdded) return

        val context = context ?: return

        val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 1000L)
            .setWaitForAccurateLocation(true)
            .build()

        val builder = LocationSettingsRequest.Builder().addLocationRequest(locationRequest)
        val settingsClient = LocationServices.getSettingsClient(context)
        val task = settingsClient.checkLocationSettings(builder.build())

        task.addOnSuccessListener {

            if (!isAdded) return@addOnSuccessListener

            locationHelper.startLocationUpdates { latitude, longitude ->
                if (!isAdded) return@startLocationUpdates
                stateResult = getAddressFromLocation(latitude, longitude)

                if (!stateResult.isNullOrBlank()) {

                    if (!isAdded) return@startLocationUpdates
                    showProgress()
                    mOffenceViewModel.getStatesAccident()
                }
            }
        }

        task.addOnFailureListener { exception ->

            if (exception is ResolvableApiException) {
                try {
                    val intentSenderRequest =
                        IntentSenderRequest.Builder(exception.resolution).build()

                    lancherRahat.launch(intentSenderRequest)

                } catch (_: IntentSender.SendIntentException) {
                }
            }
        }
    }

    private fun showProgress() {
        if (!isAdded) return

        val context = context ?: return

        progressDialog = Dialog(context)
        progressDialog?.setContentView(R.layout.progress_dialog_layout)
        progressDialog?.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        progressDialog?.setCancelable(false)

        if (!(progressDialog?.isShowing == true)) {
            progressDialog?.show()
        }
    }

    private fun hideProgress() {
        if (progressDialog?.isShowing == true) {
            progressDialog?.dismiss()
        }
        progressDialog = null
    }

    private fun generateRequest(): NewUserIdRequest {
        Log.d("keyAfterLogin==", Contstant.keySet)

        val mm = UserSessionManager(requireContext())
        return NewUserIdRequest(
            citizenLogin = CitizenLogin(
                ctzRecordId = mm.getID().toInt(), ctzMobile = mm.getMobileNo()
            ), recordId = mm.getID().toInt(), mid = mm.getMobileNo(), cgid = Contstant.keySet
        )
    }
}