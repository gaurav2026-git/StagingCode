package com.nic.mparivahan.Citizen.UpdatedAPI

import android.app.Dialog
import android.app.ProgressDialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.HospitallistX
import com.nic.mparivahan.Citizen.Utility.GPSTracker
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityHosptialNearsBinding

class HosptialNears : AppCompatActivity() {

    private lateinit var binding: ActivityHosptialNearsBinding

    lateinit var mOffenceModel: OffenceModel
    private lateinit var mOffenceUpdatedInterface: OffenceUpdatedInterface
    lateinit var mListVal: ArrayList<HospitallistX>
    var distId = "NA"
    var distName = "NA"
    lateinit var pDialog: ProgressDialog

    lateinit var session: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContentView(R.layout.activity_hosptial_nears)

        binding = ActivityHosptialNearsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        session = LanguageKeySession(this@HosptialNears)

        binding.headerAccDash.serviceLabel.text = session.getPrefsData(
            LanguageConstants.HOSP_NEAR_BY,
            "Hospitals Nearby"
        )

        binding.headerAccDash.mvvmBack.setOnClickListener {
            finish()
        }

        mOffenceUpdatedInterface = OffenceUpdatedInterface.getInstance(this@HosptialNears)
        mOffenceModel = ViewModelProvider(
            this, OfffeneFactory(OffenceRepo(mOffenceUpdatedInterface))
        )[OffenceModel::class.java]

        pDialog = ProgressDialog(this)
        pDialog.setMessage("please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        pDialog.show()
        val gpsTracker = GPSTracker(this)
        mOffenceModel.getHospitalList(
            gpsTracker.latitude.toString(),
            gpsTracker.longitude.toString(),
        )

        mOffenceModel.mHospital.observe(this) {
            pDialog.cancel()
            try {
                Log.d("hospital_response", it.toString())
                mListVal = it.hospitallist
                binding.recyclerRecords.layoutManager =
                    LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
                val adapter = HospitalAdapter(this, mListVal, session)
                binding.recyclerRecords.adapter = adapter
            } catch (e: Exception) {
                pop_up_msg("Something went wrong, Please try after some time.")
            }
        }


        mOffenceModel.mError.observe(this) {
            pDialog.cancel()
            pop_up_msg("Something went wrong, Please try after some time.")
        }


/*
        Configuration.getInstance().load(
            applicationContext,
            getSharedPreferences("osm_prefs", MODE_PRIVATE)
        )
        binding.map.setTileSource(TileSourceFactory.MAPNIK)
        binding.map.setMultiTouchControls(true)

        val mapController = binding.map.controller
        mapController.setZoom(15.0)


        val demoString = """
            [
              {"lat":28.6139,"lng":77.2090,"title":"New Delhi","snippet":"Capital of India"},
              {"lat":28.7041,"lng":77.1025,"title":"North Delhi Clinic","snippet":"24x7 Emergency"}
            ]
        """.trimIndent()

        val locationList = mutableListOf<LocationModel>()
        val jsonArray = JSONArray(demoString)

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            locationList.add(
                LocationModel(
                    lat = obj.getDouble("lat"),
                    lng = obj.getDouble("lng"),
                    title = obj.getString("title"),
                    snippet = obj.getString("snippet")
                )
            )
        }

        binding.map.overlays.clear()
        val geoPoints = mutableListOf<GeoPoint>()

        // Single reusable info window
        val customInfoWindow = CustomInfoWindow(binding.map)

        for (location in locationList) {
            val geoPoint = GeoPoint(location.lat, location.lng)
            geoPoints.add(geoPoint)

            val marker = Marker(binding.map).apply {
                position = geoPoint
                setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                title = location.title
                snippet = location.snippet
                infoWindow = customInfoWindow
                setOnMarkerClickListener { clickedMarker, _ ->
                    clickedMarker.showInfoWindow()
                    true
                }
            }
            binding.map.overlays.add(marker)
        }

        // Zoom to all markers after map is ready
        binding.map.post {
            if (geoPoints.isNotEmpty()) {
                val boundingBox = BoundingBox.fromGeoPoints(geoPoints)
                binding.map.zoomToBoundingBox(boundingBox, true, 100)
            }
        }

        binding.map.invalidate()
*/

    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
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
}