package com.nic.mparivahan.FetchVahanLog.FetchVahanViews

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.util.Log
import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.FetchVahanLog.FetchVahanLog.DltVhnTrns
import com.nic.mparivahan.FetchVahanLog.Pojo.VahanLog
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.RcInterface.DeletMyRcRcDeletListner
import com.nic.mparivahan.RC.SharedRcScreen
import com.nic.mparivahan.RC.VirtualRcScreen
import com.nic.mparivahan.Session.LanguageKeySession
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class FetchVahanAdapter(
        private val mList: ArrayList<VahanLog>, private val mContext: Context,
        private val mDltVhnTrans: DltVhnTrns
) :
        RecyclerView.Adapter<FetchVahanAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.vahan_log_adapter, parent, false)

        return ViewHolder(view)
    }

    fun removeItem(position: Int) {
        mList.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position, mList.size)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        try {
            val mModel = mList[position]
            val langSession = LanguageKeySession(mContext)
            holder.vahan_number.text = "Vehicle No. : " + mModel.vahlogRcNumber

            if (mModel.vahlogReptDate == null || mModel.vahlogReptDate.trim().length == 0) {
                holder.vahan_rcp_date.text = "NA"
            } else {
                holder.vahan_rcp_date.text = formatdate(mModel.vahlogReptDate)
            }

            if (mModel.vahlogApplDate == null || mModel.vahlogApplDate.trim().length == 0) {
                holder.vahan_app_date.text = "NA"
            } else {
                holder.vahan_app_date.text = formatdate(mModel.vahlogApplDate)
            }

            holder.vahan_app_no.text = mModel.vahlogRcNumber

            if (mModel.vahlogReptNo == null || mModel.vahlogReptNo.trim().length == 0) {
                holder.vahan_rcpt_no.text = "NA"
            } else {
                holder.vahan_rcpt_no.text = mModel.vahlogReptNo
            }

            if (mModel.vahlogFeeAmt == null) {
                holder.vahan_amount.text = "NA"
            } else {
                holder.vahan_amount.text = mModel.vahlogFeeAmt
            }


	    if (mModel.vahlogPurCd == 3) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.ISSUE_OF_DUPLICATE_RC,"Issue of Duplicate RC")
            } else if (mModel.vahlogPurCd == 4) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.CHANGE_OF_ADDRESS_IN_RC2,"Change of Address in RC")
            } else if (mModel.vahlogPurCd == 6) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_ADDITION,"Hypothecation Addition")
            } else if (mModel.vahlogPurCd == 7) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_TERMINATION,"Hypothecation Termination")
            } else if (mModel.vahlogPurCd == 8) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.HYPOTHECATION_CONTINUATION,"Hypothecation Continuation")
            } else if (mModel.vahlogPurCd == 9) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.issue_of_noc,"Issue of NOC")
            } else if (mModel.vahlogPurCd == 13) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.rc_perticular,"RC Particulars")
            } else if (mModel.vahlogPurCd == 102) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_DISPOSE_APPLICATIONL,"Dispose Application")
            } else {
                holder.vahan_rcp_tm.text = "NA"
            }
            
            holder.vehiclenumner.text = mModel.vahlogRcNumber
            holder.issue.text = holder.vahan_rcp_tm.text.toString()
            holder.option_menu.setOnClickListener {

                val popup = PopupMenu(mContext, holder.option_menu)
                popup.inflate(R.menu.vahan_log_menu )

                val status : MenuItem = popup.menu.findItem(R.id.status)
                val view : MenuItem = popup.menu.findItem(R.id.view)
                val menu2 : MenuItem = popup.menu.findItem(R.id.menu2)
                val menu4 : MenuItem = popup.menu.findItem(R.id.menu4)

                status.title = langSession.getPrefsData(LanguageConstants.BTN_CHALLAN_STATUS,"Status")
                view.title = langSession.getPrefsData(LanguageConstants.LABEL_VIEW,"View")
                menu2.title = langSession.getPrefsData(LanguageConstants.LABEL_SHARE,"Share")
                menu4.title = langSession.getPrefsData(LanguageConstants.delete,"Delete")

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    popup.gravity = Gravity.END
                }

                popup.setOnMenuItemClickListener { item ->
                    when (item.itemId) {
                        R.id.view -> {
                            val intent = Intent(mContext, VehicleTransactionDetails::class.java)
                            intent.putExtra("vehicleno", mModel.vahlogRcNumber)
                            intent.putExtra("ApplicationNo",mModel.vahlogApplNo)
                            intent.putExtra("ApplicationDate", holder.vahan_app_date.text)
                            intent.putExtra("ReceiptNo", holder.vahan_rcpt_no.text)
                            intent.putExtra("ReceiptDate", holder.vahan_rcp_date.text)
                            intent.putExtra("TransactionName", holder.vahan_rcp_tm.text)
                            intent.putExtra("Amount", holder.vahan_amount.text)
                            mContext . startActivity (intent)
                        }

                        R.id.menu2 -> {

                            val txtIntent = Intent(Intent.ACTION_SEND)

                            txtIntent.putExtra(Intent.EXTRA_TEXT,
                                    holder.vahan_number.text.toString() + "\n" +
                                            "Application No. : " + holder.vahan_app_no.text + "\n" +
                                            "Application Date : " + holder.vahan_app_date.text + "\n" +
                                            "Receipt No. : " + holder.vahan_rcpt_no.text + "\n" +
                                            "Receipt Date : " + holder.vahan_rcp_date.text + "\n" +
                                            "Transaction Name : " + holder.vahan_rcp_tm.text + "\n" +
                                            "Amount : " + holder.vahan_amount.text
                            )
                            txtIntent.setType("text/plain");

                            mContext.startActivity(Intent.createChooser(txtIntent, "Share"))
                        }

                        R.id.menu4 -> {

                            var recordId = mModel.vahlogRecordId

                            val d = Dialog(mContext!!)

                            d.setContentView(R.layout.confirmation_dialog)
                            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

                            val pop_up_msg = d.findViewById(R.id.pop_up_msg) as TextView
                            val pop_up_proceed = d.findViewById(R.id.pop_up_proceed) as TextView
                            val pop_up_cancel = d.findViewById(R.id.pop_up_cancel) as TextView
                            val tv_title = d.findViewById(R.id.tv_title) as TextView



                            pop_up_msg.text = langSession.getPrefsData(
                                LanguageConstants.sure_to_dlt,
                                "Are you sure, You want to delete ?"
                            )

                            pop_up_proceed.text = langSession.getPrefsData(
                                LanguageConstants.RADIO_DL_SERV_YES,
                                "Yes"
                            )
                            pop_up_cancel.text = langSession.getPrefsData(
                                LanguageConstants.RADIO_DL_SERV_NO,
                                "No"
                            )
                            tv_title.text = langSession.getPrefsData(
                                LanguageConstants.NEXTPARIVAHAN,
                                "NextGen mParivahan"
                            )



                            pop_up_cancel.setOnClickListener {
                                d.dismiss()
                            }

                            pop_up_proceed.setOnClickListener {
                                d.dismiss()
                                mDltVhnTrans.onDltVahan(recordId, position)
                            }
                            d.show()
                        }


                        R.id.status ->
                        {
                            mDltVhnTrans.onApplStatusVahan(mModel.vahlogApplNo.toString(),mModel.vahlogApplNo.toString().substring(0,2))
                        }

                    }
                    false
                }
                popup.show()


            }

        } catch (e: Exception) {

        }

    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val vahan_number: TextView = itemView.findViewById(R.id.vahan_number)
        val vahan_app_no: TextView = itemView.findViewById(R.id.vahan_app_no)
        val vahan_app_date: TextView = itemView.findViewById(R.id.vahan_app_date)
        val vahan_rcpt_no: TextView = itemView.findViewById(R.id.vahan_rcpt_no)
        val vahan_amount: TextView = itemView.findViewById(R.id.vahan_amount)
        val vahan_rcp_date: TextView = itemView.findViewById(R.id.vahan_rcp_date)

        val vahan_rcp_tm: TextView = itemView.findViewById(R.id.vahan_rcp_tm)
        val option_menu: ImageView = itemView.findViewById(R.id.vahan_option_menu)
        val vehiclenumner: TextView = itemView.findViewById(R.id.vehiclenumner)
        val issue: TextView = itemView.findViewById(R.id.issue)

    }

    fun formatdate(fdate: String?): String? {
        var datetime: String? = null
        val inputFormat: DateFormat = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            SimpleDateFormat("MMM dd, yyyy hh:mm:ss")
        } else {
            TODO("VERSION.SDK_INT < N")
        }
        val d = SimpleDateFormat("dd-MM-yyyy")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }
}

