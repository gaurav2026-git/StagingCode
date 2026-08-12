package com.nic.mparivahan.Citizen.Fragments

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Citizen.Adapters.GetAccidentFeedbackAdapter
import com.nic.mparivahan.Citizen.Adapters.RecordsAdapter
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.FragmentComplaintReportDetailBinding
import com.nic.mparivahan.databinding.TrafficDashboardBinding

class TrafficDashboard : Fragment() {
    private var _binding: TrafficDashboardBinding? = null
    private val binding get() = _binding!!
    lateinit var mOffenceViewModel: OffenceViewModel
    lateinit var mOffenceInterface : OffenceInterface
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var sessionManager: UserSessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = TrafficDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        mContext = this.requireActivity()
        sessionManager = UserSessionManager(this.requireActivity())
        mOffenceInterface = OffenceInterface.getInstance(mContext)

        pDialog = ProgressDialog(this.requireActivity())
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        mOffenceViewModel = ViewModelProvider(
            this,
            OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        ).get(OffenceViewModel::class.java)

        mOffenceViewModel.getLastVio(sessionManager.getID())

        activity?.let {
            mOffenceViewModel.getLastViolation.observe(it, androidx.lifecycle.Observer {
                try {
                    pDialog.dismiss()
                    if (it.statusCode.toString().equals("TRV001", true)) {
                        binding.txtTrafficDashboard.visibility = View.GONE
                        binding.llLastRecord.visibility = View.VISIBLE

                        binding.txtVehicleNumber.text = it.citizenViolation.violRegnNo
                        if (it.citizenViolation.violSubmittedAt.length > 8) {
                            binding.txtViolationDate.text =
                                it.citizenViolation.violSubmittedAt
                        } else {
                            binding.txtViolationDate.text = "Not Available"
                        }
                        if (it.citizenViolation.violStatus == 0) {
                            binding.txtViolationStatus.text = "Pending"
                        } else {
                            binding.txtViolationStatus.text = "Active"
                        }
                        binding.txtViolationLocation.text = it.citizenViolation.violLocation
                    } else if (it.statusCode == "TRV099") {
                        binding.llLastRecord.visibility = View.GONE
                        binding.txtTrafficDashboard.visibility = View.VISIBLE
                        //  pop_up_msg(it.statusDesc)
                    } else {
                        binding.llLastRecord.visibility = View.GONE
                        binding.txtTrafficDashboard.visibility = View.VISIBLE
                        pDialog.dismiss()
                    }
                } catch (error: Exception) {
                    error.printStackTrace()
                    pDialog.dismiss()
                    binding.llLastRecord.visibility = View.GONE
                    binding.txtTrafficDashboard.visibility = View.VISIBLE
                }
            })
        }

        activity?.let {
            mOffenceViewModel.errorGetLastViolation.observe(it, {
                pDialog.dismiss()
                binding.llLastRecord.visibility = View.GONE
            })
        }

        mOffenceViewModel.getDasboardRecords(sessionManager.getID())

        activity?.let {
            mOffenceViewModel.getDashboard.observe(it, androidx.lifecycle.Observer {
                try {
                    pDialog.dismiss()
                    if (it.statusCode.toString().equals("TRV001", true)) {
                        binding.llStatistics.visibility = View.VISIBLE
                        binding.recyclerRecords.layoutManager =
                            LinearLayoutManager(this.requireActivity())

                        val recordAdapter = RecordsAdapter(it.contents, mContext)
                        binding.recyclerRecords.adapter = recordAdapter
                    } else if (it.statusCode == "TRV099") {
                        pDialog.dismiss()
                        binding.llStatistics.visibility = View.GONE
                    } else {
                        pDialog.dismiss()
                        binding.llStatistics.visibility = View.GONE
                    }
                } catch (error: Exception) {
                    error.printStackTrace()
                    pDialog.dismiss()
                    binding.llStatistics.visibility = View.GONE
                }
            })
        }

        activity?.let {
            mOffenceViewModel.errorGetLastViolation.observe(it, {
                pDialog.dismiss()
                binding.llStatistics.visibility = View.GONE
            })
        }


        binding.llRegComplaint.setOnClickListener {
            val fragment = ReportTrafficViolationFragment()
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.main_activity_fragmentContainer, fragment)
                ?.addToBackStack(null)?.commit()
        }

        binding.llCompHistory.setOnClickListener {
            val fragment = ComplaintListFragment()
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.main_activity_fragmentContainer, fragment)
                ?.addToBackStack(null)?.commit()
        }

        super.onViewCreated(view, savedInstanceState)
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


}