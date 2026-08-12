package com.nic.mparivahan.ClServices.View.NewCl.ClAdapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.nic.mparivahan.R
import com.nic.mparivahan.dlservices.sarathiStateApi.StateMaster
import java.util.ArrayList

class StateClAdapter (var context: Context?, var state: ArrayList<StateMaster?>?) : BaseAdapter()
{
    override fun getCount(): Int {

        return state!!.size
    }

    override fun getItem(position: Int): Any
    {

        return state!![position]!!
    }

    override fun getItemId(position: Int): Long {

        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View
    {
        var convertView = convertView

        if (convertView == null)
        {
            convertView = LayoutInflater.from(context).inflate(R.layout.cl_spinner, parent, false)
        }
        val text_blood = convertView!!.findViewById<View>(R.id.text_blood) as TextView
        text_blood.text = state!![position]?.state_name.toString()

        return convertView
    }
}