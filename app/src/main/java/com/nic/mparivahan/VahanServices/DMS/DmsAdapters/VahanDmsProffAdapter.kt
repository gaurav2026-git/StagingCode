package com.nic.mparivahan.VahanServices.DMS.DmsAdapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.DMS.DmsModle.SubcategoryMasterDataX


class VahanDmsProffAdapter(var context: Context?, var list:List<SubcategoryMasterDataX>?) : BaseAdapter()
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
            convertView = LayoutInflater.from(context).inflate(R.layout.spinner12, parent, false)
        }
        val text_blood = convertView!!.findViewById<View>(R.id.text_blood) as TextView
        text_blood.text = list?.get(position)?.sub_cat_name.toString()

        return convertView
    }
}