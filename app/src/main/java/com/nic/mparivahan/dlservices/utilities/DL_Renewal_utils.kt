package com.nic.mparivahan.dlservices.utilities


import android.graphics.BitmapFactory
import android.util.Base64
import android.widget.ImageView
import java.text.ParseException
import java.text.SimpleDateFormat

class DL_Renewal_utils {

companion object {
    fun setimage(image: ImageView, base64_String: String?) {
        val decodedString = Base64.decode(base64_String, Base64.DEFAULT)
        val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
        image.setImageBitmap(decodedByte)
    }

    fun parseDate(validTillDate: String): String? {
        return try {
            val date = SimpleDateFormat("yyyy-MM-dd").parse(validTillDate)
            SimpleDateFormat("MMM dd, yyyy").format(date)
        } catch (e: ParseException) {
            e.printStackTrace()
            validTillDate.substring(0, 10)
        } catch (e: Exception) {
            e.printStackTrace()
            validTillDate
        }
    }


    fun parseDate_for_Submit_the_request(validTillDate: String): String? {
        return try {
            val date = SimpleDateFormat("yyyy-MM-dd").parse(validTillDate)
            SimpleDateFormat("yyyy-MM-dd").format(date)
        } catch (e: ParseException) {
            e.printStackTrace()
            validTillDate.substring(0, 10)
        } catch (e: Exception) {
            e.printStackTrace()
            validTillDate
        }
    }

}

}
