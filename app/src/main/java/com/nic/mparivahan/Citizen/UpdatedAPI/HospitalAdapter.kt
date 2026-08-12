package com.nic.mparivahan.Citizen.UpdatedAPI

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.HospitallistX
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession


class HospitalAdapter(
    var context: Context,
    private val mList: ArrayList<HospitallistX>,
    var langSession: LanguageKeySession
) :
    RecyclerView.Adapter<HospitalAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.hospital_list_adapter, parent, false)

        return ViewHolder(view)
    }


    override fun getItemCount(): Int {
        return mList.size
    }


    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mModel = mList[position]
        langSession = LanguageKeySession(context)

        holder.hospType.text = langSession.getPrefsData(
            LanguageConstants.type, context.getString(
                R.string.type_text
            )
        )

        holder.hospIns.text = langSession.getPrefsData(
            LanguageConstants.Insurance, context.getString(
                R.string.Insurance_text
            )
        )
        holder.hospYoj.text = langSession.getPrefsData(
            LanguageConstants.PMJAY, context.getString(
                R.string.PMJAY
            )
        )

        holder.hospDis.text = langSession.getPrefsData(
            LanguageConstants.Distance, context.getString(
                R.string.Distance
            )
        )
        holder.hospAdd.text = langSession.getPrefsData(
            LanguageConstants.address, context.getString(
                R.string.address_l
            )
        )
        holder.hospPin.text = langSession.getPrefsData(
            LanguageConstants.LABEL_DL_SERV_PINCODE, context.getString(
                R.string.pincode
            )
        )


        try {

            holder.address.text = mList[position].address?.takeIf { it.isNotBlank() } ?: "N.A"
            holder.name.text = mList[position].name?.takeIf { it.isNotBlank() } ?: "N.A"
            holder.type.text = mList[position].type?.takeIf { it.isNotBlank() } ?: "N.A"
            holder.pin.text = mList[position].pincode?.takeIf { it.isNotBlank() } ?: "N.A"
            holder.insurance.text = mList[position].insurance?.takeIf { it.isNotBlank() } ?: "N.A"
            holder.pm.text = mList[position].pmjay?.takeIf { it.isNotBlank() } ?: "N.A"
            holder.distance.text = mList[position].distance?.takeIf { it.isNotBlank() } ?: "N.A"

        } catch (e: Exception) {
        }
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val type: TextView = itemView.findViewById(R.id.hosp_type_text)
        val address: TextView = itemView.findViewById(R.id.hosp_add_text)
        val name: TextView = itemView.findViewById(R.id.hosp_type_name)
        val pin: TextView = itemView.findViewById(R.id.hosp_pin_text)

        val insurance: TextView = itemView.findViewById(R.id.hosp_ins_text)
        val pm: TextView = itemView.findViewById(R.id.hosp_pmj_text)
        val distance: TextView = itemView.findViewById(R.id.hosp_dis_text)

        val hospType: TextView = itemView.findViewById(R.id.hosp_type)
        val hospIns: TextView = itemView.findViewById(R.id.hosp_ins)
        val hospYoj: TextView = itemView.findViewById(R.id.hosp_pmj)
        val hospDis: TextView = itemView.findViewById(R.id.hosp_dis)
        val hospAdd: TextView = itemView.findViewById(R.id.hosp_add)
        val hospPin: TextView = itemView.findViewById(R.id.hosp_pin)

    }

}

