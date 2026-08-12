package com.nic.mparivahan.Citizen.Adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Citizen.Activities.ViewAccidentDetails
import com.nic.mparivahan.Citizen.Models.MparCitizenAccident
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.Session.LanguageKeySession


class AccidentAdapter(
    private val mList: ArrayList<MparCitizenAccident>,
    private val mContext: Context
) :
    RecyclerView.Adapter<AccidentAdapter.ViewHolder>() {
	
	lateinit var session: LanguageKeySession

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.report_list_item, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
	
	    ///session = LanguageKeySession(mContext)
        //holder.title_vehicle_no.text = session.getPrefsData( LanguageKey.label_acci_vehicle_no,"Vehicle No.")
        //holder.title_status.text = session.getPrefsData( LanguageKey.label_acci_status,"Status")
        //holder.title_location.text = session.getPrefsData( LanguageKey.label_acci_location,"Location")
        //holder.id_view_details.text = session.getPrefsData( LanguageKey.butt_acci_view_detail,"View Details")

        var languageKeySession = LanguageKeySession(mContext)

        holder.title_vehicle_no.text = languageKeySession.getPrefsData(
            LanguageConstants.Document_type_Text,
            "Vehicle Number"
        )

        holder.title_status.text = languageKeySession.getPrefsData(
            LanguageConstants.Document_Name_Text,
            "Status"
        )

        holder.tv_date.text = languageKeySession.getPrefsData(
            LanguageConstants.LABEL_VIEW,
            "Date &amp; Time"
        )

        holder.title_location.text = languageKeySession.getPrefsData(
            LanguageConstants.LABEL_VIEW,
            "Location"
        )

        holder.id_view_details.text = languageKeySession.getPrefsData(
            LanguageConstants.LABEL_VIEW,
            "View Details"
        )


        val mModel = mList[position]
        holder.txtID.text = "Accident ID: #" + mModel.accdRecordId.toString()
        holder.txtVehicleNo.text = mModel.accdRegnNo
        holder.txtLocationNo.text = mModel.accdLocation
        holder.tv_date_value.text = mModel.accdSubmittedAt

        if (mModel.accdStatus == 0) {
            holder.txtStatus.text = "Pending"
        } else {
            holder.txtStatus.text = "Active"
        }
        if (mModel.accdSubmittedAt.isEmpty()) {
        } else {
            holder.txtComplaintDate.text = formatdate(mModel.accdSubmittedAt.substring(0, 10))
        }

        holder.id_view_details.setOnClickListener {

            val intent = Intent(mContext, ViewAccidentDetails::class.java)
            intent.putExtra("vehicleNumber", mModel.accdRegnNo)
            intent.putExtra("status", mModel.accdRecordId.toString())
            intent.putExtra("location", mModel.accdLocation.toString())
            intent.putExtra("accRecordId", mModel.accdRecordId.toString())

            mContext.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val txtID: TextView = itemView.findViewById(R.id.tv_report_id)
        val txtVehicleNo: TextView = itemView.findViewById(R.id.tv_report_vehicle_no)
        val txtLocationNo: TextView = itemView.findViewById(R.id.tv_report_location)
        val txtStatus: TextView = itemView.findViewById(R.id.txt_comp_status)
        val txtComplaintDate: TextView = itemView.findViewById(R.id.txt_comp_date)
        val id_view_details: TextView = itemView.findViewById(R.id.id_view_details)
        val tv_date_value: TextView = itemView.findViewById(R.id.tv_date_value)

		val title_vehicle_no: TextView = itemView.findViewById(R.id.tv_vehicle_no)
        val title_status: TextView = itemView.findViewById(R.id.tv_status)
        val title_location: TextView = itemView.findViewById(R.id.tv_location)
        val tv_date: TextView = itemView.findViewById(R.id.tv_date)

    }

    fun formatdate(fdate: String?): String? {
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat("yyyy-MM-dd")
        val d = SimpleDateFormat("dd-MM-yyyy")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }
}

