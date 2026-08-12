package com.nic.mparivahan.Citizen.Activities

import android.Manifest
import android.app.Dialog
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import com.nic.mparivahan.Citizen.Fragments.AccidentDashboard
import com.nic.mparivahan.Citizen.Fragments.ReportAccidentFragment
import com.nic.mparivahan.R
import com.nic.mparivahan.Citizen.Fragments.ReportTrafficViolationFragment
import com.nic.mparivahan.Citizen.Fragments.TrafficDashboard
import com.nic.mparivahan.databinding.ActivityMainBinding
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.Session.LanguageKeySession

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    lateinit var frag: Fragment
    private val LOCATION_PERMISSION_CODE = 23
    lateinit var mvvm_back: ImageView
	lateinit var session: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(LayoutInflater.from(this))
        setContentView(binding.root)
		
		///session = LanguageKeySession(this)

        mvvm_back = findViewById(R.id.mvvm_back)
        mvvm_back.setOnClickListener { finish() }

        if (isLocationAllowed()) {

            var Callflag: Int = intent.getIntExtra("Callflag", 0)
            if (Callflag == 0) {
                frag = TrafficDashboard()
            }

            if (Callflag == 1) {
                frag = AccidentDashboard()
            }

            val manager: FragmentManager = supportFragmentManager
            val transaction: FragmentTransaction = manager.beginTransaction()
            transaction.add(R.id.main_activity_fragmentContainer, frag)
            transaction.commit()
        } else {
            locationPermission()
        }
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

    private fun isLocationAllowed(): Boolean {
        val result: Int = androidx.core.content.ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        )
        return result == PackageManager.PERMISSION_GRANTED
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == LOCATION_PERMISSION_CODE) {

            if (grantResults.size > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                var Callflag: Int = intent.getIntExtra("Callflag", 0)
                if (Callflag == 0) {
                    frag = ReportTrafficViolationFragment()
                }

                if (Callflag == 1) {
                    frag = ReportAccidentFragment()
                }

                val manager: FragmentManager = supportFragmentManager
                val transaction: FragmentTransaction = manager.beginTransaction()
                transaction.add(R.id.main_activity_fragmentContainer, frag)
                transaction.commit()
            } else {
                pop_up_msg("Location permission Required,Allow mParivahan App to detect your location")
            }
        }
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.location_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val pop_up_allow = d.findViewById(R.id.pop_up_allow) as TextView
        val pop_up_close = d.findViewById(R.id.pop_up_close) as TextView

        val parivahan = d.findViewById(R.id.tv_title) as TextView

        //parivahan.text = session.getPrefsData( LanguageKey.label_log_mparivahan,"mParivahan")
        //pop_up_allow.text = session.getPrefsData( LanguageKey.label_acci_allow_loc_perm,"Allow location Permission")
        //pop_up_close.text = session.getPrefsData( LanguageKey.button_cancel,"Cancel")

        txt_dialog.text = message

        /*when (message) {
            "Location permission Required,Allow mParivahan App to detect your location" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_acci_loc_permi_regrd, "Location permission Required,Allow mParivahan App to detect your location")
            }

        }*/

        pop_up_close.setOnClickListener {
            d.dismiss()
            finish()
        }

        pop_up_allow.setOnClickListener {
            d.dismiss()
            if (isLocationAllowed()) {
                frag = ReportAccidentFragment()
                val manager: FragmentManager = supportFragmentManager
                val transaction: FragmentTransaction = manager.beginTransaction()
                transaction.add(R.id.main_activity_fragmentContainer, frag)
                transaction.commit()
            } else {
                locationPermission()
            }
        }
        d.show()
    }

    override fun onBackPressed() {
        finish()
        super.onBackPressed()
    }
}