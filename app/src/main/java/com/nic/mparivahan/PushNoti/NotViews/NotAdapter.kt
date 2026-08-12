package com.nic.mparivahan.PushNoti.NotViews

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.view.*
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.PushNoti.Pojo.Notification
import com.nic.mparivahan.PushNoti.DltNotInterface
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import org.w3c.dom.Text
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class NotAdapter(
        private val mList: ArrayList<Notification>, private val mContext: Context,
        private val mDltNotInterface: DltNotInterface
) :
        RecyclerView.Adapter<NotAdapter.ViewHolder>() {

    lateinit var session: LanguageKeySession

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.not_adapter, parent, false)

        return ViewHolder(view)
    }

    fun removeItem(position: Int) {
        mList.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position, mList.size)
    }

    fun getadapterSize():Int {
       return mList.size
    }



    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mModel = mList[position]
        try{
            session = LanguageKeySession(mContext)
            holder.not_text.text = mModel.pshnotTmplt.toString()

            if(!DashUtils.is_Null(mModel.pshnotType))
            {
                holder.title.setText(mModel.pshnotType)
            }

            if (mModel.pshnotSentAt.isEmpty())
            {

            }
            else
            {
//            holder.not_date.text = formatdate(mModel.pshnotSentAt.substring(0, 10))
                if (mModel.pshnotSentAt.length > 0)
                {
                    holder.not_date.text = formatdate(mModel.pshnotSentAt)
                } else {
                    holder.not_date.text = "NA"
                }
            }

        }catch (e : Exception){
            e.printStackTrace()
        }

        holder.dlt_not.setOnClickListener {

            val popup = PopupMenu(mContext, holder.dlt_not)
            popup.inflate(R.menu.menu_tran_notifi)

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M)
            {
                popup.gravity = Gravity.END
            }
            val share : MenuItem = popup.menu.findItem(R.id.menu2)
            val delete : MenuItem = popup.menu.findItem(R.id.menu4)

            share.title = session.getPrefsData(LanguageConstants.share,"Share")
            delete.title = session.getPrefsData(LanguageConstants.delete,"Delete")
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {

                    R.id.menu2 -> {
                        val txtIntent = Intent(Intent.ACTION_SEND)

                        txtIntent.putExtra(
                                Intent.EXTRA_TEXT,
                                holder.not_text.text.toString()
                        )
                        txtIntent.setType("text/plain");

                        mContext.startActivity(Intent.createChooser(txtIntent, "Share"))

                    }

                    R.id.menu4 -> {

                        var recordId = mModel.pshnotId

                        val d = Dialog(mContext!!)

                        d.setContentView(R.layout.confirmation_dialog)
                        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

                        val pop_up_msg = d.findViewById(R.id.pop_up_msg) as TextView
                        val pop_up_proceed = d.findViewById(R.id.pop_up_proceed) as TextView
                        val pop_up_cancel = d.findViewById(R.id.pop_up_cancel) as TextView
                        val tv_title = d.findViewById(R.id.tv_title) as TextView
                        pop_up_cancel.text = session.getPrefsData(LanguageConstants.VAHAN_BTN_CANCEL,"Cancel")
                        pop_up_proceed.text = session.getPrefsData(LanguageConstants.BUTTON_PROCEED,"Proceed")

                        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
                        pop_up_msg.text = session.getPrefsData(LanguageConstants.sure_to_dlt, "Are you sure, You want to delete ?")

                        pop_up_cancel.setOnClickListener {
                            d.dismiss()
                        }

                        pop_up_proceed.setOnClickListener {
                            try {
                                d.dismiss()
                                mDltNotInterface.onDltNotification(recordId, position)
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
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

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
    {
        val not_text: TextView = itemView.findViewById(R.id.not_text)
        val not_date: TextView = itemView.findViewById(R.id.not_date)
        val dlt_not: ImageView = itemView.findViewById(R.id.dlt_not)
        val title: TextView = itemView.findViewById(R.id.title)
    }

    @SuppressLint("SimpleDateFormat")
    fun formatdate(fdate: String?): String? {
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat("MMM dd, yyyy hh:mm:ss")
        val d = SimpleDateFormat("dd-MM-yyyy hh:mm")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return datetime
    }
}

