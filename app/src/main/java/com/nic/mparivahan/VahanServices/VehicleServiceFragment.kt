package com.m.mparivahan.vehicle

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.m.mparivahan.vehicle.adapter.VehicleServiceAdapter
import com.nic.mparivahan.databinding.FragmentVehicleServiceBinding

class VehicleServiceFragment : Fragment() {

    private var _binding: FragmentVehicleServiceBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentVehicleServiceBinding.inflate(inflater, container, false)

        // this creates a vertical layout Manager
        binding.vehicleServiceRecycler.layoutManager = LinearLayoutManager(activity)

        val adapter = activity?.let { VehicleServiceAdapter(it) }

        binding.vehicleServiceRecycler.adapter = adapter

        binding.btnMyVehicle.setOnClickListener {
            binding.otherNewVehicleLayout.visibility = View.GONE
            binding.vehicleServiceRecycler.visibility = View.VISIBLE
        }

        binding.btnOtherNewVehicle.setOnClickListener {
            binding.otherNewVehicleLayout.visibility = View.VISIBLE
            binding.vehicleServiceRecycler.visibility = View.GONE
        }

        return binding.root
    }

    companion object {
        // TODO: Rename and change types and number of parameters
    }
}