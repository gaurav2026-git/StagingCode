package com.nic.mparivahan.dlservices.utilities

import android.graphics.BitmapFactory
import android.graphics.Color
import android.util.Base64
import android.widget.ImageView
import android.widget.TextView
import androidx.databinding.BindingAdapter
import java.text.SimpleDateFormat
import java.util.*

@BindingAdapter("imageUrl")
fun loadImage(view: ImageView, imageBase64: String) {
    if (imageBase64.isNotEmpty()){
        //val base64Image: String = imageBase64.split(",")[1]
        val imageAsBytes: ByteArray = Base64.decode(imageBase64.toByteArray(), Base64.DEFAULT)
        view.setImageBitmap(BitmapFactory.decodeByteArray(imageAsBytes, 0, imageAsBytes.size))
    }
}

@BindingAdapter("dlValidity")
fun checkValidity(view: TextView?, value: String?) {
    if(!isValidDate(value)){
        view?.setTextColor(Color.RED)
        view?.text = "Expired"
    }else{
        view?.setTextColor(Color.GREEN)
        view?.text = "Not Expired"
    }
}

fun isValidDate(pDateString: String?): Boolean {
    if (pDateString?.isNotEmpty() == true){
        try {
            val date = SimpleDateFormat("MMM dd, yyyy").parse(pDateString)
            return Date().before(date)
        } catch (e: Exception) {
        }
    }
    return false
}