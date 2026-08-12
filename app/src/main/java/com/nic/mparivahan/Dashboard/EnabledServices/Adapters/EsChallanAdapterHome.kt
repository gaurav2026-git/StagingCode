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
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Echallan.PaymentSearchChallan
import com.nic.mparivahan.Echallan.SearchChallanOnlineActivity
import com.nic.mparivahan.Echallan.SearchPrintChallanActivity
import com.nic.mparivahan.Echallan.SearchPrintReceiptActivity
import com.nic.mparivahan.Echallan.VerifyPaymentChallan
import com.nic.mparivahan.R
import com.nic.mparivahan.bullChallan.SearchNumber

class EsChallanAdapterHome(
    private val mList: List<Enabledservice>,
    private val mContext: Context,
    val State_code: String
) :
    RecyclerView.Adapter<EsChallanAdapterHome.ViewHolder>() {

    var count = "T"
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.es_sarathi_adapter, parent, false)

        return ViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mModel = mList[position]

        if(mModel.servName.equals("Download Challan")){
            holder.es_sarathi_service_name.text =
                LanguageChange.changeChallanMultiLang(mContext, "123", "Challan\nPayment")
            setIcon_of_Service(mModel.servCode, holder)
        }else{
            holder.es_sarathi_service_name.text =
                LanguageChange.changeChallanMultiLang(mContext, mModel.servCode, mModel.servName)
            setIcon_of_Service(mModel.servCode, holder)

        }

        holder.layout_es_sarathi.setOnClickListener(View.OnClickListener {
            redirect_to_Service(mModel.servCode, mModel.servName.toString())
        })

    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val es_sarathi_service_name: TextView = itemView.findViewById(R.id.es_sarathi_service_name)
        val layout_es_sarathi: LinearLayout = itemView.findViewById(R.id.layout_es_sarathi)
        val es_image: ImageView = itemView.findViewById(R.id.es_image)
    }

    fun redirect_to_Service(service_code: String, service_name: String) {
        if (service_code == "111") {
            if(Contstant.ngec){
                val challan = Intent(mContext, com.nic.mparivahan.Echallan.EchallanNew.SearchChallanOnlineActivity::class.java)
                challan.putExtra("Service_name", service_name)
                challan.putExtra("Service_code", service_code)
                mContext.startActivity(challan)
            }else{
                val challan = Intent(mContext, SearchChallanOnlineActivity::class.java)
                challan.putExtra("Service_name", service_name)
                challan.putExtra("Service_code", service_code)
                mContext.startActivity(challan)
            }

        }
        if (service_code == "112") {
            if(Contstant.ngec){
                val challan = Intent(mContext, com.nic.mparivahan.Echallan.EchallanNew.PaymentSearchChallan::class.java)
                challan.putExtra("Service_name", service_name)
                challan.putExtra("Service_code", service_code)
                mContext.startActivity(challan)

            }else{
                val challan = Intent(mContext, PaymentSearchChallan::class.java)
                challan.putExtra("Service_name", service_name)
                challan.putExtra("Service_code", service_code)
                mContext.startActivity(challan)
            }
        }
        if (service_code == "113") {
            if(Contstant.ngec){
                val intent = Intent(mContext, com.nic.mparivahan.Echallan.EchallanNew.VerifyPaymentChallan::class.java)
                intent.putExtra("Service_name", service_name)
                intent.putExtra("Service_code", service_code)
                mContext.startActivity(intent)

            }else{
                val intent = Intent(mContext, VerifyPaymentChallan::class.java)
                intent.putExtra("Service_name", service_name)
                intent.putExtra("Service_code", service_code)
                mContext.startActivity(intent)
            }
        }
        if (service_code == "114") {
            if(Contstant.ngec){
                val intent = Intent(mContext, com.nic.mparivahan.Echallan.EchallanNew.SearchPrintChallanActivity::class.java)
                intent.putExtra("Service_name", service_name)
                intent.putExtra("Service_code", service_code)
                mContext.startActivity(intent)
            }else{
                val intent = Intent(mContext, SearchPrintChallanActivity::class.java)
                intent.putExtra("Service_name", service_name)
                intent.putExtra("Service_code", service_code)
                mContext.startActivity(intent)
            }
        }
        if (service_code.equals("115", true)) {
            if(Contstant.ngec){
                val intent = Intent(mContext, com.nic.mparivahan.Echallan.EchallanNew.SearchPrintReceiptActivity::class.java)
                intent.putExtra("Service_name", service_name)
                intent.putExtra("Service_code", service_code)
                mContext.startActivity(intent)
            }else{
                val intent = Intent(mContext, SearchPrintReceiptActivity::class.java)
                intent.putExtra("Service_name", service_name)
                intent.putExtra("Service_code", service_code)
                mContext.startActivity(intent)
            }
        }

        if (service_code.equals("116", true)) {
            val intent = Intent(mContext, SearchNumber::class.java)
            intent.putExtra("Service_name", service_name)
            intent.putExtra("Service_code", service_code)
            mContext.startActivity(intent)
        }
    }

/*    fun redirect_to_Service(service_code: String, service_name: String) {
        if (service_code == "111") {
            val challan = Intent(mContext, SearchChallanOnlineActivity::class.java)
            challan.putExtra("Service_name", service_name)
            challan.putExtra("Service_code", service_code)
            mContext.startActivity(challan)
        }
        if (service_code == "112") {
            val challan = Intent(mContext, PaymentSearchChallan::class.java)
            challan.putExtra("Service_name", service_name)
            challan.putExtra("Service_code", service_code)
            mContext.startActivity(challan)
        }
        if (service_code == "113") {
            val intent = Intent(mContext, VerifyPaymentChallan::class.java)
            intent.putExtra("Service_name", service_name)
            intent.putExtra("Service_code", service_code)
            mContext.startActivity(intent)
        }
        if (service_code == "114") {
            val intent = Intent(mContext, SearchPrintChallanActivity::class.java)
            //val intent = Intent(mContext, SearchNumber::class.java)
            intent.putExtra("Service_name", service_name)
            intent.putExtra("Service_code", service_code)
            mContext.startActivity(intent)
        }
        if (service_code.equals("115", true)) {
            val intent = Intent(mContext, SearchPrintReceiptActivity::class.java)
            intent.putExtra("Service_name", service_name)
            intent.putExtra("Service_code", service_code)
            mContext.startActivity(intent)
        }
        if (service_code.equals("116", true)) {
            val intent = Intent(mContext, SearchNumber::class.java)
            intent.putExtra("Service_name", service_name)
            intent.putExtra("Service_code", service_code)
            mContext.startActivity(intent)
        }

    }*/

    fun setIcon_of_Service(service_code: String, holder: EsChallanAdapterHome.ViewHolder) {
        if (service_code.equals("111")) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_status))

        }
        if (service_code.equals("112")) {

            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_challan_paymnet))

        }
        if (service_code.equals("113")) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_verify))

        }
        if (service_code.equals("114")) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_challan_paymnet))

        }
        if (service_code.equals("115")) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.print_receipt))

        }
        if (service_code.equals("116")) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_challan_paymnet))

        }
    }

}

