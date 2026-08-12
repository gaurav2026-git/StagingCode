package com.nic.mparivahan

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.nic.mparivahan.Citizen.Fragments.ReportAccidentFragment
import com.nic.mparivahan.Citizen.Fragments.ReportTrafficViolationFragment
import com.nic.mparivahan.databinding.CitizenSentinelFragementBinding


class CitizenSentinelFragment : Fragment() {


    private var _binding: CitizenSentinelFragementBinding? = null

    private val binding get() = _binding!!

    override fun onCreateView(

        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = CitizenSentinelFragementBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.cvReportTrafficViolation.setOnClickListener {

            binding.llReportTrafficViolation.background =
                resources.getDrawable(R.drawable.gradient_background)
            binding.tvReportTrafficViolation.setTextColor(Color.WHITE)
            binding.cvReportTrafficViolationIcon.background = resources.getDrawable(R.color.blue)


            binding.ivReportTrafficViolationViewMore.setImageDrawable(resources.getDrawable(R.drawable.ic_view_arrow_selected))
            val fragment = ReportTrafficViolationFragment()
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.main_activity_fragmentContainer, fragment)?.addToBackStack(null)?.commit()

        }



        binding.cvReportAccident.setOnClickListener {

            binding.llReportAccident.background =
                resources.getDrawable(R.drawable.gradient_background)
            binding.tvReportAccident.setTextColor(Color.WHITE)
            binding.cvReportAccidentIcon.background = resources.getDrawable(R.color.blue)

            binding.ivReportAccidentViewMore.setImageDrawable(resources.getDrawable(R.drawable.ic_view_arrow_selected))
            val fragment = ReportAccidentFragment()
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.main_activity_fragmentContainer, fragment)?.addToBackStack(null)?.commit()


        }






    }

}