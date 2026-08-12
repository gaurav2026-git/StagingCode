package com.m.mparivahan.vehicle.adapter

import android.app.Dialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R


class VehicleServiceAdapter(/*private val mList: List<ItemsViewModel>,*/ private val context: Context) : RecyclerView.Adapter<VehicleServiceAdapter.ViewHolder>() {

    // create new views
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // inflates the card_view_design view
        // that is used to hold list item
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_vehicle_service, parent, false)

        return ViewHolder(view)
    }

    // binds the list items to a view
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
/*
        val ItemsViewModel = mList[position]

        // sets the image to the imageview from our itemHolder class
        holder.imageView.setImageResource(ItemsViewModel.image)

        // sets the text to the textview from our itemHolder class
        holder.textView.text = ItemsViewModel.text*/


//        holder.textView.setOnClickListener {
//            showDialog("",context =context)
//        }

    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return 5
    }

    // Holds the views for adding it to image and text
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val textView: TextView = itemView.findViewById(R.id.txtGoForAvailable)
    }


//    private fun showDialog(title: String, context: Context) {
//        val dialog = Dialog(context)
//        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
//        dialog.setCancelable(false)
//        dialog.setContentView(R.layout.custom_dialog)
//        val  btnProceedWithAdhaar= dialog.findViewById(R.id.btnProceedWithAdhaar) as AppCompatButton
//        val btnProceedWithNumber = dialog.findViewById(R.id.btnProceedWithNumber) as AppCompatButton
//        btnProceedWithNumber.setOnClickListener {
//            dialog.dismiss()
//        }
//        btnProceedWithAdhaar.setOnClickListener { dialog.dismiss() }
//        dialog.show()
//
//    }

}