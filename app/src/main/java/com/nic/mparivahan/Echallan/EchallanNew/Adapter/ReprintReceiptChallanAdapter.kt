package com.nic.mparivahan.Echallan.EchallanNew.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatTextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.Model.ChallanListResultModal
import com.nic.mparivahan.Echallan.EchallanNew.ReprintReceiptActivity
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession


class ReprintReceiptChallanAdapter(val context: Context, private val searchList: ArrayList<ChallanListResultModal>, val langSession: LanguageKeySession, val activity: ReprintReceiptActivity) :
    RecyclerView.Adapter<ReprintReceiptChallanAdapter.DataViewHolder>() {

     lateinit var session: LanguageKeySession

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val challanNoTv : MyTextView = itemView.findViewById(R.id.challanNoTv)
        val reprintReceipt : AppCompatTextView = itemView.findViewById(R.id.reprintReceiptTv)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.echallan_payment_item_reprint, parent, false);
        return DataViewHolder(view)
    }


    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        val model = searchList[position]
		
        if (model.challanNo.isNotEmpty()){
            holder.challanNoTv.text = model.challanNo
        }

        holder.reprintReceipt.visibility = View.VISIBLE

        holder.reprintReceipt.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_REPRINT_RECEIPT,
            context.getString(R.string.reprint_receipt)
        )
        holder.reprintReceipt.setOnClickListener {
            activity.fetchMobileNo(model.docNo, model.challanNo, model.stateCd)
        }
    }

    override fun getItemCount(): Int {
        return searchList.size
    }

    fun addList(searchList: List<ChallanListResultModal>) {
        this.searchList.apply {
            clear()
            addAll(searchList)
            notifyDataSetChanged()
        }

    }

}


