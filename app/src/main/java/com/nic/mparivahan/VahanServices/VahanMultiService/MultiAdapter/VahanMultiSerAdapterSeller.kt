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
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.startActivity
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
import com.nic.mparivahan.PushNotification.NaxpToKenService
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.ServiceList
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiSelectInterface
import kotlin.collections.ArrayList

class VahanMultiSerAdapterSeller (private val mList: ArrayList<ServiceList>, private val mContext: Context, private val multiSelected : MultiSelectInterface) : RecyclerView.Adapter<VahanMultiSerAdapterSeller.ViewHolder>()
{
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder
    {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.multi_service_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int)
    {
        var langSession = LanguageKeySession(mContext)
        val mModel = mList[position]
        holder.es_sarathi_service_name.text =  vahanMultiSelection(mContext,mModel.purposeCode.toString(),"SM")
        if(!mModel.selectService)
        {
            setIcon_of_Service(mModel.purposeCode.toString(),holder)
        }
        else
        {
            setSelectedIcon_of_Service(mModel.purposeCode.toString(),holder)
        }
        holder.layout_es_sarathi.setOnClickListener {
            if(mModel.selectService==false)
                {
                    if(!VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE.equals(mModel.purposeCode.toString()))
                    {
                        if(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE.equals(mModel.purposeCode.toString()) || VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE.equals(mModel.purposeCode.toString()))
                        {
                            if(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE.equals(mModel.purposeCode.toString()))
                            {
                                if(mList[position+1].selectService)
                                {
                                   Toast.makeText(mContext,"HPT and HPC services are not allowed together",Toast.LENGTH_LONG).show()
                                }
                                else
                                {
                                    multiSelected.onSelectService(mModel.purposeCode.toString(),position)
                                }

                            }

                            if(VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE.equals(mModel.purposeCode.toString()))
                            {
                                if(mList[position-1].selectService)
                                {
                                    Toast.makeText(mContext,"HPT and HPC services are not allowed together",Toast.LENGTH_LONG).show()
                                }
                                else
                                {
                                    multiSelected.onSelectService(mModel.purposeCode.toString(),position)
                                }
                            }
                        }
                        else
                        {
                            multiSelected.onSelectService(mModel.purposeCode.toString(),position)
                        }
                    }
                }
                else
                {
                    if(!VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE.equals(mModel.purposeCode.toString()))
                    {
                        multiSelected.onDeSelectService(mModel.purposeCode.toString(),position)
                    }
                }
        }
    }

    override fun getItemCount(): Int {
            return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
    {
        val es_sarathi_service_name: TextView = itemView.findViewById(R.id.es_sarathi_service_name)
        val layout_es_sarathi: LinearLayout = itemView.findViewById(R.id.layout_es_sarathi)
        val es_image: ImageView = itemView.findViewById(R.id.es_image)
    }

    fun setIcon_of_Service(service_code:String,holder: VahanMultiSerAdapterSeller.ViewHolder)
    {
        if(service_code.equals(VContant.DUPLICATE_RC_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.duplicate_rc))
            holder.layout_es_sarathi.setBackgroundResource(R.drawable.round_shape_multi_selection)
            holder.es_sarathi_service_name.setTextColor(Color.parseColor("#000000"))
        }
        if(service_code.equals(VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.mvvm_ic_addres))
            holder.layout_es_sarathi.setBackgroundResource(R.drawable.round_shape_multi_selection)
            holder.es_sarathi_service_name.setTextColor(Color.parseColor("#000000"))
        }
        if(service_code.equals(VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.addition))
            holder.layout_es_sarathi.setBackgroundResource(R.drawable.round_shape_multi_selection)
            holder.es_sarathi_service_name.setTextColor(Color.parseColor("#000000"))
        }
        if(service_code.equals(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.term))
            holder.layout_es_sarathi.setBackgroundResource(R.drawable.round_shape_multi_selection)
            holder.es_sarathi_service_name.setTextColor(Color.parseColor("#000000"))
        }
        if(service_code.equals(VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_con))
            holder.layout_es_sarathi.setBackgroundResource(R.drawable.round_shape_multi_selection)
            holder.es_sarathi_service_name.setTextColor(Color.parseColor("#000000"))
        }
        if(service_code.equals(VContant.RCPARTICULAR_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.rc_partucalar))
            holder.layout_es_sarathi.setBackgroundResource(R.drawable.round_shape_multi_selection)
            holder.es_sarathi_service_name.setTextColor(Color.parseColor("#000000"))
        }
        else if(service_code.equals(VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.transferofowner))
            holder.layout_es_sarathi.setBackgroundResource(R.drawable.round_shape_multi_selection)
            holder.es_sarathi_service_name.setTextColor(Color.parseColor("#000000"))
        }
    }
    fun setSelectedIcon_of_Service(service_code:String,holder: VahanMultiSerAdapterSeller.ViewHolder)
    {
        if(service_code.equals(VContant.DUPLICATE_RC_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.select_dup))
            holder.layout_es_sarathi.setBackgroundResource(R.drawable.corner_rectangle_bg_17)
            holder.es_sarathi_service_name.setTextColor(Color.parseColor("#FFFFFF"))
        }
        if(service_code.equals(VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.select_coa))
            holder.layout_es_sarathi.setBackgroundResource(R.drawable.corner_rectangle_bg_17)
            holder.es_sarathi_service_name.setTextColor(Color.parseColor("#FFFFFF"))

        }
        if(service_code.equals(VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.select_hpa))
            holder.layout_es_sarathi.setBackgroundResource(R.drawable.corner_rectangle_bg_17)
            holder.es_sarathi_service_name.setTextColor(Color.parseColor("#FFFFFF"))

        }
        if(service_code.equals(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.select_hpt))
            holder.layout_es_sarathi.setBackgroundResource(R.drawable.corner_rectangle_bg_17)
            holder.es_sarathi_service_name.setTextColor(Color.parseColor("#FFFFFF"))

        }
        if(service_code.equals(VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.select_hpc))
            holder.layout_es_sarathi.setBackgroundResource(R.drawable.corner_rectangle_bg_17)
            holder.es_sarathi_service_name.setTextColor(Color.parseColor("#FFFFFF"))

        }
        else if(service_code.equals(VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE))
        {
            holder.layout_es_sarathi.setBackgroundResource(R.drawable.corner_rectangle_bg_17)
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.select_to))
            holder.es_sarathi_service_name.setTextColor(Color.parseColor("#FFFFFF"))

        }
    }
}

