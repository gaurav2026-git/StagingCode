package com.nic.mparivahan.Echallan.EchallanNew.Adapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatTextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.EchallanConstant
import com.nic.mparivahan.Echallan.EchallanNew.Model.ChallanListResultModal
import com.nic.mparivahan.Echallan.EchallanNew.NewChallanLessDetails
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.dlservices.utilities.Utility


class SearchChallanAdapter(
    val context: Context,
    private var searchList: ArrayList<ChallanListResultModal>,
    val showDetailsBtn: Int,
    val inputType: String,
    val langSession: LanguageKeySession,
    val chassisNo: String,
) :
    RecyclerView.Adapter<SearchChallanAdapter.DataViewHolder>() {

    //lateinit var session: LanguageKeySession

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val challanNoTv: MyTextView = itemView.findViewById(R.id.challanNoTv)
        /*val challanTimeTv: MyTextView = itemView.findViewById(R.id.challanTimeTv)
        val dlRcNoTv: MyTextView = itemView.findViewById(R.id.dlRcNoTv)
        val violatorNameTv: MyTextView = itemView.findViewById(R.id.violatorNameTv)
        val statusTv: MyTextView = itemView.findViewById(R.id.statusTv)
        val stateNameTv: MyTextView = itemView.findViewById(R.id.stateNameTv)
        val paymentSourceTv: MyTextView = itemView.findViewById(R.id.paymentSourceTv)
        val amountTv: MyTextView = itemView.findViewById(R.id.amountTv)*/
        val viewDetailsTv: AppCompatTextView = itemView.findViewById(R.id.viewDetailsTv)
        val viewTv: AppCompatTextView = itemView.findViewById(R.id.viewTv)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.row_item_search_challan_list, parent, false);
        return DataViewHolder(view)
    }


    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        val model = searchList[position]
        if (model.challanNo.isNotEmpty()) {
            holder.challanNoTv.text = model.challanNo
        }

        if (showDetailsBtn == 0)
            holder.viewDetailsTv.visibility = View.GONE
        else
            holder.viewDetailsTv.visibility = View.VISIBLE
        holder.viewTv.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_VIEW_DETAILS,
            context.getString(R.string.view_Details)
        )
        holder.viewTv.setOnClickListener {
            val intent = Intent(context, NewChallanLessDetails::class.java)
            intent.putExtra(EchallanConstant.SELECTED_DATA, searchList[position])
            intent.putExtra(EchallanConstant.INPUT_TYPE, inputType)
            if (Utility.isNotNullEmpty(chassisNo)) {
                intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO, chassisNo)
            }
            intent.putExtra(EchallanConstant.FROM_ACTIVITY, "searchChallan")
            context.startActivity(intent)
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

    @SuppressLint("NotifyDataSetChanged")
    fun updateList(searchList: List<ChallanListResultModal>) {
        this.searchList = searchList as ArrayList<ChallanListResultModal>
        notifyDataSetChanged()
    }

    fun addMoreList(searchList: List<ChallanListResultModal>) {
        this.searchList.apply {
            addAll(searchList)
            notifyDataSetChanged()
        }
    }

}


