package com.nic.mparivahan.Echallan.EchallanNew

import android.annotation.SuppressLint
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Locale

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
                val sdf = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
                val sdf2 = SimpleDateFormat("dd-MM-yyyy" , Locale.getDefault())

                val date1 = sdf.parse(date)
                return sdf2.format(date1!!)
            } catch (e: ParseException) {
                e.printStackTrace()
                date
            }
        }




    }
}