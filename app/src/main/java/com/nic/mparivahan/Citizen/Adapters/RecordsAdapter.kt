package com.nic.mparivahan.Citizen.Adapters

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Citizen.Models.Content
import com.nic.mparivahan.R

class RecordsAdapter(private val mList: ArrayList<Content>, private val mContext: Context) :
    RecyclerView.Adapter<RecordsAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.dashboard_records, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val mModel = mList[position]
        holder.recordCount.text = mModel.recordCount.toString()
        holder.recordType.text = mModel.recordName

        if(mModel.recordName == "PENDING"){
            holder.recordType.setTextColor(Color.parseColor("#FD6D35"));
            holder.recordCount.setTextColor(Color.parseColor("#FD6D35"));
        }else{
            holder.recordType.setTextColor(Color.parseColor("#19A15F"));
            holder.recordCount.setTextColor(Color.parseColor("#19A15F"));
        }
    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val recordType: TextView = itemView.findViewById(R.id.record_type)
        val recordCount: TextView = itemView.findViewById(R.id.record_count)
    }
}

