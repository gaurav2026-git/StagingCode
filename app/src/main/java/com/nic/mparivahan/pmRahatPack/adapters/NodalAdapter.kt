package com.nic.mparivahan.pmRahatPack.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.pmRahatPack.pojos.MparStateNodal

class NodalAdapter(
    private val mList: ArrayList<MparStateNodal>
) :
    RecyclerView.Adapter<NodalAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.pm_rahat_nodal, parent, false)

        return ViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mModel = mList[position]
        if (mModel != null) {
            holder.nodalName.text = mList[position].name?.takeIf { it.isNotBlank() } ?: "NA"
            holder.nodalDesignation.text = mList[position].designation?.takeIf { it.isNotBlank() } ?: "NA"
            holder.nodalLandline.text = mList[position].email?.takeIf { it.isNotBlank() } ?: "NA"
            holder.nodalMobile.text = mList[position].mobile?.toString()?.takeIf { it.isNotBlank() } ?: "NA"
        }
    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val nodalName: TextView = itemView.findViewById(R.id.nodal_name)
        val nodalDesignation: TextView = itemView.findViewById(R.id.nodal_designation)
        val nodalMobile: TextView = itemView.findViewById(R.id.nodal_mobile)
        val nodalLandline: TextView = itemView.findViewById(R.id.nodal_landline)

    }
}

