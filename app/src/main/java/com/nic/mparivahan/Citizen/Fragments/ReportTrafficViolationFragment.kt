package com.nic.mparivahan.Citizen.Fragments

import android.app.*
import android.app.Activity.RESULT_OK
import android.content.Context
import android.content.Context.LOCATION_SERVICE
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.location.LocationManager
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.provider.Settings
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.google.android.gms.common.api.GoogleApiClient
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.nic.mparivahan.Citizen.Adapters.CitizenStateAdapter
import com.nic.mparivahan.Citizen.Adapters.OffenceAdapter
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Models.MparOffence
import com.nic.mparivahan.Citizen.Models.Name
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.Utility.GPSTracker
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.FragmentReportTrafficViolationBinding
import java.text.SimpleDateFormat
import java.util.*


class ReportTrafficViolationFragment : Fragment(), OnMapReadyCallback {

    private var _binding: FragmentReportTrafficViolationBinding? = null

    private val binding get() = _binding!!
    private val REQUEST_CODE = 200
    private val REQUEST_VIDEO_CAPTURE = 1

    lateinit var mOffenceViewModel: OffenceViewModel
    lateinit var mOffenceInterface : OffenceInterface
    lateinit var sessionManager: UserSessionManager
    lateinit var myLocation: String
    var cal = Calendar.getInstance()
    lateinit var googleApiClient: GoogleApiClient
    lateinit var mContext: Context
    private val LOCATION_PERMISSION_CODE = 23
    lateinit var pDialog: ProgressDialog

    lateinit var offencesList: ArrayList<MparOffence>
    var mSelectedValue: Int = 0
    var offenceId: Int = 0

    lateinit var stateList: ArrayList<Name>
    lateinit var stateValue: String


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentReportTrafficViolationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        mContext = this.requireActivity()
        sessionManager = UserSessionManager(this.requireActivity())
        mOffenceInterface = OffenceInterface.getInstance(this.requireActivity())
        binding.mapvReportTrafficViolationPage.onCreate(savedInstanceState)

        binding.evCalenderPicker.setText(SimpleDateFormat("dd-MM-yyyy").format(System.currentTimeMillis()))
        binding.evTimePicker.setText(SimpleDateFormat("HH:mm").format(System.currentTimeMillis()))

//        capturePhoto()

        getTime(binding.evTimePicker, requireContext())

        mOffenceViewModel = ViewModelProvider(
            this,
            OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        ).get(OffenceViewModel::class.java)

        pDialog = ProgressDialog(this.requireActivity())
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

       // mOffenceViewModel.offences(stateValue)

        mOffenceViewModel.offences.observe(
            viewLifecycleOwner,
            androidx.lifecycle.Observer {
                offencesList = it.mparOffenceList as ArrayList<MparOffence>
                offencesList.add(0, MparOffence("Select violation", 0,0,"0"))
                val adapter = OffenceAdapter(this.requireActivity(), offencesList as ArrayList<MparOffence?>?)
                binding.appOption.adapter = adapter

            })

        binding.appOption.setOnItemSelectedListener(object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                mSelectedValue = i
                offenceId = offencesList[i].offenceId
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        })

        binding.spnState.setOnItemSelectedListener(object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                if (i == 0) {
                    stateValue = "Select State"
                } else {
                    stateValue = stateList[i].stateCode
                }
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        })

        binding.llDashboard.setOnClickListener {
            val fragment = TrafficDashboard()
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.main_activity_fragmentContainer, fragment)
                ?.commit()
        }

        binding.cvComplaintStatus.setOnClickListener {
            val fragment = ComplaintListFragment()
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.main_activity_fragmentContainer, fragment)
                ?.commit()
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
                    binding.evCalenderPicker.setText(dayOfMonth.toString() + "-" + (month + 1) + "-" + year.toString())
                },
                mDay, mMonth, mYear
            )
            datePickerDialog.datePicker.minDate = c.timeInMillis
            datePickerDialog.show()
        })
        binding.complainReg.setOnClickListener {

            if (mSelectedValue == 0) {
                pop_up_msg("Please select violation type")
            } else if (binding.evVehicleNo.text.isEmpty() || binding.evVehicleNo.text.length < 4) {
                binding.evVehicleNo.requestFocus()
                pop_up_msg(this.requireActivity().resources.getString(R.string.rc_text))
            } else if (!binding.evVehicleNo.text.toString().matches("[a-zA-Z0-9]*".toRegex())) {
                binding.evVehicleNo.requestFocus()
                pop_up_msg(this.requireActivity().resources.getString(R.string.rc_text))
            } else if (binding.evLocation.text.isEmpty()) {
                binding.evLocation.requestFocus()
                pop_up_msg("Please enter location")
            } else if (stateValue == this.requireActivity().resources.getString(R.string.select_state)) {
                pop_up_msg("Please select state")
            } else if (binding.editTextTextPersonName11.text.isEmpty()) {
                pop_up_msg("Please enter comments")
            } else {
                pDialog = ProgressDialog(this.requireActivity())
                pDialog.setMessage("Please wait...")
                pDialog.setCancelable(false)
                pDialog.setCanceledOnTouchOutside(false)

                val locationManager =
                    this.requireActivity().getSystemService(LOCATION_SERVICE) as LocationManager

                if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
                    val gpsTracker = GPSTracker(this.requireActivity())
                    // getLocation(gpsTracker.latitude, gpsTracker.longitude)
                    if (gpsTracker.latitude != null && gpsTracker.longitude != null && myLocation != null) {
                        if (myLocation == this.requireActivity().resources.getString(R.string.location_not_find)) {
                            pop_up_msg(this.requireActivity().resources.getString(R.string.location_not_find))
                        } else {

                           /* mOffenceViewModel.submitOffenceReport(
                                sessionManager.getID(),
                                "1",
                                myLocation,
                                gpsTracker.latitude.toString(),
                                binding.evLocation.text.toString(),
                                gpsTracker.longitude.toString(),
                                offenceId,
                                binding.evVehicleNo.text.toString(),
                                binding.editTextTextPersonName11.text.toString(),
                                stateValue,
                                sessionManager.getName()
                            )*/
                        }
                    } else {
                        pop_up_msg(this.requireActivity().resources.getString(R.string.location_not_find))
                    }
                } else {
                    pop_up_msg_loc("Your location is off\nPlease turn on your location")
                }
            }
        }

        mOffenceViewModel.mSubmitOffenceReport.observe(
            viewLifecycleOwner,
            androidx.lifecycle.Observer {
                pDialog.dismiss()
                if (it.statusCode == "TRV001") {
                    pop_up_msg("Offence submitted successfully")
/*
                    val fragment = ComplaintListFragment()
                    activity?.supportFragmentManager?.beginTransaction()
                        ?.replace(R.id.main_activity_fragmentContainer, fragment)
                        ?.commit()
*/
                } else {
                    pop_up_msg(it.statusDesc)
                }
            })

        mOffenceViewModel.errorMessage.observe(viewLifecycleOwner, androidx.lifecycle.Observer
        {
           // Log.e("error", it.toString())
            pDialog.dismiss()
            pop_up_msg("Something went wrong\nPlease try after some time!")
        })


        mOffenceViewModel.getStates("1")

        mOffenceViewModel.getStates.observe(this.requireActivity(), androidx.lifecycle.Observer {
            try {
                if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                    pDialog.dismiss()

                    stateList = it.states as ArrayList<Name>
                    stateList.add(
                        0,   Name( this.requireActivity().resources.getString(R.string.select_state),  "0",false
                        )
                    )
                    val stateAdapter =  CitizenStateAdapter(this.requireActivity(), stateList as ArrayList<Name?>?)
                    binding.spnState.adapter = stateAdapter
                } else {
                    pDialog.dismiss()
                }
            } catch (error: Exception) {
                pDialog.dismiss()
                error.printStackTrace()

            }
        })

        mOffenceViewModel.errorStates.observe(this.requireActivity(), androidx.lifecycle.Observer {
            pDialog.dismiss()
        })


        binding.llDashboard.setOnClickListener {
            val fragment = TrafficDashboard()
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.main_activity_fragmentContainer, fragment)
                ?.addToBackStack(null)?.commit()
        }

        binding.cvComplaintStatus.setOnClickListener {
            val fragment = ComplaintListFragment()
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.main_activity_fragmentContainer, fragment)
                ?.commit()
        }

    }

    override fun onResume() {
        super.onResume()
        val gpsTracker = GPSTracker(this.requireActivity())
     //   getLocation(gpsTracker.latitude, gpsTracker.longitude)
//        binding.mapvReportTrafficViolationPage.onResume()
//        binding.mapvReportTrafficViolationPage.getMapAsync(this)

    }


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
//        }
//    } catch (e: IOException) {
//        myLocation = this.requireActivity().resources.getString(R.string.location_not_find)
//        e.printStackTrace()
//    }

    override fun onMapReady(googleMap: GoogleMap) {
//        val gpsTracker = GPSTracker(this.requireActivity())
//
//        if (gpsTracker.latitude != null && gpsTracker.longitude != null) {
//            googleMap.addMarker(
//                MarkerOptions().position(LatLng(gpsTracker.latitude, gpsTracker.longitude))
//                    .title("location")
//            )
//            val latlng = LatLng(gpsTracker.latitude.toDouble(), gpsTracker.longitude.toDouble())
//            googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latlng, 15F))
//
//            //googleMap.animateCamera(CameraUpdateFactory.zoomBy(13F));
//        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, intent: Intent?) {
        super.onActivityResult(requestCode, resultCode, intent)
        if (resultCode == Activity.RESULT_OK && requestCode == REQUEST_CODE && intent != null) {
//            imageView.setImageBitmap(data.extras.get("data") as Bitmap)
        }
        if (requestCode == REQUEST_VIDEO_CAPTURE && resultCode == RESULT_OK) {
            val videoUri: Uri? = intent?.data
//            videoView.setVideoURI(videoUri)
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

}






