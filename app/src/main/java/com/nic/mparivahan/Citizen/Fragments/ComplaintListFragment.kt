package com.nic.mparivahan.Citizen.Fragments

import android.app.DatePickerDialog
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
import android.widget.DatePicker
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Models.MparCitizenViolationX
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.ReportAdapter
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.FragmentComplaintListBinding
import java.text.SimpleDateFormat
import java.util.*


class ComplaintListFragment : Fragment(){

    private var _binding: FragmentComplaintListBinding? = null
    private val binding get() = _binding!!

    lateinit var mOffenceViewModel: OffenceViewModel
    lateinit var mOffenceInterface : OffenceInterface
    lateinit var sessionManager: UserSessionManager
    var cal = Calendar.getInstance()
    var cal1 = Calendar.getInstance()
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var mListVal: ArrayList<MparCitizenViolationX>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentComplaintListBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        sessionManager = UserSessionManager(this.requireActivity())
        mContext = this.requireActivity()

        mOffenceInterface = OffenceInterface.getInstance(mContext)
        mOffenceViewModel = ViewModelProvider(
            this,
            OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        ).get(OffenceViewModel::class.java)


        activity?.let {
            mOffenceViewModel.mOffenceDetails.observe(it, androidx.lifecycle.Observer {
                try {
                    pDialog.dismiss()
                    if(it.statusDesc == "Success"){
                        binding.lvComplaintList.layoutManager =
                            LinearLayoutManager(this.requireActivity())
                        binding.lvComplaintList.adapter = null

                        mListVal = it.citizenViolations
                        Collections.reverse(mListVal)
                        val adapter = ReportAdapter(mList = mListVal, mContext)
                        binding.lvComplaintList.adapter = adapter

                    }else if(it.statusCode == "ACCD099"){
                        pop_up_msg(this.requireActivity(),
                            this.requireActivity().resources.getString(R.string.traffic_state))
                        pDialog.dismiss()
                    }else{
                        pDialog.dismiss()
                        binding.lvComplaintList.adapter = null
                        pop_up_msg(this.requireActivity(), it.statusDesc)
                    }
                } catch (error: Exception) {
                    pDialog.dismiss()
                    pop_up_msg(this.requireActivity(), "Something went wrong\nPlease try after some time!")
                }
            })
        }

        activity?.let {
            mOffenceViewModel.mOffenceDetailsError.observe(it, {
            })
        }

        val startListener = object : DatePickerDialog.OnDateSetListener {
            override fun onDateSet(
                view: DatePicker, year: Int, monthOfYear: Int,
                dayOfMonth: Int
            ) {
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val myFormat = "yyyy-MM-dd" // mention the format you need
                val sdf = SimpleDateFormat(myFormat, Locale.US)
                binding.evStartDate.text = sdf.format(cal.getTime())
            }
        }

        binding.evStartDate.setOnClickListener(object : View.OnClickListener {
            override fun onClick(view: View) {
                DatePickerDialog(
                    mContext,
                    startListener,
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
                ).show()
            }
        })

        val endListener = object : DatePickerDialog.OnDateSetListener {
            override fun onDateSet(
                view: DatePicker, year: Int, monthOfYear: Int,
                dayOfMonth: Int
            ) {
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val myFormat = "yyyy-MM-dd" // mention the format you need
                val sdf = SimpleDateFormat(myFormat, Locale.US)
                binding.evEndDate.text = sdf.format(cal.getTime())
            }
        }

        binding.evEndDate.setOnClickListener(object : View.OnClickListener {
            override fun onClick(view: View) {
                DatePickerDialog(
                    mContext,
                    endListener,
                    cal1.get(Calendar.YEAR),
                    cal1.get(Calendar.MONTH),
                    cal1.get(Calendar.DAY_OF_MONTH)
                ).show()
            }
        })

        binding.imageSearch.setOnClickListener {
            if (binding.evStartDate.text.isEmpty()) {
                pop_up_msg(this.requireActivity(), "Please enter start date")
            } else if (binding.evEndDate.text.isEmpty()) {
                pop_up_msg(this.requireActivity(), "Please enter end date")
            } else {
                pDialog = ProgressDialog(this.requireActivity())
                pDialog.setMessage("Please wait...")
                pDialog.setCancelable(false)
                pDialog.setCanceledOnTouchOutside(false)

                mOffenceViewModel.offenceDetails(
                    sessionManager.getID(),
                    binding.evStartDate.text.toString(),
                    binding.evEndDate.text.toString()
                )
            }
        }



//        binding.lvComplaintList.setOnItemClickListener{ parent, view, position, id ->
//
//            val fragment = ComplaintReportDetailFragment()
//            activity?.supportFragmentManager?.beginTransaction()
//                ?.replace(R.id.main_activity_fragmentContainer, fragment)
//                ?.addToBackStack(null)?.commit()
//
//    };

        super.onViewCreated(view, savedInstanceState)
    }


    fun pop_up_msg(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }


}


