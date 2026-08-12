package com.nic.mparivahan.VahanServices.VahanAdapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatTextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanModel.PendingTransRegNoDataModel


class PendingTransactionAdapter(val context: Context, private val pendingList: ArrayList<PendingTransRegNoDataModel> , val onItemListener: OnClickListner) :
    RecyclerView.Adapter<PendingTransactionAdapter.DataViewHolder>() {

     lateinit var session: LanguageKeySession

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val transactionNoTv : MyTextView = itemView.findViewById(R.id.transactionNo)
        val viewDetailsTv : AppCompatTextView = itemView.findViewById(R.id.viewDetailsTv)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.raw_pending_transaction, parent, false);
        return DataViewHolder(view)
    }


    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        val model = pendingList[position]

        if (model.transactionID.isNotEmpty()){
            holder.transactionNoTv.text = model.transactionID
        }

        holder.viewDetailsTv.setOnClickListener {
            onItemListener.onClick(position)
        }
    }

    override fun getItemCount(): Int {
        return pendingList.size
    }

    @SuppressLint("NotifyDataSetChanged")
    fun addList(searchList: List<PendingTransRegNoDataModel>) {
        this.pendingList.apply {
            clear()
            addAll(searchList)
            notifyDataSetChanged()
        }

    }

    interface OnClickListner {
        fun onClick(position: Int)
    }

}


