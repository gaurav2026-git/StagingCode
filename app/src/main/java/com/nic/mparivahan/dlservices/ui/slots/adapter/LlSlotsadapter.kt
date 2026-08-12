package com.nic.mparivahan.dlservices.ui.slots.adapter

import android.app.DatePickerDialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.dlservices.data.model.LlSlotDet

class LlSlotsAdapter(val context: Context, val items: ArrayList<LlSlotDet>?, val itemListener: ApplSlotsItemListener):
        RecyclerView.Adapter<LlSlotsAdapter.MyViewHolder>() {

    var date: DatePickerDialog.OnDateSetListener? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.items_dl_renewal_slots, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val item = items?.get(position)
        item?.let { holder.bind(it) }

        if (item?.avalableSeats!! > 0){
            holder.slotCount.background = context.resources.getDrawable(R.drawable.dl_slots_green)
        } else{
            holder.slotCount.background = context.resources.getDrawable(R.drawable.dl_slots_red)
        }

        holder.itemLayout.setOnClickListener {
            itemListener.onSelectedSlots(position, item.quotadt, item.slotNo)
        }
    }

    override fun getItemCount(): Int {
        return items?.size!!
    }

    class MyViewHolder(view: View): RecyclerView.ViewHolder(view){

        val slotNo = view.findViewById<TextView>(R.id.slot_numbers)
        val slotTimeDetails = view.findViewById<TextView>(R.id.slot_time)
        val slotCount = view.findViewById<TextView>(R.id.slots_count)

        val itemLayout = view.findViewById<ConstraintLayout>(R.id.item_cl)

        fun bind(item: LlSlotDet) {
            setPrevData(item)
        }

        private fun setPrevData(item: LlSlotDet) {
            item.slotNo?.let { slotNo.text = "Slot $it:" }
            slotTimeDetails.text = item.timeForDisp
            slotCount.text = ""+item.avalableSeats

        }
    }
    interface ApplSlotsItemListener {
        fun onSelectedSlots(pos: Int, mDate: String , slot_number : Int)
    }

}