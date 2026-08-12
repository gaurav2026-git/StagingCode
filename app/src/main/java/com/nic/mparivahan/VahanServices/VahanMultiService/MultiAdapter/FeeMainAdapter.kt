package com.nic.mparivahan.VahanServices.VahanMultiService.MultiAdapter

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageChange.Companion.changeVahanMultiLang
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanMultiSelection
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant
import com.nic.mparivahan.DLServicesAuth.View.DlServicesMainScreen
import com.nic.mparivahan.Dashboard.EnabledServices.EsActivity
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Dashboard.VehicleServiceHome
import com.nic.mparivahan.Dashboard.ui.DLServiceHome
import com.nic.mparivahan.Dashboard.ui.VehicleServiceHomeNew
import com.nic.mparivahan.Language.Adapter.MultiFeeAdapter
import com.nic.mparivahan.PushNotification.NaxpToKenService
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanMultiService.FeeModel.Fees
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.FessMultiModel
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.ServiceList
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiSelectInterface
import kotlin.collections.ArrayList

class FeeMainAdapter(private val mList: ArrayList<FessMultiModel>?, private val mContext: Context) : RecyclerView.Adapter<FeeMainAdapter.ViewHolder>()
{
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder
    {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.fee_adapter_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int)
    {
        var langSession = LanguageKeySession(mContext)
        val layoutManager = GridLayoutManager(mContext, 2)
        holder.feeRecycle.setLayoutManager(layoutManager)
        holder.feeRecycle.setHasFixedSize(true)
        val mList = mList?.get(position)

        holder.titledec.text = mList?.service_name

        var fee_adapter = MultiFeeAdapter(mList!!.arrayList,mContext)
        holder.feeRecycle.adapter = fee_adapter
    }
    override fun getItemCount(): Int
    {
            return mList!!.size
    }
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
    {
        val feeRecycle: RecyclerView = itemView.findViewById(R.id.feeRecycle)
        val titledec: TextView = itemView.findViewById(R.id.titledec)



    }

}

