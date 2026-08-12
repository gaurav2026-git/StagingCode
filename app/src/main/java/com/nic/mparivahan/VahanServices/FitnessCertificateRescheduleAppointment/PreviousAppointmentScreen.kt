package com.nic.mparivahan.VahanServices.FitnessCertificateRescheduleAppointment

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityPreviousFitnessAppoitmentBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class PreviousAppointmentScreen : AppCompatActivity() {

    private lateinit var binding: ActivityPreviousFitnessAppoitmentBinding
    private var previousAppointmentList: ArrayList<DobjListFitnessModal> = ArrayList()
    private var previousBookedAppointmentList: ArrayList<PreviousBookingListModal> = ArrayList()
    private lateinit var successModalClass: FitnessRescheduleAppointmentSuccessModal
    private lateinit var langSession: LanguageKeySession
    private lateinit var previousAppointmentAdapter: PreviousAppointmentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPreviousFitnessAppoitmentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (intent.hasExtra("PreviousAppointmentList")) {
            previousAppointmentList =
                intent.getSerializableExtra("PreviousAppointmentList") as ArrayList<DobjListFitnessModal>
            successModalClass =
                intent.getSerializableExtra("modalClass") as FitnessRescheduleAppointmentSuccessModal
            previousBookedAppointmentList = successModalClass.prevbookList
        }
        langSession = LanguageKeySession(this@PreviousAppointmentScreen)
        if (previousAppointmentList.size > 0) {
            binding.appointmentNoValueTv.text = previousAppointmentList[0].appointmentID
            if (Utility.isNotNullEmpty(previousAppointmentList[0].appoint_Dt)) {
                val splitDate = previousAppointmentList[0].appoint_Dt!!.split(" ")
                binding.appointmentDateValueTv.text = splitDate[0]
            }

            binding.regNoValueTv.text = previousAppointmentList[0].regn_no
            binding.appointmentBookedDateValueTv.text = previousAppointmentList[0].booked_day_descr
            binding.slotTimeValueTv.text = previousAppointmentList[0].booked_slot_descr
            binding.serviceUsedValueTv.text = previousAppointmentList[0].services_descr
        }

        initUI()
    }

    private fun initUI() {
        binding.previousAppointmentRv.layoutManager = LinearLayoutManager(this)
        previousAppointmentAdapter =
            PreviousAppointmentAdapter(this, previousBookedAppointmentList, langSession)
        binding.previousAppointmentRv.adapter = previousAppointmentAdapter
        binding.rescheduleAppointmentBtn.setOnClickListener {
            val intent = Intent(this@PreviousAppointmentScreen, AppointmentSlotActivity::class.java)
            intent.putExtra("modalClass", successModalClass)
            startActivity(intent)
        }
    }
}