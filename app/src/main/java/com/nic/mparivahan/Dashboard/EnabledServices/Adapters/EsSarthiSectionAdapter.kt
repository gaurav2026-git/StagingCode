package com.nic.mparivahan.Dashboard.EnabledServices.Adapters

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.R

class EsSarthiSectionAdapter(
    private val mList: ArrayList<ArrayList<Enabledservice>>,
    private val mContext: Context,
    val State_code: String
) :
    RecyclerView.Adapter<EsSarthiSectionAdapter.ViewHolder>() {

    var count = "T"
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.vahan_section_item_main, parent, false)

        return ViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mModel = mList[position]
        if (mModel != null) {
            if (mModel?.size!! > 0) {
                if (Contstant.Nexgendebug) {
                    holder.es_sarathi_service_name.isVisible = true
                    holder.es_sarathi_service_name.text = getHasValue(mModel[0].servSection)
                } else {
                    holder.es_sarathi_service_name.isVisible = false
                }


                holder.recyclerView.setLayoutManager(GridLayoutManager(mContext, 4))
                val esSarthiAdapter =
                    EsSarathiScreenAdapter(mModel!!, mContext, State_code.toString())
                holder.recyclerView.adapter = esSarthiAdapter
            }
        }
    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val es_sarathi_service_name: TextView = itemView.findViewById(R.id.vehicle_title)
        val recyclerView: RecyclerView = itemView.findViewById(R.id.es_vahan_recyclerView)

    }

    fun getHasValue(i: Int): String {
        var hasmap = HashMap<Int, String>()
        hasmap[0] = "Learner Licence"
        hasmap[1] = "Learner Licence"
        hasmap[2] = "Driving Licence"
        hasmap[3] = "Conductor Licence"
        hasmap[4] = "Others"

        return hasmap.get(i).toString()
    }


}

