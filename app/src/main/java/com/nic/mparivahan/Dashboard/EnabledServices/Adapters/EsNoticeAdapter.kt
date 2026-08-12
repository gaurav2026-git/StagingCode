package com.nic.mparivahan.Dashboard.EnabledServices.Adapters

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DPTNotice.NoticeSearch
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Dashboard.NoticeViewMoreActivity
import com.nic.mparivahan.Echallan.*
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession

class EsNoticeAdapter (private val mList: ArrayList<Enabledservice>, private val mContext: Context, var State_code:String) :
        RecyclerView.Adapter<EsNoticeAdapter.ViewHolder>() {

    var count = "T"
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.es_sarathi_adapter, parent, false)

        return ViewHolder(view)
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {


        val mModel = mList[position]
        holder.es_sarathi_service_name.text = LanguageChange.changeChallanMultiLang(mContext, mModel.servCode, mModel.servName)
        if(count == "T" && position == 3)
        {
            val langSession = LanguageKeySession(mContext)
            holder.es_sarathi_service_name.text = langSession.getPrefsData(LanguageConstants.LABEL_VIEW_MORE, "View More")
            mModel.servCode = "0"
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_view))

        }
        setIcon_of_Service(mModel.servCode,holder)

        holder.layout_es_sarathi.setOnClickListener {

            if (position == 3) {
                val viewmore = Intent(mContext, NoticeViewMoreActivity::class.java)
                viewmore.putExtra("state_code", State_code)
                mContext.startActivity(viewmore)
            } else {
                redirect_to_Service(mModel.servCode, mContext, mModel.servName)
            }

        }
    }

    override fun getItemCount(): Int {
        if(mList.size > 3)
        {
            count = "T"
            return 4
        }
        else
        {
            count = "F"
            return mList.size
        }
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
    {
        val es_sarathi_service_name: TextView = itemView.findViewById(R.id.es_sarathi_service_name)
        val layout_es_sarathi: LinearLayout = itemView.findViewById(R.id.layout_es_sarathi)
        val es_image: ImageView = itemView.findViewById(R.id.es_image)
    }

    fun redirect_to_Service(service_code: String, context: Context, servName: String)
    {
        if(service_code == "111")
        {
            val notice = Intent(mContext, NoticeSearch::class.java)
            notice.putExtra("serviceName", servName)
            mContext.startActivity(notice)
        }
        if(service_code == "112")
        {
            val notice = Intent(mContext, NoticeSearch::class.java)
            notice.putExtra("serviceName", servName)
            mContext.startActivity(notice)

        }
        if(service_code == "113")
        {
            val intent = Intent(mContext, NoticeSearch::class.java)
            intent.putExtra("serviceName", servName)
            mContext.startActivity(intent)
        }
        if(service_code == "114")
        {
            val intent = Intent(mContext, NoticeSearch::class.java)
            intent.putExtra("serviceName", servName)
            mContext.startActivity(intent)

        }
        if(service_code == "115")
        {
            val intent = Intent(mContext, NoticeSearch::class.java)
            intent.putExtra("serviceName", servName)
            mContext.startActivity(intent)

        }


    }



    fun setIcon_of_Service(service_code:String,holder: EsNoticeAdapter.ViewHolder)
    {
        if(service_code.equals("111"))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_status))

        }
        if(service_code.equals("112"))
        {

            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_challan_paymnet))

        }
        if(service_code.equals("113"))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_verify))

        }
        if(service_code.equals("114"))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_challan_paymnet))

        }
        if(service_code.equals("115"))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.print_receipt))

        }
    }

}

