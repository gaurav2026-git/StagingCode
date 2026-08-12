package com.nic.mparivahan.NearByPlaces

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.*
import com.nic.mparivahan.Conts.LanguageChange.Companion.nearPlaces
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityNearByPlacesBinding

class NearByPlaces : AppCompatActivity() {

    //lateinit var features: TextView
    lateinit var nearRTO: RelativeLayout
    lateinit var nearPUCC: RelativeLayout
    lateinit var nearFuelPump: RelativeLayout
    lateinit var nearHospital: RelativeLayout
    lateinit var mvvm_back: ImageView
    lateinit var context: Context
    lateinit var session: LanguageKeySession
    private lateinit var binding: ActivityNearByPlacesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNearByPlacesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        context = this@NearByPlaces
        nearPlaces(context, binding)
        getId()
    }

    private fun getId() {
        mvvm_back = findViewById(R.id.mvvm_Back)
        mvvm_back.setOnClickListener {
            finish()
        }

        nearPUCC = findViewById(R.id.nearestPollutionRl)
        nearRTO = findViewById(R.id.nearestRTORl)
        nearFuelPump = findViewById(R.id.nearestfuelPumpRl)
        nearHospital = findViewById(R.id.nearHospitalRl)
        //features = findViewById(R.id.txt_salient)

        nearPUCC.setOnClickListener {
            val installed1 = appInstalledOrNot("com.google.android.apps.maps", context)
            if (installed1) {
                //Uri mapUri = Uri.parse("geo:0,0?q=" + Uri.encode("Nearest RTO office"));
                val mapUri =
                    Uri.parse("geo:0,0?q=" + Uri.encode("Nearest Pollution Checking Center"))
                val mapIntent = Intent(Intent.ACTION_VIEW, mapUri)
                mapIntent.setPackage("com.google.android.apps.maps")
                context.startActivity(mapIntent)
                (context as Activity).overridePendingTransition(
                    R.anim.activity_back_in,
                    R.anim.activity_back_out
                )
            } else {
                try {
                    val viewIntent = Intent(
                        "android.intent.action.VIEW",
                        Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.apps.maps")
                    )
                    (context as Activity).overridePendingTransition(
                        R.anim.activity_back_in,
                        R.anim.activity_back_out
                    )
                    context.startActivity(viewIntent)
                } catch (e: java.lang.Exception) {
                    Toast.makeText(context, "Unable to Connect Try Again...", Toast.LENGTH_LONG)
                        .show()
                    e.printStackTrace()
                }
            }
        }

        nearRTO.setOnClickListener {

            val installed1: Boolean = appInstalledOrNot("com.google.android.apps.maps", context)
            if (installed1) {
                val mapUri = Uri.parse("geo:0,0?q=" + Uri.encode("Nearest RTO office"))
                val mapIntent = Intent(Intent.ACTION_VIEW, mapUri)
                mapIntent.setPackage("com.google.android.apps.maps")
                context.startActivity(mapIntent)
                (context as Activity).overridePendingTransition(
                    R.anim.activity_back_in,
                    R.anim.activity_back_out
                )
            } else {
                try {
                    val viewIntent = Intent(
                        "android.intent.action.VIEW",
                        Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.apps.maps")
                    )
                    (context as Activity).overridePendingTransition(
                        R.anim.activity_back_in,
                        R.anim.activity_back_out
                    )
                    context.startActivity(viewIntent)
                } catch (e: Exception) {
                    Toast.makeText(context, "Unable to Connect Try Again...", Toast.LENGTH_LONG)
                        .show()
                    e.printStackTrace()
                }
            }

        }

        /*features.setOnClickListener {
            val installed1 = appInstalledOrNot("com.google.android.youtube", this@NearByPlaces)
            if (installed1) {
                val id = "d0JuFxJIukc"
                val intent = Intent(
                    Intent.ACTION_VIEW, Uri.parse(
                        "vnd.youtube://$id"
                    )
                )
                try {
                    this@NearByPlaces.startActivity(intent)
                } catch (ex: ActivityNotFoundException) {
                }
            } else {
                try {
                    val viewIntent = Intent(
                        "android.intent.action.VIEW",
                        Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.youtube&hl=en")
                    )
                    this@NearByPlaces.startActivity(viewIntent)
                } catch (e: java.lang.Exception) {
                    Toast.makeText(context, "Unable to Connect Try Again...", Toast.LENGTH_LONG)
                        .show();
                    e.printStackTrace()
                }
            }

        }*/

        nearFuelPump.setOnClickListener {

            val installed1: Boolean = appInstalledOrNot("com.google.android.apps.maps", context)
            if (installed1) {
                val mapUri = Uri.parse("geo:0,0?q=" + Uri.encode("Fuel Pump"))
                val mapIntent = Intent(Intent.ACTION_VIEW, mapUri)
                mapIntent.setPackage("com.google.android.apps.maps")
                context.startActivity(mapIntent)
                (context as Activity).overridePendingTransition(
                    R.anim.activity_back_in,
                    R.anim.activity_back_out
                )
            } else {
                try {
                    val viewIntent = Intent(
                        "android.intent.action.VIEW",
                        Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.apps.maps")
                    )
                    (context as Activity).overridePendingTransition(
                        R.anim.activity_back_in,
                        R.anim.activity_back_out
                    )
                    context.startActivity(viewIntent)
                } catch (e: Exception) {
                    Toast.makeText(context, "Unable to Connect Try Again...", Toast.LENGTH_LONG)
                        .show()
                    e.printStackTrace()
                }
            }

        }


        nearHospital.setOnClickListener {

            val installed1: Boolean = appInstalledOrNot("com.google.android.apps.maps", context)
            if (installed1) {
                val mapUri = Uri.parse("geo:0,0?q=" + Uri.encode("Hospital"))
                val mapIntent = Intent(Intent.ACTION_VIEW, mapUri)
                mapIntent.setPackage("com.google.android.apps.maps")
                context.startActivity(mapIntent)
                (context as Activity).overridePendingTransition(
                    R.anim.activity_back_in,
                    R.anim.activity_back_out
                )
            } else {
                try {
                    val viewIntent = Intent(
                        "android.intent.action.VIEW",
                        Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.apps.maps")
                    )
                    (context as Activity).overridePendingTransition(
                        R.anim.activity_back_in,
                        R.anim.activity_back_out
                    )
                    context.startActivity(viewIntent)
                } catch (e: Exception) {
                    Toast.makeText(context, "Unable to Connect Try Again...", Toast.LENGTH_LONG)
                        .show()
                    e.printStackTrace()
                }
            }

        }


    }

    fun appInstalledOrNot(uri: String?, context: Context): Boolean {
        val pm = context.packageManager
        try {
            pm.getPackageInfo(uri!!, PackageManager.GET_ACTIVITIES)
            return true
        } catch (e: PackageManager.NameNotFoundException) {
        }
        return false
    }

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(newBase)
        val override = Configuration(newBase.resources.configuration)
        override.fontScale = 1.0f
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            applyOverrideConfiguration(override)
        }
    }

    private fun languageData() {
        session = LanguageKeySession(this)
        binding.tvPollutionChecking.text = session.getPrefsData(LanguageKey.label_pollution_checking_center, "Nearest Pollution Checking Centre")
        binding.tvRto.text = session.getPrefsData(LanguageKey.label_nearest_rto, "Nearest RTO")
        binding.tvFuelPump.text = session.getPrefsData(LanguageKey.label_nearest_fuel_pump, "Nearest Fuel Pump")
        binding.tvHospital.text = session.getPrefsData(LanguageKey.label_nearest_hospital, "Nearest Hospital")
        binding.tvPollutionView.text = session.getPrefsData(LanguageKey.label_view_map, "View Map")
        binding.tvRtoView.text = session.getPrefsData(LanguageKey.label_view_map, "View Map")
        binding.tvFuelView.text = session.getPrefsData(LanguageKey.label_view_map, "View Map")
        binding.tvHospView.text = session.getPrefsData(LanguageKey.label_view_map, "View Map")
    }

}