package com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyAdapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyModel.Data

class AvailableFancyAdapter(val context: Context, private val searchList: ArrayList<Data>) :
    RecyclerView.Adapter<AvailableFancyAdapter.DataViewHolder>() {
      lateinit var fancyFullList:ArrayList<Data>


    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvRegNo : MyTextView = itemView.findViewById(R.id.tv_reg_no)
        val bookingFee : MyTextView = itemView.findViewById(R.id.booking_fee)
        val category : MyTextView = itemView.findViewById(R.id.category)
        val numberType : MyTextView = itemView.findViewById(R.id.number_type)
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.available_fancy_numbers, parent, false);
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

            holder.tvRegNo.text = model.reg_no
            holder.bookingFee.text= model.booking_fee.toString()
            holder.numberType.text=model.number_type
            holder.category.text=model.category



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


