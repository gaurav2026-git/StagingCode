package com.nic.mparivahan.Citizen.UpdatedAPI

import android.widget.TextView
import android.widget.Toast
import com.nic.mparivahan.R
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.infowindow.InfoWindow
import org.osmdroid.views.overlay.infowindow.MarkerInfoWindow


class CustomInfoWindow(mapView: MapView) :
    InfoWindow(R.layout.marker_file, mapView) {

    override fun onOpen(item: Any?) {
        val marker = item as Marker

        val title = mView.findViewById<TextView>(R.id.titles)
        val description = mView.findViewById<TextView>(R.id.snippets)

        title.text = marker.title
        description.text = marker.snippet

        //        titleTextView?.text = marker.title ?: ""
        //        snippetTextView?.text = marker.snippet ?: ""

        mView.setOnClickListener {
            Toast.makeText(mView.context, "InfoWindow Clicked!", Toast.LENGTH_SHORT).show()

            // Example: open new activity
            // val intent = Intent(mView.context, SecondActivity::class.java)
            // mView.context.startActivity(intent)
        }

    }

    override fun onClose() {}
}



