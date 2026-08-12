package com.nic.mparivahan.Citizen.Activities

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.app.Dialog
import android.app.TimePickerDialog
import android.content.ClipData
import android.content.ContentResolver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Rect
import android.graphics.drawable.ColorDrawable
import android.location.Address
import android.location.Geocoder
import android.location.LocationManager
import android.media.ExifInterface
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Looper
import android.provider.MediaStore
import android.provider.OpenableColumns
import android.provider.Settings
import android.text.Editable
import android.text.TextWatcher
import android.util.Base64
import android.util.Log
import android.view.MotionEvent
import android.view.View
import android.view.ViewTreeObserver.OnGlobalLayoutListener
import android.view.WindowManager
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.webkit.MimeTypeMap
import android.widget.AdapterView
import android.widget.TextView
import android.widget.TextView.OnEditorActionListener
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.core.app.ActivityCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.abedelazizshe.lightcompressorlibrary.CompressionListener
import com.abedelazizshe.lightcompressorlibrary.VideoCompressor
import com.abedelazizshe.lightcompressorlibrary.VideoQuality
import com.abedelazizshe.lightcompressorlibrary.config.Configuration
import com.abedelazizshe.lightcompressorlibrary.config.SaveLocation
import com.abedelazizshe.lightcompressorlibrary.config.SharedStorageConfiguration
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.nic.mparivahan.Account.Model.State
import com.nic.mparivahan.Account.Model.StateMaster
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Citizen.Adapters.CitizenStateAdapter
import com.nic.mparivahan.Citizen.Adapters.OffenceAdapter
import com.nic.mparivahan.Citizen.Interfaces.ItmsDistictMaster
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Interfaces.ReverseGeoCoding
import com.nic.mparivahan.Citizen.Models.DataX
import com.nic.mparivahan.Citizen.Models.MparOffence
import com.nic.mparivahan.Citizen.Models.Name
import com.nic.mparivahan.Citizen.Models.ReverseModle
import com.nic.mparivahan.Citizen.Repository.ItmsStateMasterRep
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.Utility.OffenceUtilFields
import com.nic.mparivahan.Citizen.ViewModel.ItmsMasterViewModel
import com.nic.mparivahan.Citizen.ViewModel.ItmsViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.TrafficReportVioClass
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.PaggingSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.Welcome.NapixService
import com.nic.mparivahan.Welcome.Repository.NapixRepoitory
import com.nic.mparivahan.Welcome.ViewModel.NapixViewModel
import com.nic.mparivahan.Welcome.ViewModel.NapixViewModelFactory
import com.nic.mparivahan.databinding.ActivityReportTrafficBinding
import com.nic.mparivahan.dlservices.utilities.CheckPermission
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.utilities.bitmap
import com.nic.mparivahan.dlservices.utilities.checkCameraPermission
import id.zelory.compressor.Compressor
import id.zelory.compressor.constraint.format
import id.zelory.compressor.constraint.quality
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Response
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream
import java.text.DecimalFormat
import java.text.SimpleDateFormat
import java.util.*


class TrafficReportVioActivity : AppCompatActivity() {
    private lateinit var binding: ActivityReportTrafficBinding
    lateinit var mOffenceViewModel: OffenceViewModel
    lateinit var mOffenceInterface: OffenceInterface
    lateinit var sessionManager: UserSessionManager
    lateinit var myLocation: String
    lateinit var evLocation: TextView
    lateinit var evTime: TextView
    lateinit var mContext: Context
    var offencesList: ArrayList<MparOffence> = ArrayList<MparOffence>()
    var mSelectedValue: Int = 0
    var offenceId: Int = 0
    lateinit var stateList: ArrayList<Name>
    lateinit var stateValue: String
    var imgType: String = ""
    var imgvideType: String = "0"
    var imgvideTypeSect: String = "0"
    var uploadedImgPath: String = ""
    var imageFileName: String = ""
    var uploadedVideoPath: String = ""
    var videoFileName: String = ""
    var rcVerified: Boolean = false
    lateinit var session: LanguageKeySession
    var stat_Name = "NA"
    var videoType = ""
    private val uris = mutableListOf<Uri>()
    var addressNameFor: String = ""
    lateinit var vahanViewModle: VahanProViewModle
    lateinit var vahanService: VahanProService
    var isServiceenable: Boolean = false
    var d: Dialog? = null
    var distId: String = "0"
    var distName: String = "NA"
    var disBoolean: Boolean = true
    lateinit var napixViewModel: NapixViewModel
    private val napixService = NapixService.getInstance()
    var itmsMasterViewModel: ItmsMasterViewModel? = null
    var itmeService: ItmsDistictMaster? = null
    var startEvent = true
    var imageUri: Uri? = null
    var videoUri: Uri? = null
    private lateinit var bottomSheetBehavior: BottomSheetBehavior<CoordinatorLayout>
    private lateinit var bottomSheetBehaviorvideo: BottomSheetBehavior<CoordinatorLayout>
    var contentURI: Uri? = null
    var lagG: Double = 0.0
    var latG: Double = 0.0

    companion object {
        private const val PERMISSION_CODE_IMAGE = 10001
        private const val PERMISSION_CODE_VIDEO = 10003
    }

    private val textWatcher: TextWatcher = object : TextWatcher {
        override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
            // get the content of both the edit text
            isServiceenable = false
        }

        override fun afterTextChanged(s: Editable) {}
    }
    private lateinit var fusedLocationProviderClient: FusedLocationProviderClient
    private var locationCallback: LocationCallback? = null


    fun locationSetUp() {
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this)
        locationCallback = object : LocationCallback() {
            override fun onLocationResult(locationResult: LocationResult) {
                super.onLocationResult(locationResult)
                if (locationResult.locations.isNotEmpty()) {
                    for (location in locationResult.locations) {
                        getLocation(location.latitude, location.longitude)
                    }
                } else {
                    Log.d("LocationUpdate", "No location available")
                }
            }
        }
    }


    @SuppressLint("SimpleDateFormat")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReportTrafficBinding.inflate(layoutInflater)
        setContentView(binding.root)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        bottomSheetBehavior = BottomSheetBehavior.from(binding.bsheet.bottom)
        bottomSheetBehaviorvideo = BottomSheetBehavior.from(binding.bsheetvideo.bottomvideo)


/*
        bottomSheetBehavior.isHideable = true
        bottomSheetBehavior.state = BottomSheetBehavior.STATE_HIDDEN
        bottomSheetBehaviorvideo.isHideable = true
        bottomSheetBehaviorvideo.state = BottomSheetBehavior.STATE_HIDDEN
*/

        // event for bottom sheet diloge -->
        bottomSheetBehavior.addBottomSheetCallback(object :
            BottomSheetBehavior.BottomSheetCallback() {
            override fun onStateChanged(bottomSheet: View, newState: Int) {
                when (newState) {
                    BottomSheetBehavior.STATE_EXPANDED -> {
                        // Handle state change when expanded
                        binding.evVehicleNo.isEnabled = false
                        binding.appOption.isEnabled = false
                        binding.evLocation.isEnabled = false
                        binding.editTextTextPersonName11.isEnabled = false
                    }

                    BottomSheetBehavior.STATE_COLLAPSED -> {
                        // Handle state change when collapsed
                        binding.evVehicleNo.isEnabled = true
                        binding.appOption.isEnabled = true
                        binding.evLocation.isEnabled = true
                        binding.editTextTextPersonName11.isEnabled = true
                    }

                    BottomSheetBehavior.STATE_HIDDEN -> {
                        // Handle state change when hidden
                    }
                }
            }

            override fun onSlide(bottomSheet: View, slideOffset: Float) {
                // Handle the sliding of the bottom sheet (optional)
            }
        })

        bottomSheetBehaviorvideo.addBottomSheetCallback(object :
            BottomSheetBehavior.BottomSheetCallback() {
            override fun onStateChanged(bottomSheet: View, newState: Int) {
                when (newState) {
                    BottomSheetBehavior.STATE_EXPANDED -> {
                        // Handle state change when expanded
                        binding.evVehicleNo.isEnabled = false
                        binding.appOption.isEnabled = false
                        binding.evLocation.isEnabled = false
                        binding.editTextTextPersonName11.isEnabled = false
                    }

                    BottomSheetBehavior.STATE_COLLAPSED -> {
                        // Handle state change when collapsed
                        binding.evVehicleNo.isEnabled = true
                        binding.appOption.isEnabled = true
                        binding.evLocation.isEnabled = true
                        binding.editTextTextPersonName11.isEnabled = true
                    }

                    BottomSheetBehavior.STATE_HIDDEN -> {
                        // Handle state change when hidden
                    }
                }
            }

            override fun onSlide(bottomSheet: View, slideOffset: Float) {
                // Handle the sliding of the bottom sheet (optional)
            }
        })

// bottom sheet events -->
        binding.bsheet.cancle.setOnClickListener(View.OnClickListener {
            bottomSheetBehavior.state = BottomSheetBehavior.STATE_COLLAPSED
        })

        binding.bsheetvideo.canclevideo.setOnClickListener(View.OnClickListener {
            bottomSheetBehaviorvideo.state = BottomSheetBehavior.STATE_COLLAPSED
        })

        binding.bsheet.view.setOnClickListener(View.OnClickListener {
            bottomSheetBehavior.state = BottomSheetBehavior.STATE_COLLAPSED
            if (uploadedImgPath.isNotEmpty()) {
                val imageBt = bitmap(uploadedImgPath)
                if (imageBt != null) {
                    OffenceUtilFields.showImageDiloge(this, imageBt)
                }
            }
        })

        binding.bsheetvideo.viewvideo.setOnClickListener(View.OnClickListener {
            bottomSheetBehaviorvideo.state = BottomSheetBehavior.STATE_COLLAPSED
            if (contentURI != null) {
                OffenceUtilFields.showVideoDiloge(this, contentURI!!)
            }
        })

        binding.bsheetvideo.modifyvideo.setOnClickListener(View.OnClickListener {
            bottomSheetBehaviorvideo.state = BottomSheetBehavior.STATE_COLLAPSED
            takeVideoFromCamera()
        })

        binding.bsheet.modify.setOnClickListener(View.OnClickListener {
            bottomSheetBehavior.state = BottomSheetBehavior.STATE_COLLAPSED
            takePhotoFromCamera()
        })

        try {
            vahanService = VahanProService.getInstance(this)
            vahanViewModle =
                ViewModelProvider(this, VahanProViewFactory(VahanProRespository(vahanService))).get(
                    VahanProViewModle::class.java
                )
            napixViewModel =
                ViewModelProvider(this, NapixViewModelFactory(NapixRepoitory(napixService))).get(
                    NapixViewModel::class.java
                )
            itmeService = ItmsDistictMaster.getInstance(this)
            itmsMasterViewModel =
                ViewModelProvider(this, ItmsViewModeFactory(ItmsStateMasterRep(itmeService!!))).get(
                    ItmsMasterViewModel::class.java
                )

            var offencesList = ArrayList<MparOffence>()
            offencesList.add(0, MparOffence("Select Violation", 0, 0, "0"))
            val adapter = OffenceAdapter(this, offencesList as ArrayList<MparOffence?>?)
            binding.appOption.adapter = adapter

            locationSetUp()
            setLocationListener()

        } catch (e: Exception) {

        }
        d = Dialog(this)
        binding.editTextTextPersonName11.addTextChangedListener(textWatcher);
        session = LanguageKeySession(this@TrafficReportVioActivity)
        TrafficReportVioClass(this@TrafficReportVioActivity, binding)
        binding.headerAccReport.serviceLabel.text = session.getPrefsData(
            LanguageConstants.report_traffic_violation,
            "Report Traffic Violation"
        )
        binding.headerAccReport.mvvmBack.setOnClickListener {
            finish()
        }

        mContext = this@TrafficReportVioActivity
        sessionManager = UserSessionManager(this)
        mOffenceInterface = OffenceInterface.getInstance(this@TrafficReportVioActivity)
        evLocation = findViewById(R.id.ev_location)
        evTime = findViewById(R.id.ev_time_picker)

        binding.llCompHistory.setOnClickListener {
            val intent = Intent(this, TrafficHistoryActivity::class.java)
            startActivity(intent)
            finish()
            //overridePendingTransition(R.anim.move_right_out_activity, R.anim.move_left_in_activity)
        }

        binding.llDashboard.setOnClickListener {
            val intent = Intent(this, TrafficDashboardActivity::class.java)
            startActivity(intent)
            finish()
            //overridePendingTransition(R.anim.move_right_out_activity, R.anim.move_left_in_activity)
        }
        binding.evCalenderPicker.text =
            SimpleDateFormat("dd-MM-yyyy").format(System.currentTimeMillis())
        evTime.text = SimpleDateFormat("HH:mm").format(System.currentTimeMillis())
        getTime(evTime, mContext)
        mOffenceViewModel = ViewModelProvider(
            this,
            OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        ).get(OffenceViewModel::class.java)

        binding.trafficProgress.visibility = View.VISIBLE
        mOffenceViewModel.offences.observe(this) {
            try {
                binding.trafficProgress.visibility = View.GONE
                if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                    offencesList = it.mparOffenceList
                    offencesList.add(0, MparOffence("Select Violation", 0, 0, "0"))
                    val adapter = OffenceAdapter(this, offencesList as ArrayList<MparOffence?>?)
                    binding.appOption.adapter = adapter
                    //  binding.appOption.isEnabled = false
                } else {
                    binding.complainReg.alpha = .5f
                    binding.complainReg.isEnabled = false
                    binding.evVehicleNo.isEnabled = false
                    popUpForRedirectDashBoard(
                        session.getPrefsData(
                            LanguageConstants.trafficRep_availMsg,
                            "Report traffic violation service is not available in "
                        ) + " " + stat_Name + " " + session.getPrefsData(
                            LanguageConstants.VAHAN_STATE,
                            "State"
                        )
                    )
                }

            } catch (e: Exception) {
                pop_up_msg("Vahan service is unavailable.")
            }
        }
        mOffenceViewModel.offencesError.observe(this) {
            pop_up_msg("Vahan service is unavailable.")
        }
        binding.appOption.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                adapterView: AdapterView<*>?,
                view: View?,
                i: Int,
                l: Long
            ) {
                // (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                try {
                    mSelectedValue = i
                    if (offencesList.size > 0 && binding.appOption.selectedItemPosition > 0) {
                        var offences = binding.appOption.selectedItem as MparOffence
                        offenceId = offences.offenceChallanId
                    }
                } catch (e: Exception) {

                }
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }

        binding.spnState.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                var stateName = binding.spnState.selectedItem as Name
                stateValue = if (stateName.name.equals("Select State", ignoreCase = true)) {
                    "Select State"
                } else {
                    stateName.stateCode
                }
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }

/*
        binding.complainReg.setOnClickListener {
            try {
                if (binding.evVehicleNo.text!!.isEmpty() || binding.evVehicleNo.text!!.length <= 4) {
                    binding.evVehicleNo.requestFocus()
                    pop_up_msg(
                        session.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_RC_VALIDATION,
                            "Please enter vehicle number.Minimum 4 & maximum 10 characters with no special character"
                        )
                    )
                } else if (mSelectedValue == 0) {
                    if (offencesList.size > 1) {
                        pop_up_msg("Please select violation type")
                    } else {
                        pop_up_msg(
                            session.getPrefsData(
                                LanguageConstants.trafficRep_availMsg,
                                "Report traffic violation service is not available in "
                            ) + " " + stat_Name + " " + session.getPrefsData(
                                LanguageConstants.VAHAN_STATE,
                                "State"
                            )
                        )
                    }
                } else if (!binding.evVehicleNo.text.toString().matches("[a-zA-Z0-9]*".toRegex())) {
                    binding.evVehicleNo.requestFocus()
                    pop_up_msg(
                        session.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_RC_VALIDATION,
                            "Please enter vehicle number.Minimum 4 & maximum 10 characters with no special character"
                        )
                    )
                } else if (evLocation.text.isEmpty()) {
                    evLocation.requestFocus()
                    buildAlertMessageNoGps()
                } else if (binding.editTextTextPersonName11.text.isEmpty()) {
                    pop_up_msg(
                        session.getPrefsData(
                            LanguageConstants.enter_comments,
                            "Please enter comments"
                        )
                    )
                } else if (DashUtils.is_Null(imageFileName) && checkStateConditon(stat_Name)) {
                    pop_up_msg(
                        session.getPrefsData(
                            LanguageConstants.ImageAttach,
                            "Please attach an Image"
                        )
                    )
                } else if (DashUtils.is_Null(videoFileName) && checkStateConForVideo(stat_Name)) {
                    pop_up_msg(
                        session.getPrefsData(
                            LanguageConstants.VideoAttach,
                            "Please attach a Video"
                        )
                    )
                } else if (!disBoolean) {
                    var message: String =
                        "Report traffic violation service is not available in $distName District"
                    popUpForRedirectDashBoard(message)
                } else {
                    if (getEnableStatelist(this).contains(stat_Name.uppercase().trim())) {
                        binding.complainReg.isEnabled = false
                        binding.complainReg.alpha = 0.5f
                        val mId = Settings.Secure.getString(
                            mContext.contentResolver,
                            Settings.Secure.ANDROID_ID
                        )
                        binding.trafficProgress.visibility = View.VISIBLE
                        mOffenceViewModel.verifyVehicleNo(
                            binding.evVehicleNo.text.toString(), sessionManager.getID().toLong(),
                            sessionManager.getMobileNo(), mId, sessionManager.getCitizenToken()
                        )
                    } else {
                        pop_up_msg(
                            session.getPrefsData(
                                LanguageConstants.trafficRep_availMsg,
                                "Report traffic violation service is not available in "
                            ) + " " + stat_Name
                        )
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
*/

        binding.complainReg.setOnClickListener {
            try {
                 if (stat_Name.equals("Uttarakhand", true)) {
                    if ((DashUtils.is_Null(imageFileName) && checkStateConditon(stat_Name)) &&
                        (DashUtils.is_Null(videoFileName) && checkStateConForVideo(stat_Name))
                    ) {
                        pop_up_msg("Please attach either an Image or a Video")
                        return@setOnClickListener
                    }
                }
                else {
                    if (DashUtils.is_Null(imageFileName) && checkStateConditon(stat_Name)) {
                        pop_up_msg(
                            session.getPrefsData(
                                LanguageConstants.ImageAttach,
                                "Please attach an Image"
                            )
                        )
                        return@setOnClickListener
                    } else if (DashUtils.is_Null(videoFileName) && checkStateConForVideo(stat_Name)) {
                        pop_up_msg(
                            session.getPrefsData(
                                LanguageConstants.VideoAttach,
                                "Please attach a Video"
                            )
                        )
                        return@setOnClickListener
                    }
                }

                if (binding.evVehicleNo.text!!.isEmpty() || binding.evVehicleNo.text!!.length <= 4) {
                    binding.evVehicleNo.requestFocus()
                    pop_up_msg(
                        session.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_RC_VALIDATION,
                            "Please enter vehicle number.Minimum 4 & maximum 10 characters with no special character"
                        )
                    )
                } else if (mSelectedValue == 0) {
                    if (offencesList.size > 1) {
                        pop_up_msg("Please select violation type")
                    } else {
                        pop_up_msg(
                            session.getPrefsData(
                                LanguageConstants.trafficRep_availMsg,
                                "Report traffic violation service is not available in "
                            ) + " " + stat_Name + " " + session.getPrefsData(
                                LanguageConstants.VAHAN_STATE,
                                "State"
                            )
                        )
                    }
                } else if (!binding.evVehicleNo.text.toString().matches("[a-zA-Z0-9]*".toRegex())) {
                    binding.evVehicleNo.requestFocus()
                    pop_up_msg(
                        session.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_RC_VALIDATION,
                            "Please enter vehicle number.Minimum 4 & maximum 10 characters with no special character"
                        )
                    )
                } else if (evLocation.text.isEmpty()) {
                    evLocation.requestFocus()
                    buildAlertMessageNoGps()
                } else if (binding.editTextTextPersonName11.text.isEmpty()) {
                    pop_up_msg(
                        session.getPrefsData(
                            LanguageConstants.enter_comments,
                            "Please enter comments"
                        )
                    )
                } else if (!disBoolean) {
                    var message: String =
                        "Report traffic violation service is not available in $distName District"
                    popUpForRedirectDashBoard(message)
                } else {
                    if (getEnableStatelist(this).contains(stat_Name.uppercase().trim())) {
                        binding.complainReg.isEnabled = false
                        binding.complainReg.alpha = 0.5f
                        val mId = Settings.Secure.getString(
                            mContext.contentResolver,
                            Settings.Secure.ANDROID_ID
                        )
                        binding.trafficProgress.visibility = View.VISIBLE
                        mOffenceViewModel.verifyVehicleNo(
                            binding.evVehicleNo.text.toString(), sessionManager.getID().toLong(),
                            sessionManager.getMobileNo(), mId, sessionManager.getCitizenToken()
                        )
                    } else {
                        pop_up_msg(
                            session.getPrefsData(
                                LanguageConstants.trafficRep_availMsg,
                                "Report traffic violation service is not available in "
                            ) + " " + stat_Name
                        )
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        mOffenceViewModel.mSubmitOffenceReport.observe(this) {
            Log.d("response", it.toString())
            try {
                if (it.statusCode == "TRV001") {
                    binding.complainReg.isEnabled = true
                    binding.complainReg.alpha = 1f
                    binding.trafficProgress.visibility = View.GONE
                    clearSelectedVideo()
                    clearSelectedImg()
                    binding.appOption.setSelection(0)
                    pop_up_submitted("Your complaint has been registered successfully")
                } else {
                    binding.trafficProgress.visibility = View.GONE
                    binding.complainReg.isEnabled = true
                    binding.complainReg.alpha = 1f
                    pop_up_msg(it.statusDesc)
                }
            } catch (e: Exception) {
                binding.trafficProgress.visibility = View.GONE
                binding.complainReg.isEnabled = true
                binding.complainReg.alpha = 1f
                pop_up_msg("Something went wrong, Please try after some time!")
            }
        }

        mOffenceViewModel.errorMessage.observe(this)
        {
            binding.complainReg.isEnabled = true
            binding.complainReg.alpha = 1f
            binding.trafficProgress.visibility = View.GONE
            pop_up_msg("Service temporarily unavailable, Please try again later.")
        }
        if (getEnableStatelist(this).size > 0) {

        } else {

        }
        mOffenceViewModel.getStates("1")
        mOffenceViewModel.getStates.observe(this) {
            try {
                binding.trafficProgress.visibility = View.GONE
                if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                    stateList = it.states
                    stateList.add(
                        0,
                        Name(this.resources.getString(R.string.select_state), "0", false)
                    )
                    var stateArrayList: ArrayList<Name> = filterList(this, stateList)
                    val stateAdapter =
                        CitizenStateAdapter(this, stateArrayList as ArrayList<Name?>?)
                    binding.spnState.adapter = stateAdapter
                    binding.spnState.setSelection(getPositionofSpinner(stat_Name, stateArrayList))
                    binding.spnState.isEnabled = false
                } else {
                    binding.trafficProgress.visibility = View.GONE
                }
            } catch (error: Exception) {
                binding.trafficProgress.visibility = View.GONE
                error.printStackTrace()
            }

        }

        mOffenceViewModel.errorStates.observe(this) {
            binding.trafficProgress.visibility = View.GONE
        }

        binding.videoLinear.setOnClickListener {
            imgvideTypeSect = "2"
            bottomSheetBehavior.state = BottomSheetBehavior.STATE_COLLAPSED
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
                if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
                    val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                    requestPermissions(permissions, PERMISSION_CODE_VIDEO)
                } else {
                    if (uploadedVideoPath.isBlank()) {
                        takeVideoFromCamera()
                    } else {
                        if (bottomSheetBehaviorvideo.state == BottomSheetBehavior.STATE_EXPANDED)
                            bottomSheetBehaviorvideo.state = BottomSheetBehavior.STATE_COLLAPSED
                        else
                            bottomSheetBehaviorvideo.state = BottomSheetBehavior.STATE_EXPANDED
                    }
                }
            } else {
                if (uploadedVideoPath.isBlank()) {
                    takeVideoFromCamera()
                } else {
                    if (bottomSheetBehaviorvideo.state == BottomSheetBehavior.STATE_EXPANDED)
                        bottomSheetBehaviorvideo.state = BottomSheetBehavior.STATE_COLLAPSED
                    else
                        bottomSheetBehaviorvideo.state = BottomSheetBehavior.STATE_EXPANDED
                }
            }
        }

        binding.ibVideoPicker.setOnClickListener {
            imgvideTypeSect = "2"
            bottomSheetBehavior.state = BottomSheetBehavior.STATE_COLLAPSED
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
                if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
                    val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                    requestPermissions(permissions, PERMISSION_CODE_VIDEO)
                } else {
                    if (uploadedVideoPath.isBlank()) {
                        takeVideoFromCamera()
                    } else {
                        if (bottomSheetBehaviorvideo.state == BottomSheetBehavior.STATE_EXPANDED)
                            bottomSheetBehaviorvideo.state = BottomSheetBehavior.STATE_COLLAPSED
                        else
                            bottomSheetBehaviorvideo.state = BottomSheetBehavior.STATE_EXPANDED
                    }
                }
            } else {
                if (uploadedVideoPath.isBlank()) {
                    takeVideoFromCamera()
                } else {
                    if (bottomSheetBehaviorvideo.state == BottomSheetBehavior.STATE_EXPANDED)
                        bottomSheetBehaviorvideo.state = BottomSheetBehavior.STATE_COLLAPSED
                    else
                        bottomSheetBehaviorvideo.state = BottomSheetBehavior.STATE_EXPANDED
                }
            }
        }


        binding.imageLinear.setOnClickListener {
            imgvideTypeSect = "1"
            bottomSheetBehaviorvideo.state = BottomSheetBehavior.STATE_COLLAPSED

            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
                if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
                    val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                    requestPermissions(permissions, PERMISSION_CODE_IMAGE)
                } else {
                    if (uploadedImgPath.isBlank()) {
                        takePhotoFromCamera()
                    } else {

                        if (bottomSheetBehavior.state == BottomSheetBehavior.STATE_EXPANDED)
                            bottomSheetBehavior.state = BottomSheetBehavior.STATE_COLLAPSED
                        else
                            bottomSheetBehavior.state = BottomSheetBehavior.STATE_EXPANDED
                    }
                }
            } else {
                if (uploadedImgPath.isBlank()) {
                    takePhotoFromCamera()
                } else {
                    if (bottomSheetBehavior.state == BottomSheetBehavior.STATE_EXPANDED)
                        bottomSheetBehavior.state = BottomSheetBehavior.STATE_COLLAPSED
                    else
                        bottomSheetBehavior.state = BottomSheetBehavior.STATE_EXPANDED
                }
            }
        }


        binding.ibImagePicker.setOnClickListener {
            imgvideTypeSect = "1"
            bottomSheetBehaviorvideo.state = BottomSheetBehavior.STATE_COLLAPSED

            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
                if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
                    val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                    requestPermissions(permissions, PERMISSION_CODE_IMAGE)
                } else {
                    if (uploadedImgPath.isBlank()) {
                        takePhotoFromCamera()
                    } else {

                        if (bottomSheetBehavior.state == BottomSheetBehavior.STATE_EXPANDED)
                            bottomSheetBehavior.state = BottomSheetBehavior.STATE_COLLAPSED
                        else
                            bottomSheetBehavior.state = BottomSheetBehavior.STATE_EXPANDED
                    }
                }
            } else {
                if (uploadedImgPath.isBlank()) {
                    takePhotoFromCamera()
                } else {
                    if (bottomSheetBehavior.state == BottomSheetBehavior.STATE_EXPANDED)
                        bottomSheetBehavior.state = BottomSheetBehavior.STATE_COLLAPSED
                    else
                        bottomSheetBehavior.state = BottomSheetBehavior.STATE_EXPANDED
                }
            }
        }

        mOffenceViewModel.verifyVehicleNo.observe(this) {
            try {
                when {
                    it.statusCode.equals("NP001", true) -> {
                        binding.trafficProgress.visibility = View.GONE
                        rcVerified = true
                        submitDetails()
                    }

                    it.statusCode.equals("NR005", true) -> {
                        binding.complainReg.isEnabled = true
                        binding.complainReg.alpha = 1f
                        binding.trafficProgress.visibility = View.GONE
                        rcVerified = false
                        // pop_up_msg(it.statusDesc)
                    }

                    else -> {
                        binding.complainReg.isEnabled = true
                        binding.complainReg.alpha = 1f
                        binding.trafficProgress.visibility = View.GONE
                        rcVerified = false
                        submitDetails()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                binding.complainReg.isEnabled = true
                binding.complainReg.alpha = 1f
            }

        }

        mOffenceViewModel.errorVerifyVehicleNo.observe(this) {
            binding.trafficProgress.visibility = View.GONE
            rcVerified = false
            binding.complainReg.isEnabled = true
            binding.complainReg.alpha = 1f
            submitDetails()
        }

        binding.evVehicleNo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

            }

            override fun afterTextChanged(s: Editable?) {

                startEvent = true
            }
        })

        //action done event in android -
        binding.evVehicleNo.setOnEditorActionListener(OnEditorActionListener { v, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                if (binding.evVehicleNo.text.toString().length > 3) {
                    //29
                    if (startEvent) {
                        val inputMethodManager =
                            getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                        inputMethodManager.hideSoftInputFromWindow(v.windowToken, 0)
                        isServiceenable = false
                        binding.trafficProgress.visibility = View.VISIBLE
                        vahanViewModle.getClassDecription(
                            this,
                            binding.evVehicleNo.text.toString(),
                            binding.evVehicleNo.text.toString().substring(0, 2)
                        )
                        startEvent = false

                    } else {

                        val inputMethodManager =
                            getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                        inputMethodManager.hideSoftInputFromWindow(v.windowToken, 0)
                    }
                } else {
                    val inputMethodManager =
                        getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                    inputMethodManager.hideSoftInputFromWindow(v.windowToken, 0)
                }
                true
            } else false
        })

        binding.appOption.setOnTouchListener { _, event ->

            if (event.action == MotionEvent.ACTION_DOWN) {
                val vehicleNo = binding.evVehicleNo.text.toString()
                if (vehicleNo.length > 3) {
                    vahanViewModle.getClassDecription(
                        this,
                        vehicleNo,
                        vehicleNo.substring(0, 2)
                    )
                }
            }
            false
        }

        vahanViewModle.rclistvh.observe(this) {
            try {
                isServiceenable = false
                binding.trafficProgress.visibility = View.GONE
                if (it.apiMessage.statusCode == 200) {
                    binding.appOption.isEnabled = true
                    var offenceArray: ArrayList<MparOffence> = ArrayList()
                    offenceArray = getoffenceFilterList(it.data.vhClass.toString(), offencesList)
                    if (offenceArray.size > 0) {
                        offenceArray.add(0, MparOffence("Select Violation", 0, 0, "0"))
                        val adapter = OffenceAdapter(this, offenceArray as ArrayList<MparOffence?>?)
                        binding.appOption.adapter = adapter
                    } else {
                        offenceArray.add(0, MparOffence("Select Violation", 0, 0, "0"))
                        val adapter = OffenceAdapter(this, offenceArray as ArrayList<MparOffence?>?)
                        binding.appOption.adapter = adapter
                        var langSession = LanguageKeySession(this)
                        pop_up_msg(
                            langSession.getPrefsData(
                                LanguageConstants.noOffence,
                                getString(R.string.no_offence)
                            )
                        )
                    }
                } else {
                    binding.evVehicleNo.setText("")
                }

            } catch (e: Exception) {
                binding.evVehicleNo.setText("")
                binding.trafficProgress.visibility = View.GONE
                e.printStackTrace()
            }
        }

        vahanViewModle.rclistvhError1.observe(this) {
            isServiceenable = false
            binding.trafficProgress.visibility = View.GONE
            if (it.equals("error", ignoreCase = true)) {
                binding.evVehicleNo.setText("")
                pop_up_msg("Vahan service is unavailable.")
            } else {
                binding.evVehicleNo.setText("")
                pop_up_msg(it)
            }
            //  validate(this, langSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
        }

//Key Pad event -->
        // 0027
        binding.reportTrafficParent.getViewTreeObserver()
            .addOnGlobalLayoutListener(OnGlobalLayoutListener {
                val r = Rect()
                binding.reportTrafficParent.getWindowVisibleDisplayFrame(r)
                val screenHeight: Int = binding.reportTrafficParent.getRootView().getHeight()
                val keypadHeight: Int = screenHeight - r.bottom
                if (keypadHeight > screenHeight * 0.15) {
                    isServiceenable = true
                    // Toast.makeText(this, "Keyboard is showing", Toast.LENGTH_LONG).show()
                } else {
                    //298
                    if (binding.evVehicleNo.text!!.length > 3 && binding.appOption.selectedItemPosition == 0) {
                        if (CheckConnection.checkForInternet(this)) {
                            if (isServiceenable) {
                                isServiceenable = false
                                binding.trafficProgress.visibility = View.VISIBLE
                                vahanViewModle.getClassDecription(
                                    this,
                                    binding.evVehicleNo.text.toString(),
                                    binding.evVehicleNo.text.toString().substring(0, 2)
                                )
                            }
                        } else {
                            var langSession = LanguageKeySession(this)
                            Toast.makeText(
                                this,
                                langSession.getPrefsData(
                                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                    getString(R.string.kindly_check_your_internet_connection)
                                ),
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                }
            })

        // For challan napix --
        napixViewModel.getTokenLiveData.observe(this, androidx.lifecycle.Observer {
            try {
                itmsMasterViewModel!!.getItmsDisMaster(Contstant.getStatecodeByStateName(stat_Name))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        })

        // Itms status -->
        itmsMasterViewModel!!.ItmsDistictMasterRes.observe(this, androidx.lifecycle.Observer {
            try {
                if (Contstant.getStatecodeByStateName(stat_Name).equals("CG", true))
                {
                    var aListString: ArrayList<String> = ArrayList()
                    var aList: ArrayList<DataX>? = it.data
                    for (item in aList!!.indices)
                    {
                        aListString.add(aList[item].district!!.uppercase())
                    }
                    if (!aListString.contains(distName.uppercase().toString()))
                    {
                        if (distName.uppercase() in validDistricts) {
                        } else {
                            disBoolean = false
                            var message = "Report traffic violation service is not available in $distName District"
                            popUpForRedirectDashBoard(message)
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        })

        //Error --
        itmsMasterViewModel!!.ItmsDistictMasterResError.observe(this, androidx.lifecycle.Observer {
            try {

            } catch (e: Exception) {
                e.printStackTrace()
            }
        })
    }

    private fun showImageSelectionPopUp() {
        val pictureDialog = AlertDialog.Builder(this)
        pictureDialog.setTitle("mParivahan")
        val pictureDialogItems: Array<String> = if (uploadedImgPath.isNotEmpty()) {
            if (stat_Name.equals("odisha", true) || stat_Name.equals("kerala", true)) {
                arrayOf("Capture photo from camera", "Remove photo")
            } else {
                arrayOf("Capture photo from camera", "Remove photo")
            }

        } else {
            if (stat_Name.equals("odisha", true) || stat_Name.equals("kerala", true)) {
                arrayOf("Capture photo from camera")
            } else {
                arrayOf("Select photo from gallery", "Capture photo from camera", "Remove photo")
            }
        }
        pictureDialog.setItems(pictureDialogItems) { _, which ->
            if (stat_Name.equals("odisha", true) || stat_Name.equals("kerala", true)) {
                when (which) {
                    0 -> takePhotoFromCamera()
                    1 -> clearSelectedImg()
                    2 -> clearSelectedImg()
                }

            } else {
                when (which) {
                    0 -> choosePhotoFromGallery()
                    1 -> takePhotoFromCamera()
                    2 -> clearSelectedImg()
                }

            }
        }
        pictureDialog.show()
    }

    private fun clearSelectedImg() {
        uploadedImgPath = ""
        imageFileName = ""
        binding.ibImagePicker.setBackgroundResource(R.drawable.ic_photo_add)
    }

    private fun takePhotoFromCamera() {
        try {
            if (!CheckPermission.checkCameraPerm(this)) {
                if (checkCameraPermission(this)) {
                    imgType = "camera"
                    intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                    val photoFile = File(externalCacheDir, "captured_image.jpg")
                    imageUri =
                        FileProvider.getUriForFile(this, "${packageName}.provider", photoFile)
                    intent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri)
                    intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION) // Grant permission to access the URI
                    getImageLauncher.launch(intent)
                }
            } else {
                imgType = "camera"
                intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                val photoFile = File(externalCacheDir, "captured_image.jpg")
                imageUri = FileProvider.getUriForFile(this, "${packageName}.provider", photoFile)
                intent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri)
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION) // Grant permission to access the URI
                getImageLauncher.launch(intent)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun choosePhotoFromGallery() {
        try {
            imgType = "gallery"
            val galleryIntent = Intent(
                Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            )
            getImageLauncher.launch(galleryIntent)
        } catch (e: Exception) {

        }
    }

    private var getImageLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data: Intent? = result.data
                when (imgType) {
                    "camera" -> setupPhoto()
                }
            }
        }

    @RequiresApi(Build.VERSION_CODES.O_MR1)
    var getVideoLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->

            if (result.resultCode == Activity.RESULT_OK) {
                imgvideType = "2"
                val data: Intent? = result.data
                contentURI = data?.data
                try {
                    val fileSize: Long? = contentURI?.let { getVideoFileSize(it) }
                    if (Utility.isNotNullEmpty(fileSize) && fileSize!!.toInt() <= 8000000) {
                        convertToString(contentURI!!)
                        binding.ibVideoPicker.setBackgroundResource(R.drawable.video_uploaded)
                        videoFileName =
                            contentURI?.lastPathSegment!! + "." + getFileExtension(contentURI)
                    } else {
                        videoFileName =
                            contentURI!!.lastPathSegment!! + "." + getFileExtension(contentURI)
                        Log.d("uploadedVideoPath-->", videoFileName)

                        val clipData: ClipData? = data?.clipData
                        if (clipData != null) {
                            for (i in 0 until clipData.itemCount) {
                                val videoItem = clipData.getItemAt(i)
                                uris.add(videoItem.uri)
                            }
                            processVideo()
                        } else if (data?.data != null) {
                            val uri = data?.data
                            uris.add(uri!!)
                            processVideo()
                        }

                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }


    private fun setupPhoto() {
        compressImageToTargetSize()
        imageFileName = "img_" + System.currentTimeMillis() + ".jpg"
    }

    override fun onResume() {
        super.onResume()
        val locationManager = this.getSystemService(LOCATION_SERVICE) as LocationManager
        if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
            try {
                locationSetUp()
                setLocationListener()
            } catch (e: Exception) {

            }
        }
    }

    private fun pop_up_msg(message: String?) {
        //val d = Dialog(this)
        if (d?.isShowing!!) {
            d?.dismiss()
        }
        d?.setContentView(R.layout.msg_dialog)
        d?.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d?.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d?.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message
        ok_button.setOnClickListener {
            d?.dismiss()
            // finish()
        }
        d?.show()
    }

    // for redirect to Citizen DashBoard --
    private fun popUpForRedirectDashBoard(message: String?) {
        //val d = Dialog(this)
        if (d?.isShowing!!) {
            d?.dismiss()
        }
        d?.setContentView(R.layout.msg_dialog)
        d?.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog = d?.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d?.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message
        ok_button.setOnClickListener {
            d?.dismiss()
            // finish()
            val intent = Intent(this, TrafficDashboardActivity::class.java)
            startActivity(intent)
            finish()
        }
        d?.show()
    }


    private fun pop_up_submitted(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            binding.evVehicleNo.setText("")
            binding.spnState.prompt = "Select State"
            binding.spnState.setSelection(0)
            binding.editTextTextPersonName11.setText("")
        }
        d.show()
    }


    fun getTime(textView: TextView, context: Context) {
        val cal = Calendar.getInstance()

        val timeSetListener = TimePickerDialog.OnTimeSetListener { _, hour, minute ->
            cal.set(Calendar.HOUR_OF_DAY, hour)
            cal.set(Calendar.MINUTE, minute)

            val myFormat = "HH:mm" // mention the format you need
            val sdf = SimpleDateFormat(myFormat, Locale.US)
            evTime.text = sdf.format(cal.time)
        }
    }


    private fun getLocation(lat: Double, lang: Double) {
        try {
            try {
                lagG = roundTwoDecimals(lang)
                latG = roundTwoDecimals(lat)
                getdist(this, lagG.toString(), latG.toString())
            } catch (e: Exception) {
                e.printStackTrace()
            }
            var addresses: List<Address>? = null
            try {
                val geocoder = Geocoder(this, Locale.getDefault())
                addresses = geocoder.getFromLocation(lat, lang, 1)!!
                stat_Name = addresses[0].adminArea
                binding.stateselect.text = stat_Name
                Log.e("Location -- ", "" + " " + stat_Name)
                if (stat_Name.equals("OD", true) || stat_Name.equals(
                        "OR",
                        true
                    ) || stat_Name.equals("odisha", true)
                ) {
                    binding.imageLinear.visibility = View.GONE
                }
                addressNameFor = addresses[0].subLocality
            } catch (e: Exception) {
                binding.stateselect.text = stat_Name

                addressNameFor = stat_Name
            }
            if (DashUtils.is_Null(evLocation.text.toString())) {
                Log.e("Location 1-- ", "" + " " + "true")
                mOffenceViewModel.offences(Contstant.getStatecodeByStateName(stat_Name))
            } else {
                Log.e("Location 1-- ", "" + " " + "else")
            }

            if (addresses!!.isEmpty()) {
                myLocation = resources.getString(R.string.location_not_find)
            } else {
                val add: String = addresses!![0].getAddressLine(0)
                myLocation = add
                evLocation.setText(myLocation)
            }
            napixViewModel.getNapixTokenCh(this)

        } catch (e: Exception) {
            myLocation = this.resources.getString(R.string.location_not_find)
            e.printStackTrace()
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_CODE_IMAGE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                showImageSelectionPopUp()
            } else {
                Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show()
            }
        } else if (requestCode == CheckPermission.RC_CAMERA_PERMISSION) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                takePhotoFromCamera()

            } else {
                Toast.makeText(this, getString(R.string.enable_manual_setting), Toast.LENGTH_SHORT)
                    .show()
            }
        } else if (requestCode == PERMISSION_CODE_VIDEO) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                takeVideoFromCamera()
            } else {
                Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun getFileExtension(uri: Uri?): String? {
        val contentResolver: ContentResolver = contentResolver
        val mimeTypeMap: MimeTypeMap = MimeTypeMap.getSingleton()
        // Return file Extension
        return mimeTypeMap.getExtensionFromMimeType(contentResolver.getType(uri!!))
    }

    private fun convertToString(uri: Uri) {
        try {
            val inputStream: InputStream? = contentResolver.openInputStream(uri)
            val bytes: ByteArray = getBytes(inputStream!!)!!
            uploadedVideoPath = Base64.encodeToString(bytes, Base64.DEFAULT)
            uploadedVideoPath = uploadedVideoPath.replace("\n", "").replace("\r", "")


        } catch (e: java.lang.Exception) {
            e.printStackTrace()
            Log.d("error", "onActivityResult: $e")
        }
    }

    @Throws(IOException::class)
    fun getBytes(inputStream: InputStream): ByteArray? {
        val byteBuffer = ByteArrayOutputStream()
        val bufferSize = 1024
        val buffer = ByteArray(bufferSize)
        var len: Int
        while (inputStream.read(buffer).also { len = it } != -1) {
            byteBuffer.write(buffer, 0, len)
        }
        return byteBuffer.toByteArray()
    }

    private fun submitDetails() {
        binding.trafficProgress.visibility = View.VISIBLE

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val mId =
                    Settings.Secure.getString(mContext.contentResolver, Settings.Secure.ANDROID_ID)
                val locationManager = getSystemService(LOCATION_SERVICE) as LocationManager
                if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
                    if (myLocation != null) {

                        // Switch to the main thread to show the progress bar
                        withContext(Dispatchers.Main) {
                            binding.trafficProgress.visibility = View.VISIBLE
                        }
                        val offenceReportResponse = mOffenceViewModel.submitOffenceReport(
                            sessionManager.getID(),
                            distId,
                            addressNameFor,
                            latG.toString(),
                            evLocation.text.toString(),
                            lagG.toString(),
                            offenceId,
                            binding.evVehicleNo.text.toString(),
                            binding.editTextTextPersonName11.text.toString(),
                            Contstant.getStatecodeByStateName(stat_Name),
                            sessionManager.getName(),
                            uploadedImgPath,
                            imageFileName,
                            uploadedVideoPath,
                            videoFileName,
                            rcVerified,
                            sessionManager.getMobileNo(),
                            mId,
                            sessionManager.getCitizenToken()
                        )

                        // Once done, return to the main thread to hide progress bar and handle response
                        withContext(Dispatchers.Main) {
                            //  binding.trafficProgress.visibility = View.GONE
                            // Handle success or error from `offenceReportResponse`
                        }
                    } else {
                        withContext(Dispatchers.Main) {
                            buildAlertMessageNoGps()
                        }
                    }
                } else {
                    withContext(Dispatchers.Main) {
                        buildAlertMessageNoGps()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    e.printStackTrace()  // Log error on the main thread if needed
                    binding.trafficProgress.visibility =
                        View.GONE  // Hide progress bar if exception
                }
            }
        }
    }

    fun getVideoFileSize(contentUri: Uri): Long {
        contentResolver.query(contentUri, null, null, null, null)
            .use { cursor ->

                val sizeIndex = cursor!!.getColumnIndex(OpenableColumns.SIZE)

                cursor.moveToFirst()
                Log.v("SIze", cursor.getLong(sizeIndex).toString())

                return cursor.getLong(sizeIndex)
            }
    }

    private fun setLocationListener() {
        // Create the location request
        val locationRequest = LocationRequest.create().apply {
            interval = 60000 // 1 minute
            fastestInterval = 300000 // 30 seconds
            priority = LocationRequest.PRIORITY_HIGH_ACCURACY
        }

        // Check for location permissions
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            // Request permissions if not granted
            return
        }

        // Request location updates
        fusedLocationProviderClient.requestLocationUpdates(
            locationRequest,
            locationCallback!!,
            Looper.getMainLooper()
        )

        // Optionally, get the last known location
        fusedLocationProviderClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                getLocation(location.latitude, location.longitude)

                /*  if (location.isFromMockProvider)
                {
                    Toast.makeText(this, "Mock location is ON", Toast.LENGTH_SHORT).show()
                }
                else
                {
                    getLocation(location.latitude, location.longitude)
                }*/
            } else {
                Log.d("LocationUpdate", "Last known location is null")
            }
        }
    }

    private fun buildAlertMessageNoGps() {
        val d = Dialog(this)
        d.setContentView(R.layout.enable_gps_location)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val pop_up_allow = d.findViewById(R.id.pop_up_allow) as TextView
        val pop_up_close = d.findViewById(R.id.pop_up_close) as TextView


        pop_up_close.setOnClickListener {
            d.dismiss()
        }

        pop_up_allow.setOnClickListener {
            d.dismiss()

            startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
        }
        d.show()
    }

    fun getEnableStatelist(context: Context): ArrayList<String> {
        var state_list_final: ArrayList<String> = ArrayList<String>()
        try {
            var stateMas = PaggingSession(context)
            var state = stateMas.getStateMaster()
            val gson = Gson()
            val mStateMaster: StateMaster = gson.fromJson(
                state.toString(),
                com.nic.mparivahan.Account.Model.StateMaster::class.java
            )
            var state_list = mStateMaster.states as ArrayList<State>
            for (item in state_list.indices) {
                if (state_list[item].isSentinal == true) {
                    state_list_final.add(state_list[item].name.uppercase().trim())
                }
            }
        } catch (e: Exception) {

        }
        return state_list_final
    }

    fun filterList(context: Context, arrayList: ArrayList<Name>): ArrayList<Name> {
        var state_list_final: ArrayList<Name> = ArrayList<Name>()
        try {
            for (item in arrayList.indices) {
                if (arrayList[item].isSentinal == true) {
                    state_list_final.add(arrayList[item])
                }
            }
        } catch (e: Exception) {

        }
        if (state_list_final.size > 0) {
            return state_list_final
        } else {
            return arrayList
        }
    }

    fun getPositionofSpinner(state: String, arrayList: ArrayList<Name>): Int {
        try {
            for (item in arrayList.indices) {
                if (arrayList[item].name.uppercase().trim()
                        .equals(state.uppercase().trim(), true)
                ) {
                    return item
                }
            }
        } catch (e: Exception) {
            return 0
        }
        return 0
    }


    //24
    @SuppressLint("NewApi")
    private fun takeVideoFromCamera() {
        videoType = "videoType"
        imgType = ""
        if (!CheckPermission.checkCameraPerm(this)) {
            if (checkCameraPermission(this)) {
                videoUri = createVideoFileUri()

                intent = Intent(MediaStore.ACTION_VIDEO_CAPTURE)
                intent.putExtra("return-data", true)
                intent.putExtra(MediaStore.EXTRA_VIDEO_QUALITY, 1)
                intent.putExtra(MediaStore.EXTRA_DURATION_LIMIT, 10)
                getVideoLauncher.launch(intent)
            }
        } else {
            intent = Intent(MediaStore.ACTION_VIDEO_CAPTURE)
            intent.putExtra("return-data", true)
            intent.putExtra(MediaStore.EXTRA_VIDEO_QUALITY, 1)
            intent.putExtra(MediaStore.EXTRA_DURATION_LIMIT, 10)
            getVideoLauncher.launch(intent)
        }
    }

    // Camera Video Code
    private fun clearSelectedVideo() {
        uploadedVideoPath = ""
        videoFileName = ""
        binding.ibVideoPicker.setBackgroundResource(R.drawable.ic_video_add)
    }

    @SuppressLint("SetTextI18n")
    private fun processVideo() {
        lifecycleScope.launch {
            val maxSizeInBytes = 100 * 1024 // 1 MB in bytes
            val compressedUris = mutableListOf<Uri>()

            for (uri in uris) {
                var currentUri = uri
                var compressedSize: Long

                do {
                    // Compress the video
                    val result = VideoCompressor.start(
                        context = applicationContext,
                        listOf(currentUri),
                        isStreamable = false,
                        sharedStorageConfiguration = SharedStorageConfiguration(
                            saveAt = SaveLocation.movies,
                            subFolderName = "mparivahan-citizen-videos"
                        ),
                        configureWith = Configuration(
                            quality = VideoQuality.VERY_LOW,
                            videoNames = listOf(
                                currentUri.pathSegments.lastOrNull() ?: "video.mp4"
                            ),
                            isMinBitrateCheckEnabled = true
                        ),
                        listener = object : CompressionListener {
                            override fun onProgress(index: Int, percent: Float) {
                                // Ensure UI updates happen on the main thread
                                runOnUiThread {
                                    //  binding.trafficProgress.visibility = View.VISIBLE
                                    //  binding.trafficProgress.progress = percent.toInt() // Update progress bar
                                }
                            }

                            override fun onStart(index: Int) {
                                // Handle compression start if needed
                            }

                            override fun onSuccess(index: Int, size: Long, path: String?) {
                                // Update currentUri to the new compressed video
                                if (path != null) {
                                    currentUri = Uri.parse(path)
                                }
                                compressedSize = size
                            }

                            override fun onFailure(index: Int, failureMessage: String) {
                                Log.wtf("failureMessage", failureMessage)
                            }

                            override fun onCancelled(index: Int) {
                                Log.wtf("TAG", "compression has been cancelled")
                            }
                        }
                    )


                    compressedSize = File(currentUri.path).length()
                } while (compressedSize > maxSizeInBytes)

                compressedUris.add(currentUri)
            }

            // Convert to Base64 or further process the compressed video files
            compressedUris.forEach { convertToString(it) }

            runOnUiThread {
                binding.ibVideoPicker.setBackgroundResource(R.drawable.video_uploaded)
            }
        }
    }

    fun getoffenceFilterList(
        classId: String,
        offencesList: ArrayList<MparOffence>
    ): ArrayList<MparOffence> {
        //Li
        var offences: ArrayList<MparOffence> = ArrayList()
        if (offencesList.size > 0) {
            for (item in offencesList.indices) {
                if (offencesList[item].offenceVchCatg.split(",").contains(classId)) {
                    offences.add(offencesList[item])
                }
            }
        }
        return offences
    }

    fun checkStateConditon(stateName: String): Boolean {
        if (stateName.equals("OD", true) || stateName.equals(
                "OR",
                true) || stateName.equals("odisha", true))
        {
            return false
        }
        return true
    }

    // Condition for video only
    fun checkStateConForVideo(stateName: String): Boolean {
        if (stateName.equals("cg", true) || stateName.equals(
                "CG",
                true
            ) || stateName.equals("Chhattisgarh", true) || stateName.equals(
                "Kerala",
                true
            ) || stateName.equals("KL", true) || stateName.equals("kl", true)
            ||stateName.equals("TR", true)||stateName.equals("Tripura", true)
        ) {
            return false
        }
        return true
    }

    fun getdist(context: Context, lon: String, lot: String) {
        var callDist = ReverseGeoCoding.getInstance(context)
        val response = callDist.reversegeocoding(lon, lot)
        response.enqueue(object : retrofit2.Callback<ResponseBody> {
            override fun onResponse(call: Call<ResponseBody>?, response: Response<ResponseBody>?) {
                try {
                    //  var result =   response?.body()!!.string()
                    // distId

                    val gson = GsonBuilder().create()
                    val disResult =
                        gson.fromJson(response?.body()!!.string(), ReverseModle::class.java)
                    Log.d("getdist", disResult.toString())
                    distId = disResult[0].district_lgd.toString()
                    stat_Name = disResult[0].statename.toString()
                    distName = disResult[0].districtname.toString()

                }
                catch (e: Exception)
                {
                    Log.e("Error2", "Error")
                }
            }

            override fun onFailure(call: Call<ResponseBody>?, t: Throwable?) {
                Log.e("Error3", "Error")
            }
        })
    }

    fun roundTwoDecimals(d: Double): Double {
        val twoDForm = DecimalFormat("#.####")
        return java.lang.Double.valueOf(twoDForm.format(d))
    }

    //151024

    /*
    fun compressImageToTargetSize() {
        imgvideType = "1"
        CoroutineScope(Dispatchers.IO).launch {
            try
            {
                val targetSize = .5 * 1024 * 1024  // 2 MB in bytes
                val originalFile = File(externalCacheDir, "captured_image.jpg")
                var compressedFile = originalFile
                var quality = 100

                // Resize the image before compressing it
                val bitmap = BitmapFactory.decodeFile(originalFile.path)
                val rotatedBitmap = handleImageRotation(originalFile.path, bitmap) // Handle rotation
                val resizedBitmap = Bitmap.createScaledBitmap(rotatedBitmap, 2296, 4080, true)

                // Save the resized bitmap to a file for further compression
                val resizedFile = File(externalCacheDir, "captured_image.jpg")
                val outputStream = FileOutputStream(resizedFile)
                resizedBitmap.compress(Bitmap.CompressFormat.PNG, 90, outputStream)
                outputStream.flush()
                outputStream.close()
                do
                {
                    compressedFile = Compressor.compress(this@TrafficReportVioActivity, resizedFile) {
                        quality(quality)
                        format(Bitmap.CompressFormat.PNG)
                    }

                    val fileSize = compressedFile.length()
                    if (fileSize > targetSize) {
                        quality -= 5 // Reduce quality gradually
                    }
                } while (compressedFile.length() > targetSize && quality > 0)

                val byteArrayOutputStream = ByteArrayOutputStream()
                BitmapFactory.decodeFile(compressedFile.path)
                    .compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream)
                val imageBytes = byteArrayOutputStream.toByteArray()
                val base64ImageS = Base64.encodeToString(imageBytes, Base64.DEFAULT)
                uploadedImgPath = base64ImageS.replace("\n", "").replace("\r", "")

            } catch (e: Exception) {
                e.printStackTrace()
            }

            withContext(Dispatchers.Main) {
                // Update UI if needed
                binding.ibImagePicker.setBackgroundResource(R.drawable.selectcam)
            }
        }
    }
*/
    private fun compressImageToTargetSize() {
        imgvideType = "1"
        binding.cprogress.visibility = View.VISIBLE
        hideProDilog()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val targetSize = 100 * 1024 // 80KB
                val originalFile = File(externalCacheDir, "captured_image.jpg")
                var compressedFile = originalFile
                var quality = 100

                // Resize the image before compressing it
                val bitmap = BitmapFactory.decodeFile(originalFile.path)
                val rotatedBitmap = handleImageRotation(originalFile.path, bitmap) // Handle rotation

                val resizedBitmap = Bitmap.createScaledBitmap(rotatedBitmap, 1024, 2048, true)

                // Save the resized bitmap to a file for further compression
                val resizedFile = File(externalCacheDir, "captured_image.jpg")
                val outputStream = FileOutputStream(resizedFile)
                resizedBitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream)
                outputStream.flush()
                outputStream.close()

                do {
                    compressedFile = Compressor.compress(this@TrafficReportVioActivity, resizedFile) {
                        quality(quality)
                        format(Bitmap.CompressFormat.JPEG)
                    }

                    val fileSize = compressedFile.length()
                    if (fileSize > targetSize) {
                        quality -= 5 // Reduce quality gradually
                    }
                } while (compressedFile.length() > targetSize && quality > 0)

                val byteArrayOutputStream = ByteArrayOutputStream()
                BitmapFactory.decodeFile(compressedFile.path)
                    .compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream)
                val imageBytes = byteArrayOutputStream.toByteArray()
                val base64ImageS = Base64.encodeToString(imageBytes, Base64.DEFAULT)
                uploadedImgPath = base64ImageS.replace("\n", "").replace("\r", "")

            } catch (e: Exception) {
                e.printStackTrace()
            }

            withContext(Dispatchers.Main) {
                // Update UI if needed
                binding.cprogress.visibility = View.GONE
                showProDilog()
                binding.ibImagePicker.setBackgroundResource(R.drawable.selectcam)
            }
        }
    }


    private fun handleImageRotation(imagePath: String, bitmap: Bitmap): Bitmap {
        val exifInterface = ExifInterface(imagePath)
        val orientation = exifInterface.getAttributeInt(
            ExifInterface.TAG_ORIENTATION,
            ExifInterface.ORIENTATION_NORMAL
        )

        val matrix = Matrix()
        when (orientation) {
            ExifInterface.ORIENTATION_ROTATE_90 -> matrix.postRotate(90f)
            ExifInterface.ORIENTATION_ROTATE_180 -> matrix.postRotate(180f)
            ExifInterface.ORIENTATION_ROTATE_270 -> matrix.postRotate(270f)
            else -> return bitmap // No rotation needed
        }

        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
    }

    private fun createVideoFileUri(): Uri {
        val videoFile = File(externalCacheDir, "captured_video.mp4")
        return FileProvider.getUriForFile(this, "${packageName}.provider", videoFile)
    }

    override fun onStop() {
        super.onStop()
        stopLocationUpdates()
    }

    override fun onDestroy() {
        super.onDestroy()
        stopLocationUpdates()
    }


    private fun stopLocationUpdates() {
        if (locationCallback != null) {
            fusedLocationProviderClient.removeLocationUpdates(locationCallback!!)
            locationCallback = null // Clear the reference to avoid memory leaks
            Log.d("LocationUpdate", "Location updates stopped")
        }
    }

    fun convertBitmapToBase64(bitmap: Bitmap): String {
        val byteArrayOutputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.PNG, 75, byteArrayOutputStream)
        val byteArray = byteArrayOutputStream.toByteArray()
        return Base64.encodeToString(byteArray, Base64.DEFAULT)
    }

    fun hideProDilog()
    {
        binding.ibImagePicker.visibility = View.GONE
        binding.camera.visibility = View.GONE
    }

    fun showProDilog()
    {
        binding.ibImagePicker.visibility = View.VISIBLE
        binding.camera.visibility = View.VISIBLE
    }

    val validDistricts = setOf(
        "KORIYA",
        "KOREA",
        "MANENDRAGARH-CHIRMIRI-BHARATPUR(MCB)",
        "MANENDRAGARH-CHIRMIRI-BHARATPUR",
        "MANENDRAGARH-CHIRMIRI-BHARATPUR MCB",
        "MANEDRAGARH-CHIRMIRI-BHARATPUR",
        "MANEDRAGARH-CHIRMIRI-BHARATPUR MCB",
        "MANEDRAGARH-CHIRMIRI-BHARATPUR(MCB)",
        "MANEDRAGARH",
        "MOHLA-MANPUR-AMBAGARH CHOUKI",
        "MOHLA-MANPUR-AMBAGARH CHOWKI",
        "JANJGIR-CHAMPA",
        "JANJGIR - CHAMPA",
        "BALODABAZAR-BHATAPARA",
        "BALODABAZAR",
        "BALRAMPUR-RAMANUJGANJ",
        "BALRAMPUR"
    )
}



