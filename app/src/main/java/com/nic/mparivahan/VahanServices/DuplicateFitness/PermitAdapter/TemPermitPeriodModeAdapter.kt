package com.nic.mparivahan.VahanServices.DuplicateFitness.PermitAdapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.BaseAdapter
import android.widget.TextView
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.Doclist


class TemPermitPeriodModeAdapter(var context: Context, val state: ArrayList<String>?) : BaseAdapter()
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
            convertView = LayoutInflater.from(context).inflate(R.layout.coustome_spinner1, parent, false)
        }
        val text_blood = convertView!!.findViewById<View>(R.id.text_blood) as TextView
        text_blood.text = state?.get(position).toString()

        return convertView
    }
}