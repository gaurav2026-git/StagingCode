package com.nic.mparivahan.Citizen.Activities

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Models.MparCitizenViolationX
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.ReportAdapter
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityReportTrafficBinding
import com.nic.mparivahan.databinding.ActivityTrafficHistoryBinding
import java.util.*
import com.nic.mparivahan.Conts.LanguageChange.Companion.TrafficHistoryClass
import com.nic.mparivahan.Conts.LanguageChange.Companion.TrafficHistoryHomeClass
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.databinding.ActivityTrafficHomehistoryBinding

class TrafficHistoryHomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTrafficHomehistoryBinding
    lateinit var mContext: Context
    lateinit var mOffenceViewModel: OffenceViewModel
    private lateinit var mOffenceInterface: OffenceInterface
    lateinit var sessionManager: UserSessionManager
    lateinit var mListVal: ArrayList<MparCitizenViolationX>

    lateinit var dayStartString: String
    lateinit var dayStartMonth: String
    lateinit var dayEndString: String
    lateinit var dayEndMonth: String
    lateinit var mvvm_back: ImageView
    lateinit var session: LanguageKeySession
    var startdate = ""
    var enddate = ""

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTrafficHomehistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        /////setContentView(R.layout.activity_traffic_history)
        mContext = this@TrafficHistoryHomeActivity
        sessionManager = UserSessionManager(this)
        TrafficHistoryHomeClass(this, binding)
        mOffenceInterface = OffenceInterface.getInstance(this@TrafficHistoryHomeActivity)
        session = LanguageKeySession(this@TrafficHistoryHomeActivity)

        binding.headerAccHistory.serviceLabel.text =
            getString(R.string.off_comp_his)

        binding.headerAccHistory.mvvmBack.setOnClickListener {
            finish()
        }
        binding.llRegComplaint.setOnClickListener {
            val intent = Intent(this, TrafficReportVioActivity::class.java)
            startActivity(intent)
            finish()
            //overridePendingTransition(R.anim.move_right_out_activity, R.anim.move_left_in_activity)
        }

        binding.llDashboard.setOnClickListener {
            val intent = Intent(this, TrafficDashboardActivity::class.java)
            startActivity(intent)
            finish()
            //overridePendingTransition(R.anim.move_right_out_activity, R.anim.move_left_in_activity)
        }


        mOffenceViewModel = ViewModelProvider(
            this,
            OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        ).get(OffenceViewModel::class.java)

        mOffenceViewModel.mOffenceDetails.observe(this) {
            try {
                binding.trafficHisProgress.visibility = View.GONE
                if (it.statusDesc == "Success") {
                    binding.lvComplaintList.layoutManager =
                        LinearLayoutManager(this)
                    binding.lvComplaintList.adapter = null

                    mListVal = it.citizenViolations
                    Collections.reverse(mListVal)
                    val adapter = ReportAdapter(mList = mListVal, mContext)
                    binding.lvComplaintList.adapter = adapter

                } else if (it.statusCode == "ACCD099") {
                    pop_up_msg(this, resources.getString(R.string.traffic_state))
                    binding.trafficHisProgress.visibility = View.GONE
                } else {
                    binding.trafficHisProgress.visibility = View.GONE
                    binding.lvComplaintList.adapter = null
                    pop_up_msg(this, it.statusDesc)
                }
            } catch (error: Exception) {
                binding.trafficHisProgress.visibility = View.GONE
                pop_up_msg(this, "Something went wrong,Please try after some time!")
            }
        }

        mOffenceViewModel.mOffenceDetailsError.observe(this) {
            binding.trafficHisProgress.visibility = View.GONE
            pop_up_msg(this, "Something went wrong,Please try after some time!")
        }

        binding.evStartDate.setOnClickListener {
            val mcurrentDate = Calendar.getInstance()
            val year = mcurrentDate[Calendar.YEAR]
            val month = mcurrentDate[Calendar.MONTH]
            val day = mcurrentDate[Calendar.DAY_OF_MONTH]

            val mDatePicker = DatePickerDialog(
                this,
                { _, selectedyear, selectedmonth, selectedday ->

                    dayStartString = if (selectedday.toString().length < 2) {
                        "0" + selectedday.toString()
                    } else {
                        selectedday.toString()
                    }

                    dayStartMonth = if ((selectedmonth + 1).toString().length < 2) {
                        "0" + (selectedmonth + 1).toString()
                    } else {
                        (selectedmonth + 1).toString()
                    }

                    // binding.evStartDate.text = "$selectedyear-$dayStartMonth-$dayStartString"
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

//                    binding.evEndDate.text =
//                        "$selectedyear-$dayEndMonth-$dayEndString"

                    binding.evEndDate.text = "$dayEndString-$dayEndMonth-$selectedyear"
                    enddate = "$selectedyear-$dayEndMonth-$dayEndString"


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
                binding.trafficHisProgress.visibility = View.VISIBLE

                mOffenceViewModel.offenceDetails(
                    sessionManager.getID(),
                    startdate,
                    enddate
                )
            }
        }
    }

    fun pop_up_msg(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView

        //parivahan.text = session.getPrefsData( LanguageKey.label_log_mparivahan,"mParivahan")
        //ok_button.text = session.getPrefsData( LanguageKey.btn_ok,"OK")

        txt_dialog.text = message

        /*when (message) {
             "Please enter start date" -> {
                 txt_dialog.text = session.getPrefsData(LanguageKey.label_acci_entr_star_date, "Please enter start date")
             }
             "Please enter end date" -> {
                 txt_dialog.text = session.getPrefsData(LanguageKey.label_acci_entr_end_date, "Please enter end date")
             }
             "Something went wrong,Please try after some time!" -> {
                 txt_dialog.text = session.getPrefsData(LanguageKey.label_acci_someti_wrong, "Something went wrong,Please try after some time!")
             }
             "You have not reported any traffic violation as of now. If you want to report a traffic violation" -> {
                 txt_dialog.text = session.getPrefsData(LanguageKey.label_acci_not_rept_traff, "You have not reported any traffic violation as of now. If you want to report a traffic violation")
             }

         }*/

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }


    private fun languageData() {
        session = LanguageKeySession(this)
        binding.logoDashboard.text =
            session.getPrefsData(LanguageKey.logo_traff_dashboard, "Dashboard")
        binding.logoRegCompln.text =
            session.getPrefsData(LanguageKey.logo_traff_register_compl, "Register Complaint")
        binding.logoComplHist.text =
            session.getPrefsData(LanguageKey.logo_traff_compl_history, "Complaint History")
        binding.titleCompnHist.text =
            session.getPrefsData(LanguageKey.title_traff_compl_history, "Complaint History")
        binding.evStartDate.text =
            session.getPrefsData(LanguageKey.edit_traff_start_date, "Start Date")
        binding.evEndDate.text = session.getPrefsData(LanguageKey.edit_traff_end_date, "End Date")
        binding.txtViewDetails.text = session.getPrefsData(LanguageKey.butt_traff_search, "Search")
    }
}