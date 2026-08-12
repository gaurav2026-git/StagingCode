package com.nic.mparivahan.Sarathithreeservices.view

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Sarathithreeservices.model.app_status.ApplFlowStatus
import com.nic.mparivahan.Sarathithreeservices.network.OpenScreen
import java.util.*

class AppStatusAdapter(
    private val mList: ArrayList<ApplFlowStatus>,
    private val mContext: Context,
    private val mOpenScreen: OpenScreen,
) :
    RecyclerView.Adapter<AppStatusAdapter.ViewHolder>() {
    var values = 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.app_status_adapter, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val mModel = mList[position]
        //holder.app_ser_no.text = mModel.flowSlno.toString()
        holder.app_status_name.text = mModel.acDesc

        if(values == 0 && mModel.status.equals(MultiServiceConstants.Pending, true)){
            holder.app_status_status.text = mContext.getString(R.string.proceed_new)
            holder.app_status_status.setTextColor(ContextCompat.getColor(mContext, R.color.never_mix))
            holder.app_ser_no.setBackgroundResource(R.drawable.circle_white_gray)
            holder.app_ser_no.setTextColor(ContextCompat.getColor(mContext, R.color.white))
            values++
        }else if(mModel.status.equals(MultiServiceConstants.Completed, true)){
            holder.app_status_status.text = MultiServiceConstants.Completed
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
                mOpenScreen.onScreen(mModel.acCd, position,mModel.trCd)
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

class PendingAdapter(
    private val mList: ArrayList<String>
) :
    RecyclerView.Adapter<PendingAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.pending_status_adapter, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val mModel = mList[position]
        holder.app_status_name.text = mModel

    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val app_status_name: TextView = itemView.findViewById(R.id.app_status_name)
    }

}

