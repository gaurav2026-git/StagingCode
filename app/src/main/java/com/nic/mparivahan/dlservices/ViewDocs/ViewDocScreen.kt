package com.nic.mparivahan.dlservices.ui.ViewDocs

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.webkit.*
import android.widget.TextView
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Sarathithreeservices.network.NetworkStatus
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityViewDocScreenBinding
import com.nic.mparivahan.dlservices.data.model.temp.InsertedDocBeanItem
import com.nic.mparivahan.dlservices.ui.dms.DlDocVM
import java.util.*

class ViewDocScreen : AppCompatActivity() {

    lateinit var mBinding: ActivityViewDocScreenBinding

    private lateinit var viewModel: DlDocVM
    lateinit var mApplicationNumber : String
    lateinit var stateCode : String
    private lateinit var dialog: ProgressDialog
    lateinit var langSession: LanguageKeySession
    lateinit var sarathiSession: SarthiSession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        mBinding = ActivityViewDocScreenBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        langSession = LanguageKeySession(this)
        LanguageChange.ViewDocScreen(this, mBinding)

        dialog = ProgressDialog(this)
        dialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                MultiServiceConstants.pls_wait
            )
        )

        if (intent != null) {
            try {

                mApplicationNumber = intent.getStringExtra(MultiServiceConstants.app_no) as String
                stateCode = intent.getStringExtra(MultiServiceConstants.stateCode) as String

            } catch (error: Exception) {
                Log.d("errors", error.localizedMessage)
            }
        }


        sarathiSession = SarthiSession(this@ViewDocScreen)
        mBinding.include3.serviceLabel.text = sarathiSession.getName()

        mBinding.include3.backIcon.setOnClickListener {
            finish()
        }

        viewModel = ViewModelProvider(this).get(DlDocVM::class.java)

        if(mApplicationNumber.isNullOrEmpty() || stateCode.isNullOrEmpty()){

        }else{
            if (NetworkStatus.networkAvailable(this)) {
                dialog.show()
                viewModel.getInsertedDocument(mApplicationNumber, stateCode)

            }else{
                pop_up_msg_close(
                    this, langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    )
                )

            }
        }


        viewModel.dlInsertedDocStatus.observe(this) {
            Log.d("dlInsertedDocStatus", it.toString())
            dialog.dismiss()
            try {
                mBinding.docList.layoutManager =
                        LinearLayoutManager(this@ViewDocScreen)
                mBinding.docList.adapter = null

                var doc_list = it.insertedDocBean as ArrayList<InsertedDocBeanItem>

                val adapter = DocsListAdapter(mList = doc_list, this, mApplicationNumber, stateCode)
                mBinding.docList.adapter = adapter

            } catch (e: Exception) {
                pop_up_msg_close(this@ViewDocScreen, MultiServiceConstants.went_wrong
                        )
            }
        }
    }

    fun pop_up_msg_close(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK, MultiServiceConstants.OK
        )

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }
        d.show()
    }
}