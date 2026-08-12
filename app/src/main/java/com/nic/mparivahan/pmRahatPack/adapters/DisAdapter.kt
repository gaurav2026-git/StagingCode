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
import com.nic.mparivahan.pmRahatPack.pojos.MparStateDistrict

class DisAdapter(
    private val mList: ArrayList<MparStateDistrict>,
    var langSession: LanguageKeySession,
    val context: Context
) :
    RecyclerView.Adapter<DisAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.pm_rahat_dist, parent, false)

        return ViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        langSession = LanguageKeySession(context)

        try {

            holder.txtName.text = langSession.getPrefsData(
                LanguageConstants.NAME, context.getString(
                    R.string.name
                )
            )

            holder.txtMail.text = langSession.getPrefsData(
                LanguageConstants.Email_id, context.getString(
                    R.string.email_id
                )
            )

            holder.noteText.text = langSession.getPrefsData(
                LanguageConstants.LABEL_NOTE, context.getString(
                    R.string.notes
                )
            )

            holder.longText.text = langSession.getPrefsData(
                LanguageConstants.pmr_noteDesc, context.getString(
                    R.string.pm_rahat_note
                )
            )

            if(position ==0){
                holder.noteText.visibility = View.VISIBLE
                holder.longText.visibility = View.VISIBLE
            }else{
                holder.noteText.visibility = View.GONE
                holder.longText.visibility = View.GONE
            }
            holder.noteText.visibility = if (position == 0) View.VISIBLE else View.GONE
            holder.nodalName.text = mList[position].name?.takeIf { it.isNotBlank() } ?: "N.A"
            holder.nodalEmail.text = mList[position].email?.takeIf { it.isNotBlank() } ?: "N.A"

        } catch (e: Exception) {
        }

    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val nodalName: TextView = itemView.findViewById(R.id.dis_name)
        val nodalEmail: TextView = itemView.findViewById(R.id.nodal_landline)

        val txtName: TextView = itemView.findViewById(R.id.txt_name)
        val txtMail: TextView = itemView.findViewById(R.id.txt_email)
        val longText: TextView = itemView.findViewById(R.id.note_text_long)
        val noteText: TextView = itemView.findViewById(R.id.note_text)
    }
}

