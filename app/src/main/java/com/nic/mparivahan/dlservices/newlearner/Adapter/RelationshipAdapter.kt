package com.nic.mparivahan.dlservices.ui.newlearner.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.nic.mparivahan.R
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.Relationship

class RelationshipAdapter(var context: Context?, var relationship: ArrayList<Relationship>): BaseAdapter() {

    override fun getCount(): Int {

        return relationship.size
    }

    override fun getItem(position: Int): Any {

        return relationship[position]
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
        val relationName = convertView!!.findViewById<View>(R.id.text_blood) as TextView
        relationName.text = relationship[position].relationName.toString()

        return convertView
    }

}