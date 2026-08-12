package com.nic.mparivahan.Checkpost.Adapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatTextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Checkpost.CheckPostModel.CheckPostReceiptDetailNewItem
import com.nic.mparivahan.Checkpost.CheckPostReceiptDetails
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession

class CheckpostListAdapter(
    val context: Context,
    private val checkPostList: ArrayList<CheckPostReceiptDetailNewItem>,
    val inputType: String,
    var langSession: LanguageKeySession
) :
    RecyclerView.Adapter<CheckpostListAdapter.DataViewHolder>() {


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
        val model = checkPostList[position]
        langSession = LanguageKeySession(context)

       // holder.challanNoTv.text = model.challan_no.toString()
        holder.challanNoTv.text=model.rcptNo

        holder.viewTv.text = langSession.getPrefsData(
                LanguageConstants.LABEL_CHALLAN_VIEW_DETAILS, context.getString(
        R.string.view_Details
        )
        )

        holder.viewTv.setOnClickListener {
            val intent = Intent(context, CheckPostReceiptDetails::class.java)
            intent.putExtra("selectedData", checkPostList[position])
            intent.putExtra("inputType", inputType)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return checkPostList.size
    }

    @SuppressLint("NotifyDataSetChanged")
    fun addList(searchList: List<CheckPostReceiptDetailNewItem>) {
        this.checkPostList.apply {
            clear()
            addAll(searchList)
            notifyDataSetChanged()
        }

    }

    @SuppressLint("NotifyDataSetChanged")
    fun addMoreList(searchList: List<CheckPostReceiptDetailNewItem>) {
        this.checkPostList.apply {
            addAll(searchList)
            notifyDataSetChanged()
        }
    }

}


