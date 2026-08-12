package com.nic.mparivahan.FetchChallanLog

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.util.Log
import android.view.*
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.FetchChallanLog.FetchChallanAssets.DltChllnTransaction
import com.nic.mparivahan.FetchChallanLog.PojoChallan.MparEchallanLog
import com.nic.mparivahan.FetchVahanLog.FetchVahanViews.ChallantransactionDetails
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class FetchChallanAdapter(
        private val mList: ArrayList<MparEchallanLog>,
        private val mContext: Context,
        private val mDltChllnTransaction: DltChllnTransaction
) :
        RecyclerView.Adapter<FetchChallanAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.fetch_chlln_transactions, parent, false)

        return ViewHolder(view)
    }

    fun removeChllnItem(position: Int) {
        mList.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position, mList.size)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int)
    {
        val langSession = LanguageKeySession(mContext)
        val mModel = mList[position]
        holder.challan_number.text = mModel.echlogchallannumber

        if(mModel.echlogChallanStatus.equals("disposed",true))
        {
            holder.challan_status.text = langSession.getPrefsData(LanguageConstants.TAB_BTN_CHALLAN_DISPOSED,mModel.echlogChallanStatus.toString())
        }
        else
        {
            holder.challan_status.text = mModel.echlogChallanStatus.toString()
        }

        holder.option_menu.setOnClickListener {

            val popup = PopupMenu(mContext, holder.option_menu)
            popup.inflate(R.menu.menu_transaction)

            val status : MenuItem = popup.menu.findItem(R.id.menu2)
            val view : MenuItem = popup.menu.findItem(R.id.view)
            val menu4 : MenuItem = popup.menu.findItem(R.id.menu4)

            status.title = langSession.getPrefsData(LanguageConstants.share,"Share")
            view.title = langSession.getPrefsData(LanguageConstants.LABEL_VIEW,"View")
            menu4.title = langSession.getPrefsData(LanguageConstants.delete,"Delete")

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                popup.gravity = Gravity.END
            }
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.view -> {
                        val intent = Intent(mContext, ChallantransactionDetails::class.java)
                        intent.putExtra("echlogchallannumber", mModel.echlogchallannumber)
                        intent.putExtra("echlogDocNumber", mModel.echlogDocNumber)
                        intent.putExtra("echlogStateCd", mModel.echlogStateCd)
                        intent.putExtra("echlogChallanDate", mModel.echlogChallanDate)
                        intent.putExtra("challanAmt", mModel.challanAmt)
                        intent.putExtra("echlogChallanStatus", mModel.echlogChallanStatus)
                        intent.putExtra("echlogPaymentDate", mModel.echlogPaymentDate)
                        intent.putExtra("echlogTransId", mModel.echlogTransId)
                        intent.putExtra("echlogReceiptNo", mModel.echlogReceiptNo)
                        intent.putExtra("doctype", mModel.echlogDocType)
                        mContext.startActivity (intent)
                    }


                    R.id.menu2 -> {

                        try {
                            val txtIntent = Intent(Intent.ACTION_SEND)
                            txtIntent.putExtra(
                                    Intent.EXTRA_TEXT,
                                    mModel.echlogDocType.toString() + "\n" +
                                            "Challan No. : " + holder.challan_number.text + "\n" +
                                            "Challan Date : " + mModel.echlogChallanDate.toString() + "\n" +
                                            "Receipt No. : " + mModel.echlogReceiptNo.toString() + "\n" +
                                            "Payment Date : " + mModel.echlogPaymentDate.toString() + "\n" +
                                            "Challan Status : " + holder.challan_status.text + "\n" +
                                            "Amount : " + mModel.challanAmt.toString()
                            )
                            txtIntent.setType("text/plain");
                            mContext.startActivity(Intent.createChooser(txtIntent, "Share"))

                        }
                        catch (e:Exception)
                        {

                        }



                    }

                    R.id.menu4 -> {

                        var recordId = mModel.echlogRecordId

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
                            mDltChllnTransaction.onDltRecord(recordId.toLong(), position)
                        }
                        d.show()


                    }
                }
                false
            }
            popup.show()
        }

    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val challan_number: TextView = itemView.findViewById(R.id.challan_number)
        val challan_status: TextView = itemView.findViewById(R.id.chlln_status)
        val option_menu: ImageView = itemView.findViewById(R.id.option_menu)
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
