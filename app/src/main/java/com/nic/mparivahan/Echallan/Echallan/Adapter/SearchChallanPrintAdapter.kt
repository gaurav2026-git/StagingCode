package com.nic.mparivahan.Echallan.Adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatTextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.Model.ChallanListResultModal
import com.nic.mparivahan.Echallan.SearchPrintChallanListActivity
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession

class SearchChallanPrintAdapter(
    val context: Context,
    private val searchList: ArrayList<ChallanListResultModal>,
    val showDetailsBtn: Int, var name:String, val langSession: LanguageKeySession, val activity: SearchPrintChallanListActivity
) :
    RecyclerView.Adapter<SearchChallanPrintAdapter.DataViewHolder>() {


    lateinit var session: LanguageKeySession

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val challanNoTv: MyTextView = itemView.findViewById(R.id.challanNoTv)
        val challanTimeTv: MyTextView = itemView.findViewById(R.id.challanTimeTv)
        val dlRcNoTv: MyTextView = itemView.findViewById(R.id.dlRcNoTv)
        val violatorNameTv: MyTextView = itemView.findViewById(R.id.violatorNameTv)
        val statusTv: MyTextView = itemView.findViewById(R.id.statusTv)
        val stateNameTv: MyTextView = itemView.findViewById(R.id.stateNameTv)
        val paymentSourceTv: MyTextView = itemView.findViewById(R.id.paymentSourceTv)
        val amountTv: MyTextView = itemView.findViewById(R.id.amountTv)
        val viewDetailsTv: AppCompatTextView = itemView.findViewById(R.id.viewDetailsTv)
        val viewTv: AppCompatTextView = itemView.findViewById(R.id.viewTv)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.row_item_payment_search_challan, parent, false);
        return DataViewHolder(view)
    }


    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        val model = searchList[position]

        if(!DashUtils.is_Null(name))
        {
            holder.viewTv.text = langSession.getPrefsData(
                LanguageConstants.label_challan_download,
                name
            )
        }
        else
        {
            holder.viewTv.text = langSession.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_PRINT,
                "Print Challan"
            )
        }

        if (model.challanNo.isNotEmpty()) {
            holder.challanNoTv.text = model.challanNo
        }

        if (model.docNo.isNotEmpty()) {
            holder.dlRcNoTv.text = model.docNo
        }

        /*if (model.ownerName.isNotEmpty()) {
            holder.violatorNameTv.text = model.ownerName
        }

        if (model.challanStatus.isNotEmpty()) {
            holder.statusTv.text = model.challanStatus
        }

        if (model.stateCd.isNotEmpty()) {
            holder.stateNameTv.text = model.stateCd
        }

        if (model.paymentSource.isNotEmpty()) {
            holder.paymentSourceTv.text = model.paymentSource
        }

        if (model.amount.isNotEmpty())
            holder.amountTv.text = model.amount

        if (model.dateTime.isNotEmpty())
            holder.challanTimeTv.text = echallanUtils.dateformat_for_echallan(model.dateTime)
*/
        if (showDetailsBtn == 0)
            holder.viewDetailsTv.visibility = View.GONE
        else
            holder.viewDetailsTv.visibility = View.VISIBLE
        //holder.viewTv.text = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_VIEW_DETAILS, context.getString(R.string.view_Details))
        holder.viewTv.setOnClickListener {
            activity.fetchMobileNo(model.docNo, model.challanNo, model.stateCd)
        }

    }

    override fun getItemCount(): Int {
        return searchList.size
    }

    @SuppressLint("NotifyDataSetChanged")
    fun addList(searchList: List<ChallanListResultModal>) {
        this.searchList.apply {
            clear()
            addAll(searchList)
            notifyDataSetChanged()
        }

    }

}


