package com.nic.mparivahan.Echallan.EchallanNew.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.Model.ChallanListResultModal
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession

class TranscationStatusAdapter(val context: Context, private val searchList: ArrayList<ChallanListResultModal>, val langSession: LanguageKeySession) :
    RecyclerView.Adapter<TranscationStatusAdapter.DataViewHolder>() {


    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val challanNoTv : MyTextView = itemView.findViewById(R.id.challanNoTv)
        val challanTimeTv : MyTextView = itemView.findViewById(R.id.challanTimeTv)
        val dlRcNoTv : MyTextView = itemView.findViewById(R.id.dlRcNoTv)
        val violatorNameTv : MyTextView = itemView.findViewById(R.id.violatorNameTv)
        val statusTv : MyTextView = itemView.findViewById(R.id.statusTv)
        val dlRcNo: MyTextView = itemView.findViewById(R.id.dlRcNo)
        val violatorName: MyTextView = itemView.findViewById(R.id.violatorName)
        val status: MyTextView = itemView.findViewById(R.id.status)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.echallan_payment_item_transcation_status, parent, false)
        return DataViewHolder(view)
    }


    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        val model = searchList[position]
        holder.dlRcNo.text = langSession.getPrefsData(EchallanLanguageConstants.LABEL_RC_NO, context.getString(R.string.rc_no))
        holder.violatorName.text = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_VIOLATOR_NAME, context.getString(R.string.violator_name))
        holder.status.text = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_PAY_STATUS, context.getString(R.string.status))
        if (model.challanNo.isNotEmpty()){
            holder.challanNoTv.text = model.challanNo
        }

        if (model.docNo.isNotEmpty()){
            holder.dlRcNoTv.text = model.docNo
        }

        if (model.accusedName.isNotEmpty()){
            holder.violatorNameTv.text = model.accusedName
        }

        if (model.status.isNotEmpty()){
            holder.statusTv.text = model.status
        }

        if(model.challanDateTime.isNotEmpty())
        {
            holder.challanTimeTv.text = model.challanDateTime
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


