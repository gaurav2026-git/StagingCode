package com.nic.mparivahan.dlservices.widget

import android.annotation.SuppressLint
import android.content.Context
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.R
import com.nic.mparivahan.dlservices.utilities.bitmap
import com.squareup.picasso.Picasso

class PopUpClass {
    @SuppressLint("ClickableViewAccessibility")

    fun showPopupWindow(view: View, imgUrl: String, base64: String,context: Context) {
        //Create a View object yourself through inflater
        val inflater = view.context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val popupView = inflater.inflate(R.layout.dl_renewal_custom_popup_image_display, null)

        //Specify the length and width through constants
        val width = LinearLayout.LayoutParams.MATCH_PARENT
        val height = LinearLayout.LayoutParams.MATCH_PARENT

        //Make Inactive Items Outside Of PopupWindow
        val focusable = true

        //Create a window with our parameters
        val popupWindow = PopupWindow(popupView, width, height, focusable)

        //Set the location of the window on the screen
        popupWindow.showAtLocation(view, Gravity.CENTER, 0, 0)

        //Initialize the elements of our window, install the handler

        val docImage: ImageView = popupView.findViewById(R.id.picture_of_doc);

        if (imgUrl.isNotEmpty())
        {
            val picasso = Contstant.loadImages(context)

            picasso
                    .load(imgUrl)
                    .into(docImage)
        }else{
            val bitmapSign = bitmap(base64)
            docImage.setImageBitmap(bitmapSign)
        }


        val buttonEdit = popupView.findViewById<Button>(R.id.messageButton)
        buttonEdit.setOnClickListener { //As an example, display the message
            popupWindow.dismiss()
        }

        //Handler for clicking on the inactive zone of the window
        popupView.setOnTouchListener { mView, mEvent -> //Close the window when clicked
            popupWindow.dismiss()
            true
        }
    }
}