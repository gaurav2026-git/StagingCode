package com.nic.mparivahan.dlservices.ui.idp

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.dlservices.data.model.idp.IdpcovgradesItem
import java.util.*

class CovAdapter(
    private var mList: ArrayList<IdpcovgradesItem?>?,
    private val mContext: DLIdpActivity,
    val onItemListener: CovAdapter.OnCheckBoxListner) :
    RecyclerView.Adapter<CovAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.cov_adapter, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mModel = mList?.get(position)

        if (mModel != null) {
            holder.cov_txt.text = mModel.idpcovgrdDesc
            if(mModel.status)
            {
                holder.cov_check_box.isChecked = true}
        }

        holder.cov_check_box.setOnCheckedChangeListener { buttonView, isChecked ->
            onItemListener.onCheckBoxSelected(position, isChecked)
            if (mModel != null) {
                if (!mModel.status){
                    mList?.set(position,IdpcovgradesItem(mModel.idpCovgrdCd,
                        mModel.idpcovgrdDesc,true))
                    mContext.mIdpcovgradesItem?.set(position,IdpcovgradesItem(mModel.idpCovgrdCd,
                        mModel.idpcovgrdDesc,true))
                    notifyDataSetChanged()
                }
                else{
                    mList?.set(position,IdpcovgradesItem(
                        mModel.idpCovgrdCd,
                        mModel.idpcovgrdDesc,false))
                    mContext.mIdpcovgradesItem?.set(position,IdpcovgradesItem(mModel.idpCovgrdCd,
                        mModel.idpcovgrdDesc,false))
                    notifyDataSetChanged()

                }
            }
        }


    }

    override fun getItemCount(): Int {
        return mList!!.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val cov_check_box: CheckBox = itemView.findViewById(R.id.cov_check_box)
        val cov_txt: TextView = itemView.findViewById(R.id.cov_txt)

    }

    interface OnCheckBoxListner {
        fun onCheckBoxSelected(position: Int, clickAble: Boolean)
    }
    fun updata (mList: ArrayList<IdpcovgradesItem?>?){
        if (mList != null) {
            this.mList = mList
        }

        notifyDataSetChanged()

    }

}

