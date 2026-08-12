package com.nic.mparivahan.Dashboard.EnabledServices.Adapters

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
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ChallanViewMoreActivity
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Echallan.PaymentSearchChallan
import com.nic.mparivahan.Echallan.SearchChallanOnlineActivity
import com.nic.mparivahan.Echallan.SearchPrintChallanActivity
import com.nic.mparivahan.Echallan.SearchPrintReceiptActivity
import com.nic.mparivahan.Echallan.VerifyPaymentChallan
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession

class EsChallanAdapter(
    private val mList: List<Enabledservice>,
    private val mContext: Context,
    var State_code: String
) :
    RecyclerView.Adapter<EsChallanAdapter.ViewHolder>() {

    var count = "T"
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.es_sarathi_adapter, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {


        val mModel = mList[position]
        //holder.es_sarathi_service_name.text = mModel.servName

        holder.es_sarathi_service_name.text =
            LanguageChange.changeChallanMultiLang(mContext, mModel.servCode, mModel.servName)
        if (count == "T" && position == 3) {
            var langSession = LanguageKeySession(mContext)
            holder.es_sarathi_service_name.text =
                langSession.getPrefsData(LanguageConstants.LABEL_VIEW_MORE, "View More")
            mModel.servCode = "0"
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_view))

        }
        setIcon_of_Service(mModel.servCode, holder)

        holder.layout_es_sarathi.setOnClickListener(View.OnClickListener {

            if (position == 3) {
                var viewmore = Intent(mContext, ChallanViewMoreActivity::class.java)
                viewmore.putExtra("state_code", State_code)
                mContext.startActivity(viewmore)
            } else {
                redirect_to_Service(mModel.servCode, mModel.servName.toString(), mContext)
            }

        })
    }

    override fun getItemCount(): Int {
        if (mList.size > 3) {
            count = "T"
            return 4
        } else {
            count = "F"
            return mList.size
        }
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val es_sarathi_service_name: TextView = itemView.findViewById(R.id.es_sarathi_service_name)
        val layout_es_sarathi: LinearLayout = itemView.findViewById(R.id.layout_es_sarathi)
        val es_image: ImageView = itemView.findViewById(R.id.es_image)
    }

    fun redirect_to_Service(service_code: String, serviceName: String, context: Context) {

        if (service_code == "111") {
            if (Contstant.ngec) {
                val challan = Intent(
                    mContext,
                    com.nic.mparivahan.Echallan.EchallanNew.SearchChallanOnlineActivity::class.java
                )
                challan.putExtra("Service_name", serviceName)
                challan.putExtra("Service_code", service_code)
                mContext.startActivity(challan)
            } else {
                val challan = Intent(mContext, SearchChallanOnlineActivity::class.java)
                challan.putExtra("Service_name", serviceName)
                challan.putExtra("Service_code", service_code)
                mContext.startActivity(challan)
            }

        }
        if (service_code == "112") {
            if (Contstant.ngec) {
                val challan = Intent(
                    mContext,
                    com.nic.mparivahan.Echallan.EchallanNew.PaymentSearchChallan::class.java
                )
                challan.putExtra("Service_name", serviceName)
                challan.putExtra("Service_code", service_code)
                mContext.startActivity(challan)

            } else {
                val challan = Intent(mContext, PaymentSearchChallan::class.java)
                challan.putExtra("Service_name", serviceName)
                challan.putExtra("Service_code", service_code)
                mContext.startActivity(challan)
            }
        }
        if (service_code == "113") {
            if (Contstant.ngec) {
                val intent = Intent(
                    mContext,
                    com.nic.mparivahan.Echallan.EchallanNew.VerifyPaymentChallan::class.java
                )
                intent.putExtra("Service_name", serviceName)
                intent.putExtra("Service_code", service_code)
                mContext.startActivity(intent)

            } else {
                val intent = Intent(mContext, VerifyPaymentChallan::class.java)
                intent.putExtra("Service_name", serviceName)
                intent.putExtra("Service_code", service_code)
                mContext.startActivity(intent)
            }
        }
        if (service_code == "114") {
            if (Contstant.ngec) {
                val intent = Intent(
                    mContext,
                    com.nic.mparivahan.Echallan.EchallanNew.SearchPrintChallanActivity::class.java
                )
                intent.putExtra("Service_name", serviceName)
                intent.putExtra("Service_code", service_code)
                mContext.startActivity(intent)
            } else {
                val intent = Intent(mContext, SearchPrintChallanActivity::class.java)
                intent.putExtra("Service_name", serviceName)
                intent.putExtra("Service_code", service_code)
                mContext.startActivity(intent)
            }
        }
        if (service_code.equals("115", true)) {
            if (Contstant.ngec) {
                val intent = Intent(
                    mContext,
                    com.nic.mparivahan.Echallan.EchallanNew.SearchPrintReceiptActivity::class.java
                )
                intent.putExtra("Service_name", serviceName)
                intent.putExtra("Service_code", service_code)
                mContext.startActivity(intent)
            } else {
                val intent = Intent(mContext, SearchPrintReceiptActivity::class.java)
                intent.putExtra("Service_name", serviceName)
                intent.putExtra("Service_code", service_code)
                mContext.startActivity(intent)
            }
        }
    }


    fun setIcon_of_Service(service_code: String, holder: EsChallanAdapter.ViewHolder) {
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

