package com.nic.mparivahan.DLServicesAuth.SarthiUtils

import android.annotation.SuppressLint
import android.util.Log
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.*

class sutils {
    companion object {



        fun dateformatSarthi(date: String): String {
            try {
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                {
                    try {
                        var odt = OffsetDateTime.parse(date);
                        var dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy", Locale.ENGLISH);
                        var date_string = dtf.format(odt)
                        return date_string

                    }
                    catch (e: Exception)
                    {
                //        Log.e("Get - > ", e.printStackTrace().toString())
                        return dateformatrequest_sarthi(date)

                    }
                }
                else
                {
                    return date

                }
            } catch (e: ParseException)
            {
                e.printStackTrace()

             //   Log.e("dateformatSarthi - > ", e.printStackTrace().toString())


                return dateformatrequest_sarthi(date)

            }

        }


        fun dateformatrequest(date: String): String {
            try {
                val sdf = SimpleDateFormat("dd-MM-yyyy")
                val sdf2 = SimpleDateFormat("yyyy-MM-dd")

                return sdf2.format(sdf.parse(date))
            } catch (e: ParseException) {
                e.printStackTrace()
                return date
            }
        }

        fun dateformat_for_dl(date: String): String {
            try {
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    var odt = OffsetDateTime.parse(date);
                    var dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.ENGLISH);
                    var date_string = dtf.format(odt)
                    return date_string
                } else {
                    return date

                }
            } catch (e: Exception) {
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


        fun dateformatrequest_sarthi(date: String): String {
            try {
                val sdf = SimpleDateFormat("yyyy-MM-dd")
                val sdf2 = SimpleDateFormat("dd-MM-yyyy")

                return sdf2.format(sdf.parse(date))
            } catch (e: ParseException) {
                e.printStackTrace()
        //        Log.e("dateformatreq", e.printStackTrace().toString())

                return date
            }
        }

        // change  dd-MMM-yyyy to  yyyy-MM-dd -->
        fun changedateformat1(date: String): String {
            try {
                // Log.e("Calling dateCha",date)
                val sdf = SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH)
                val sdf2 = SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH)
                return sdf2.format(sdf.parse(date)!!)
            }
            catch (e: ParseException)
            {
                e.printStackTrace()
                return changedateformat2(date)
            }
        }
        fun changedateformat2(date: String): String {
            try {
                // Log.e("Calling dateCha",date)
                val sdf = SimpleDateFormat("MMM dd, yyyy")
                val sdf2 = SimpleDateFormat("yyyy-MM-dd")

                return sdf2.format(sdf.parse(date))
            } catch (e: ParseException) {
                e.printStackTrace()
                return date
            }
        }




        @SuppressLint("SimpleDateFormat")
        fun changeUpdateDlDate(date: String) : String {
            return try {
                val outFormat = SimpleDateFormat("yyyy-MM-dd")
                val inputFormat = SimpleDateFormat("dd-MMM-yyyy")
                //val outFormat = SimpleDateFormat("MMM d, yyyy hh:mm:ss a")

                outFormat.format(inputFormat.parse(date))
            }catch (e: Exception){
                e.printStackTrace()
                date
            }
        }

        fun checkExpireBeforeAfter(d1: String?): Boolean
        {
            try {
                val today = Date()
                @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("dd-MMM-yyyy")
                val date1 = sdf.parse(d1)
                if (date1.before(today))
                {
                    return true
                }
            }
            catch (ex: ParseException)
            {
                ex.printStackTrace()
                return false

            } catch (ex: java.lang.Exception)
            {
                ex.printStackTrace()
                return false

            }
            return false
        }


        // get the smaller date-->
        fun getSmallerDate(d1: String?,d2: String?): String
        {
            try {
                @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("dd-MMM-yyyy")
                val date1 = sdf.parse(d1)
                val date2 = sdf.parse(d2)

                if (date1<date2)
                {
                    return d1.toString()
                }
                else if(date1>date2)
                {
                    return d2.toString()
                }
                else
                {
                    return d1.toString()

                }
            }
            catch (ex: ParseException)
            {
                ex.printStackTrace()
                return d1.toString()

            } catch (ex: Exception)
            {
                ex.printStackTrace()
                return d1.toString()

            }
            return d1.toString()
        }



        fun checkFutureDateDLRenweal(d1: String?): Boolean
        {
            try {
                val today = Date()
                @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("yyyy-MM-dd")
                val date1 = sdf.parse(d1)
                if (date1.before(today))
                {
                    return true
                }
                else
                {
                    return false
                }
            }
            catch (ex: ParseException)
            {
                ex.printStackTrace()
                return false

            } catch (ex: java.lang.Exception)
            {
                ex.printStackTrace()
                return false

            }
            return false
        }


        fun checkFutureDate(d1: String?): Boolean
        {
            try {
                val today = Date()
                @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("yyyy-MM-dd")
                val date1 = sdf.parse(d1)
                if (date1.after(today))
                {
                    return true
                }
                else
                {
                    return false
                }
            }
            catch (ex: ParseException)
            {
                ex.printStackTrace()
                return false

            } catch (ex: java.lang.Exception)
            {
                ex.printStackTrace()
                return false

            }
            return false
        }





    }


}



