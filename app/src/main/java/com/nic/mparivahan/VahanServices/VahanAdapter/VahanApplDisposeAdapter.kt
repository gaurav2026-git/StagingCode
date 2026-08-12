package com.nic.mparivahan.VahanServices.VahanAdapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.VahanModel.ModifiedListOfDisposeApplModel

class VahanApplDisposeAdapter (val list : List<ModifiedListOfDisposeApplModel>, val onItemListener: OnCheckBoxListner) :
    RecyclerView.Adapter<VahanApplDisposeAdapter.ViewHolder>() {

    class ViewHolder (itemView: View) : RecyclerView.ViewHolder(itemView){
        val checkBox  = itemView.findViewById<CheckBox>(R.id.cb)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view: View = inflater.inflate(R.layout.dispose_appl_item_row, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        if (list[position].descr.isNotEmpty()){
            holder.checkBox.text = list[position].descr
        }

        holder.checkBox.setOnCheckedChangeListener { buttonView, isChecked ->
            onItemListener.onCheckBoxSelected(position, isChecked)
        }
    }

    override fun getItemCount(): Int {
       return list.size
    }

    interface OnCheckBoxListner {
        fun onCheckBoxSelected(position: Int, clickAble : Boolean)
    }


}