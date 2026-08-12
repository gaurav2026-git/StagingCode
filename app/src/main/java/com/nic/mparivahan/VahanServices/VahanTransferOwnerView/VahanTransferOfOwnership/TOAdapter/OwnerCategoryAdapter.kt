package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOAdapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.ToCommonModel2.OwnerCatagory

class OwnerCategoryAdapter(var context: Context?, var owner: ArrayList<OwnerCatagory>) : BaseAdapter()
{
    override fun getCount(): Int {

        return owner!!.size
    }

    override fun getItem(position: Int): Any
    {

        return owner!![position]!!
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
        text_blood.setBackgroundColor(ContextCompat.getColor(context!!, android.R.color.transparent))
        text_blood.text = owner[position].catgDescription.toString()

        return convertView
    }
}