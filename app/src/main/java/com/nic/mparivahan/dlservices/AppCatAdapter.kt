package com.nic.mparivahan.dlservices

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.nic.mparivahan.R
import com.nic.mparivahan.dlservices.data.model.AppCatPojo
import java.util.ArrayList

class AppCatAdapter(var context: Context?, var mAppCatPojo: ArrayList<AppCatPojo?>?) :
    BaseAdapter() {
    override fun getCount(): Int {

        return mAppCatPojo!!.size
    }

    override fun getItem(position: Int): Any {

        return mAppCatPojo!![position]!!
    }

    override fun getItemId(position: Int): Long {

        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var convertView = convertView

        if (convertView == null) {
            convertView =
                LayoutInflater.from(context).inflate(R.layout.coustome_spinner2, parent, false)
        }
        val text_blood = convertView!!.findViewById<View>(R.id.text_blood) as TextView
        text_blood.text = mAppCatPojo!![position]?.appDesc.toString()

        return convertView
    }
}