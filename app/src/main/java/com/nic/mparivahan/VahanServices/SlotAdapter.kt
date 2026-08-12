package com.nic.mparivahan.VahanServices

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanViewModel.SlotAppointmentModel

public class SlotAdapter(
        val slots : List<SlotAppointmentModel>,
        val onItemListener: OnDateSelected,
        val langSess: LanguageKeySession
) :
    RecyclerView.Adapter<SlotAdapter.SlotViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SlotViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view: View = inflater.inflate(R.layout.item_slot_list, parent, false)
        return SlotViewHolder(view, onItemListener)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: SlotViewHolder, position: Int) {
        holder.slotNumber.text =  langSess.getPrefsData(LanguageConstants.LABEL_SLOT, "Slot") + " " + (position+1)
        holder.seatsAvailable.text = slots[position].avail_seats
        holder.slotTime.text = slots[position].slot
    }

    override fun getItemCount(): Int {
        return slots.size
    }

    interface OnDateSelected {
        fun onDateSelected(position: Int, clickAble : Boolean)
    }

    class SlotViewHolder(itemView: View, onItemListener: OnDateSelected) :
        RecyclerView.ViewHolder(itemView), View.OnClickListener {
        val slotNumber : TextView = itemView.findViewById(R.id.slot_Number)
        val slotTime : TextView = itemView.findViewById(R.id.slot_time)
        val seatsAvailable : TextView = itemView.findViewById(R.id.tv_seats)
        val cardView : CardView = itemView.findViewById(R.id.slot_cardView)
        private val onItemListener: OnDateSelected = onItemListener
        override fun onClick(view: View) {
            onItemListener.onDateSelected(adapterPosition,
                cardView.cardBackgroundColor.equals(ContextCompat.getColor( itemView.context,
                R.color.dateRed)))
        }

        init {
            itemView.setOnClickListener(this)
        }
    }

}