package com.nic.mparivahan.VahanServices.FitnessCertificateRescheduleAppointment

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.AppCompatTextView
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityFitnessAppointmentBinding

class AppointmentNoScreen : AppCompatActivity() {

    private lateinit var binding: ActivityFitnessAppointmentBinding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var pDialog: ProgressDialog
    lateinit var languageKeySession: LanguageKeySession
    private var previousAppointmentList: ArrayList<DobjListFitnessModal> = ArrayList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFitnessAppointmentBinding.inflate(layoutInflater)
        setContentView(binding.root)
        languageKeySession = LanguageKeySession(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            languageKeySession.getPrefsData(
                LanguageConstants.label_challan_please_wait, this.getString(
                    R.string.loading_msg
                )
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        initUI()

        binding.getUserDetailsBtn.setOnClickListener {
            pDialog.show()
            viewModel.getAppointmentDetailsForReschedule(
                this@AppointmentNoScreen,
                binding.applicationNoEt.text.toString()
            )
        }

        viewModel.fitnessRescheduleAppointmentSuccess.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
            if (it.appt_cofigDobj.max_book_reschdule_no > 0) {
                previousAppointmentList = it.dobjList
                showInformationDialog(
                    it.appt_cofigDobj.max_book_reschdule_no,
                    it.appt_cofigDobj.max_ReleaseApptTime,
                    it
                )
            }
        }

        viewModel.fitnessRescheduleAppointmentError.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
        }
    }

    private fun initUI() {
        retrofitService = VahanProService.getInstance(this)
        viewModel =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(retrofitService))
            )[VahanProViewModle::class.java]

    }

    private fun showInformationDialog(
        maxBookRescheduleNo: Int,
        maxReleaseApptTime: String?,
        fitnessRescheduleAppointmentSuccessModal: FitnessRescheduleAppointmentSuccessModal,
    ) {
        val d = Dialog(this)
        d.setContentView(R.layout.dialog_resc_fitness_appointment)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val maximumReschedulingValueTv: AppCompatTextView =
            d.findViewById(R.id.maximumReschedulingValueTv)
        val attemptedReschedulingValueTv: AppCompatTextView =
            d.findViewById(R.id.attemptedReschedulingValueTv)
        val balanceReschedulingValueTv: AppCompatTextView =
            d.findViewById(R.id.balanceReschedulingValueTv)
        val proceed = d.findViewById<AppCompatButton>(R.id.proceedBtn)
        val cancel = d.findViewById<AppCompatButton>(R.id.cancelBtn)
        cancel.setOnClickListener {
            d.dismiss()
        }

        proceed.setOnClickListener {
            if (previousAppointmentList.size > 0) {
                d.dismiss()
                val intent = Intent(this@AppointmentNoScreen, PreviousAppointmentScreen::class.java)
                intent.putExtra("PreviousAppointmentList", previousAppointmentList)
                intent.putExtra("modalClass", fitnessRescheduleAppointmentSuccessModal)
                startActivity(intent)
            }

        }
        maximumReschedulingValueTv.text = maxBookRescheduleNo.toString()
        attemptedReschedulingValueTv.text = maxReleaseApptTime.toString()
        val calculatedRemainingValue = maxBookRescheduleNo - maxReleaseApptTime!!.toInt()
        balanceReschedulingValueTv.text = calculatedRemainingValue.toString()
        d.show()
    }
}