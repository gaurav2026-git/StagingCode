package com.nic.mparivahan.RC.Adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatTextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.Echallan.Echallan.Model.ChallanListResultModal
import com.nic.mparivahan.Echallan.Echallan.NewChallanLessDetails
import com.nic.mparivahan.Echallan.Model.SearchChallanResultModel
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant

class ViewChallanAdapter(val context: Context, private val searchList: ArrayList<ChallanListResultModal>, private val langSess: LanguageKeySession) :
    RecyclerView.Adapter<ViewChallanAdapter.DataViewHolder>() {


    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val challanNoTv : MyTextView = itemView.findViewById(R.id.challanNoTv)
        /*val challanTimeTv : MyTextView = itemView.findViewById(R.id.challanTimeTv)
        val dlRcNoTv : MyTextView = itemView.findViewById(R.id.dlRcNoTv)
        val violatorNameTv : MyTextView = itemView.findViewById(R.id.violatorNameTv)
        val statusTv : MyTextView = itemView.findViewById(R.id.statusTv)
        val stateNameTv : MyTextView = itemView.findViewById(R.id.stateNameTv)
        val paymentSourceTv : MyTextView = itemView.findViewById(R.id.paymentSourceTv)
        val amountTv : MyTextView = itemView.findViewById(R.id.amountTv)
        val dlRcNo : MyTextView = itemView.findViewById(R.id.dlRcNo)
        val violatorName: MyTextView = itemView.findViewById(R.id.violatorName)
        val status: MyTextView = itemView.findViewById(R.id.status)
        val state: MyTextView = itemView.findViewById(R.id.state)
        val amount: MyTextView = itemView.findViewById(R.id.amount)*/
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

        if (model.challanNo.isNotEmpty()){
            holder.challanNoTv.text = model.challanNo
        }
        holder.viewDetailsTv.visibility = View.GONE

        holder.viewTv.text = langSess.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_VIEW_DETAILS, context.getString(R.string.view_Details))
        holder.viewTv.setOnClickListener {
            val intent = Intent(context, NewChallanLessDetails::class.java)
            intent.putExtra(EchallanConstant.SELECTED_DATA, searchList[position])
            intent.putExtra(EchallanConstant.INPUT_TYPE, "")
            intent.putExtra(EchallanConstant.FROM_ACTIVITY, "paymentChallan")
            context.startActivity(intent)
        }
        /*holder.dlRcNo.text = langSess.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_DL_RC_NUMBER, context.getString(R.string.dl_rc_number))
        holder.violatorName.text = langSess.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_VIOLATOR_NAME, context.getString(R.string.violator_name))
        holder.status.text = langSess.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_PAY_STATUS, context.getString(R.string.status))
        holder.state.text = langSess.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_STATE, context.getString(R.string.state))
        holder.amount.text = langSess.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_AMOUNT, context.getString(R.string.amount))

        if (model.docNo.isNotEmpty()){
            holder.dlRcNoTv.text = model.docNo
        }

        if (model.accusedName.isNotEmpty()){
            holder.violatorNameTv.text = model.accusedName
        }

        if (model.status.isNotEmpty()){
            holder.statusTv.text = model.stateCd
        }

        if (model.stateCd.isNotEmpty()){
            holder.stateNameTv.text = VContant.createStateList(model.stateCd.toString().trim())
        }*/

        /*if (model.paymentSource.isNotEmpty()){
            holder.paymentSourceTv.text = model.paymentSource
        }else {
            holder.paymentSourceTv.text = ""
        }*/
        //holder.paymentSourceTv.text = ""

        /*if (model.amount.isNotEmpty())
            holder.amountTv.text = model.amount*/

        /*if (model.challanDateTime.isNotEmpty())
            holder.challanTimeTv.text = model.challanDateTime*/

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


