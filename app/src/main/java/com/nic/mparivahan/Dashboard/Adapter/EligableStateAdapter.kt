package com.nic.mparivahan.Dashboard.Adapter

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Account.Model.StateX
import com.nic.mparivahan.R


class EligableStateAdapter(private var list:ArrayList<StateX>, private val context: Context) : RecyclerView.Adapter<EligableStateAdapter.ViewHolder>() {


    // create new views
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        var view = LayoutInflater.from(parent.context).inflate(R.layout.eligable_state, parent, false)
        return ViewHolder(view)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        try {
            var state_name: String = list[position].name
            holder.state_name.text = state_name


        }
        catch (error: Exception)
        {
            error.printStackTrace()
            Log.e("AdapterEoor", error.toString())
        }

    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return list.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
    {
        val state_name: TextView = itemView.findViewById(R.id.state_name)

    }



}
