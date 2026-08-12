package com.nic.mparivahan.Welcome

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.view.Window
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat.startActivity
import com.nic.mparivahan.R


// class variable
class VersionUpdateDiloge {
    companion object
    {
        fun showVersionUpdate(context: Context)
        {
            var dialog = Dialog(context);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setContentView(R.layout.version_update)
            dialog.getWindow()?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            var close = dialog.findViewById<TextView>(R.id.close)
            var okButton=dialog.findViewById<TextView>(R.id.update)

            close.setOnClickListener {
                dialog.dismiss()
            }
            okButton.setOnClickListener {
                dialog.dismiss()
                try {
                    val viewIntent = Intent(
                        "android.intent.action.VIEW",
                        Uri.parse("https://play.google.com/store/apps/details?id=com.nic.mparivahan"))
                    context.startActivity(viewIntent)
                } catch (e: Exception) {

                    e.printStackTrace()
                }
            }
            dialog.show()
        }
    }
}


