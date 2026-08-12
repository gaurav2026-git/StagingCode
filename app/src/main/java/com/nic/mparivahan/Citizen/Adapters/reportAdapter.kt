package com.nic.mparivahan

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Citizen.Models.MparCitizenViolationX
import com.nic.mparivahan.Citizen.Activities.ViewComplaintDetails
import com.nic.mparivahan.Conts.LanguageConstants
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.Session.LanguageKeySession


class ReportAdapter(private val mList: ArrayList<MparCitizenViolationX>, private val mContext: Context) :
    RecyclerView.Adapter<ReportAdapter.ViewHolder>() {
	
	lateinit var session: LanguageKeySession

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.report_list_item, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
	
	    ///session = LanguageKeySession(mContext)
       // holder.title_vehicle_no.text = session.getPrefsData( LanguageKey.label_acci_vehicle_no,"Vehicle No.")
       /// holder.title_status.text = session.getPrefsData( LanguageKey.label_acci_status,"Status")
       // holder.title_location.text = session.getPrefsData( LanguageKey.label_acci_location,"Location")
        //holder.id_view_details.text = session.getPrefsData( LanguageKey.butt_acci_view_detail,"View Details")

        var languageKeySession = LanguageKeySession(mContext)
        holder.title_vehicle_no.text = languageKeySession.getPrefsData(
            LanguageConstants.RADIO_BTN_VEHICLE_NO,
            "Vehicle Number"
        )

        holder.title_status.text = languageKeySession.getPrefsData(
            LanguageConstants.BTN_CHALLAN_STATUS,
            "Status"
        )

        holder.tv_date.text = languageKeySession.getPrefsData(
            LanguageConstants.cs_DateTime,
            "Date & Time"
        )

        holder.title_location.text = languageKeySession.getPrefsData(
            LanguageConstants.cs_Location,
            "Location"
        )

        holder.id_view_details.text = languageKeySession.getPrefsData(
            LanguageConstants.LABEL_VIEW,
            "View Details")

        val mModel = mList[position]
        holder.txtID.text = languageKeySession.getPrefsData(
            LanguageConstants.Violation_id,
            "Violation ID")+" : # "+ mModel.violRecordId.toString()
        holder.txtVehicleNo.text = mModel.violRegnNo
        holder.txtLocationNo.text = mModel.violLocation
        holder.tv_date_value.text = mModel.violSubmittedAt

        if (mModel.violStatus == 0)
        {
            holder.txtStatus.text = "Pending"
        }
        else if (mModel.violStatus == 1)
        {
            holder.txtStatus.text = "Active"
        }
        else if (mModel.violStatus == 2)
        {
            holder.txtStatus.text = "Action Taken"
        }
        else if (mModel.violStatus == 3)
        {
            holder.txtStatus.text = "Closed"
        }
        else if (mModel.violStatus == 4)
        {
            holder.txtStatus.text = "Rejected"
        }
        if (mModel.violSubmittedAt.isEmpty()) {
        } else {
            holder.txtComplaintDate.text = formatdate(mModel.violSubmittedAt.substring(0, 10))
        }

        holder.itemView.setOnClickListener {

            val intent = Intent(mContext, ViewComplaintDetails::class.java)
            intent.putExtra("vehicleNumber", mModel.violRegnNo)
            intent.putExtra("status", mModel.violStatus.toString())
            intent.putExtra("location", mModel.violLocation.toString())
            intent.putExtra("violOffenceId", mModel.violRecordId.toString())
/*
            intent.putExtra("traffic_latitude", mModel.violLatitude.toString())
            intent.putExtra("traffic_longitude", mModel.violLongitude.toString())
*/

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
        val tv_date_value: TextView = itemView.findViewById(R.id.tv_date_value)

		val id_view_details: TextView = itemView.findViewById(R.id.id_view_details)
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

