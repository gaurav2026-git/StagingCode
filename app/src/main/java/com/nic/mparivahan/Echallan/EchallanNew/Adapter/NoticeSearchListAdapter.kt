package com.nic.mparivahan.Echallan.EchallanNew.Adapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatTextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.DPTNotice.DataClass.DPTNoticeDataModel
import com.nic.mparivahan.DPTNotice.DownloadNoticeActivity
import com.nic.mparivahan.DPTNotice.NoticeDetailsActivity
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.EchallanConstant
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession


class NoticeSearchListAdapter(
    val context: Context,
    private val noticeList: ArrayList<DPTNoticeDataModel>,
    val inputType: String,
    val langSession: LanguageKeySession,
    val serviceName: String,
    val serviceCode: String,
) :
    RecyclerView.Adapter<NoticeSearchListAdapter.DataViewHolder>() {


    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val challanNoTv: MyTextView = itemView.findViewById(R.id.challanNoTv)
        val viewTv: AppCompatTextView = itemView.findViewById(R.id.viewTv)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.row_item_search_notice_list, parent, false);
        return DataViewHolder(view)
    }


    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        val model = noticeList[position]

        holder.challanNoTv.text = model.challan_no.toString()
        if (serviceCode.equals("114", true)) {
            holder.viewTv.text = context.getString(R.string.download_notice)
        } else
            holder.viewTv.text = langSession.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_VIEW_DETAILS,
                context.getString(R.string.view_Details)
            )
        holder.viewTv.setOnClickListener {
            if (serviceCode.equals("114", true)) {
                val intent = Intent(context, DownloadNoticeActivity::class.java)
                intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, model.pdf_url)
                intent.putExtra(EchallanConstant.CHALLAN_NO, model.doc_no)
                intent.putExtra(EchallanConstant.FROM_ACTIVITY, "noticeDetailsActivity")
                context.startActivity(intent)
            } else {
                val intent = Intent(context, NoticeDetailsActivity::class.java)
                intent.putExtra(EchallanConstant.SELECTED_DATA, noticeList[position])
                intent.putExtra(EchallanConstant.INPUT_TYPE, inputType)
                intent.putExtra(EchallanConstant.SERV_NAME, serviceName)
                intent.putExtra(EchallanConstant.SERVICE_CODE, serviceCode)
                context.startActivity(intent)
            }

        }
    }

    override fun getItemCount(): Int {
        return noticeList.size
    }

    @SuppressLint("NotifyDataSetChanged")
    fun addList(searchList: List<DPTNoticeDataModel>) {
        this.noticeList.apply {
            clear()
            addAll(searchList)
            notifyDataSetChanged()
        }

    }

    @SuppressLint("NotifyDataSetChanged")
    fun addMoreList(searchList: List<DPTNoticeDataModel>) {
        this.noticeList.apply {
            addAll(searchList)
            notifyDataSetChanged()
        }
    }

}


