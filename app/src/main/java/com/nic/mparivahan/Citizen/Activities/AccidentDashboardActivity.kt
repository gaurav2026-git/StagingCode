package com.nic.mparivahan.Citizen.Activities

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.View
import com.nic.mparivahan.Conts.LanguageChange.Companion.AccidentDashboardClass

import android.widget.ImageView
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Citizen.Adapters.RecordsAdapter
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityAccidentDashboardBinding
import com.nic.mparivahan.databinding.ActivityTrafficDashboardBinding
import com.nic.mparivahan.databinding.ActivityVirtualRcScreenBinding
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class AccidentDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAccidentDashboardBinding
    lateinit var mContext: Context
    lateinit var sessionManager: UserSessionManager
    lateinit var mOffenceViewModel: OffenceViewModel
    private lateinit var mOffenceInterface : OffenceInterface
    lateinit var mvvm_back: ImageView

    var responseData = HashMap<String, String>()
    lateinit var session: LanguageKeySession

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
         binding = ActivityAccidentDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

	session = LanguageKeySession(this@AccidentDashboardActivity)
	AccidentDashboardClass(this@AccidentDashboardActivity, binding)
        

	binding.headerAccDash.serviceLabel.text = session.getPrefsData(
            LanguageConstants.report_accident,
            "Report Accident"
        )

        binding.headerAccDash.mvvmBack.setOnClickListener {
            finish()
        }
        ///setContentView(R.layout.activity_accident_dashboard)

        mContext = this@AccidentDashboardActivity
        sessionManager = UserSessionManager(this)
        mOffenceInterface = OffenceInterface.getInstance(this@AccidentDashboardActivity)



        // Code and UI Change
        binding.txtAccState.setOnClickListener {
            val intent = Intent(this, AccidentReportActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.llRegComplaint.setOnClickListener {
            val intent = Intent(this, AccidentReportActivity::class.java)
            startActivity(intent)
            finish()
            //overridePendingTransition(R.anim.move_left_out_activity, R.anim.move_right_in_activity)
        }

        binding.llCompHistory.setOnClickListener {
            val intent = Intent(this, AccidentHistoryActivity::class.java)
            startActivity(intent)
            finish()
            //overridePendingTransition(R.anim.move_left_out_activity, R.anim.move_right_in_activity)

        }

        binding.txtViewDetails.setOnClickListener {
            val intent = Intent(this, ViewAccidentDetails::class.java)
            intent.putExtra("location", binding.txtViolationLocation.text.trim())

            if (binding.txtViolationStatus.text == "Active")
            {
                intent.putExtra("status", "1")
            }
            else
            {
                intent.putExtra("status", "0")
            }
            intent.putExtra("vehicleNumber", binding.txtVehicleNumber.text.trim())
            intent.putExtra("accRecordId", binding.txtAccId.text.trim())
            startActivity(intent)
            //finish()
        }

        binding.accDashProgress.visibility = View.VISIBLE
        mOffenceViewModel = ViewModelProvider(
            this,
            OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        ).get(OffenceViewModel::class.java)

        mOffenceViewModel.getLastAccident(sessionManager.getID())

        mOffenceViewModel.getLastAccident.observe(this) {
            try {
                binding.accDashProgress.visibility = View.GONE
                //   Log.e("last_acc_resp", it.toString())

                when (it.statusDesc) {
                    "Success" -> {
                        binding.txtAccDashboard.visibility = View.GONE
                        binding.txtAccState.visibility = View.GONE

                        binding.llLastRecord.visibility = View.VISIBLE
                        binding.txtVehicleNumber.text = it.mparCitizenAccident.accdRegnNo

                        binding.txtAccId.text = it.mparCitizenAccident.accdRecordId.toString()

                        if (it.mparCitizenAccident.accdSubmittedAt.length > 8) {
                            binding.txtViolationDate.text = it.mparCitizenAccident.accdSubmittedAt
                        } else {
                            binding.txtViolationDate.text = "Not Available"
                        }
                        if (it.mparCitizenAccident.accdStatus == 0) {
                            binding.txtViolationStatus.text = "Pending"
                        } else {
                            binding.txtViolationStatus.text = "Active"
                        }
                        binding.txtViolationLocation.text = it.mparCitizenAccident.accdLocation
                    }
                    "No Record(s) Found." -> {
                        binding.llLastRecord.visibility = View.GONE
                        binding.txtAccDashboard.visibility = View.VISIBLE
                        binding.txtAccState.visibility = View.VISIBLE

                        //pop_up_msg(it.statusDesc)
                    }
                    else -> {
                        binding.llLastRecord.visibility = View.GONE
                        binding.txtAccDashboard.visibility = View.VISIBLE
                        binding.txtAccState.visibility = View.VISIBLE
                        binding.accDashProgress.visibility = View.GONE
                    }
                }
            } catch (error: Exception) {
                binding.accDashProgress.visibility = View.GONE
                binding.llLastRecord.visibility = View.GONE
                binding.txtAccDashboard.visibility = View.VISIBLE
                binding.txtAccState.visibility = View.VISIBLE
            }
        }

        mOffenceViewModel.errorMessage.observe(this) {
            binding.accDashProgress.visibility = View.GONE
            binding.accDashProgress.visibility = View.GONE
            binding.llLastRecord.visibility = View.GONE
            binding.txtAccDashboard.visibility = View.VISIBLE
            binding.txtAccState.visibility = View.VISIBLE
        }

        mOffenceViewModel.errorLastAccident.observe(this) {
            binding.accDashProgress.visibility = View.GONE
            binding.accDashProgress.visibility = View.GONE
            binding.llLastRecord.visibility = View.GONE
            binding.txtAccDashboard.visibility = View.VISIBLE
            binding.txtAccState.visibility = View.VISIBLE
        }

        mOffenceViewModel.getAccDasboardRecords(sessionManager.getID())

        mOffenceViewModel.getAccDashboard.observe(this) {
            try {
                binding.accDashProgress.visibility = View.GONE
                //        Log.e("last_resp", it.toString())
                when (it.statusCode) {
                    "ACCD001" -> {
                        binding.llStatistics.visibility = View.VISIBLE
                        binding.recyclerRecords.layoutManager = LinearLayoutManager(this)
                        val recordAdapter = RecordsAdapter(it.contents, mContext)
                        binding.recyclerRecords.adapter = recordAdapter
                    }
                    "ACCD099" -> {
                        binding.accDashProgress.visibility = View.GONE
                        binding.llStatistics.visibility = View.GONE
                    }
                    else -> {
                        binding.accDashProgress.visibility = View.GONE
                        binding.llStatistics.visibility = View.GONE
                    }
                }
            } catch (error: Exception) {
                binding.accDashProgress.visibility = View.GONE
                binding.llStatistics.visibility = View.GONE
            }
        }

        mOffenceViewModel.errorAccDashboard.observe(this) {
            binding.accDashProgress.visibility = View.GONE
            binding.llStatistics.visibility = View.GONE
        }
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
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

    @SuppressLint("SimpleDateFormat")
    fun formatdate(fdate: String?): String? {
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat("yyyy-MM-dd")
        val d = SimpleDateFormat("dd-MM-yyyy")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }


    private fun languageData(){
        session = LanguageKeySession(this)
        binding.logoDashboard.text = session.getPrefsData( LanguageKey.logo_acci_dashboard,"Dashboard")
        binding.logoRegAccRepo.text = session.getPrefsData( LanguageKey.logo_acci_register_report,"Register Accident Report")
        binding.logoRepoAccHist.text = session.getPrefsData( LanguageKey.logo_acci_report_history,"Reported Accident History")
        val spanString = SpannableString(session.getPrefsData(LanguageKey.title_click_acci_register, "Please click here to Register Accident Report"))
        spanString.setSpan(UnderlineSpan(), 0, spanString.length, 0)
        spanString.setSpan(ForegroundColorSpan(Color.parseColor("#008ed8")), 0, spanString.length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        binding.txtAccState.text = spanString
        binding.txtAccDashboard.text = session.getPrefsData( LanguageKey.title_accident_state,"You have not reported any accident as of now. If you want to create accident report")
        binding.tvLastAccRepo.text = session.getPrefsData( LanguageKey.title_last_acci_report,"Last Accident Report")
        binding.tvAccId.text = session.getPrefsData( LanguageKey.label_acci_id,"Accident ID")
        binding.tvVehicleNo.text = session.getPrefsData( LanguageKey.label_acci_vehicle_no,"Vehicle No.")
        binding.tvViolaDate.text = session.getPrefsData( LanguageKey.label_acci_voilation_date,"Violation Date")
        binding.tvStatus.text = session.getPrefsData( LanguageKey.label_acci_status,"Status")
        binding.tvLocation.text = session.getPrefsData( LanguageKey.label_acci_location,"Location")
        binding.tvStatistics.text = session.getPrefsData( LanguageKey.title_acci_statistics,"Statistics")
        binding.txtViewDetails.text = session.getPrefsData( LanguageKey.butt_acci_view_detail,"View Details")
    }
}