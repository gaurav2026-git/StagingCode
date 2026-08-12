package com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.DMS.DmsModle.NonUploaded
import com.nic.mparivahan.VahanServices.VahanConst.VContant


class AlertDocViewAdapter(val context:Context, listdata: ArrayList<NonUploaded>?) :
    RecyclerView.Adapter<AlertDocViewAdapter.ViewHolder>() {
    private val listdata: ArrayList<NonUploaded>?
    init
    {
        this.listdata = listdata
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder
    {
        val layoutInflater = LayoutInflater.from(parent.context)
        val listItem: View = layoutInflater.inflate(R.layout.alert_list_item, parent, false)
        return ViewHolder(listItem)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int)
    {
        var count:Int = position + 1
        holder.textView.text = count.toString()+". " +listdata!![position].catName
    }
    override fun getItemCount(): Int
    {
        return listdata!!.size
    }
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)
    {
        var textView: TextView
        init
        {
            textView = itemView.findViewById<View>(R.id.service_txt) as TextView
        }
    }
}