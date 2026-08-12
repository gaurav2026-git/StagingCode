package com.nic.mparivahan.Tax.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.nic.mparivahan.R
import com.nic.mparivahan.Tax.Model.TaxModes


class TaxSpinnerAdapter(var context: Context?, var list: ArrayList<TaxModes>?) : BaseAdapter()
{
    override fun getCount(): Int {

        return list!!.size
    }

    override fun getItem(position: Int): Any
    {

        return list!![position]!!
    }

    override fun getItemId(position: Int): Long {

       return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View
    {
        var convertView = convertView

        if (convertView == null)
        {
            convertView = LayoutInflater.from(context).inflate(R.layout.spinner3, parent, false)
        }
        val text_blood = convertView!!.findViewById<View>(R.id.text_blood) as TextView
        text_blood.text = list?.get(position)?.descr.toString()

        return convertView
    }
}