package com.nic.mparivahan.Dl.DlUtils

import android.util.Log
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.*

class dateUtils
{
    companion object {

        fun dateformatSarthi(date: String): String
        {
            try
            {
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                {
                    try
                    {
                        var odt = OffsetDateTime.parse(date);
                        var dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy", Locale.ENGLISH);
                        var date_string = dtf.format(odt)
                        return date_string

                    }
                    catch (e:Exception)
                    {
               //         Log.e("Get - > ",e.printStackTrace().toString())
                        return dateformatrequest_sarthi(date)

                    }
                }
                else
                {
                    return date

                }
            }
            catch (e: ParseException)
            {
                e.printStackTrace()

           //     Log.e("dateformatSarthi - > ",e.printStackTrace().toString())


                return dateformatrequest_sarthi(date)

            }

        }


        fun dateformatrequest(date:String):String
        {
            try
            {
                val sdf = SimpleDateFormat("dd-MM-yyyy")
                val sdf2 = SimpleDateFormat("yyyy-MM-dd")

                return  sdf2.format(sdf.parse(date))
            }
            catch (e: ParseException)
            {
                e.printStackTrace()
                return  date
            }
        }

        fun dateformat_for_dl(date: String): String
        {
            try
            {
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                {
                    var odt = OffsetDateTime.parse(date);
                    var dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.ENGLISH);
                    var date_string = dtf.format(odt)
                    return date_string
                }
                else
                {
                    return date

                }
            } catch (e: Exception)
            {
                e.printStackTrace()
                return date

            }

        }



        fun formatdate(fdate: String?): String? {
            var datetime: String? = null
            val inputFormat: DateFormat = SimpleDateFormat("yyyy-MM-dd")
            val d = SimpleDateFormat("dd-MM-yyyy")
            try {
                val convertedDate: Date = inputFormat.parse(fdate)
                datetime = d.format(convertedDate)
            } catch (e: ParseException) {
            }
            return datetime
        }


        fun dateformatrequest_sarthi(date:String):String
        {
            try
            {
                val sdf = SimpleDateFormat("yyyy-MM-dd")
                val sdf2 = SimpleDateFormat("dd-MM-yyyy")

                return  sdf2.format(sdf.parse(date))
            }
            catch (e: ParseException)
            {
                e.printStackTrace()
               // Log.e("dateformatreq",e.printStackTrace().toString())

                return  date
            }
        }


    }







}



