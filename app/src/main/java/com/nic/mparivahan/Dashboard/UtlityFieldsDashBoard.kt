package com.nic.mparivahan.Dashboard

import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.View
import android.widget.LinearLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Account.Model.StateX
import com.nic.mparivahan.Dashboard.Adapter.EligableStateAdapter
import com.nic.mparivahan.R
import org.json.JSONObject

class UtlityFieldsDashBoard
{
    companion object
    {
        fun getRequestParamForVahan(): JSONObject
        {
            val json = JSONObject()
            json.put("isActive", "1")
            json.put("v4Enabled", "1")

            val versionObj = JSONObject()
            versionObj.put("mparState", json)
            return  versionObj;
        }


        fun getRequestParamForSarthi(): JSONObject
        {
            val json = JSONObject()
            json.put("isActive", "1")
            json.put("s4Enabled", "1")

            val versionObj = JSONObject()
            versionObj.put("mparState", json)
            return  versionObj;
        }

      // pop for vahan/sarthi--->
        fun getVahanSarthiEnableState(context: Context,list:ArrayList<StateX>)
        {
            val d = Dialog(context)
            d.setContentView(R.layout.pop_vahan_sarthi_statelist)
            d.setCanceledOnTouchOutside(true)
            d.setCancelable(true)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            var state_list = d.findViewById(R.id.state_list) as RecyclerView
            var cross_button = d.findViewById(R.id.cross_button) as LinearLayout

            cross_button.setOnClickListener(View.OnClickListener {

                d.dismiss()
            })
            state_list.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
            var adapter = EligableStateAdapter(list,context)
            state_list.adapter = adapter


            
            d.show()
        }






    }
}