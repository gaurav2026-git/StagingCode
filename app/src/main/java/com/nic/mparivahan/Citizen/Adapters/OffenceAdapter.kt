package com.nic.mparivahan.Citizen.Adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.nic.mparivahan.Citizen.Models.MparOffence
import com.nic.mparivahan.R
import java.util.ArrayList

class OffenceAdapter (var context: Context?, var mOffences: ArrayList<MparOffence?>?) : BaseAdapter() {
    override fun getCount(): Int {
        return mOffences!!.size
    }

    override fun getItem(position: Int): Any {

        return mOffences!![position]!!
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
        text_blood.text = mOffences!![position]?.offenceDispName.toString()

        return convertView
    }
}