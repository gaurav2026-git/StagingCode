package com.nic.mparivahan.VahanServices.VahanAdapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.VahanModel.SlotDateModel
import com.nic.mparivahan.dlservices.utilities.Utility
import java.util.*

internal class CalendarAdapter(
    private val daysOfMonth: ArrayList<SlotDateModel>,
    private val onItemListener: OnItemListener,
    private val selectedDateFromCalender: String
) :
    RecyclerView.Adapter<CalendarAdapter.CalendarViewHolder>() {

    private var selectedDate: String = ""
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CalendarViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view: View = inflater.inflate(R.layout.calender_cell, parent, false)
        return CalendarViewHolder(view, onItemListener)
    }

    @SuppressLint("SimpleDateFormat")
    override fun onBindViewHolder(holder: CalendarViewHolder, position: Int) {
        holder.dayOfMonth.text = daysOfMonth[position].text



        if (Utility.isNotNullEmpty(selectedDate) && selectedDate == holder.dayOfMonth.text.toString()) {
            holder.cardView.setCardBackgroundColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.white
                )
            )
            holder.dayOfMonth.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.dateEmpty
                )
            )
        }

        holder.cardView.setOnClickListener {
            if (Utility.isNotNullEmpty(selectedDate) && selectedDate == holder.dayOfMonth.text.toString()) {
                holder.cardView.setCardBackgroundColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.white
                    )
                )
                holder.dayOfMonth.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.dateEmpty
                    )
                )

                onItemListener.onItemClick(position, holder.dayOfMonth.text as String)

            } else {
                holder.cardView.setCardBackgroundColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.dateRed
                    )
                )
                holder.dayOfMonth.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.white
                    )
                )
                selectedDate = holder.dayOfMonth.text as String
                onItemListener.onItemClick(position, holder.dayOfMonth.text as String)

                notifyItemChanged(position)
            }


        }


    }

    override fun getItemCount(): Int {
        return daysOfMonth.size
    }

    interface OnItemListener {
        fun onItemClick(position: Int, dayText: String?)
    }

    class CalendarViewHolder(itemView: View, onItemListener: OnItemListener) :
        RecyclerView.ViewHolder(itemView), View.OnClickListener {
        val dayOfMonth: TextView = itemView.findViewById(R.id.cellDayText)
        val cardView: CardView = itemView.findViewById(R.id.date_card_view)
        private val onItemListener: OnItemListener = onItemListener
        override fun onClick(view: View) {

        }
    }
}