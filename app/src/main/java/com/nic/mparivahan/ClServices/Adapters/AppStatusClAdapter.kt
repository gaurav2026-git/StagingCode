package com.nic.mparivahan.ClServices.Adapters

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.ClServices.Pojo.ClApplFlowStatus
import com.nic.mparivahan.R
import com.nic.mparivahan.Sarathithreeservices.network.OpenScreen
import java.util.*

class AppStatusClAdapter (
    private val mList: ArrayList<ClApplFlowStatus>,
    private val mContext: Context,
    private val mOpenScreen: OpenScreen,
) :
    RecyclerView.Adapter<AppStatusClAdapter.ViewHolder>() {
    var values = 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.app_status_adapter, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val mModel = mList[position]

        holder.app_status_name.text = mModel.acDesc

        if(values == 0 && mModel.status.equals("Pending", true)){
            holder.app_status_status.text = mContext.getString(R.string.proceed_new)
            holder.app_status_status.setTextColor(ContextCompat.getColor(mContext, R.color.never_mix))
            holder.app_ser_no.setBackgroundResource(R.drawable.circle_white_gray)
            holder.app_ser_no.setTextColor(ContextCompat.getColor(mContext, R.color.white))
            values++
        }else if(mModel.status.equals("Completed", true)){
            holder.app_status_status.text = "Completed"
            holder.app_status_status.setTextColor(ContextCompat.getColor(mContext, R.color.green))
            holder.app_ser_no.setBackgroundResource(R.drawable.circle_blue)
            holder.app_ser_no.setTextColor(ContextCompat.getColor(mContext, R.color.blue_color))
        }else{
            holder.app_status_status.text = mModel.status
            holder.app_ser_no.setBackgroundResource(R.drawable.circle_white_gray)
            holder.app_ser_no.setTextColor(ContextCompat.getColor(mContext, R.color.white))
            holder.app_status_status.setTextColor(ContextCompat.getColor(mContext, R.color.gray))
        }


        holder.app_status_status.setOnClickListener {
            if(holder.app_status_status.text == mContext.getString(R.string.proceed_new)){
                Log.d("clickValue", mModel.trCd.toString())
                mOpenScreen.onScreen(mModel.acCd, position, mModel.trCd)
            }
        }
    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val app_ser_no: TextView = itemView.findViewById(R.id.app_ser_no)
        val app_status_name: TextView = itemView.findViewById(R.id.app_status_name)
        val app_status_status: TextView = itemView.findViewById(R.id.app_status_status)

    }

}

