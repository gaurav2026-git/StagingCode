package com.nic.mparivahan.ClServicesMainScreens

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.CompoundButton
import android.widget.TextView
import com.nic.mparivahan.ClServices.View.ChangeNameCl
import com.nic.mparivahan.ClServices.View.ChangeOfAddressCl
import com.nic.mparivahan.ClServices.View.DuplicateCl
import com.nic.mparivahan.ClServices.View.RenewalCl
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Sos.SModle.MparSosContact
import com.nic.mparivahan.databinding.ActivityChangeOfAddressClBinding
import com.nic.mparivahan.databinding.ActivitySelectClServiceBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants

class SelectClService : AppCompatActivity() {

    lateinit var mBinding : ActivitySelectClServiceBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var session: LanguageKeySession
    lateinit var sarthiSession: SarthiSession

    lateinit var dlValue: String
    lateinit var dobValue: String
    lateinit var fatherName: String
    lateinit var clName: String
    lateinit var clPhoto: String

    lateinit var rtoCode: String
    lateinit var stateCode: String
    lateinit var stateName: String
    lateinit var rtoName: String

    var selectClService = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_select_cl_service)

        initFun()
        listner()

    }

    private fun listner() {
        mBinding.saveContinueToNext.setOnClickListener {
            if(selectClService.contains("552")){
                val intent = Intent(this, RenewalCl::class.java)
                intentVal(intent, "552")
            }else if(selectClService.contains("553")){
                val intent = Intent(this, ChangeOfAddressCl::class.java)
                intentVal(intent, "553")
            }else if(selectClService.contains("554")){
                val intent = Intent(this, DuplicateCl::class.java)
                intentVal(intent, "554")
            }else if(selectClService.contains("559")){
                val intent = Intent(this, ChangeNameCl::class.java)
                intentVal(intent, "559")
             }else{
                pop_up_msg("Please select minimum one service")
            }
        }

        mBinding.chkRenewalCl.setOnClickListener(View.OnClickListener { view ->
            if ((view as CompoundButton).isChecked) {
                selectClService.add("552")

                mBinding.chkCoaCl.isChecked = false
                mBinding.chkNameCl.isChecked = false
                mBinding.chkDuplicateCl.isChecked = false

                when {
                    selectClService.contains("553") -> {
                        selectClService.remove("553")
                    }
                    selectClService.contains("554") -> {
                        selectClService.remove("554")
                    }
                    selectClService.contains("559") -> {
                        selectClService.remove("559")
                    }
                }

            } else {
                selectClService.remove("552")
            }
        })

        mBinding.chkCoaCl.setOnClickListener(View.OnClickListener { view ->
            if ((view as CompoundButton).isChecked) {
                selectClService.add("553")

                mBinding.chkNameCl.isChecked = false
                mBinding.chkDuplicateCl.isChecked = false
                mBinding.chkRenewalCl.isChecked = false

                when {
                    selectClService.contains("552") -> {
                        selectClService.remove("552")
                    }
                    selectClService.contains("554") -> {
                        selectClService.remove("554")
                    }
                    selectClService.contains("559") -> {
                        selectClService.remove("559")
                    }
                }

            } else {
                selectClService.remove("553")
            }
        })

        mBinding.chkDuplicateCl.setOnClickListener(View.OnClickListener { view ->
            if ((view as CompoundButton).isChecked) {
                selectClService.add("554")

                mBinding.chkCoaCl.isChecked = false
                mBinding.chkNameCl.isChecked = false
                mBinding.chkRenewalCl.isChecked = false

                when {
                    selectClService.contains("553") -> {
                        selectClService.remove("553")
                    }
                    selectClService.contains("552") -> {
                        selectClService.remove("552")
                    }
                    selectClService.contains("559") -> {
                        selectClService.remove("559")
                    }
                }

            } else {
                selectClService.remove("554")
            }
        })

        mBinding.chkNameCl.setOnClickListener(View.OnClickListener { view ->
            if ((view as CompoundButton).isChecked) {
                selectClService.add("559")

                mBinding.chkCoaCl.isChecked = false
                mBinding.chkDuplicateCl.isChecked = false
                mBinding.chkRenewalCl.isChecked = false

                when {
                    selectClService.contains("553") -> {
                        selectClService.remove("553")
                    }
                    selectClService.contains("554") -> {
                        selectClService.remove("554")
                    }
                    selectClService.contains("552") -> {
                        selectClService.remove("552")
                    }
                }

            } else {
                selectClService.remove("559")
            }
        })

    }

    private fun initFun() {
        mBinding = ActivitySelectClServiceBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        mContext = this@SelectClService
        session = LanguageKeySession(mContext)
        sarthiSession = SarthiSession(mContext)

        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        try {
            dobValue = intent.getStringExtra("dobValue").toString()
            dlValue = intent.getStringExtra("dlValue").toString()
            fatherName = intent.getStringExtra("fatherName").toString()
            clName = intent.getStringExtra("clName").toString()
            clPhoto = intent.getStringExtra("clPhoto").toString()

            rtoCode = intent.getStringExtra("rtoCode").toString()
            rtoName = intent.getStringExtra("rtoName").toString()
            stateCode = intent.getStringExtra("stateCode").toString()
            stateName = intent.getStringExtra("stateName").toString()

            mBinding.tvClDetails.text = "CL No : $dlValue"

            mBinding.mHeader.serviceLabel.text = sarthiSession.getName()

            if (clPhoto.isNullOrEmpty()) {
                mBinding.mHeader.roundCardView.visibility = View.GONE
            } else {
                mBinding.mHeader.roundCardView.visibility = View.VISIBLE
                mBinding.mHeader.ivReportTrafficViolationIcon.setImageBitmap(Utility.decodeBase64Bitmap(clPhoto))
            }

        } catch (e: Exception) {

        }
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, "OK")

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun intentVal(
        intent: Intent,
        selectCode: String
    ) {
        try {
            intent.putExtra("dlValue", dlValue)
            intent.putExtra("dobValue", dobValue)
            intent.putExtra("fatherName", fatherName)
            intent.putExtra("clName", clName)
            intent.putExtra("clPhoto", clPhoto)
            intent.putExtra("stateCode", stateCode)
            intent.putExtra("rtoCode", rtoCode)
            intent.putExtra("rtoName", rtoName)
            intent.putExtra("selectCode", selectCode)
            intent.putExtra("stateName", stateName)
            startActivity(intent)

        } catch (e: Exception) {

        }
    }
}