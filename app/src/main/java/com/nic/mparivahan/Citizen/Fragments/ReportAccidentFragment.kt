package com.nic.mparivahan.Citizen.Fragments

import android.app.*
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.location.Address
import android.location.Geocoder
import android.location.LocationManager
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.provider.Settings
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.Utility.GPSTracker
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.FragmentReportAccidentBinding
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.*


class ReportAccidentFragment : Fragment(), OnMapReadyCallback {

    private var _binding: FragmentReportAccidentBinding? = null
    private val binding get() = _binding!!
    private val REQUEST_CODE = 200
    private val REQUEST_VIDEO_CAPTURE = 1

    lateinit var mOffenceViewModel: OffenceViewModel
    lateinit var mOffenceInterface: OffenceInterface
    lateinit var sessionManager: UserSessionManager
    lateinit var myLocation: String
    var cal = Calendar.getInstance()
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentReportAccidentBinding.inflate(inflater, container, false)

        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.mapvReportTrafficViolationPage.onCreate(savedInstanceState)

        sessionManager = UserSessionManager(this.requireActivity())
        mOffenceInterface = OffenceInterface.getInstance(this.requireActivity())
//        capturePhoto()

        binding.evCalenderPicker.text =
            SimpleDateFormat("dd-MM-yyyy").format(System.currentTimeMillis())
        binding.evTimePicker.text = SimpleDateFormat("HH:mm").format(System.currentTimeMillis())

        getTime(binding.evTimePicker, requireContext())

        mOffenceViewModel = ViewModelProvider(
            this, OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        ).get(OffenceViewModel::class.java)

        binding.llAccReport.setOnClickListener {
            val fragment = AccidentReportListFragment()
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.main_activity_fragmentContainer, fragment)
                ?.commit()

        }

        binding.llDashboard.setOnClickListener {
            val fragment = AccidentDashboard()
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.main_activity_fragmentContainer, fragment)
                ?.addToBackStack(null)?.commit()

        }

        binding.evCalenderPicker.setOnClickListener(View.OnClickListener {
            val c = Calendar.getInstance()
            var mYear = c[Calendar.YEAR]
            var mMonth = c[Calendar.MONTH]
            c.add(Calendar.DAY_OF_YEAR, 1)
            var mDay = c[Calendar.DAY_OF_MONTH]
            val datePickerDialog = DatePickerDialog(
                mContext,
                { view, year, month, dayOfMonth ->
                    binding.evCalenderPicker.text =
                        dayOfMonth.toString() + "-" + (month + 1) + "-" + year.toString()
                },
                mDay, mMonth, mYear
            )
            datePickerDialog.datePicker.minDate = c.timeInMillis
            datePickerDialog.show()
        })

        binding.submitAccReport.setOnClickListener {

            if (binding.evVehicleNo.text.isEmpty() || binding.evVehicleNo.text.length < 4) {
                binding.evVehicleNo.requestFocus()
                pop_up_msg(this.requireActivity().resources.getString(R.string.rc_text))
            } else if (!binding.evVehicleNo.text.toString().matches("[a-zA-Z0-9]*".toRegex())) {
                binding.evVehicleNo.requestFocus()
                pop_up_msg(this.requireActivity().resources.getString(R.string.rc_text))
            } else if (binding.evLocation.text.isEmpty()) {
                binding.evLocation.requestFocus()
                pop_up_msg("Please enter location")
            } else if (binding.editTextTextPersonName11.text.isEmpty()) {
                pop_up_msg("Please enter comments")
            } else {

                pDialog = ProgressDialog(this.requireActivity())
                pDialog.setMessage("Please wait...")
                pDialog.setCancelable(false)
                pDialog.setCanceledOnTouchOutside(false)

                val locationManager =
                    this.requireActivity()
                        .getSystemService(Context.LOCATION_SERVICE) as LocationManager

                if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {

                    val gpsTracker = GPSTracker(this.requireActivity())

                    if (gpsTracker.latitude != null && gpsTracker.longitude != null && myLocation != null) {
                        if (myLocation == this.requireActivity().resources.getString(R.string.location_not_find)) {
                            pop_up_msg(this.requireActivity().resources.getString(R.string.location_not_find))

                        } else {
                            val mId = Settings.Secure.getString(
                                mContext.contentResolver,
                                Settings.Secure.ANDROID_ID
                            )
                            mOffenceViewModel.submitAccReport(
                                sessionManager.getID(),
                                "1",
                                myLocation,
                                gpsTracker.latitude.toString(),
                                binding.evLocation.text.toString(),
                                gpsTracker.longitude.toString(),
                                binding.evVehicleNo.text.toString(),
                                binding.editTextTextPersonName11.text.toString(),
                                sessionManager.getStateCode(),
                                sessionManager.getName(), "", "", "", "", false,
                                mId, sessionManager.getMobileNo(), sessionManager.getCitizenToken()
                            )
                        }
                    } else {
                        pop_up_msg(this.requireActivity().resources.getString(R.string.location_not_find))
                    }
                } else {
                    pop_up_msg_loc("Your location is off\nPlease turn on your location")
                }

            }
        }

        mOffenceViewModel.mSubmitAccReport.observe(
            viewLifecycleOwner,
            androidx.lifecycle.Observer {
                pDialog.dismiss()
                if (it.statusCode == "ACCD001") {
                    pop_up_msg("Report submitted successfully")

                    val fragment = AccidentReportListFragment()
                    activity?.supportFragmentManager?.beginTransaction()
                        ?.replace(R.id.main_activity_fragmentContainer, fragment)
                        ?.commit()

                } else {
                    pop_up_msg(it.statusDesc)
                }
            })

        mOffenceViewModel.mSubmitAccError.observe(viewLifecycleOwner, androidx.lifecycle.Observer
        {
            pDialog.dismiss()
            pop_up_msg("Something went wrong\nPlease try after some time!")
        })

    }

    override fun onResume() {
        super.onResume()
        val gpsTracker = GPSTracker(this.requireActivity())
        //  getLocation(gpsTracker.latitude, gpsTracker.longitude)
//        binding.mapvReportTrafficViolationPage.onResume()
//        binding.mapvReportTrafficViolationPage.getMapAsync(this)

    }


    override fun onMapReady(googleMap: GoogleMap) {
        val gpsTracker = GPSTracker(this.requireActivity())

        if (gpsTracker.latitude != null && gpsTracker.longitude != null) {
            googleMap.addMarker(
                MarkerOptions().position(LatLng(gpsTracker.latitude, gpsTracker.longitude))
                    .title("location")
            )
            val latlng = LatLng(gpsTracker.latitude.toDouble(), gpsTracker.longitude.toDouble())
            googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latlng, 15F))
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, intent: Intent?) {
        super.onActivityResult(requestCode, resultCode, intent)
        if (resultCode == Activity.RESULT_OK && requestCode == REQUEST_CODE && intent != null) {
        }
        if (requestCode == REQUEST_VIDEO_CAPTURE && resultCode == Activity.RESULT_OK) {
            val videoUri: Uri? = intent?.data
        }
    }

    fun capturePhoto() {
        binding.ibImagePicker.setOnClickListener {
            val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            startActivityForResult(cameraIntent, REQUEST_CODE)
        }
    }

    fun getTime(textView: TextView, context: Context) {
        val cal = Calendar.getInstance()

        val timeSetListener = TimePickerDialog.OnTimeSetListener { timePicker, hour, minute ->
            cal.set(Calendar.HOUR_OF_DAY, hour)
            cal.set(Calendar.MINUTE, minute)


            val myFormat = "HH:mm" // mention the format you need
            val sdf = SimpleDateFormat(myFormat, Locale.US)
            binding.evTimePicker.setText(sdf.format(cal.time))
        }


        binding.evTimePicker.setOnClickListener {
            TimePickerDialog(
                requireContext(), timeSetListener,
                cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true
            ).show()
            binding.evTimePicker.setText(cal.time.toString())
        }
    }

//    fun getLocation(lat: Double, lang: Double) = try {
//        var addresses: List<Address>
//        var geocoder = Geocoder(this.requireActivity(), Locale.getDefault())
//        addresses = geocoder.getFromLocation(lat, lang, 1)
//
//        if (addresses.isEmpty()) {
//            myLocation = this.requireActivity().resources.getString(R.string.location_not_find)
//        } else {
//            val add: String = addresses[0].getAddressLine(0)
//            val city: String = addresses[0].getLocality()
//            val state: String = addresses[0].getAdminArea()
//            val country: String = addresses[0].getCountryName()
//            myLocation = "$add $city $state $country"
//            binding.evLocation.setText(myLocation)
//            //db.addLocation(new DbPojo(myLocation, lat, lang));
//        }
//    } catch (e: IOException) {
//        myLocation = this.requireActivity().resources.getString(R.string.location_not_find)
//        e.printStackTrace()
//    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this.requireActivity())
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

    private fun pop_up_msg_loc(message: String?) {
        val d = Dialog(this.requireActivity())
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {
            val callGPSSettingIntent = Intent(
                Settings.ACTION_LOCATION_SOURCE_SETTINGS
            )
            startActivity(callGPSSettingIntent)
            d.dismiss()
        }
        d.show()
    }

}