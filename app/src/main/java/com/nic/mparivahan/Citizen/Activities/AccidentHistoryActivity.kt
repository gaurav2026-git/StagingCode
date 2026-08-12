package com.nic.mparivahan.Citizen.Activities

import com.nic.mparivahan.Conts.LanguageChange.Companion.AccidentHistoryClass

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Citizen.Adapters.AccidentAdapter
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Models.MparCitizenAccident
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.UpdatedAPI.HospitalAccAdapter
import com.nic.mparivahan.Citizen.UpdatedAPI.HosptialNears
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.MparCitizenIrad
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.ReportModel
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityAccidentHistoryBinding
import java.util.*

class AccidentHistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAccidentHistoryBinding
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
        binding = ActivityAccidentHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@AccidentHistoryActivity
        sessionManager = UserSessionManager(this)
        mOffenceInterface = OffenceInterface.getInstance(this@AccidentHistoryActivity)

        session = LanguageKeySession(this@AccidentHistoryActivity)
        AccidentHistoryClass(mContext, binding)

        binding.headerAccHistory.serviceLabel.text = "Accident Report History"

        binding.headerAccHistory.mvvmBack.setOnClickListener {
            finish()
        }

        binding.llRegComplaint.setOnClickListener {
            val intent = Intent(this, AccidentReportActivity::class.java)
            startActivity(intent)
            finish()
            //overridePendingTransition(R.anim.move_right_out_activity, R.anim.move_left_in_activity)
        }

        binding.llDashboard.setOnClickListener {
            val intent = Intent(this, AccidentDashboardActivity::class.java)
            startActivity(intent)
            finish()
            //overridePendingTransition(R.anim.move_right_out_activity, R.anim.move_left_in_activity)
        }

        mOffenceViewModel = ViewModelProvider(
            this,
            OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        ).get(OffenceViewModel::class.java)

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

//                    binding.evEndDate.text =
//                        "$selectedyear-$dayEndMonth-$dayEndString"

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

                // new API changes
//                mOffenceViewModel.getAccidentDetails(sessionManager.getID(),
//                        startdate,
//                        enddate
//                )

                mOffenceViewModel.getAccDetails(
                    sessionManager.getID(),
                    startdate,
                    enddate
                )
            }
        }

        /*
                //new API changes

                mOffenceViewModel.mAccidentDetais.observe(this) {
                    try {
                        binding.accHistProgress.visibility = View.GONE

                        if (it.statusDesc == "Success")
                        {
                            binding.lvAccList.layoutManager =
                                LinearLayoutManager(this)
                            binding.lvAccList.adapter = null

                            mListVal = it.mparCitizenAccidents
                            mListVal.reverse()
                            val adapter = AccidentAdapter(mList = mListVal, mContext)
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
         */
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

        binding.llHosp.setOnClickListener {
            val intent = Intent(this, HosptialNears::class.java)
            startActivity(intent)
            //finish()
        }
    }


    fun pop_up_msg(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val parivahan: TextView = d.findViewById(R.id.tv_title)

        //parivahan.text = session.getPrefsData( LanguageKey.label_log_mparivahan,"mParivahan")
        //ok_button.text = session.getPrefsData( LanguageKey.btn_ok,"OK")

        txt_dialog.text = message

        /* when (message) {
            "Please enter start date" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_acci_entr_star_date, "Please enter start date")
            }
            "Please enter end date" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_acci_entr_end_date, "Please enter end date")
            }
            "Something went wrong,Please try after some time!" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_acci_someti_wrong, "Something went wrong,Please try after some time!")
            }

        }*/

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }


    private fun languageData() {
        session = LanguageKeySession(this)
        binding.logoDashboard.text =
            session.getPrefsData(LanguageKey.logo_acci_dashboard, "Dashboard")
        binding.logoRegAccRepo.text =
            session.getPrefsData(LanguageKey.logo_acci_register_report, "Register Accident Report")
        binding.logoRepoAccHist.text =
            session.getPrefsData(LanguageKey.logo_acci_report_history, "Reported Accident History")
        binding.tvAccRepoHist.text =
            session.getPrefsData(LanguageKey.title_acci_report_history, "Accident Report History")
        binding.evStartDate.text =
            session.getPrefsData(LanguageKey.edit_acci_start_date, "Start Date")
        binding.evEndDate.text = session.getPrefsData(LanguageKey.edit_acci_end_date, "End Date")
        binding.txtViewDetails.text = session.getPrefsData(LanguageKey.butt_acci_search, "Search")
    }
}