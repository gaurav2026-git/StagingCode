package com.nic.mparivahan.Citizen.Fragments

import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.DatePicker
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Citizen.Adapters.AccidentAdapter
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Models.MparCitizenAccident
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.ReportModel
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.FragmentAccidentReportListBinding
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList


class AccidentReportListFragment : Fragment() {

    private var _binding: FragmentAccidentReportListBinding? = null
    private val binding get() = _binding!!
    private  lateinit var reportList : ArrayList<ReportModel>
    var cal1 = Calendar.getInstance()
    var cal = Calendar.getInstance()
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var sessionManager: UserSessionManager
    lateinit var mOffenceViewModel: OffenceViewModel
    lateinit var mOffenceInterface : OffenceInterface
    lateinit var mListVal: java.util.ArrayList<MparCitizenAccident>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAccidentReportListBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        mContext = this.requireActivity()
        sessionManager = UserSessionManager(this.requireActivity())
        mOffenceInterface = OffenceInterface.getInstance(mContext)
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

        mOffenceViewModel = ViewModelProvider(
            this,
            OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        ).get(OffenceViewModel::class.java)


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

                mOffenceViewModel.getAccidentDetails(
                    sessionManager.getID(),
                    binding.evStartDate.text.toString(),
                    binding.evEndDate.text.toString()
                )
            }
        }

        activity?.let {
            mOffenceViewModel.mAccidentDetais.observe(it, androidx.lifecycle.Observer {
                try {
                    pDialog.dismiss()
                 //   Log.d("acc_list_response", it.toString())
                    if(it.statusDesc == "Success"){

                        binding.lvAccList.layoutManager =
                            LinearLayoutManager(this.requireActivity())
                        binding.lvAccList.adapter = null

                        mListVal = it.mparCitizenAccidents
                        mListVal.reverse()
                        val adapter = AccidentAdapter(mList = mListVal, mContext)
                        binding.lvAccList.adapter = adapter

                    }else{
                        pDialog.dismiss()
                        binding.lvAccList.adapter = null
                        pop_up_msg(this.requireActivity(), it.statusDesc)
                    }
                } catch (error: Exception) {
                    pDialog.dismiss()
                    pop_up_msg(this.requireActivity(), "Something went wrong\nPlease try after some time!")
                }
            })
        }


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