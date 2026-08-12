package com.nic.mparivahan.ProfileDetails.ProfileAdapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.nic.mparivahan.ProfileDetails.JavaModek.BldGrp
import com.nic.mparivahan.R
import java.util.ArrayList

class UserBloodAdapter(context: Context?, users: ArrayList<BldGrp?>?) : ArrayAdapter<BldGrp?>(
    context!!, 0, users!!
) {
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var convertView = convertView
        val user = getItem(position)
        if (convertView == null) {
            convertView =
                LayoutInflater.from(context).inflate(R.layout.custom_spinner, parent, false)
        }
        val text_blood = convertView!!.findViewById<View>(R.id.text_blood) as TextView
        text_blood.text = user!!.getBldgrpName().toString()
        return convertView
    }
}