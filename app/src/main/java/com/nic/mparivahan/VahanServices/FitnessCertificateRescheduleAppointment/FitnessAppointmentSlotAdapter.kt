package com.nic.mparivahan.VahanServices.FitnessCertificateRescheduleAppointment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanViewModel.SlotAppointmentModel
import com.nic.mparivahan.dlservices.utilities.Utility

class FitnessAppointmentSlotAdapter(
    val slots: List<SlotAppointmentModel>,
    val onItemListener: OnDateSelected,
    val langSess: LanguageKeySession
) : RecyclerView.Adapter<FitnessAppointmentSlotAdapter.SlotViewHolder>() {
    class SlotViewHolder(itemView: View, onItemListener: OnDateSelected) :
        RecyclerView.ViewHolder(itemView), View.OnClickListener {
        val appointmentAvailableSeatValueTv: TextView =
            itemView.findViewById(R.id.appointmentAvailableSeatValueTv)
        val appointmentTimeValueTv: TextView = itemView.findViewById(R.id.appointmentTimeValueTv)
        val appointmentTotalSeatValueTv: TextView =
            itemView.findViewById(R.id.appointmentTotalSeatValueTv)
        val cardView: CardView = itemView.findViewById(R.id.slot_cardView)
        private val onItemListener: OnDateSelected = onItemListener
        override fun onClick(view: View) {
            onItemListener.onDateSelected(
                adapterPosition,
                cardView.cardBackgroundColor.equals(
                    ContextCompat.getColor(
                        itemView.context,
                        R.color.dateRed
                    )
                )
            )
        }

        init {
            itemView.setOnClickListener(this)
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SlotViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view: View =
            inflater.inflate(R.layout.item_fitness_reschedule_appointment_slot, parent, false)
        return SlotViewHolder(view, onItemListener)
    }

    override fun onBindViewHolder(
        holder: SlotViewHolder,
        position: Int
    ) {
        val modal = slots[position]

        if (Utility.isNotNullEmpty(modal.slot))
            holder.appointmentTimeValueTv.text = modal.slot

        if (Utility.isNotNullEmpty(modal.avail_seats))
            holder.appointmentAvailableSeatValueTv.text = modal.avail_seats

        if (Utility.isNotNullEmpty(modal.total_seat))
            holder.appointmentTotalSeatValueTv.text = modal.total_seat
    }

    override fun getItemCount(): Int {
        return slots.size
    }

    interface OnDateSelected {
        fun onDateSelected(position: Int, clickAble: Boolean)
    }

}