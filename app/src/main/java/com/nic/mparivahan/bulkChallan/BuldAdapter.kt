package com.nic.mparivahan.bullChallan

import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.bullChallan.models.Result
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class BuldAdapter(
    private val mList: ArrayList<Result>,
    private val mContext: Context,
    private val onAmountChanged: (Double) -> Unit,
    val itemListener: VerifyPayment
) :
    RecyclerView.Adapter<BuldAdapter.ViewHolder>() {
    lateinit var session: LanguageKeySession

    fun updateList(newList: List<Result>) {
        mList.clear()
        mList.addAll(newList)
        notifyDataSetChanged()
    }

    fun clearSelections() {
        totalAmount = 0.0

        mList.forEach {
            it.isSelected = false
        }

        onAmountChanged(totalAmount)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.bulk_adapter, parent, false)

        return ViewHolder(view)
    }

    var totalAmount = 0.0

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        session = LanguageKeySession(mContext)
        holder.rc.text = session.getPrefsData(
            LanguageConstants.RC_Number, "RC Number"
        )
        holder.date.text = session.getPrefsData(
            LanguageConstants.date, "Date"
        )
        holder.amount.text = session.getPrefsData(
            LanguageConstants.LABEL_CHALLAN_AMOUNT, "Amount"
        )


        val mModel = mList[position]
        try {

            if (mModel.paymentEligibility.paymentEligible == 2) {
                holder.txtCheck.visibility = View.GONE
                holder.viewDetails.text =
                    session.getPrefsData(LanguageKey.label_acci_status, "Status")
            } else if (mModel.paymentEligibility.paymentEligible == 0) {
                holder.txtCheck.visibility = View.GONE
                holder.viewDetails.text =
                    session.getPrefsData(LanguageKey.btn_verify_payment, "Verify Payment")
            } else {
                holder.viewDetails.text =
                    session.getPrefsData(LanguageKey.butt_acci_view_detail, "View Details")
                holder.txtCheck.visibility = View.VISIBLE
            }

            holder.txtRC.text = mModel.challanDocNo
            holder.txtAmount.text = mModel.amount.toString()
            holder.txtDate.text = formatDate(mModel.challanDate)
            holder.txtChallan.text = mModel.challanNo

            holder.txtStatus.text = session.getPrefsData(
                LanguageKey.label_acci_status,
                "Status"
            ) + " " + mModel.paymentStatus
            holder.department.text = session.getPrefsData(
                LanguageKey.select_department ,
                "Department"
            ) + " " + mModel.trafficPolice


            holder.txtCheck.setOnCheckedChangeListener(null)
            holder.txtCheck.isChecked = mModel.isSelected

            holder.txtCheck.setOnCheckedChangeListener { _, isChecked ->

                if (isChecked) {

                    val firstSelectedItem = mList.find { it.isSelected }

                    if (firstSelectedItem != null) {

                        if (firstSelectedItem.stateCd != mModel.stateCd) {
                            holder.txtCheck.isChecked = false
                            pop_up_msg("You can only select challans belonging to the same state for bulk payment.")
                            return@setOnCheckedChangeListener
                        }

                        if (firstSelectedItem.trafficPolice != mModel.trafficPolice) {
                            holder.txtCheck.isChecked = false
                            pop_up_msg("You can only select challans belonging to the same department for bulk payment.")
                            return@setOnCheckedChangeListener
                        }
                    }

                    mModel.isSelected = true
                    totalAmount += mModel.amount

                } else {

                    mModel.isSelected = false
                    totalAmount -= mModel.amount
                }

                onAmountChanged(totalAmount)
            }


        } catch (e: Exception) {
        }

        holder.viewDetails.setOnClickListener {

            try {
                if (holder.viewDetails.text == session.getPrefsData(
                        LanguageKey.label_acci_status,
                        "Status"
                    )
                ) {
                    pop_up_msg(mList[position].statusTxt)
                }

                if (holder.viewDetails.text == session.getPrefsData(
                        LanguageKey.btn_verify_payment,
                        "Verify Payment"
                    )
                ) {
                    mModel?.let { it1 ->
                        itemListener.verify(position, it1)
                    }
                }

            } catch (e: Exception) {
            }
        }
    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val txtRC: TextView = itemView.findViewById(R.id.txt_rc)
        val txtDate: TextView = itemView.findViewById(R.id.txt_date)
        val txtAmount: TextView = itemView.findViewById(R.id.txt_amount)
        val txtChallan: TextView = itemView.findViewById(R.id.txt_chalan)
        val txtStatus: TextView = itemView.findViewById(R.id.txt_Status)
        val txtCheck: CheckBox = itemView.findViewById(R.id.txt_check)
        val department: TextView = itemView.findViewById(R.id.department)
        val viewDetails: TextView = itemView.findViewById(R.id.id_view_details)


        val rc: TextView = itemView.findViewById(R.id.rc)
        val date: TextView = itemView.findViewById(R.id.date)
        val amount: TextView = itemView.findViewById(R.id.amount)
    }

    fun formatDate(dateTime: String): String {
        val inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")
        val outputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")

        val date = LocalDateTime.parse(dateTime, inputFormatter)
        return date.format(outputFormatter)
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(mContext)
        if (d?.isShowing!!) {
            d?.dismiss()
        }
        d?.setContentView(R.layout.msg_dialog)
        d?.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d?.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d?.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message
        ok_button.setOnClickListener {
            d?.dismiss()
        }
        d?.show()
    }

    interface VerifyPayment {
        fun verify(pos: Int, item: Result)
    }

}