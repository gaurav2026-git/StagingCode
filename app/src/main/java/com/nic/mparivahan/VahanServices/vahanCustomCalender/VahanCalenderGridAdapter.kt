package com.nic.mparivahan.VahanServices.vahanCustomCalender

import android.content.Context
import android.graphics.Color
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.CalenderSlotEvent
import java.util.*

class VahanCalenderGridAdapter (context: Context?, private val monthlyDates: List<Date>, private val currentDate: Calendar, private val allSlots: List<CalenderSlotEvent>) : ArrayAdapter<Any?>(context!!, R.layout.single_cell_layout) {

    private val mInflater: LayoutInflater = LayoutInflater.from(context)

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val mDate = monthlyDates[position]
        val dateCal = Calendar.getInstance()
        dateCal.time = mDate
        val dayValue = dateCal[Calendar.DAY_OF_MONTH]
        val displayMonth = dateCal[Calendar.MONTH] + 1
        val displayYear = dateCal[Calendar.YEAR]
        val currentMonth = currentDate[Calendar.MONTH] + 1
        val currentYear = currentDate[Calendar.YEAR]
        var view = convertView
        if (view == null) {
            view = mInflater.inflate(R.layout.single_cell_layout, parent, false)
        }
        /*if (displayMonth == currentMonth && displayYear == currentYear) {
            view.setBackgroundColor(Color.parseColor("#F5F5F5"));
        } else {
            view.setAlpha(0.4f);
        }*/
        //Add day to calendar
        val cellNumber = view!!.findViewById<View>(R.id.calendar_date_id) as TextView
        cellNumber.text = dayValue.toString()
        if (displayMonth == currentMonth && displayYear == currentYear) {
            cellNumber.setTextColor(Color.parseColor("#000000"))
        } else {
            cellNumber.alpha = 0.4f
        }

        // TextView eventIndicator = (TextView) view.findViewById(R.id.event_id);
        val eventCalendar = Calendar.getInstance()
        for (i in allSlots.indices) {
            eventCalendar.time = allSlots[i].date
            //Log.d("tag-g1", "convert-t: " +eventCalendar.time+ " slots-t: " + allSlots[i].date)
            //Log.d("tag-g2", "convert-t: $dayValue slots-t: $displayMonth")

            if (dayValue == eventCalendar[Calendar.DAY_OF_MONTH] && displayMonth == eventCalendar[Calendar.MONTH] + 1) {

                //eventIndicator.setText(allEvents.get(i).getMessage());
                cellNumber.setTextColor(context.resources.getColor(R.color.white))
                cellNumber.background = allSlots[i].color
                /// view.setBackgroundColor(allEvents.get(i).getColor());
            }
            //&& displayYear == eventCalendar.get(Calendar.YEAR)
        }
        return view
    }

    override fun getCount(): Int {
        return monthlyDates.size
    }

    override fun getItem(position: Int): Any {
        return monthlyDates[position]
    }

    fun getEvent(position: Int): CalenderSlotEvent {
        return allSlots[position]
    }

    override fun getPosition(item: Any?): Int {
        return monthlyDates.indexOf(item)
    }

}