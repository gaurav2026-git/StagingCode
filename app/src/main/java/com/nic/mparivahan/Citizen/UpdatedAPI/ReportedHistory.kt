package com.nic.mparivahan.Citizen.UpdatedAPI

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Citizen.Activities.AccidentDashboardActivity
import com.nic.mparivahan.Citizen.Activities.AccidentReportActivity
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Models.MparCitizenAccident
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.MparCitizenIrad
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.Conts.LanguageChange.Companion.AccidentHistoryClass
import com.nic.mparivahan.Conts.LanguageChange.Companion.ReportedHistoryClass
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.ReportModel
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityAccidentHistoryBinding
import com.nic.mparivahan.databinding.ActivityReportedHistoryBinding
import java.util.ArrayList
import java.util.Calendar

class ReportedHistory : AppCompatActivity() {

    private lateinit var binding: ActivityReportedHistoryBinding

    lateinit var mContext: Context
    lateinit var sessionManager: UserSessionManager

    private lateinit var reportList: ArrayList<ReportModel>
    lateinit var mOffenceViewModel: OffenceViewModel
    private lateinit var mOffenceInterface: OffenceInterface
    lateinit var mListVal: ArrayList<MparCitizenAccident>

    lateinit var dayStartString: String
    lateinit var dayStartMonth: String

    lateinit var dayEndString: String
    lateinit var dayEndMonth: String
    lateinit var mvvm_back: ImageView
    lateinit var session: LanguageKeySession
    var startdate = ""
    var enddate = ""

    // new API  changes
    lateinit var newListVal: ArrayList<MparCitizenIrad>

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReportedHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@ReportedHistory
        sessionManager = UserSessionManager(this)

        ReportedHistoryClass(mContext, binding)

        mOffenceInterface = OffenceInterface.getInstance(mContext)

        session = LanguageKeySession(mContext)

        binding.headerAccHistory.serviceLabel.text = getString(R.string.report_accident_history)

        binding.headerAccHistory.mvvmBack.setOnClickListener {
            finish()
        }

        mOffenceViewModel = ViewModelProvider(
            this,
            OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        )[OffenceViewModel::class.java]

        binding.evStartDate.setOnClickListener {
            val mcurrentDate = Calendar.getInstance()
            val year = mcurrentDate[Calendar.YEAR]
            val month = mcurrentDate[Calendar.MONTH]
            val day = mcurrentDate[Calendar.DAY_OF_MONTH]

            val mDatePicker = DatePickerDialog(
                this,
                { _, selectedyear, selectedmonth, selectedday ->

                    dayStartString = if (selectedday.toString().length < 2) {
                        "0$selectedday"
                    } else {
                        selectedday.toString()
                    }

                    dayStartMonth = if ((selectedmonth + 1).toString().length < 2) {
                        "0" + (selectedmonth + 1).toString()
                    } else {
                        (selectedmonth + 1).toString()
                    }

//                    binding.evStartDate.text =
//                        "$selectedyear-$dayStartMonth-$dayStartString"

                    binding.evStartDate.text = "$dayStartString-$dayStartMonth-$selectedyear"
                    startdate = "$selectedyear-$dayStartMonth-$dayStartString"


                },
                year,
                month,
                day
            )
            //mDatePicker.setTitle("Please select date")
            mDatePicker.datePicker.maxDate = System.currentTimeMillis()
            mDatePicker.show()
            mDatePicker.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.BLACK)
            mDatePicker.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
        }

        binding.evEndDate.setOnClickListener {
            val mcurrentDate = Calendar.getInstance()
            val year = mcurrentDate[Calendar.YEAR]
            val month = mcurrentDate[Calendar.MONTH]
            val day = mcurrentDate[Calendar.DAY_OF_MONTH]

            val mDatePicker = DatePickerDialog(
                this,
                { _, selectedyear, selectedmonth, selectedday ->

                    dayEndString = if (selectedday.toString().length < 2) {
                        "0$selectedday"
                    } else {
                        selectedday.toString()
                    }

                    dayEndMonth = if ((selectedmonth + 1).toString().length < 2) {
                        "0" + (selectedmonth + 1).toString()
                    } else {
                        (selectedmonth + 1).toString()
                    }

                    binding.evEndDate.text = "$dayEndString-$dayEndMonth-$selectedyear"
                    enddate = "$selectedyear-$dayEndMonth-$dayEndString"

                },
                year,
                month,
                day
            )
            mDatePicker.datePicker.maxDate = System.currentTimeMillis()
            mDatePicker.show()
            mDatePicker.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.BLACK)
            mDatePicker.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
        }


        binding.txtViewDetails.setOnClickListener {
            if (binding.evStartDate.text.isEmpty()) {
                pop_up_msg(
                    mContext, session.getPrefsData(
                        LanguageConstants.enter_Start_date,
                        "Please enter start date"
                    )
                )
            } else if (binding.evEndDate.text.isEmpty()) {
                pop_up_msg(
                    mContext, session.getPrefsData(
                        LanguageConstants.enter_end_date,
                        "Please enter end date"
                    )
                )
            } else {
                binding.accHistProgress.visibility = View.VISIBLE

                mOffenceViewModel.getAccDetails(
                    sessionManager.getID(),
                    startdate,
                    enddate
                )
            }
        }

        // new API changes
        mOffenceViewModel.mAccDetais.observe(this) {
            try {
                binding.accHistProgress.visibility = View.GONE

                if (it.statusDesc == "Success") {
                    binding.lvAccList.layoutManager =
                        LinearLayoutManager(this)
                    binding.lvAccList.adapter = null

                    newListVal = it.mparCitizenIrads
                    newListVal.reverse()
                    val adapter = HospitalAccAdapter(mList = newListVal, mContext)
                    binding.lvAccList.adapter = adapter

                } else {
                    binding.accHistProgress.visibility = View.GONE
                    binding.lvAccList.adapter = null
                    pop_up_msg(this, it.statusDesc)
                }
            } catch (error: Exception) {
                binding.accHistProgress.visibility = View.GONE
                pop_up_msg(this, getString(R.string.service_unavable_please_try))
            }
        }

        mOffenceViewModel.errorMessage.observe(this) {
            binding.accHistProgress.visibility = View.GONE
            pop_up_msg(this, getString(R.string.service_unavable_please_try))
        }

    }


    fun pop_up_msg(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)

        txt_dialog.text = message

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }



}