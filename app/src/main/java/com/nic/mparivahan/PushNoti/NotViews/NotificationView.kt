package com.nic.mparivahan.PushNoti.NotViews

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.PushNoti.*
import com.nic.mparivahan.PushNoti.Pojo.Notification
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import java.lang.Exception
import java.util.*

class NotificationView : AppCompatActivity(), DltNotInterface {

    lateinit var context: Context
    lateinit var rv_vahan_trans: RecyclerView

    lateinit var mNotVM: NotVM
    lateinit var mNotInterface : NotInterface

    lateinit var mListVal: ArrayList<Notification>
    lateinit var mSession: UserSessionManager
    lateinit var mvvm_back: ImageView
    var AdapterPos: Int = 0
    lateinit var mNotadapter : NotAdapter
    lateinit var no_noti_linear : LinearLayout
    lateinit var pDialog: ProgressDialog
    lateinit var session: LanguageKeySession
    lateinit var notificationTitle: TextView
    lateinit var noNotificationTv: TextView
    lateinit var notifyTv : TextView
    lateinit var service_label : TextView



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notification_view)

        context = this@NotificationView
        mSession = UserSessionManager(this)
        mNotInterface = NotInterface.getInstance(context)

        rv_vahan_trans = findViewById(R.id.rec_not)
        mvvm_back = findViewById(R.id.mvvm_Back)
        no_noti_linear = findViewById(R.id.no_noti_linear)
        notificationTitle = findViewById(R.id.notificationTitle)
        noNotificationTv = findViewById(R.id.noNotificationTv)
        service_label = findViewById(R.id.service_label)

        notifyTv = findViewById(R.id.notifyTv)
        session = LanguageKeySession(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(session.getPrefsData(LanguageConstants.label_challan_please_wait, "Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        service_label.text = session.getPrefsData(LanguageConstants.LABEL_NOTIFICATIONS, "Notifications")
        noNotificationTv.text = session.getPrefsData(LanguageConstants.LABEL_NO_NOTIFICATION, "No Notification")
        notifyTv.text = session.getPrefsData(LanguageConstants.LABEL_NOTIFY_USER, "We'll notify you when something arrives.")

        mvvm_back.setOnClickListener {
            finish()
        }


        mNotVM = ViewModelProvider(
            this,
            NotFactory(NotRepo(mNotInterface))
        ).get(NotVM::class.java)

        pDialog.show()
        mNotVM.notiVM(mSession.getID().toLong())

        mNotVM.mNotificationResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode == "AL001") {
                    no_noti_linear.visibility = View.GONE

                    rv_vahan_trans.visibility = View.VISIBLE
                    rv_vahan_trans.layoutManager =
                        LinearLayoutManager(this)
                    rv_vahan_trans.adapter = null

                    mListVal = it.notifications

                    mNotadapter = NotAdapter(mList = mListVal, context, this)
                    rv_vahan_trans.adapter = mNotadapter
                } else {

                    rv_vahan_trans.adapter = null
                    // pop_up_msg(this, it.statusDesc)
                    no_noti_linear.visibility = View.VISIBLE

                }

            } catch (e: Exception) {
                no_noti_linear.visibility = View.VISIBLE

            }

        }


        mNotVM.dltNotResponse.observe(this) {
            try {
                pDialog.dismiss()

                if (it.statusCode == "AL001") {
                    mNotadapter.removeItem(AdapterPos)
                    //  pop_up_dlt(this, "Notification Record deleted successfully.")

                    //   mNotadapter.adapterSize

                    if (mNotadapter.itemCount > 0) {
                        no_noti_linear.visibility = View.GONE

                    } else {
                        no_noti_linear.visibility = View.VISIBLE

                    }
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

    }

    fun pop_up_msg(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message
        val parivahan = d.findViewById(R.id.tv_title) as TextView
        parivahan.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK,"OK")

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }
        d.show()
    }

    fun pop_up_dlt(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    override fun onDltNotification(RecordId: Long, position: Int) {
        this.AdapterPos = position
        mNotVM.dltNotVM(RecordId!!)
    }

}