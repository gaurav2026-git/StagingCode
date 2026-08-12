package com.nic.mparivahan.Citizen.UpdatedAPI

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Citizen.Activities.ViewAccidentDetails
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.MparCitizenIrad
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date

class HospitalAccAdapter(
    private val mList: ArrayList<MparCitizenIrad>,
    private val mContext: Context
) :
    RecyclerView.Adapter<HospitalAccAdapter.ViewHolder>() {

    lateinit var session: LanguageKeySession

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.updated_report_list_item, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {


        var languageKeySession = LanguageKeySession(mContext)

//        holder.title_vehicle_no.text = languageKeySession.getPrefsData(
//            LanguageConstants.RADIO_BTN_VEHICLE_NO,
//            "Vehicle Number"
//        )
//
//        holder.title_status.text = languageKeySession.getPrefsData(
//            LanguageConstants.LABEL_PAYMENT_STATUS,
//            "Status"
//        )
//
//        holder.tv_date.text = languageKeySession.getPrefsData(
//            LanguageConstants.cs_DateTime,
//            "Date &amp; Time"
//        )
//
//        holder.title_location.text = languageKeySession.getPrefsData(
//            LanguageConstants.cs_Location,
//            "Location"
//        )
//
//        holder.id_view_details.text = languageKeySession.getPrefsData(
//            EchallanLanguageConstants.LABEL_CHALLAN_VIEW_DETAILS,
//            "View Details"
//        )
        val mModel = mList[position]
        try {

            holder.txtID.text = "Reported Accident ID: #" + mModel.iradTransactionId.toString()

           val regnList = mModel.iradRegnNo.split(",")
            if (regnList.size == 1) {
                holder.title_vehicle_no.text = "Vehicle Number"
            } else {
                holder.title_vehicle_no.text = "Vehicle Number(s)"
            }

            if(mModel.iradRegnNo == null || mModel.iradRegnNo == ""){
                holder.txtVehicleNo.text = "NA"
            }else{
                holder.txtVehicleNo.text = mModel.iradRegnNo.replace(",", "\n")
            }

            holder.txtLocationNo.text = mModel.iradLocationAddress
            holder.txtStatus.text = mModel.iradStatus

            if (mModel.iradDateTime.isEmpty()) {
            } else {
                holder.tv_date_value.text = mModel.iradDateTime
            }

        } catch (e: Exception) {
        }

        holder.id_view_details.setOnClickListener {

            try{
                val intent = Intent(mContext, UpdatedAccDetails::class.java)
                intent.putExtra("names", mModel.iradCitizenName)
                intent.putExtra("vehicleNumber", mModel.iradRegnNo)
                intent.putExtra("status", mModel.iradStatus.trim())
                intent.putExtra("accRecordId", mModel.iradTransactionId)
                intent.putExtra("iradDateTime", formatdate(mModel.iradDateTime))
                intent.putExtra("iradDistName", mModel.iradDistName.trim())
                intent.putExtra("iradLocationAddress", mModel.iradLocationAddress.trim())
                intent.putExtra("iradRecordId", mModel.iradRecordId.toString().trim())

                mContext.startActivity(intent)

            }catch (e : Exception){}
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
        val inputFormat: DateFormat = SimpleDateFormat("MMM dd, yyyy hh:mm:ss a")
        val d = SimpleDateFormat("dd-MM-yyyy HH:mm")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }
}