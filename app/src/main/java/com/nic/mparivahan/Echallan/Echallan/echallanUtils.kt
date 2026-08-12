package com.nic.mparivahan.Echallan

import android.annotation.SuppressLint
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.*

class echallanUtils
{

    companion object
    {

//        fun dateformat_for_echallan(date: String): String {
//            try {
//                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
//                    var odt = OffsetDateTime.parse(date);
//                    var dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH);
//                    var date_string = dtf.format(odt)
//                    return date_string
//                } else {
//                    return date
//
//                }
//            } catch (e: Exception) {
//                e.printStackTrace()
//                return date
//
//            }
//
//        }

        @SuppressLint("SimpleDateFormat")
        fun dateformat_for_echallan(date: String): String {
            return try {
                val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                val sdf2 = SimpleDateFormat("dd-MM-yyyy")

                sdf2.format(sdf.parse(date))
            } catch (e: ParseException) {
                e.printStackTrace()
                date
            }
        }




    }
}