package com.nic.mparivahan.Citizen.Adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Citizen.Models.MparAccidentFeedback
import com.nic.mparivahan.Citizen.Models.MparViolationFeedback
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.Session.LanguageKeySession

class GetTrafficFeedbackAdapter(
    private val mList: ArrayList<MparViolationFeedback>,
    private val mContext: Context
) :
    RecyclerView.Adapter<GetTrafficFeedbackAdapter.ViewHolder>() {
	
	lateinit var session: LanguageKeySession

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.get_acc_feedback, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        ///session = LanguageKeySession(mContext)
        //holder.feedback.text = session.getPrefsData( LanguageKey.label_acci_feedback,"Feedback")

        var languageKeySession = LanguageKeySession(mContext)

        holder.feedback.text = languageKeySession.getPrefsData(
            LanguageConstants.Document_type_Text,
            "Feedback"
        )

        val mModel = mList[position]
        holder.accFeedback.text = mModel.feedbackRemarks
        holder.vio_feedback_id.text = "Feedback " + (position + 1).toString()

        if (mModel.feedbackCreatedAt.length > 8) {
            holder.accFeedbackDate.text = formatdate(
                mModel.feedbackCreatedAt.replace("T", " ").substring(0, 16))
        }
    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val accFeedback: TextView = itemView.findViewById(R.id.acc_feedback)
        val accFeedbackDate: TextView = itemView.findViewById(R.id.acc_feedback_date)
        val vio_feedback_id: TextView = itemView.findViewById(R.id.acc_feedback_id)
		
		val feedback: TextView = itemView.findViewById(R.id.tv_feedback)
    }

    fun formatdate(fdate: String?): String? {
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat("yyyy-MM-dd hh:mm")
        val d = SimpleDateFormat("dd-MM-yyyy hh:mm")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }
}

