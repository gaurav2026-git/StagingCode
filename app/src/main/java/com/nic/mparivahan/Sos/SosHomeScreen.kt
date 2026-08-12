package com.nic.mparivahan.Sos

import android.Manifest
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.location.Address
import android.location.Geocoder
import android.location.LocationManager
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Citizen.Utility.GPSTracker
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.Notifications.LocationFactory
import com.nic.mparivahan.Notifications.LocationNotiication
import com.nic.mparivahan.Notifications.LocationRepository
import com.nic.mparivahan.Notifications.LocationViewModel
import com.nic.mparivahan.PushNotification.NaxpToKenService
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivitySosHomeScreenBinding
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import java.io.IOException
import java.util.*

class SosHomeScreen : AppCompatActivity()
{
    private lateinit var binding: ActivitySosHomeScreenBinding
    lateinit var addcontactdetails: LinearLayout
    lateinit var nexgenarrow: LinearLayout
    lateinit var contact_amblunce: LinearLayout
    private val CALL_PERMISSION_CODE = 24
    lateinit var tapNotify: LinearLayout
    private val LOCATION_PERMISSION_CODE = 23
    lateinit var myLocation: String
    lateinit var mLocationViewModel: LocationViewModel
    lateinit var mLocationNotification : LocationNotiication
    lateinit var sessionManager: UserSessionManager
    lateinit var session: LanguageKeySession
    lateinit var pDialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySosHomeScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        session = LanguageKeySession(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(session.getPrefsData(LanguageConstants.label_challan_please_wait, "Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)


        LanguageChange.sosHome(this@SosHomeScreen, binding)

        sessionManager = UserSessionManager(this)
        mLocationNotification = LocationNotiication.getInstance(this@SosHomeScreen)

        mLocationViewModel = ViewModelProvider(
            this,  LocationFactory(LocationRepository(mLocationNotification))
        ).get(LocationViewModel::class.java)

        addcontactdetails = findViewById(R.id.addcontactdetails)
        contact_amblunce = findViewById(R.id.contact_amblunce)
        nexgenarrow = findViewById(R.id.nexgenarrow)
        tapNotify = findViewById(R.id.tap_notify)

        addcontactdetails.setOnClickListener {
            val intent = Intent(this, AddContactScreen::class.java)
            startActivity(intent)
        }

        nexgenarrow.setOnClickListener {
            finish()
        }

        contact_amblunce.setOnClickListener(View.OnClickListener {

            if (isCallAllowed()) {
                callHelpDesk()
                return@OnClickListener
            }
            callPermission()

        })

        mLocationViewModel.mLocation.observe(this) {
            try {
                pDialog.dismiss()

                if(it.statusCode.equals("SOS001",true))
                {
                    pop_up_msg(it.statusDesc.toString())
                }
                else
                {
                    pop_up_msg(it.statusDesc.toString())

                }
            } catch (error: Exception) {
            }
        }


        mLocationViewModel.errorMessage.observe(this) {
            try
            {
                pDialog.dismiss()
                pop_up_msg(session.getPrefsData(LanguageConstants.LABEL_NOT_FIND_LOCATION, "Not able to find your location\\nTry after some time"))
            }
            catch (error: Exception)
            {
                error.printStackTrace()
            }
        }

        tapNotify.setOnClickListener {
            try
            {
                pDialog.show()

                val locationManager =  getSystemService(Context.LOCATION_SERVICE) as LocationManager
                if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER))
                {
                    if (isLocationAllowed())
                    {
                        val gpsTracker = GPSTracker(this)
                        if (gpsTracker.latitude != null && gpsTracker.longitude != null && myLocation != null)
                        {
                            if (myLocation == resources.getString(R.string.location_not_find))
                            {
                                pDialog.dismiss()
                                pop_up_msg(myLocation)
                            }
                            else
                            {
                                mLocationViewModel.submitLocationNotification(sessionManager.getID().toInt(), myLocation)


                            }
                        }
                        else
                        {
                            pDialog.dismiss()
                            pop_up_msg(session.getPrefsData(LanguageConstants.LABEL_NOT_FIND_LOCATION, "Not able to find your location\\nTry after some time"))
                        }
                    }
                    else
                    {
                        pDialog.dismiss()

                        pop_up_msg_Inform(session.getPrefsData(LanguageConstants.LABEL_LOCATION, "Location"))
                    }
                }
                else
                {
                    pDialog.dismiss()
                    pop_up_msg_loc(session.getPrefsData(LanguageConstants.LABEL_TURN_ON_LOCATION,"Your location is off\nPlease turn on your location"))
                }

            }
            catch (e: Exception)
            {
                e.printStackTrace()
            }
        }

    }

    private fun isCallAllowed(): Boolean {
        val result: Int = androidx.core.content.ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.CALL_PHONE
        )
        return result == PackageManager.PERMISSION_GRANTED
    }


    private fun callPermission() {
        if (androidx.core.app.ActivityCompat.shouldShowRequestPermissionRationale(
                this, Manifest.permission.CALL_PHONE
            )
        ) {
        }
        androidx.core.app.ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.CALL_PHONE),
            CALL_PERMISSION_CODE
        )
    }


    fun callHelpDesk() {
        val number = "102"
        val callIntent = Intent(Intent.ACTION_CALL)
        callIntent.data = Uri.parse("tel:$number")
        startActivity(callIntent)
    }


    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
/*
        if (requestCode == STORAGE_PERMISSION_CODE) {

            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                callHelpDesk()
            } else {
                Toast.makeText(this, "Oops you just denied the permission", Toast.LENGTH_LONG)
                    .show()
            }
        }
*/
       // Log.v("Request Code", requestCode.toString())
        if (requestCode == LOCATION_PERMISSION_CODE) {
            if (grantResults.size > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            } else {
                pop_up_msg_loc(session.getPrefsData(LanguageConstants.LABEL_LOC_PERMISSION_REQUIRED, "Location permission Required\nAllow mParivahan App to detect your location"))
            }
        }else if (requestCode == CALL_PERMISSION_CODE){
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                callHelpDesk()
            } else {
                popUpMsgCall(session.getPrefsData(LanguageConstants.LABEL_PHONE_PERMISSION_REQUIRED_TO_CALL, "Phone permission Required to make call"))
            }

        }
    }

    private fun isLocationAllowed(): Boolean {
        val result: Int = androidx.core.content.ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        )
        return result == PackageManager.PERMISSION_GRANTED
    }


    private fun locationPermission() {
        if (androidx.core.app.ActivityCompat.shouldShowRequestPermissionRationale(
                this, Manifest.permission.ACCESS_FINE_LOCATION
            )
        ) {
        }
        androidx.core.app.ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
            LOCATION_PERMISSION_CODE
        )
    }

    private fun pop_up_msg_loc(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message
        val parivahan = d.findViewById(R.id.tv_title) as TextView
        parivahan.text = session.getPrefsData( LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        ok_button.text = session.getPrefsData( LanguageConstants.BTN_OK,"Ok")
        ok_button.setOnClickListener {
            val callGPSSettingIntent = Intent(
                Settings.ACTION_LOCATION_SOURCE_SETTINGS
            )
            startActivity(callGPSSettingIntent)
            d.dismiss()
        }

        d.show()
    }

    private fun popUpMsgCall(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message
        val parivahan = d.findViewById(R.id.tv_title) as TextView
        parivahan.text = session.getPrefsData( LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        ok_button.text = session.getPrefsData( LanguageConstants.BTN_OK,"Ok")

        ok_button.setOnClickListener {
            d.dismiss()
        }

        d.show()
    }

    fun getLocation(lat: Double, lang: Double) = try {
        val addresses: List<Address>
        val geocoder = Geocoder(this, Locale.getDefault())
        addresses = geocoder.getFromLocation(lat, lang, 1) as List<Address>

        if (addresses.isEmpty()) {
            myLocation = session.getPrefsData(LanguageConstants.LABEL_NOT_FIND_LOCATION, resources.getString(R.string.location_not_find))
                .toString()
        } else {
            val add: String = addresses[0].getAddressLine(0)
            myLocation = add
           // Toast.makeText(this, myLocation, Toast.LENGTH_LONG).show()
        }
    } catch (e: IOException) {
        myLocation = session.getPrefsData(LanguageConstants.LABEL_NOT_FIND_LOCATION, resources.getString(R.string.location_not_find))
            .toString()
        e.printStackTrace()
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message
        val title = d.findViewById(R.id.tv_title) as TextView
        ok_button.text = session.getPrefsData( LanguageConstants.BTN_OK,"Ok")
        title.text = session.getPrefsData( LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    override fun onResume() {
        super.onResume()
        try
        {
            if(CheckConnection.checkForInternet(this))
            {
                NaxpToKenService.NapixToken(this)
            }
        }
        catch (e:Exception)
        {
            e.printStackTrace()
        }

        val gpsTracker = GPSTracker(this)
        getLocation(gpsTracker.latitude, gpsTracker.longitude)
    }


    private fun languageData() {

        binding.tvCitizenSentinel.text = session.getPrefsData(LanguageKey.title_emergency_service,"Emergency Service")
        binding.createEmergProfile.text = session.getPrefsData(LanguageKey.title_create_emerg_profile,"Create Emergency Profile")
        binding.tvEmergNote.text = session.getPrefsData(LanguageKey.note_quick_emerg_contact,"For quick access during an emergency, add emergency contact and medical services")
        binding.tvReportTrafficViolation.text = session.getPrefsData(LanguageKey.butt_manage_contact,"Manage Contact")
        binding.tvCallAmbulance.text = session.getPrefsData(LanguageKey.butt_call_ambulance,"Call Ambulance")
        binding.tvTapDial.text = session.getPrefsData(LanguageKey.butt_tap_here_dial,"Tap here to dial 102")
        binding.tvTapNotifyContact.text = session.getPrefsData(LanguageKey.butt_tap_notify_contact,"Tap To Notify Contacts")

    }



    // pop for informa to user about location -->
    private fun pop_up_msg_Inform(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.informlocation)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.accept) as TextView
        val deny = d.findViewById(R.id.deny) as TextView

        // txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            locationPermission()


        }

        deny.setOnClickListener {
            d.dismiss()
          //  locationPermission()


        }


        d.show()
    }

}