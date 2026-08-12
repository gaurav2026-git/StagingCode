package com.nic.mparivahan.RC.Alert_Box_WBtn

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R

class Alert_Box_Adapter_Custom(val context:Context,listdatatitle: ArrayList<String>?,listdatadesc: ArrayList<String>?) :
    RecyclerView.Adapter<Alert_Box_Adapter_Custom.ViewHolder>() {
    private val listdatatitle: ArrayList<String>?
    private val listdatadesc: ArrayList<String>?


    init
    {
        this.listdatatitle = listdatatitle
        this.listdatadesc = listdatadesc


    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val listItem: View = layoutInflater.inflate(R.layout.alert_list_custom_items, parent, false)
        return ViewHolder(listItem)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        var count:Int = position + 1
        holder.title_text.text= count.toString()+". " +listdatatitle!![position]
        holder.desc_text.text=listdatadesc!![position]

    }

    override fun getItemCount(): Int {
        return listdatatitle!!.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var title_text: TextView
        var desc_text:TextView

        init {
            title_text = itemView.findViewById<View>(R.id.title_txt) as TextView
            desc_text = itemView.findViewById<View>(R.id.desc_txt) as TextView


        }
    }
}