package com.nic.mparivahan.dlservices.newlearner.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.widget.AppCompatRadioButton
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.dlservices.newlearner.DataClass.CampDetailsResponseModal
import com.nic.mparivahan.dlservices.newlearner.LearnerLicenceAadharScreen
import com.nic.mparivahan.dlservices.newlearner.SevaCampItemListner
import com.nic.mparivahan.dlservices.utilities.Utility

class SevaCampGJAdapter(
    private val activity: LearnerLicenceAadharScreen,
    private val sevaCampList: ArrayList<CampDetailsResponseModal>,
    val langSession: LanguageKeySession,
    val itemListner: SevaCampItemListner
) :
    RecyclerView.Adapter<SevaCampGJAdapter.ViewHolder>() {
    var selectedPosition = -1

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val selectCampRb = itemView.findViewById(R.id.selectCampRb) as AppCompatRadioButton
        val campAddressTv = itemView.findViewById(R.id.campAddressTv) as TextView
        val campAddressValueTv = itemView.findViewById(R.id.campAddressValueTv) as TextView
        val serviceTypeTv = itemView.findViewById(R.id.serviceTypeTv) as TextView
        val serviceTypeValueTv = itemView.findViewById(R.id.serviceTypeValueTv) as TextView
        val campKendraNameTv = itemView.findViewById(R.id.campKendraNameTv) as TextView
        val campKendraNameValueTv = itemView.findViewById(R.id.campKendraNameValueTv) as TextView
        val campStartDateTv = itemView.findViewById(R.id.campStartDateTv) as TextView
        val campStartDateValueTv = itemView.findViewById(R.id.campStartDateValueTv) as TextView
        val campEndDateTv = itemView.findViewById(R.id.campEndDateTv) as TextView
        val campEndDateValueTv = itemView.findViewById(R.id.campEndDateValueTv) as TextView
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.row_sewa_camp, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return sevaCampList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val modal = sevaCampList[position]

        holder.selectCampRb.isChecked = position == selectedPosition
        if (Utility.isNotNullEmpty(modal.cmServType))
            holder.serviceTypeValueTv.text = modal.cmServType
        else
            holder.serviceTypeValueTv.text = ""

        if (Utility.isNotNullEmpty(modal.cmAddress))
            holder.campAddressValueTv.text = modal.cmAddress
        else
            holder.campAddressValueTv.text = ""

        if (Utility.isNotNullEmpty(modal.cmCampAbbrv))
            holder.campKendraNameValueTv.text = modal.cmCampAbbrv
        else
            holder.campKendraNameValueTv.text = ""

        if (Utility.isNotNullEmpty(modal.cmSuboffcd))
            holder.campStartDateValueTv.text = modal.cmSuboffcd
        else
            holder.campStartDateValueTv.text = ""

        if (Utility.isNotNullEmpty(modal.cmInstituteCode))
            holder.campEndDateValueTv.text = modal.cmInstituteCode
        else
            holder.campEndDateValueTv.text = ""

        holder.selectCampRb.setOnCheckedChangeListener { compoundButton, b ->
            if (b){
                selectedPosition = holder.adapterPosition
                itemListner.onClick(selectedPosition)
            }
        }
    }
}