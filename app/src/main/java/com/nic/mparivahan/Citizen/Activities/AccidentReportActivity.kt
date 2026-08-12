package com.nic.mparivahan.Citizen.Activities

import android.Manifest
import android.annotation.SuppressLint
import android.app.*
import android.content.ContentResolver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.Matrix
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
import android.util.Base64
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.webkit.MimeTypeMap
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.gson.GsonBuilder
import com.nic.mparivahan.Citizen.Interfaces.ItmsDistictMaster
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Interfaces.ReverseGeoCoding
import com.nic.mparivahan.Citizen.Models.DataX
import com.nic.mparivahan.Citizen.Models.ReverseModle
import com.nic.mparivahan.Citizen.Repository.ItmsStateMasterRep
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.UpdatedAPI.AccidentAdap
import com.nic.mparivahan.Citizen.UpdatedAPI.HosptialNears
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.HospitallistX
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.AccidentState
import com.nic.mparivahan.Citizen.UpdatedAPI.OffenceModel
import com.nic.mparivahan.Citizen.UpdatedAPI.OffenceRepo
import com.nic.mparivahan.Citizen.UpdatedAPI.OffenceUpdatedInterface
import com.nic.mparivahan.Citizen.UpdatedAPI.OfffeneFactory
import com.nic.mparivahan.Citizen.Utility.GPSTracker
import com.nic.mparivahan.Citizen.Utility.OffenceUtilFields
import com.nic.mparivahan.Citizen.ViewModel.ItmsMasterViewModel
import com.nic.mparivahan.Citizen.ViewModel.ItmsViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.AccidentReportClass
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Welcome.NapixService
import com.nic.mparivahan.Welcome.Repository.NapixRepoitory
import com.nic.mparivahan.Welcome.ViewModel.NapixViewModel
import com.nic.mparivahan.Welcome.ViewModel.NapixViewModelFactory
import com.nic.mparivahan.databinding.ActivityAccidentReportBinding
import com.nic.mparivahan.dlservices.utilities.CheckPermission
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


class AccidentReportActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAccidentReportBinding
    lateinit var mContext: Context
    lateinit var sessionManager: UserSessionManager

    lateinit var mOffenceViewModel: OffenceViewModel
    private lateinit var mOffenceInterface: OffenceInterface
    lateinit var myLocation: String

    lateinit var stateList: ArrayList<AccidentState>
    lateinit var stateValue: String

    lateinit var evLocation: EditText
    lateinit var evTime: TextView

    lateinit var mvvm_back: ImageView

    var imgType: String = ""
    var uploadedImgPath: String = ""
    var imageFileName: String = ""
    var uploadedVideoPath: String = ""
    var videoFileName: String = ""
    var rcVerified: Boolean = false
    lateinit var session: LanguageKeySession
    var stat_Name = "NA"
    var videoType: String = ""

    // new API changes
    lateinit var mOffenceModel: OffenceModel
    private lateinit var mOffenceUpdatedInterface: OffenceUpdatedInterface
    lateinit var mListVal: java.util.ArrayList<HospitallistX>
    var distId = "NA"
    var distName = "NA"
    var imageUri: Uri? = null
    var imgvideTypeSect: String = "0"

    private var addVehicle = 1
    lateinit var napixViewModel: NapixViewModel
    private val napixService = NapixService.getInstance()
    var itmsMasterViewModel: ItmsMasterViewModel? = null
    var itmeService: ItmsDistictMaster? = null
    var disBoolean: Boolean = true

    companion object {
        private const val PERMISSION_CODE_IMAGE = 10001
        private const val PERMISSION_CODE_VIDEO = 10003
    }

    @SuppressLint("SimpleDateFormat")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAccidentReportBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.headerAccReport.serviceLabel.text = "Report Accident"
        binding.headerAccReport.mvvmBack.setOnClickListener {
            finish()
        }

        mContext = this@AccidentReportActivity
        sessionManager = UserSessionManager(this)
        session = LanguageKeySession(this)
        AccidentReportClass(this@AccidentReportActivity, binding)
        mOffenceInterface = OffenceInterface.getInstance(this@AccidentReportActivity)
        evLocation = findViewById(R.id.ev_location)
        evTime = findViewById(R.id.ev_time_picker)

        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        mOffenceUpdatedInterface = OffenceUpdatedInterface.getInstance(this@AccidentReportActivity)
        mOffenceModel = ViewModelProvider(
            this, OfffeneFactory(OffenceRepo(mOffenceUpdatedInterface))
        )[OffenceModel::class.java]

        napixViewModel =
            ViewModelProvider(this, NapixViewModelFactory(NapixRepoitory(napixService))).get(
                NapixViewModel::class.java
            )
        itmeService = ItmsDistictMaster.getInstance(this)
        itmsMasterViewModel =
            ViewModelProvider(this, ItmsViewModeFactory(ItmsStateMasterRep(itmeService!!))).get(
                ItmsMasterViewModel::class.java
            )

        binding.llDashboard.setOnClickListener {
            val intent = Intent(this, AccidentDashboardActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.llCompHistory.setOnClickListener {
            val intent = Intent(this, AccidentHistoryActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.accProgressBar.visibility = View.VISIBLE
        binding.evCalenderPicker.text =
            SimpleDateFormat("dd-MM-yyyy").format(System.currentTimeMillis())
        evTime.text = SimpleDateFormat("HH:mm").format(System.currentTimeMillis())
        getTime(evTime, mContext)
        mOffenceViewModel = ViewModelProvider(
            this, OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        )[OffenceViewModel::class.java]

        binding.submitAccReport.setOnClickListener {


            if (DashUtils.is_Null(imageFileName)) {
                pop_up_msg(
                    session.getPrefsData(
                        LanguageConstants.ImageAttach, "Please attach an Image"
                    )
                )
            } else if (binding.evVehicleNo.text.isEmpty() || binding.evVehicleNo.text.length < 4) {
                binding.evVehicleNo.requestFocus()

                pop_up_msg("Please enter Vehicle Number. Minimum 4 & maximum 10 characters with no special character")
            } else if (!binding.evVehicleNo.text.toString().matches("[a-zA-Z0-9]*".toRegex())) {
                binding.evVehicleNo.requestFocus()
                pop_up_msg("Please enter Vehicle Number. Minimum 4 & maximum 10 characters with no special character")
            } else if (evLocation.text.isEmpty()) {
                evLocation.requestFocus()
                buildAlertMessageNoGps()
            } else if (stateValue == resources.getString(R.string.select_state)) {
                pop_up_msg(
                    session.getPrefsData(
                        LanguageConstants.LABEL_LOG_SEL_STATE, "Please select state"
                    )
                )
            } else if (binding.editTextTextPersonName11.text.isEmpty()) {
                pop_up_msg(
                    session.getPrefsData(
                        LanguageConstants.enter_comments, "Please enter comments"
                    )
                )
            } else if (!disBoolean) {
                var message =
                    "Report Accident service is not available in $distName District"
                finish(message)
            } else {
                submitUpdatedDetails()
            }
        }

        mOffenceViewModel.mSubmitAccReport.observe(
            this
        ) {
            Log.d("responseeee", it.toString())
            try {
                binding.accProgressBar.visibility = View.GONE
                if (it.statusDesc == "Success") {
                    binding.spnState.setSelection(0)
                    pop_up_submitted()
                } else {
                    pop_up_msg(it.statusDesc)
                }
            } catch (e: Exception) {
                pop_up_msg("Something went wrong, Please try after some time!")
            }
        }


        mOffenceViewModel.mSubmitAccError.observe(this) {
            binding.accProgressBar.visibility = View.GONE
            pop_up_msg("Something went wrong, Please try after some time!")
        }

        binding.accProgressBar.visibility = View.VISIBLE
        mOffenceViewModel.getStatesAccident()

        mOffenceViewModel.getAccStates.observe(this) {
            Log.d("getAccStates", it.toString())
            try {
                if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                    binding.accProgressBar.visibility = View.GONE

                    stateList = it.states

                    stateList.add(
                        0, AccidentState(
                            0,
                            0,
                            0,
                            false,
                            0,
                            false,
                            isIos = false,
                            isNgmp = 0,
                            isSentinal = false,
                            isTraffic = false,
                            name = "Select State",
                            s4Enabled = 0,
                            stateCode = "0",
                            v4Enabled = 0
                        )
                    )
                    val stateAdapter = AccidentAdap(this, stateList as ArrayList<AccidentState?>?)
                    binding.spnState.adapter = stateAdapter


                    val locationManager = this.getSystemService(LOCATION_SERVICE) as LocationManager
                    if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
                        setLocationListner()
                    } else {
                        buildAlertMessageNoGps()
                    }

                } else {
                    binding.accProgressBar.visibility = View.GONE
                }
            } catch (error: Exception) {
                binding.accProgressBar.visibility = View.GONE
                error.printStackTrace()
                Log.d("state_error", "state_error")
            }
        }

        mOffenceViewModel.errorStates.observe(this) {
            binding.accProgressBar.visibility = View.GONE
            Log.d("getAccStates", "error")
        }

        binding.ibImagePicker.setOnClickListener {

            imgvideTypeSect = "1"

            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
                if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
                    val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                    requestPermissions(permissions, AccidentReportActivity.PERMISSION_CODE_IMAGE)
                } else {
                    if (uploadedImgPath.isBlank()) {
                        takePhotoFromCamera()
                    } else {
                        popView()
                    }
                }
            } else {
                if (uploadedImgPath.isBlank()) {
                    takePhotoFromCamera()
                } else {
                    popView()
                }
            }
        }

        mOffenceViewModel.verifyVehicleNo.observe(this) {
            binding.accProgressBar.visibility = View.GONE
            try {
                if (it.statusCode.equals("NP001", true)) {
                    binding.accProgressBar.visibility = View.GONE
                    rcVerified = true
                    // new API changes
                    //submitDetails()
                    submitUpdatedDetails()
                } else if (it.statusCode.equals("NR005", true)) {
                    binding.accProgressBar.visibility = View.GONE
                    rcVerified = false
                    pop_up_msg(it.statusDesc)
                } else {
                    binding.accProgressBar.visibility = View.GONE
                    rcVerified = false
                    pop_up_msg(it.statusDesc)
                }
            } catch (e: Exception) {
                pop_up_msg(
                    session.getPrefsData(
                        LanguageConstants.vehicle_not_found, "Vehicle Data Not Found"
                    )
                )
            }

        }

        mOffenceViewModel.errorVerifyVehicleNo.observe(this) {
            binding.accProgressBar.visibility = View.GONE
            rcVerified = false
            pop_up_msg(
                session.getPrefsData(
                    LanguageConstants.vehicle_not_found, "Vehicle Data Not Found"
                )
            )
        }

        mOffenceModel.mUpdateApiResponse.observe(
            this
        ) {
            try {
                binding.accProgressBar.visibility = View.GONE
                if (it.statusDesc == "Success") {
                    //binding.spnState.setSelection(0)
                    pop_up_submitted()
                } else {
                    pop_up_msg(it.statusDesc)
                }
            } catch (e: Exception) {
                pop_up_msg("Something went wrong, Please try after some time!")
            }
        }

        mOffenceModel.mSubmitAccError.observe(this) {
            binding.accProgressBar.visibility = View.GONE
            pop_up_msg("Something went wrong, Please try after some time!")
        }

        binding.llHosp.setOnClickListener {
            val intent = Intent(this, HosptialNears::class.java)
            startActivity(intent)
        }

        binding.addVehicle.setOnClickListener {
            addVehicle += 1
            if (addVehicle < 5) {
                when (addVehicle) {
                    2 -> binding.evVehicleNo2.visibility = View.VISIBLE
                    3 -> binding.evVehicleNo3.visibility = View.VISIBLE
                    4 -> binding.evVehicleNo4.visibility = View.VISIBLE
                }
            } else {
                pop_up_msg("Maximum 4 Vehicles can be added")
            }

        }

        // For challan napix --
        napixViewModel.getTokenLiveData.observe(this) {
            try {
                itmsMasterViewModel!!.getItmsDisMaster(Contstant.getStatecodeByStateName(stat_Name))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        itmsMasterViewModel!!.ItmsDistictMasterRes.observe(this) {
            try {
                var aListString: ArrayList<String> = ArrayList()
                var aList: ArrayList<DataX>? = it.data

                for (item in aList!!.indices)
                {
                    aListString.add(aList[item].district!!.uppercase())
                }
                if (!aListString.contains(distName.uppercase()))
                {
                    if (distName.uppercase() in validDistricts) {
                    } else {
                        disBoolean = false
                        var message = "Report Accident service is not available in $distName District"
                        finish(message)
                    }

                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        itmsMasterViewModel!!.ItmsDistictMasterResError.observe(this) {
            try {
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

    }

    private fun popView() {
        val dialog = Dialog(this@AccidentReportActivity)
        dialog.setContentView(R.layout.layout_report)
        dialog.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val lp = WindowManager.LayoutParams()
        lp.copyFrom(dialog.window!!.attributes)
        lp.width = WindowManager.LayoutParams.MATCH_PARENT
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT
        lp.gravity = Gravity.BOTTOM
        lp.windowAnimations = R.style.DialogAnimation
        dialog.window?.setAttributes(lp)

        val popView: TextView = dialog.findViewById(R.id.pop_view)
        val popModify: TextView = dialog.findViewById(R.id.pop_modify)
        val popUpClose: TextView = dialog.findViewById(R.id.pop_up_close)

        popView.setOnClickListener(View.OnClickListener {
            if (uploadedImgPath.isNotEmpty()) {
                val imageBt = bitmap(uploadedImgPath)
                if (imageBt != null) {
                    OffenceUtilFields.showImageDiloge(this, imageBt)
                }
            }
        })

        popModify.setOnClickListener(View.OnClickListener {
            dialog.dismiss()
            takePhotoFromCamera()
        })

        popUpClose.setOnClickListener {
            dialog.dismiss()
        }
        dialog.show()
    }

    // new API changes
    private fun submitUpdatedDetails() {
        try {
            binding.accProgressBar.visibility = View.VISIBLE
            val mId =
                Settings.Secure.getString(mContext.contentResolver, Settings.Secure.ANDROID_ID)
            val locationManager = getSystemService(Context.LOCATION_SERVICE) as LocationManager

            if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {

                val gpsTracker = GPSTracker(this)

                if (gpsTracker.latitude != null && gpsTracker.longitude != null && myLocation != null) {
                    val dateValue =
                        SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())


                    val vehicleNumbers = listOfNotNull(
                        binding.evVehicleNo.text.toString(),
                        binding.evVehicleNo2.text?.toString()?.takeIf { it.isNotBlank() },
                        binding.evVehicleNo3.text?.toString()?.takeIf { it.isNotBlank() },
                        binding.evVehicleNo4.text?.toString()?.takeIf { it.isNotBlank() }
                    ).joinToString(",")

                    if (myLocation == resources.getString(R.string.location_not_find)) {
                        binding.accProgressBar.visibility = View.VISIBLE

                        mOffenceModel.submitAccReport(
                            distId,
                            sessionManager.getID(),
                            stateValue,
                            vehicleNumbers,
                            sessionManager.getName(),
                            uploadedImgPath,
                            gpsTracker.longitude.toString(),
                            dateValue,
                            binding.editTextTextPersonName11.text.toString(),
                            evLocation.text.toString(),
                            gpsTracker.latitude.toString(),
                            distName
                        )
                    } else {
                        binding.accProgressBar.visibility = View.VISIBLE
                        mOffenceModel.submitAccReport(
                            distId,
                            sessionManager.getID(),
                            stateValue,
                            vehicleNumbers,
                            sessionManager.getName(),
                            uploadedImgPath,
                            gpsTracker.longitude.toString(),
                            dateValue,
                            binding.editTextTextPersonName11.text.toString(),
                            evLocation.text.toString(),
                            gpsTracker.latitude.toString(),
                            distName
                        )
                    }
                } else {
                    buildAlertMessageNoGps()
                }
            } else {
                buildAlertMessageNoGps()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private var getImageLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data: Intent? = result.data
                when (imgType) {
                    "camera" -> setupPhoto()
                }
            }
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

    @RequiresApi(Build.VERSION_CODES.O_MR1)
    var getVideoLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data: Intent? = result.data
                val contentURI = data?.data
                try {
                    val fileSize: Long? = contentURI?.let { getVideoFileSize(it) }
                    if (!DashUtils.is_Null(fileSize.toString()) && fileSize!!.toInt() <= 8000000) {
                        binding.ibVideoPicker.setImageResource(R.drawable.video_uploaded)
                        convertToString(contentURI)
                        videoFileName =
                            contentURI.lastPathSegment!! + "." + getFileExtension(contentURI)
                    } else {
                        pop_up_msg(
                            session.getPrefsData(
                                LanguageConstants.cs_note,
                                "Video size must be equal or less than 8mb"
                            )
                        )
                    }

                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }

    private fun setupPhoto() {

        binding.cprogress.visibility = View.VISIBLE
        binding.ibImagePicker.visibility = View.GONE

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val targetSize = 100 * 1024 // 80KB
                val originalFile = File(externalCacheDir, "captured_image.jpg")
                var compressedFile = originalFile
                var quality = 100

                // Resize the image before compressing it
                val bitmap = BitmapFactory.decodeFile(originalFile.path)
                val rotatedBitmap =
                    handleImageRotation(originalFile.path, bitmap) // Handle rotation
                val resizedBitmap = Bitmap.createScaledBitmap(rotatedBitmap, 1024, 2048, true)

                // Save the resized bitmap to a file for further compression
                val resizedFile = File(externalCacheDir, "captured_image.jpg")
                val outputStream = FileOutputStream(resizedFile)
                resizedBitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream)
                outputStream.flush()
                outputStream.close()

                do {
                    compressedFile = Compressor.compress(this@AccidentReportActivity, resizedFile) {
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
                binding.cprogress.visibility = View.GONE
                binding.ibImagePicker.visibility = View.VISIBLE
                binding.ibImagePicker.setBackgroundResource(R.drawable.selectcam)
            }
        }
        imageFileName = "img_" + System.currentTimeMillis() + ".jpg"
    }

    private fun handleImageRotation(imagePath: String, bitmap: Bitmap): Bitmap {
        val exifInterface = ExifInterface(imagePath)
        val orientation = exifInterface.getAttributeInt(
            ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL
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

    override fun onResume() {
        super.onResume()
    }

    fun getLocation(lat: Double, lang: Double) = try {
        val addresses: List<Address>
        val geocoder = Geocoder(this, Locale.getDefault())
        addresses = geocoder.getFromLocation(lat, lang, 1)!!

        // new API changes
        try {
            val lagG: Double = roundTwoDecimals(lang)
            val latG: Double = roundTwoDecimals(lat)
            getdist(this, lagG.toString(), latG.toString())
        } catch (e: Exception) {
            e.printStackTrace()
        }

        stat_Name = addresses[0].adminArea

        if (addresses.isEmpty()) {
            myLocation = resources.getString(R.string.location_not_find)
        } else {
            val add: String = addresses[0].getAddressLine(0)

            myLocation = add
            evLocation.setText(myLocation)
        }
        napixViewModel.getNapixTokenCh(this)
        /*
                val add: String = "addresses[0].getAddressLine(0)"
                myLocation = add
                evLocation.setText(myLocation)
        */

    } catch (e: IOException) {
        myLocation = resources.getString(R.string.location_not_find)
        e.printStackTrace()
    }

    // new API changes
    fun getdist(context: Context, lon: String, lot: String) {
        var callDist = ReverseGeoCoding.getInstance(context)
        val response = callDist.reversegeocoding(lon, lot)
        response.enqueue(object : retrofit2.Callback<ResponseBody> {
            override fun onResponse(call: Call<ResponseBody>?, response: Response<ResponseBody>?) {
                try {
                    val gson = GsonBuilder().create()

                    val disResult =
                        gson.fromJson(response?.body()!!.string(), ReverseModle::class.java)
                    distId = disResult[0].district_lgd.toString()
                    distName = disResult[0].districtname.toString()
                    stat_Name = disResult[0].statename.toString()

                    binding.spnState.setSelection(getIndex(stateList, stat_Name));
                    binding.accProgressBar.visibility = View.GONE

                    binding.spnState.onItemSelectedListener =
                        object : AdapterView.OnItemSelectedListener {
                            override fun onItemSelected(
                                parent: AdapterView<*>?,
                                view: View,
                                position: Int,
                                id: Long
                            ) {
                                val selectedState = stateList[position]

                                if (selectedState.isSentinal && selectedState.isAccident) {
                                    stateValue = if (position == 0) {
                                        "Select State"
                                    } else {
                                        stateList[position].stateCode
                                    }

                                } else {
                                    finish("Report Accident service is not available for " + selectedState.name)
                                }
                            }

                            override fun onNothingSelected(parent: AdapterView<*>?) {
                                // Do nothing
                            }
                        }

                } catch (e: Exception) {
                    Log.e("Error2", "Error")
                }
            }

            override fun onFailure(call: Call<ResponseBody>?, t: Throwable?) {
                Log.e("Error3", "Error")
            }
        })

    }

    private fun getIndex(stateList: ArrayList<AccidentState>, myString: String): Int {
        var index = 0
        try {
            for (i in 0 until stateList.size) {
                if (stateList[i].name.lowercase() == myString.lowercase()) {
                    index = i
                    binding.spnState.isEnabled = false
                }
            }
        } catch (e: Exception) {
        }
        return index
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val parivahan: TextView = d.findViewById(R.id.tv_title)

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun finish(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txtDialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok: TextView = d.findViewById(R.id.pop_up_close)
        val txtView: TextView = d.findViewById(R.id.tv_title)

        txtDialog.text = message

        ok.setOnClickListener {
            d.dismiss()
            finish()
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


        evTime.setOnClickListener {

        }
    }

    private fun pop_up_submitted() {
        try {

            val d = Dialog(this)
            d.setContentView(R.layout.msg_dialog)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

            val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
            val ok_button: TextView = d.findViewById(R.id.pop_up_close)

            txt_dialog.text = "Accident Report has been submitted successfully"

            ok_button.setOnClickListener {
                d.dismiss()
                finish()
            }
            d.show()

        } catch (e: Exception) {
        }
    }


    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<String?>, grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_CODE_IMAGE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //showImageSelectionPopUp()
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

    private fun getVideoFileSize(contentUri: Uri): Long {
        contentResolver.query(contentUri, null, null, null, null).use { cursor ->

            val sizeIndex = cursor!!.getColumnIndex(OpenableColumns.SIZE)
            cursor.moveToFirst()
            return cursor.getLong(sizeIndex)
        }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }


    private fun buildAlertMessageNoGps() {
        val d = Dialog(this)
        d.setContentView(R.layout.enable_gps_location)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val pop_up_allow: TextView = d.findViewById(R.id.pop_up_allow)
        val pop_up_close: TextView = d.findViewById(R.id.pop_up_close)


        pop_up_close.setOnClickListener {
            d.dismiss()
        }

        pop_up_allow.setOnClickListener {
            d.dismiss()

            startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
        }
        d.show()
    }


    @SuppressLint("MissingPermission")
    private fun setLocationListner() {
        val fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this)
        // for getting the current location update after every 2 seconds with high accuracy
        val locationRequest = LocationRequest().setInterval(600000).setFastestInterval(600000)
            .setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY)
        if (ActivityCompat.checkSelfPermission(
                this, Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                this, Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {

            return
        }
        fusedLocationProviderClient.requestLocationUpdates(
            locationRequest, object : LocationCallback() {
                override fun onLocationResult(locationResult: LocationResult) {
                    super.onLocationResult(locationResult)
                    for (location in locationResult.locations) {

                        getLocation(location.latitude, location.longitude)
                    }
                }
            }, Looper.myLooper()
        )
    }

    // new API changes
    private fun roundTwoDecimals(d: Double): Double {
        val twoDForm = DecimalFormat("#.####")
        return java.lang.Double.valueOf(twoDForm.format(d))
    }

    // Camera Video Code
    @SuppressLint("NewApi")
    private fun takeVideoFromCamera() {
        videoType = "videoType"
        imgType = ""
        if (checkCameraPermission(this)) {
            intent = Intent(MediaStore.ACTION_VIDEO_CAPTURE)
            intent.putExtra(MediaStore.EXTRA_SIZE_LIMIT, 8388608L)
            intent.putExtra("return-data", true)
            intent.putExtra(MediaStore.EXTRA_VIDEO_QUALITY, 0); //Low Quality
            // intent.putExtra(MediaStore.EXTRA_SIZE_LIMIT,2097152L);  //2MB
            //intent.putExtra(MediaStore.EXTRA_DURATION_LIMIT,30); //30Seconds
            getVideoLauncher.launch(intent)
        }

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