package com.nic.mparivahan.Echallan.Adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatTextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.Echallan.Model.SearchChallanResultModel
import com.nic.mparivahan.Echallan.PaymentSearchChallanDetails
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession


class PaymentSearchChallanAdapter(val context: Context, private val searchList: ArrayList<SearchChallanResultModel>, val showDetailsBtn: Int, val inputType: String, val langSession: LanguageKeySession) :
    RecyclerView.Adapter<PaymentSearchChallanAdapter.DataViewHolder>() {

    lateinit var session: LanguageKeySession

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val challanNoTv : MyTextView = itemView.findViewById(R.id.challanNoTv)
        val challanTimeTv : MyTextView = itemView.findViewById(R.id.challanTimeTv)
        val dlRcNoTv : MyTextView = itemView.findViewById(R.id.dlRcNoTv)
        val violatorNameTv : MyTextView = itemView.findViewById(R.id.violatorNameTv)
        val statusTv : MyTextView = itemView.findViewById(R.id.statusTv)
        val stateNameTv : MyTextView = itemView.findViewById(R.id.stateNameTv)
        val paymentSourceTv : MyTextView = itemView.findViewById(R.id.paymentSourceTv)
        val amountTv : MyTextView = itemView.findViewById(R.id.amountTv)
        val viewDetailsTv : AppCompatTextView = itemView.findViewById(R.id.viewDetailsTv)
        val viewTv : AppCompatTextView = itemView.findViewById(R.id.viewTv)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.row_item_payment_search_challan, parent, false);
        return DataViewHolder(view)
    }


    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        val model = searchList[position]
		
		///session = LanguageKeySession(context)
        ///holder.viewTv.text = session.getPrefsData(LanguageKey.butt_traff_view_detail,"View Details")


        if (model.challanNo.isNotEmpty()){
            holder.challanNoTv.text = model.challanNo
        }

        if (model.docNo.isNotEmpty()){
            holder.dlRcNoTv.text = model.docNo
        }

        if (model.ownerName.isNotEmpty()){
            holder.violatorNameTv.text = model.ownerName
        }

        if (model.challanStatus.isNotEmpty()){
            holder.statusTv.text = model.challanStatus
        }

        if (model.stateCd.isNotEmpty()){
            holder.stateNameTv.text = model.stateCd
        }

        if (model.paymentSource.isNotEmpty()){
            holder.paymentSourceTv.text = model.paymentSource
        }

        if (model.amount.isNotEmpty())
            holder.amountTv.text = model.amount

        if (model.dateTime.isNotEmpty())
            holder.challanTimeTv.text = model.dateTime

        if (showDetailsBtn == 0)
            holder.viewDetailsTv.visibility = View.GONE
        else
            holder.viewDetailsTv.visibility = View.VISIBLE
        holder.viewTv.text = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_VIEW_DETAILS, context.getString(R.string.view_Details))
        holder.viewTv.setOnClickListener {
            val intent = Intent(context, PaymentSearchChallanDetails::class.java)
            intent.putExtra(EchallanConstant.SELECTED_DATA, searchList[position])
            intent.putExtra(EchallanConstant.INPUT_TYPE, inputType)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return searchList.size
    }

    fun addList(searchList: List<SearchChallanResultModel>) {
        this.searchList.apply {
            clear()
            addAll(searchList)
            notifyDataSetChanged()
        }

    }

}


