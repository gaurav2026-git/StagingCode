package com.nic.mparivahan.fetchSarathiLog

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.view.*
import android.widget.LinearLayout
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.FetchVahanLog.FetchVahanViews.DrivingLicenceTransactionDetails
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.fetchSarathiLog.FetchSarathiAssets.DltSarInterface
import com.nic.mparivahan.fetchSarathiLog.FetchSarthiPojo.SarathiLog
import com.nic.mparivahan.Sarathithreeservices.view.ApplicationDetailsActivity
import com.nic.mparivahan.Session.LanguageKeySession
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class FetchSarathiAdapter(
        private val mList: ArrayList<SarathiLog>, private val mContext: Context,
        private val mDltSarInterface: DltSarInterface
) :
        RecyclerView.Adapter<FetchSarathiAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.fetch_sarathi_adapter, parent, false)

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
            holder.vahan_number.text = "DL No. : " + mModel.sarlogDlNumber
            val langSession = LanguageKeySession(mContext)

            holder.vahan_rcp_date.text = "NA"

            if (mModel.sarlogApplDate == null || mModel.sarlogApplDate.length == 0)
            {
                holder.vahan_app_date.text = "NA"
            }
            else
            {
                holder.vahan_app_date.text = formatdate(mModel.sarlogApplDate)
            }

            holder.vahan_app_no.text = mModel.sarlogApplNo.toString()
            holder.vahan_rcpt_no.text = "NA"

            if (mModel.sarlogFeeAmt == null) {
                holder.vahan_amount.text = "NA"
            } else {
                holder.vahan_amount.text = mModel.sarlogFeeAmt.toString()
            }

            if (mModel.sarlogPurCd == 515) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                    "Change of Address in DL"
                )
            } else if (mModel.sarlogPurCd == 516) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                    "Replacement of DL"
                )
            } else if (mModel.sarlogPurCd == 523) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_EXTRACT_DL,
                    "DL Extract"
                )
            } else if (mModel.sarlogPurCd == 513) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                    "Issue of Duplicate DL"
                )
            } else if (mModel.sarlogPurCd == 514) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                    "Renewal of DL"
                )
            } else if (mModel.sarlogPurCd == 525) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_INTERN_DL_PERM,
                    "International Driving Permit"
                )
            } else if (mModel.sarlogPurCd == 513) {
                holder.vahan_rcp_tm.text = langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_DUPL_DL,
                    "Issue of Dulicate DL"
                )
            } else {
                holder.vahan_rcp_tm.text = "NA"
            }

            holder.challan_number.text = mModel.sarlogDlNumber.trim()

            holder.chlln_status.text =  holder.vahan_rcp_tm.text
            holder.option_menu.setOnClickListener {

                val popup = PopupMenu(mContext, holder.option_menu)
                popup.inflate(R.menu.menu_sar_tran)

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
                        R.id.status -> {
                            val intent = Intent(mContext, ApplicationDetailsActivity::class.java)
                            intent.putExtra("app_no", holder.vahan_app_no.text)
                            intent.putExtra("dob", mModel.sarlogDlDob)
                            intent.putExtra("statusAdapter", "1")
                            val sahi_session = SarthiSession(mContext)
                            sahi_session.savePage(
                                langSession.getPrefsData(
                                    LanguageConstants.LABEL_APPLICATION_STATUS,
                                    "Application Status")!!, "7")
                            mContext.startActivity(intent)
                        }
                        R.id.view -> {
                            try{
                                val intent = Intent(mContext, DrivingLicenceTransactionDetails::class.java)
                                intent.putExtra("ApplicationNo", holder.vahan_app_no.text)
                                intent.putExtra("ApplicationDate", holder.vahan_app_date.text)
                                intent.putExtra("ReceiptNo", holder.vahan_rcpt_no.text)
                                intent.putExtra("ReceiptDate", holder.vahan_rcp_date.text)
                                intent.putExtra("TransactionName", holder.vahan_rcp_tm.text)
                                intent.putExtra("Amount", holder.vahan_amount.text)
                                intent.putExtra("sarlogDlNumber", mModel.sarlogDlNumber)

                                if (mModel.sarlogFeeDate.isNullOrEmpty()){
                                    intent.putExtra("sarlogFeeDate", "NA")
                                }else{
                                    intent.putExtra("sarlogFeeDate", mModel.sarlogFeeDate)
                                }

                                mContext . startActivity (intent)

                            }catch (e : Exception){}
/*
                            val intent = Intent(mContext, DrivingLicenceTransactionDetails::class.java)
                            intent.putExtra("ApplicationNo", holder.vahan_app_no.text)
                            intent.putExtra("ApplicationDate", holder.vahan_app_date.text)
                            intent.putExtra("ReceiptNo", holder.vahan_rcpt_no.text)
                            intent.putExtra("ReceiptDate", holder.vahan_rcp_date.text)
                            intent.putExtra("TransactionName", holder.vahan_rcp_tm.text)
                            intent.putExtra("Amount", holder.vahan_amount.text)
                            intent.putExtra("sarlogDlNumber", mModel.sarlogDlNumber)
                            mContext . startActivity (intent)
*/
                        }
                        R.id.menu2 -> {

                            val txtIntent = Intent(Intent.ACTION_SEND)

                            txtIntent.putExtra(
                                    Intent.EXTRA_TEXT,
                                    holder.vahan_number.text.toString() + "\n" +
                                            "Application No. : " + holder.vahan_app_no.text + "\n" +
                                            "Application Date : " + holder.vahan_app_date.text + "\n" +
                                            /*"Receipt No. : " + holder.vahan_rcpt_no.text + "\n" +
                                            "Receipt Date : " + holder.vahan_rcp_date.text + "\n" +*/
                                            "Transaction Name : " + holder.vahan_rcp_tm.text
                            )
                            txtIntent.setType("text/plain");

                            mContext.startActivity(Intent.createChooser(txtIntent, "Share"))

/*                            txtIntent.putExtra(
                                    Intent.EXTRA_TEXT,
                                    holder.vahan_number.text.toString() + "\n" +
                                            "Application No. : " + holder.vahan_app_no.text + "\n" +
                                            "Application Date : " + holder.vahan_app_date.text + "\n" +
                                            *//*"Receipt No. : " + holder.vahan_rcpt_no.text + "\n" +
                                            "Receipt Date : " + holder.vahan_rcp_date.text + "\n" +*//*
                                            "Transaction Name : " + holder.vahan_rcp_tm.text + "\n" +
                                            "Amount : " + holder.vahan_amount.text
                            )
                            txtIntent.setType("text/plain");

                            mContext.startActivity(Intent.createChooser(txtIntent, "Share"))*/
                        }

                        R.id.menu4 -> {

                            var recordId = mModel.sarlogRecordId

                            val d = Dialog(mContext!!)
                            d.setContentView(R.layout.confirmation_dialog)
                            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

                            val pop_up_msg = d.findViewById(R.id.pop_up_msg) as TextView
                            val pop_up_proceed = d.findViewById(R.id.pop_up_proceed) as TextView
                            val pop_up_cancel = d.findViewById(R.id.pop_up_cancel) as TextView
                            val tv_title = d.findViewById(R.id.tv_title) as TextView


                            tv_title.text = langSession.getPrefsData(
                                LanguageConstants.NEXTPARIVAHAN,
                                "NextGen mParivahan"
                            )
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

                            pop_up_cancel.setOnClickListener {
                                d.dismiss()
                            }

                            pop_up_proceed.setOnClickListener {
                                d.dismiss()
                                mDltSarInterface.onDlSarathi(recordId, position)
                            }
                            d.show()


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
        val option_menu: LinearLayout = itemView.findViewById(R.id.vahan_option_menu)
        val challan_number: TextView = itemView.findViewById(R.id.challan_number)
        val chlln_status : TextView = itemView.findViewById(R.id.chlln_status)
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

