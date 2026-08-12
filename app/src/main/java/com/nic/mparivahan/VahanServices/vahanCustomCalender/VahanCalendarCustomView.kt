package com.nic.mparivahan.VahanServices.vahanCustomCalender

import android.content.Context
import android.text.format.DateFormat
import android.util.AttributeSet
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.CalenderSlotEvent
import com.nic.mparivahan.dlservices.ui.slots.calendar.ExpandableHeightGridView
import java.text.SimpleDateFormat
import java.util.*

class VahanCalendarCustomView : LinearLayout, VahanCalenderUtils {
    private var previousButton: ImageView? = null
    private var nextButton: ImageView? = null
    private var yearDate: TextView? = null
    private var currentDate: TextView? = null
    var calendarGridView: ExpandableHeightGridView? = null

    private val addEventButton: Button? = null
    private val month = 0
    private val year = 0
    private val formatter = SimpleDateFormat("MMMM, yyyy", Locale.ENGLISH)

    private val cal = Calendar.getInstance(Locale.ENGLISH)
    private var mContext: Context? = null
    private var mAdapter: VahanCalenderGridAdapter? = null
    var eventObjectses: ArrayList<CalenderSlotEvent> = ArrayList()

    constructor(context: Context?, eventObjectses: ArrayList<CalenderSlotEvent>) : super(context) {
        this.eventObjectses = eventObjectses
        this.mContext = context
        initializeUILayout()
        setUpCalendarAdapter()
        setPreviousButtonClickEvent()
        setNextButtonClickEvent()
        setGridCellClickEvents()
        // setCurrentDateClickEvent();
    }

    constructor(context: Context?, attrs: AttributeSet?) : super(context, attrs) {
        this.mContext = context
        initializeUILayout()
        setPreviousButtonClickEvent()
        setNextButtonClickEvent()
        setGridCellClickEvents()
        // setCurrentDateClickEvent();
        // Log.d(TAG, "I need to call this method");
    }

    constructor(context: Context?, attrs: AttributeSet?, defStyleAttr: Int) :
            super(context, attrs, defStyleAttr)

    private fun initializeUILayout() {
        val inflater = context?.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val view = inflater.inflate(R.layout.calender_layout, this)
        previousButton = view.findViewById<View>(R.id.previous_month) as ImageView
        nextButton = view.findViewById<View>(R.id.next_month) as ImageView
        yearDate = view.findViewById<View>(R.id.display_current_year) as TextView
        currentDate = view.findViewById<View>(R.id.display_current_date) as TextView
        calendarGridView = view.findViewById<View>(R.id.calendar_grid) as ExpandableHeightGridView
        calendarGridView?.isExpanded = true
    }

    private fun setPreviousButtonClickEvent() {
        previousButton?.setOnClickListener {
            previousMonths()
            // cal.add(Calendar.MONTH, -1);
            // setUpCalendarAdapter();
        }
    }

    private fun setNextButtonClickEvent() {
        nextButton?.setOnClickListener {
            nextMonth()
        }
    }

    fun setGridCellClickEvents(): String? {
        val text = arrayOfNulls<String>(1)
        return text[0]
    }

    fun setUpCalendarAdapter() {
        val dayValueInCells: MutableList<Date> = ArrayList()
        val mCal = cal.clone() as Calendar
        mCal[Calendar.DAY_OF_MONTH] = 1
        val firstDayOfTheMonth = mCal[Calendar.DAY_OF_WEEK] - 2
        mCal.add(Calendar.DAY_OF_MONTH, -firstDayOfTheMonth)

        while (dayValueInCells.size < MAX_CALENDAR_COLUMN) {
            dayValueInCells.add(mCal.time)
            mCal.add(Calendar.DAY_OF_MONTH, 1)
        }

        // Log.d("tag", "Number of date " + dayValueInCells.size());
        //Log.d("tag", "Year: " + cal.get(Calendar.YEAR) + " Month: " + cal.get(Calendar.MONTH))

        val year = DateFormat.format("yyyy", cal.time)
        val month = DateFormat.format("MMMM", cal.time)
        yearDate?.text = year
        currentDate?.text = month

        mAdapter = VahanCalenderGridAdapter(context, dayValueInCells, cal, eventObjectses)
        calendarGridView?.adapter = mAdapter
    }

    override fun nextMonth() {
        cal.add(Calendar.MONTH, 1)
        setUpCalendarAdapter()
    }

    override fun previousMonths() {
        cal.add(Calendar.MONTH, -1)
        setUpCalendarAdapter()
    }

    /*fun setSelectedDates(eventObjectses: CalenderSlotEvent) {
        this.eventObjectses.add(eventObjectses)
        mAdapter?.notifyDataSetChanged()
    }*/

    /*fun removeSelectedDate(eventObjectses: CalenderSlotEvent?) {
        for (i in this.eventObjectses.indices) {
            *//* if (this.eventObjectses.get(i).getDate().toString().equals(eventObjectses.getDate().toString())) {
                this.eventObjectses.remove(i);
                // TODO: 10/18/2017 here are some tricks
//                break;
            }*//*
        }
        mAdapter?.notifyDataSetChanged()
    }*/

    companion object {
        private const val MAX_CALENDAR_COLUMN = 42
    }
}