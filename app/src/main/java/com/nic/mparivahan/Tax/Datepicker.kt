package com.nic.mparivahan.Tax

import android.app.DatePickerDialog
import android.content.Context
import android.widget.TextView
import com.google.android.material.textfield.TextInputEditText
import com.nic.mparivahan.R
import java.util.*

object Datepicker {

    fun getdatatime(context: Context, v: TextView?) {
        val c = Calendar.getInstance()
        val year = c.get(Calendar.YEAR)
        val month = c.get(Calendar.MONTH)
        val day = c.get(Calendar.DAY_OF_MONTH)


        val dpd = DatePickerDialog(
            context, R.style.AppTheme,
            { view, year, monthOfYear, dayOfMonth ->
                var day =""
                var month =""
                val months = monthOfYear + 1

                if(dayOfMonth < 10){
                    day ="0"
                }
                if(months < 10){
                    month ="0"
                }
                v!!.setText(day+dayOfMonth  +"/" +month+months  +"/"+year )
            },
            year,
            month,
            day
        )

        dpd.show()
    }

}