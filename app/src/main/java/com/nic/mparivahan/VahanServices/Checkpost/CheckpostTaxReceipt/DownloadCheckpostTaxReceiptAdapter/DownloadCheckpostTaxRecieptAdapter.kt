package com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.DownloadCheckpostTaxReceiptAdapter

import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Checkpost.CheckPostReceiptDetails
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptModel.CheckpostTaxReceiptDownloadItem
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.PdfViewer.PdfViewActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession

class DownloadCheckpostTaxRecieptAdapter(val context: Context, private val searchList: ArrayList<CheckpostTaxReceiptDownloadItem>) :
    RecyclerView.Adapter<DownloadCheckpostTaxRecieptAdapter.DataViewHolder>() {

    lateinit var langSession: LanguageKeySession

    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvRegNo : MyTextView = itemView.findViewById(R.id.tax_rcpt2)
        val searchTv : MyTextView = itemView.findViewById(R.id.searchTv)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.avilable_checkpost_tax_receipt, parent, false);
        Log.e("chekTax", "test2")

        return DataViewHolder(view)
    }


    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        val model = searchList[position]

        /*    holder.violatorName.text = langSess.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_VIOLATOR_NAME, context.getString(
                    R.string.violator_name))
            holder.status.text = langSess.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_PAY_STATUS, context.getString(
                    R.string.status))
            holder.state.text = langSess.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_STATE, context.getString(
                    R.string.state))
            holder.amount.text = langSess.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_AMOUNT, context.getString(
                    R.string.amount))
    */
        langSession = LanguageKeySession(context)


        holder.tvRegNo.text = model.rcptNo.toString()
        holder.searchTv.text = langSession.getPrefsData(
            LanguageConstants.DOWNLOAD, context.getString(
                R.string.download
            )
        )

        holder.searchTv.setOnClickListener {

            if(Contstant.Nexgendebug)
            {
                val intent = Intent(context, PdfViewActivity::class.java)
                intent.putExtra("url", "https://staging.parivahan.gov.in/checkpostSecureWs/reportServiceApi/report/createPdf/${model.rcptNo}")
                intent.putExtra("formType", "Tax Receipt")
                intent.putExtra("applNo", model.rcptNo)
                context.startActivity(intent)
            }
            else
            {

            }
        }




    }

    override fun getItemCount(): Int {
        return searchList.size
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getItemViewType(position: Int): Int {
        return position
    }
    fun addListFull(searchList: List<CheckpostTaxReceiptDownloadItem>) {
        this.searchList.apply {
            //  clear()

            addAll(searchList)
            notifyDataSetChanged()
        }

    }


}


