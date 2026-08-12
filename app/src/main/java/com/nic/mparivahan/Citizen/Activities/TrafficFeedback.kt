package com.nic.mparivahan.Citizen.Activities

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import com.nic.mparivahan.Conts.LanguageChange.Companion.TrafficFeedbackClass
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModeFactory
import com.nic.mparivahan.Citizen.ViewModel.OffenceViewModel
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityTrafficFragmentBinding

class TrafficFeedback : AppCompatActivity() {

    lateinit var mContext: Context
    lateinit var evName: TextView
    lateinit var evEmailId: TextView
    lateinit var evDescription: TextView
    lateinit var btnFeedbak: TextView
    lateinit var sessionManager: UserSessionManager
    private lateinit var mOffenceInterface : OffenceInterface
    lateinit var mOffenceViewModel: OffenceViewModel
    lateinit var mvvm_back: ImageView
    lateinit var violOffenceId: String
    lateinit var traffic_feedback_progress: ProgressBar

    lateinit var session: LanguageKeySession
    lateinit var binding: ActivityTrafficFragmentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTrafficFragmentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ////setContentView(R.layout.activity_traffic_fragment)
        mContext = this@TrafficFeedback
        sessionManager = UserSessionManager(this)
	session = LanguageKeySession(this@TrafficFeedback)
	TrafficFeedbackClass(this@TrafficFeedback, binding)
        binding.headerAccFeed.serviceLabel.text = session.getPrefsData(
            LanguageConstants.report_traffic_violation,
            "Report Traffic Violation"
        )
        binding.headerAccFeed.mvvmBack.setOnClickListener {
            finish()
        }
        mOffenceInterface = OffenceInterface.getInstance(this@TrafficFeedback)
        violOffenceId = intent.getStringExtra("violOffenceId").toString()
        getId()
    }

    private fun getId() {
        evName = findViewById(R.id.ev_name)
        evEmailId = findViewById(R.id.ev_email_id)
        evDescription = findViewById(R.id.editTextTextMultiLine)
        btnFeedbak = findViewById(R.id.btn_feedback)

        traffic_feedback_progress = findViewById(R.id.traffic_feedback_progress)

        if (sessionManager.isloggin()) {
            evName.setText(sessionManager.getName())

            if(!DashUtils.is_Null(sessionManager.getEmail()))
            {
                evEmailId.setText(sessionManager.getEmail())

            }
            else
            {
                evEmailId.setText("NA")

            }
        }

        mOffenceViewModel = ViewModelProvider(
            this,
            OffenceViewModeFactory(OffenceSubmitRepository(mOffenceInterface))
        ).get(OffenceViewModel::class.java)


        mOffenceViewModel.mSubmitOffenceFeedback.observe(this) {
            try {
                traffic_feedback_progress.visibility = View.GONE
                //       Log.e("SubmitOffenceFeedback", it.toString())
                if (it.statusCode == "TRV001") {
                    pop_up_msg("Feedback submitted successfully")
                } else {
                    traffic_feedback_progress.visibility = View.GONE
                    pop_up_msg(it.statusDesc)
                }
            } catch (error: Exception) {
                traffic_feedback_progress.visibility = View.GONE
            }
        }

        mOffenceViewModel.mSaveViolationFeedBack.observe(this) {
            //     Log.e("error", it.toString())
            traffic_feedback_progress.visibility = View.GONE
            pop_up_msg("Something went wrong,Please try after some time!")
        }
        btnFeedbak.setOnClickListener {
            if (binding.editTextTextMultiLine.text.length < 30) {
		 Toast.makeText(mContext, 
                    session.getPrefsData(
                        LanguageConstants.enter_Desription,
                        "Please enter minimum 30 characters"
                    ),  Toast.LENGTH_SHORT)
                    .show()
            }
            else
            {
                traffic_feedback_progress.visibility = View.VISIBLE

                if (violOffenceId != null) {
                    mOffenceViewModel.submitOffenceFeedback(
                        evDescription.text.toString().trim(),
                        violOffenceId
                    )
                }
            }
        }
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView

        //parivahan.text = session.getPrefsData( LanguageKey.label_log_mparivahan,"mParivahan")
        //ok_button.text = session.getPrefsData( LanguageKey.btn_ok,"OK")

        txt_dialog.text = message

       /*when (message) {
            "Feedback submitted successfully" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_acci_sub_feedb_succ, "Feedback submitted successfully")
            }
            "Something went wrong,Please try after some time!" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_acci_someti_wrong, "Something went wrong,Please try after some time!")
            }

        }*/

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }
        d.show()
    }


    private fun languageData(){
        session = LanguageKeySession(this)
        binding.tvName.text = session.getPrefsData( LanguageKey.label_traff_name,"Name")
        binding.tvEmailId.text = session.getPrefsData( LanguageKey.label_traff_email,"Email ID")
        binding.tvDescription.text = session.getPrefsData( LanguageKey.label_traff_desc_max,"Description ( Max 250 Characters )")
        ///binding.editTextTextMultiLine.hint = session.getPrefsData( LanguageKey.edit_traff_enter_feedback_max,"Enter feedback ( Minimum 30 Characters )")
        binding.btnFeedback.text = session.getPrefsData( LanguageKey.butt_traff_search,"Send Feedback")
    }
}