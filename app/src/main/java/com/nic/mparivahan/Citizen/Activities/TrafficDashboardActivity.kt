package com.nic.mparivahan.Citizen.Activities

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Citizen.Adapters.RecordsAdapter
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityTrafficDashboardBinding
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*
import com.nic.mparivahan.Conts.LanguageChange.Companion.TrafficDashboardClass
import com.nic.mparivahan.Conts.LanguageConstants


class TrafficDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTrafficDashboardBinding
    lateinit var mOffenceViewModel: OffenceViewModel
    private lateinit var mOffenceInterface : OffenceInterface
    lateinit var mContext: Context
    lateinit var sessionManager: UserSessionManager
    lateinit var mvvm_back: ImageView
    lateinit var session: LanguageKeySession

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTrafficDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@TrafficDashboardActivity
        sessionManager = UserSessionManager(this)

	session = LanguageKeySession(this@TrafficDashboardActivity)
	TrafficDashboardClass(this@TrafficDashboardActivity, binding)

        binding.headerAccDash.serviceLabel.text = session.getPrefsData(
            LanguageConstants.report_traffic_violation,
            "Report Traffic Violation"
        )

        mOffenceInterface = OffenceInterface.getInstance(this@TrafficDashboardActivity)

        binding.headerAccDash.mvvmBack.setOnClickListener {
            finish()
        }
        binding.llRegComplaint.setOnClickListener {
            val intent = Intent(this, TrafficReportVioActivity::class.java)
            startActivity(intent)
            finish()
        }

        ///code and UI change
        binding.txtTrafficState.setOnClickListener {
            val intent = Intent(this, TrafficReportVioActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.llCompHistory.setOnClickListener {
            val intent = Intent(this, TrafficHistoryActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.txtViewDetails.setOnClickListener {
            val intent = Intent(this, ViewComplaintDetails::class.java)
            intent.putExtra("location", binding.txtViolationLocation.text.trim())

            if (binding.txtViolationStatus.text == "Active") {
                intent.putExtra("status", "1")
            } else {
                intent.putExtra("status", "0")
            }
            intent.putExtra("vehicleNumber", binding.txtVehicleNumber.text.trim())
            intent.putExtra("violOffenceId", binding.txtViolationId.text.trim())
            startActivity(intent)
            //finish()
        }


        binding.trafficProgress.visibility = View.VISIBLE

        mOffenceViewModel = ViewModelProvider(
            this,
            OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        ).get(OffenceViewModel::class.java)

        mOffenceViewModel.getLastVio(sessionManager.getID())

        mOffenceViewModel.getLastViolation.observe(this) {
            binding.trafficProgress.visibility = View.GONE
            try {
               Log.e("last_viol_resp", it.toString())
                when (it.statusCode) {
                    "TRV001" -> {
                        binding.txtTrafficDashboard.visibility = View.GONE
                        binding.txtTrafficState.visibility = View.GONE
                        binding.llLastRecord.visibility = View.VISIBLE

                        binding.txtVehicleNumber.text = it.citizenViolation.violRegnNo
                        binding.txtViolationId.text = it.citizenViolation.violRecordId.toString()
                        if (it.citizenViolation.violSubmittedAt.length > 8)
                        {
                            binding.txtViolationDate.text = it.citizenViolation.violSubmittedAt
                        }
                        else
                        {
                            binding.txtViolationDate.text = "Not Available"
                        }
                        if (it.citizenViolation.violStatus == 0)
                        {
                            binding.txtViolationStatus.text = "Pending"
                        }
                        else
                        {
                            binding.txtViolationStatus.text = "Active"
                        }
                        binding.txtViolationLocation.text = it.citizenViolation.violLocation
                    }
                    "TRV099" -> {
                        binding.llLastRecord.visibility = View.GONE
                        binding.txtTrafficDashboard.visibility = View.VISIBLE
                        binding.txtTrafficState.visibility = View.VISIBLE
                        //pop_up_msg(it.statusDesc)
                    }
                    else -> {
                        binding.llLastRecord.visibility = View.GONE
                        binding.txtTrafficDashboard.visibility = View.VISIBLE
                        binding.txtTrafficState.visibility = View.VISIBLE
                        binding.trafficProgress.visibility = View.GONE
                    }
                }
            } catch (error: Exception) {
                binding.trafficProgress.visibility = View.GONE
                binding.llLastRecord.visibility = View.GONE
                binding.txtTrafficDashboard.visibility = View.VISIBLE
                binding.txtTrafficState.visibility = View.VISIBLE
            }
        }

        mOffenceViewModel.errorGetLastViolation.observe(this) {
            binding.trafficProgress.visibility = View.GONE
            binding.llLastRecord.visibility = View.GONE
        }

        mOffenceViewModel.getDasboardRecords(sessionManager.getID())

        mOffenceViewModel.getDashboard.observe(this) {
            try {
                binding.trafficProgress.visibility = View.GONE
                    Log.e("last_resp", it.toString())
                when (it.statusCode) {
                    "TRV001" -> {
                        binding.llStatistics.visibility = View.VISIBLE

                        binding.recyclerRecords.layoutManager =
                            LinearLayoutManager(this)
                        val recordAdapter = RecordsAdapter(it.contents, mContext)
                        binding.recyclerRecords.adapter = recordAdapter
                    }
                    "TRV099" -> {
                        binding.trafficProgress.visibility = View.GONE
                        binding.llStatistics.visibility = View.GONE
                    }
                    else -> {
                        binding.trafficProgress.visibility = View.GONE
                        binding.llStatistics.visibility = View.GONE
                    }
                }
            } catch (error: Exception) {
                binding.trafficProgress.visibility = View.GONE
                binding.llStatistics.visibility = View.GONE
            }
        }

        mOffenceViewModel.errorGetLastViolation.observe(this) {
            binding.trafficProgress.visibility = View.GONE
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
        binding.logoDashboard.text = session.getPrefsData(LanguageKey.logo_traff_dashboard, "Dashboard")
        binding.logoRegCompln.text = session.getPrefsData(LanguageKey.logo_traff_register_compl, "Register Complaint")
        binding.logoComplHist.text = session.getPrefsData(LanguageKey.logo_traff_compl_history, "Complaint History")
        val spanString = SpannableString(session.getPrefsData(LanguageKey.title_click_traff_register, "Please click here to Register Complaint"))
        spanString.setSpan(UnderlineSpan(), 0, spanString.length, 0)
        spanString.setSpan(ForegroundColorSpan(Color.parseColor("#008ed8")), 0, spanString.length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        binding.txtTrafficState.text = spanString
        binding.txtTrafficDashboard.text = session.getPrefsData(LanguageKey.title_traffic_state, "You have not reported any traffic violation as of now. If you want to report a traffic violation")
        binding.titleReportViolation.text = session.getPrefsData(LanguageKey.title_last_report_voilation, "Last Reported Violation")
        binding.titleViolationid.text = session.getPrefsData(LanguageKey.label_traff_voilation_id, "Violation ID")
        binding.titleVehicleno.text = session.getPrefsData(LanguageKey.label_traff_vehicle_no, "Vehicle No")
        binding.titleViolationDate.text = session.getPrefsData(LanguageKey.label_traff_voilation_date, "Violation Date")
        binding.titleStatus.text = session.getPrefsData(LanguageKey.label_traff_status, "Status")
        binding.titleLocation.text = session.getPrefsData(LanguageKey.label_traff_location, "Location")
        binding.titleStatistics.text = session.getPrefsData(LanguageKey.title_traff_statistics, "Statistics")
        binding.txtViewDetails.text = session.getPrefsData(LanguageKey.butt_traff_view_detail, "View Details")
    }
}