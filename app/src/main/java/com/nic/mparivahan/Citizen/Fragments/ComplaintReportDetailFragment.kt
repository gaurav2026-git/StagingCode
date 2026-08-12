package com.nic.mparivahan.Citizen.Fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.nic.mparivahan.R
import com.nic.mparivahan.databinding.FragmentComplaintReportDetailBinding


class ComplaintReportDetailFragment : Fragment(), OnMapReadyCallback {

    private var _binding: FragmentComplaintReportDetailBinding? = null
    private val binding get() = _binding!!

    private val VIDEO_SAMPLE = "https://developers.google.com/training/images/tacoma_narrows.mp4"
    private  var isvoilationclicked : Boolean = false;
    private  var isaccidentclicked : Boolean = false;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentComplaintReportDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        binding.videoView.setVideoPath("http://videocdn.bodybuilding.com/video/mp4/62000/62792m.mp4")
        binding.videoView.requestFocus()
        binding.videoView.start()

        binding.map.onCreate(savedInstanceState)
        binding.map.onResume()
        binding.map.getMapAsync(this)

        binding.bOkButton.setOnClickListener {
            val fragment = FeedbackFragment()
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.main_activity_fragmentContainer, fragment)
                ?.commit()
        }
        super.onViewCreated(view, savedInstanceState)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        googleMap.addMarker(
            MarkerOptions().position(LatLng(0.0, 0.0)).title("location")
        )
    }
}