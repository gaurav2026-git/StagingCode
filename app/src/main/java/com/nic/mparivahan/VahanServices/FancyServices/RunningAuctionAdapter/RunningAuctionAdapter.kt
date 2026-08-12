package com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionAdapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionModel.Data

class RunningAuctionAdapter(val context: Context, private val searchList: ArrayList<Data>) :
    RecyclerView.Adapter<RunningAuctionAdapter.DataViewHolder>() {
    lateinit var fancyFullList:ArrayList<Data>


    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val state : MyTextView = itemView.findViewById(R.id.state)
        val rto : MyTextView = itemView.findViewById(R.id.rto)
        val number_type : MyTextView = itemView.findViewById(R.id.number_type)
        val reg_start : MyTextView = itemView.findViewById(R.id.reg_start)
        val reg_close : MyTextView = itemView.findViewById(R.id.reg_close)
        val auction_start : MyTextView = itemView.findViewById(R.id.auction_start)
        val auction_close : MyTextView = itemView.findViewById(R.id.auction_close)
        val auction_status : MyTextView = itemView.findViewById(R.id.auction_status)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.running_auction_list_item, parent, false);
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

        holder.state.text = model.state
        holder.rto.text= model.rto
        holder.number_type.text=model.number_type
        holder.reg_start.text=model.reg_start
        holder.reg_close.text=model.reg_close
        holder.auction_start.text=model.auction_start
        holder.auction_close.text=model.auction_close
        holder.auction_status.text=model.auction_status




    }

    override fun getItemCount(): Int {
        return searchList.size
    }

    fun addList(searchList: List<Data>) {
        this.searchList.apply {
            clear()
            addAll(searchList)
            notifyDataSetChanged()
        }

    }
    fun addListFull(searchList: List<Data>) {
        this.searchList.apply {
            //  clear()

            addAll(searchList)
            notifyDataSetChanged()
        }

    }
    fun clearList(searchList: ArrayList<Data>){
        this.searchList.apply {
            clear()
            notifyDataSetChanged()
        }

    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getItemViewType(position: Int): Int {
        return position
    }

}


