package com.nic.mparivahan.Sarathithreeservices.utilities

import android.app.Dialog
import android.content.Context
import android.view.Window
import android.widget.TextView
import com.nic.mparivahan.R
import java.io.IOException



fun validMobileNo(context: Context, title: String)
{
    val dialog = Dialog(context)
    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
    dialog.setCancelable(false)
    dialog.setContentView(R.layout.mvvm_number_dialog)
    val body = dialog.findViewById(R.id.txt_dialog) as TextView
    body.text = title
    val yesBtn = dialog.findViewById(R.id.ok) as TextView
    yesBtn.setOnClickListener {
        dialog.dismiss()
    }
    dialog.show()

}

fun getJsonDataFromAsset(context: Context, fileName: String): String? {
    val jsonString: String
    try {
        jsonString = context.assets.open(fileName).bufferedReader().use { it.readText() }
    } catch (ioException: IOException) {
        ioException.printStackTrace()
        return null
    }
    return jsonString
}

fun fileNameWithMillisec(): String {
    return ""+System.currentTimeMillis()
}