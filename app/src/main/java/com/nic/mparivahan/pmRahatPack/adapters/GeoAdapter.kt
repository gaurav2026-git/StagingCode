package com.nic.mparivahan.pmRahatPack.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.pmRahatPack.pojos.MparStateGro

class GeoAdapter(
    private val mList: ArrayList<MparStateGro>,
    var langSession: LanguageKeySession,
    val context: Context
) :
    RecyclerView.Adapter<GeoAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.pm_rahat_gro, parent, false)

        return ViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mModel = mList[position]
        langSession = LanguageKeySession(context)

        holder.geoName.text = langSession.getPrefsData(
            LanguageConstants.NAME, context.getString(
                R.string.name
            )
        )
        holder.geoEmail.text = langSession.getPrefsData(
            LanguageConstants.Email_id, context.getString(
                R.string.email_id
            )
        )
        holder.geoMob.text = langSession.getPrefsData(
            LanguageConstants.EDIT_MOBILE_NO, context.getString(
                R.string.sarthi_mobile_no
            )
        )


        holder.nodalName.text = mList[position].name?.takeIf { it.isNotBlank() } ?: "N.A"
        holder.nodalEmail.text = mList[position].email?.takeIf { it.isNotBlank() } ?: "N.A"
        holder.nodalMobile.text = mList[position].mobile?.takeIf { it.isNotBlank() } ?: "N.A"
        holder.alterMobile.text = mList[position].altMobile?.takeIf { it.isNotBlank() } ?: "N.A"

    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val nodalName: TextView = itemView.findViewById(R.id.nodal_name)
        val nodalMobile: TextView = itemView.findViewById(R.id.nodal_mobile)
        val nodalEmail: TextView = itemView.findViewById(R.id.nodal_email)
        val alterMobile: TextView = itemView.findViewById(R.id.alter_mobile)

        val geoName: TextView = itemView.findViewById(R.id.geo_name)
        val geoMob: TextView = itemView.findViewById(R.id.geo_mob)
        val geoEmail: TextView = itemView.findViewById(R.id.geo_email)
    }
}

