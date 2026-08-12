package com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.AdapterView.OnItemSelectedListener
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Activity.SelectedWithdrawnList
import com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal.AppliedServiceResultModal
import com.nic.mparivahan.dlservices.utilities.Utility


class SelectedWithdrawnAdapter(
    val context: Context,
    private val list: java.util.ArrayList<AppliedServiceResultModal>,
    private val reasonList: java.util.ArrayList<String>,
    private val confirmationArray: java.util.ArrayList<String>,
    private val activity: SelectedWithdrawnList
) : RecyclerView.Adapter<SelectedWithdrawnAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val confirmationSpn: Spinner = itemView.findViewById(R.id.confirmationSpn)
        val reasonRemarkSpn: Spinner = itemView.findViewById(R.id.reasonRemarkSpn)
        val transactionValue: TextView = itemView.findViewById(R.id.transactionAppliedValue)
        val appliedCov: TextView = itemView.findViewById(R.id.appliedCov)
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateValue(updatedList: java.util.ArrayList<AppliedServiceResultModal>) {
        this.list.apply {
            clear()
            addAll(updatedList)
            notifyDataSetChanged()
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.row_item_applied_withdrawn_list, parent, false);
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        var remarkValue: String = ""
        var confirmationValue: String = ""
        var currentPos: Int = -1
        val model = list[position]
        holder.transactionValue.text = model.appliedService
        if (Utility.isNotNullEmpty(model.appliedCov) && model.appliedCov !== "NA") {
            holder.appliedCov.visibility = View.VISIBLE
            holder.appliedCov.text =
                context.getString(R.string.applied_cov) + " " + model.appliedCov
        } else {
            holder.appliedCov.visibility = View.GONE
        }
        val reasonAdapter: ArrayAdapter<String> =
            ArrayAdapter(context, R.layout.service_withdrawn_spinner_item, reasonList)
        reasonAdapter.setDropDownViewResource(R.layout.service_withdrawn_spinner_item)
        val confirmationAdapter: ArrayAdapter<String> =
            ArrayAdapter(context, R.layout.service_withdrawn_spinner_item, confirmationArray)
        confirmationAdapter.setDropDownViewResource(R.layout.service_withdrawn_spinner_item)
        holder.reasonRemarkSpn.tag = position
        holder.confirmationSpn.tag = position
        holder.reasonRemarkSpn.adapter = reasonAdapter
        holder.confirmationSpn.adapter = confirmationAdapter

        holder.confirmationSpn.onItemSelectedListener = object : OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                val tag = parent!!.tag as Int
                val item = parent.getItemAtPosition(position).toString()
                confirmationValue = item
                if (confirmationValue != "Select") {
                    val newConfValue: String = when (confirmationValue) {
                        "Yes" -> {
                            "Y"
                        }

                        "No" -> {
                            "N"
                        }

                        else -> {
                            "Select"
                        }
                    }
                    activity.selectedDataSetting(
                        tag,
                        newConfValue,
                        remarkValue,
                        model.appliedService,
                        model.appliedCov,
                        model.status
                    )
                }

            }

            override fun onNothingSelected(parent: AdapterView<*>?) {

            }

        }

        holder.reasonRemarkSpn.onItemSelectedListener = object : OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                val tag = parent!!.tag as Int
                val item = parent.getItemAtPosition(position).toString()
                remarkValue = item
                if (remarkValue != "Select") {
                    val newConfValue: String = when (confirmationValue) {
                        "Yes" -> {
                            "Y"
                        }

                        "No" -> {
                            "N"
                        }

                        else -> {
                            "Select"
                        }
                    }
//                    val newConfValue: String = if (confirmationValue == "Yes"){
//                        "Y"
//                    } else if (confirmationValue == "No"){
//                        "N"
//                    }
                    activity.selectedDataSetting(
                        tag,
                        newConfValue,
                        remarkValue,
                        model.appliedService,
                        model.appliedCov,
                        model.status
                    )
                }

            }

            override fun onNothingSelected(parent: AdapterView<*>?) {

            }

        }
    }
}