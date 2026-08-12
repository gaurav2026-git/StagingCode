package com.nic.mparivahan.DlCombineServices.Adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import java.util.*

/*
class ServiceListAdapter(
    private var mList: ArrayList<String>) :
    RecyclerView.Adapter<ServiceListAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.multi_service, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mModel = mList?.get(position)

        if (mModel != null) {
            holder.service.text = mModel
        }
    }

    override fun getItemCount(): Int {
        return mList!!.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val checkBox: CheckBox = itemView.findViewById(R.id.service_check_box)
        val service : TextView = itemView.findViewById(R.id.service_txt)

    }

    interface OnCheckBoxListner {
        fun onCheckBoxSelected(position: Int, clickAble: Boolean)
    }

}
*/

