package com.nic.mparivahan.Echallan.EchallanNew.Adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatTextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.EchallanConstant
import com.nic.mparivahan.Echallan.EchallanNew.Model.ChallanListResultModal
import com.nic.mparivahan.Echallan.EchallanNew.NewChallanLessDetails
import com.nic.mparivahan.Echallan.EchallanNew.NoticeChallanVehicleSearchList
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.dlservices.utilities.Utility


class NoticeChallanRcAdapter(
    val context: Context,
    private val searchList: ArrayList<ChallanListResultModal>,
    val showDetailsBtn: Int,
    val inputType: String,
    val langSession: LanguageKeySession,
    val serviceCode: String,
    val activity: NoticeChallanVehicleSearchList,
    val chassisNo: String,
) :
    RecyclerView.Adapter<NoticeChallanRcAdapter.DataViewHolder>() {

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


    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        val model = searchList[position]

        if (model.challanNo.isNotEmpty()) {
            holder.challanNoTv.text = model.challanNo
        }

        if (showDetailsBtn == 0)
            holder.viewDetailsTv.visibility = View.GONE
        else
            holder.viewDetailsTv.visibility = View.VISIBLE
        if (serviceCode.equals("114", true)) {
            holder.viewTv.text = langSession.getPrefsData(
                LanguageConstants.label_challan_download,
                context.getString(R.string.challan_print)
            )
        } else if (serviceCode.equals("115", true)) {
            holder.viewTv.text = langSession.getPrefsData(
                LanguageConstants.View_Payment_Receipt,
                context.getString(R.string.view_payment_receipt)
            )
        } else {
            holder.viewTv.text = langSession.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_VIEW_DETAILS,
                context.getString(R.string.view_Details)
            )
        }
        holder.viewTv.setOnClickListener {
            if (serviceCode.equals("114", true) || serviceCode.equals("115", true)) {
                activity.fetchMobileNo(model.docNo, model.challanNo, model.stateCd)
            } else {
                val intent = Intent(context, NewChallanLessDetails::class.java)
                intent.putExtra(EchallanConstant.SELECTED_DATA, searchList[position])
                intent.putExtra(EchallanConstant.INPUT_TYPE, inputType)
                if (Utility.isNotNullEmpty(chassisNo)) {
                    intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO, chassisNo)
                }
                if (serviceCode.equals("111", true)) {
                    intent.putExtra(EchallanConstant.FROM_ACTIVITY, "searchChallan")
                } else if (serviceCode.equals("112", true)) {
                    intent.putExtra(EchallanConstant.FROM_ACTIVITY, "paymentChallan")
                } else if (serviceCode.equals("113", true)) {
                    intent.putExtra(EchallanConstant.FROM_ACTIVITY, "verifyPaymentActivity")
                }
                context.startActivity(intent)
            }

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


