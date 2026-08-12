package com.nic.mparivahan.VahanServices.VahanAdapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.ApplicationStatusModel.Currentlist
import com.nic.mparivahan.VahanServices.VahanAppStatusInter


class ApplicationNoAdapter(private var appList: ArrayList<Currentlist>, private val context: Context, val updateDashboardRc: VahanAppStatusInter) : RecyclerView.Adapter<ApplicationNoAdapter.ViewHolder>() {

    // create new views
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        var view = LayoutInflater.from(parent.context)
            .inflate(R.layout.application_list_item, parent, false)
        return ViewHolder(view)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        try
        {
            var app_no: String = appList[position].applnolist[0].appl_no
            var rc_number  = appList[position].applnolist[0].regno
            holder.rc_number.text = app_no
            holder.linear_layout.setOnClickListener(View.OnClickListener {
                try
                {
                    updateDashboardRc.onUpateListner(app_no,position,rc_number)
                }
                catch (e:Exception)
                {
                    e.printStackTrace()
                }
            })


        } catch (error: Exception) {
            error.printStackTrace()
        }

    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return appList.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
    {
        val rc_number: TextView = itemView.findViewById(R.id.rc_number)
        val linear_layout: LinearLayout = itemView.findViewById(R.id.vehicle_linear)


    }



}
