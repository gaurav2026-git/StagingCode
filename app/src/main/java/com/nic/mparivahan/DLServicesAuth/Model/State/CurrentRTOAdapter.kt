package com.nic.mparivahan.DLServicesAuth.State

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.nic.mparivahan.DLServicesAuth.Model.GetCurrentRTO.RtosMaster
import com.nic.mparivahan.R
import java.util.*


class CurrentRTOAdapter(var context: Context?, var rto: ArrayList<RtosMaster?>?) : BaseAdapter() {
    override fun getCount(): Int {

        return rto!!.size
    }

    override fun getItem(position: Int): Any {

        return rto!![position]!!
    }

    override fun getItemId(position: Int): Long {

        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var convertView = convertView

        if (convertView == null) {
            convertView =
                LayoutInflater.from(context).inflate(R.layout.coustome_spinner1, parent, false)
        }
        val text_blood = convertView!!.findViewById<View>(R.id.text_blood) as TextView
        text_blood.text = rto!![position]?.rto_name.toString()

        return convertView
    }
}