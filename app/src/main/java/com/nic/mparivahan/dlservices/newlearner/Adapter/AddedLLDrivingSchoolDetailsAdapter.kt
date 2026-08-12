package com.nic.mparivahan.dlservices.newlearner.Adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.NewDlScreen.Activity.AddDrivingSchoolActivity
import com.nic.mparivahan.NewDlScreen.Modal.DrivingSchoolDetRequestModal
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.dlservices.newlearner.AddLLDrivingSchoolActivity
import com.nic.mparivahan.dlservices.utilities.Utility

class AddedLLDrivingSchoolDetailsAdapter(private val context: AddLLDrivingSchoolActivity, private val list: ArrayList<DrivingSchoolDetRequestModal>, val langSession : LanguageKeySession) : RecyclerView.Adapter<AddedLLDrivingSchoolDetailsAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)  {
        val enrollmentNoValue = itemView.findViewById(R.id.enrollmentNoValue) as TextView
        val enrollmentDateValue = itemView.findViewById(R.id.enrollmentDateValue) as TextView
        val certificateNoValue = itemView.findViewById(R.id.certificateNoValue) as TextView
        val certificateDateValue = itemView.findViewById(R.id.certificateDateValue) as TextView
        val trainedFromValue = itemView.findViewById(R.id.trainedFromValue) as TextView
        val trainedToValue = itemView.findViewById(R.id.trainedToValue) as TextView
        val editIv = itemView.findViewById(R.id.editIv) as ImageView
        val enrollmentNo = itemView.findViewById(R.id.enrollmentNo) as TextView
        val enrollmentDate = itemView.findViewById(R.id.enrollmentDate) as TextView
        val certificateNo = itemView.findViewById(R.id.certificateNo) as TextView
        val certificateDate = itemView.findViewById(R.id.certificateDate) as TextView
        val trainedFrom = itemView.findViewById(R.id.trainedFrom) as TextView
        val trainedTo = itemView.findViewById(R.id.trainedTo) as TextView
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.row_added_d_school, parent, false);
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val modal = list[position]

        holder.enrollmentNo.text = langSession.getPrefsData(
            LanguageConstants.enrollment_no,
            context.getString(R.string.enrollment_no)
        )

        holder.enrollmentDate.text = langSession.getPrefsData(
            LanguageConstants.enrollement_date,
            context.getString(R.string.enrollment_date)
        )

        holder.certificateNo.text = langSession.getPrefsData(
            LanguageConstants.certificate_no,
            context.getString(R.string.certificate_no)
        )

        holder.certificateDate.text = langSession.getPrefsData(
            LanguageConstants.certificate_date,
            context.getString(R.string.certificate_date)
        )

        holder.trainedFrom.text = langSession.getPrefsData(
            LanguageConstants.trained_from,
            context.getString(R.string.trained_from)
        )

        holder.trainedTo.text = langSession.getPrefsData(
            LanguageConstants.trained_to,
            context.getString(R.string.trained_to)
        )

        if (Utility.isNotNullEmpty(modal.certNo))
            holder.certificateNoValue.text = modal.certNo
        else
            holder.certificateNoValue.text = "NA"

        if (Utility.isNotNullEmpty(modal.certDate))
            holder.certificateDateValue.text = modal.certDate
        else
            holder.certificateDateValue.text = "NA"

        if (Utility.isNotNullEmpty(modal.enrollDate))
            holder.enrollmentDateValue.text = modal.enrollDate
        else
            holder.enrollmentDateValue.text = "NA"

        if (Utility.isNotNullEmpty(modal.enrollNo))
            holder.enrollmentNoValue.text = modal.enrollNo
        else
            holder.enrollmentNoValue.text = "NA"

        if (Utility.isNotNullEmpty(modal.trainTo))
            holder.trainedToValue.text = modal.trainTo
        else
            holder.trainedToValue.text = "NA"

        if (Utility.isNotNullEmpty(modal.trainFrom))
            holder.trainedFromValue.text = modal.trainFrom
        else
            holder.trainedFromValue.text = "NA"

        holder.editIv.setOnClickListener {
            context.editAddedData(position)
        }
    }
}