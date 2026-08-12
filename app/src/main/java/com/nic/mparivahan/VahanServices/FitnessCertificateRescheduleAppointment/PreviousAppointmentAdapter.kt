package com.nic.mparivahan.VahanServices.FitnessCertificateRescheduleAppointment

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatTextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.dlservices.utilities.Utility

class PreviousAppointmentAdapter (
    val context: Context,
    private val previousAppointmentList: ArrayList<PreviousBookingListModal>,
    val langSession: LanguageKeySession,
) :
    RecyclerView.Adapter<PreviousAppointmentAdapter.DataViewHolder>(){

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val appointmentDateValueTv: AppCompatTextView = itemView.findViewById(R.id.appointmentDateValueTv)
        val appointmentTimeValueTv: AppCompatTextView = itemView.findViewById(R.id.appointmentTimeValueTv)
        val appointmentServiceValueTv: AppCompatTextView = itemView.findViewById(R.id.appointmentServiceValueTv)
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.row_item_previous_booked_fitness_appointment, parent, false);
        return DataViewHolder(view)
    }

    override fun getItemCount(): Int {
        return  previousAppointmentList.size
    }

    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        val model = previousAppointmentList[position]

        if (Utility.isNotNullEmpty(model.appoint_Dt)) {
            val splitDate = model.appoint_Dt.split(" ")
            holder.appointmentDateValueTv.text = splitDate[0]
        }

        if (Utility.isNotNullEmpty(model.booked_slot_descr)) {
            holder.appointmentTimeValueTv.text = model.booked_slot_descr
        }

        if (Utility.isNotNullEmpty(model.services_descr)) {
            holder.appointmentServiceValueTv.text = model.services_descr
        }

    }
}