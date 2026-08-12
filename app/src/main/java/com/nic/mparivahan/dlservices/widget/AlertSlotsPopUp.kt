package com.nic.mparivahan.dlservices.widget

import android.annotation.SuppressLint
import android.content.Context
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import com.nic.mparivahan.R

class AlertSlotsPopUp {
    @SuppressLint("ClickableViewAccessibility")
    fun showPopupWindow(view: View, titleStr: Int, pos: Int, listener: AlertSlotListener) {
        //Create a View object yourself through inflater
        val inflater = view.context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val popupView = inflater.inflate(R.layout.dl_renewal_slot_selection_alert, null)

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

        val title: TextView = popupView.findViewById(R.id.title_label);
        title.text = "Are you sure want to proceed \n with the selected slot $titleStr?"

        val okayBt = popupView.findViewById<Button>(R.id.okayButton)
        okayBt.setOnClickListener { //As an example, display the message
            listener.isOkay(pos)
            popupWindow.dismiss()
        }

        val cancelBt = popupView.findViewById<Button>(R.id.cancelButton)
        cancelBt.setOnClickListener { //As an example, display the message
            popupWindow.dismiss()
        }

        //Handler for clicking on the inactive zone of the window
       /* popupView.setOnTouchListener { mView, mEvent -> //Close the window when clicked
            popupWindow.dismiss()
            true
        }*/
    }

    interface AlertSlotListener {
        fun isOkay(pos: Int)
    }
}