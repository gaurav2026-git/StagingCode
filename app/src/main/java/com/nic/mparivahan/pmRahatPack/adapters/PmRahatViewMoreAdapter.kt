package com.nic.mparivahan.pmRahatPack.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.pmRahatPack.views.PmRahatWebView
import com.nic.mparivahan.R

class PmRahatViewMoreAdapter(
    private val mList: List<String>,
    private val mContext: Context
) :
    RecyclerView.Adapter<PmRahatViewMoreAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.es_sarathi_adapter, parent, false)

        return ViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mModel = mList[position]

        holder.es_sarathi_service_name.text = mModel
        setIcon_of_Service(holder, position)
        holder.layout_es_sarathi.setOnClickListener {
            openPdf(position)
        }

    }

    private fun openPdf(position: Int) {
        when (position) {

            0 -> {
                pmRahatClickIntent(mContext.getString(R.string.sop_operator), "SOP_112_OPERATOR")
            }

            1 -> {
                pmRahatClickIntent(mContext.getString(R.string.sop), "SOP_DISTRICT_COLLECTOR")
            }

            2 -> {
                pmRahatClickIntent(
                    mContext.getString(R.string.sop_gi),
                    "SOP_GENERAL_INSURANCE_COUNCIL"
                )
            }

            3 -> {
                pmRahatClickIntent(mContext.getString(R.string.rah_veer), "SOP_GOOD_SAMARITAN")
            }

            4 -> {
                pmRahatClickIntent(mContext.getString(R.string.sop_hospital), "SOP_HOSPITAL")
            }

            5 -> {
                pmRahatClickIntent(mContext.getString(R.string.police), "SOP_POLICE")
            }

            6 -> {
                pmRahatClickIntent(
                    mContext.getString(R.string.sop_victim),
                    "SOP_VICTIM_OR_VICTIM_FAMILY"
                )
            }
        }
    }

    private fun pmRahatClickIntent(title: String, pdfName: String) {
        val intent = Intent(mContext, PmRahatWebView::class.java)
        intent.putExtra("Title", title)
        intent.putExtra("PdfName", pdfName)
        mContext.startActivity(intent)

    }

    override fun getItemCount(): Int {
        Log.d("List Size", mList.size.toString())
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val es_sarathi_service_name: TextView = itemView.findViewById(R.id.es_sarathi_service_name)
        val layout_es_sarathi: LinearLayout = itemView.findViewById(R.id.layout_es_sarathi)
        val es_image: ImageView = itemView.findViewById(R.id.es_image)
    }

    fun setIcon_of_Service(holder: ViewHolder, position: Int) {
        when (position) {
/*
            0 -> holder.es_image.setImageResource(R.drawable.faqs)
            1 -> holder.es_image.setImageResource(R.drawable.sop_operator)
            2 -> holder.es_image.setImageResource(R.drawable.dis_collect)
            3 -> holder.es_image.setImageResource(R.drawable.sop_insurance)
            4 -> holder.es_image.setImageResource(R.drawable.sop_samaritan)
            5 -> holder.es_image.setImageResource(R.drawable.sop_hospital)
            6 -> holder.es_image.setImageResource(R.drawable.sop_police)
            7 -> holder.es_image.setImageResource(R.drawable.sop_victim)
*/

            0 -> holder.es_image.setImageResource(R.drawable.sop_operator)
            1 -> holder.es_image.setImageResource(R.drawable.dis_collect)
            2 -> holder.es_image.setImageResource(R.drawable.sop_insurance)
            3 -> holder.es_image.setImageResource(R.drawable.sop_samaritan)
            4 -> holder.es_image.setImageResource(R.drawable.sop_hospital)
            5 -> holder.es_image.setImageResource(R.drawable.sop_police)
            6 -> holder.es_image.setImageResource(R.drawable.sop_victim)

        }
    }
}