package com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Activity

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Adapter.SelectedWithdrawnAdapter
import com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal.AppliedServiceResultModal
import com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal.SelectedCovRequestModal
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.SelectedWithdrawnListBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.ServiceWithdrawnRepository
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.ServiceWithdrawnViewModal
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service.ServiceWithdrawn
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service.ServiceWithdrawnFactory
import com.nic.mparivahan.dlservices.utilities.Utility

class SelectedWithdrawnList : BaseActivity() {

    private lateinit var binding: SelectedWithdrawnListBinding
    private var applicantFullName: String = ""
    private var applicationNo: String = ""
    private var applicantDob: String = ""
    private lateinit var dialog: ProgressDialog
    private lateinit var mContext: Context
    lateinit var sarathiSession: SarthiSession
    lateinit var langSession: LanguageKeySession
    private lateinit var viewModal: ServiceWithdrawnViewModal
    private lateinit var service: ServiceWithdrawn
    private lateinit var adapter: SelectedWithdrawnAdapter
    private var listValue: ArrayList<AppliedServiceResultModal> = ArrayList()
    private var reasonArray: ArrayList<String> = ArrayList()
    private var confirmationArray: ArrayList<String> = ArrayList()
    private var selectedListOfServices: ArrayList<SelectedCovRequestModal> = ArrayList()
    private var totalArraySize: Int = 0
    private var selectedPos: ArrayList<Int> = ArrayList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = SelectedWithdrawnListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this)
        dialog = ProgressDialog(this)
        dialog.setMessage(
            langSession.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_GETTING_DETAILS,
                "Getting details..."
            )
        )
        dialog.setCanceledOnTouchOutside(false)
        dialog.setCancelable(false)
        getIntentData()
        initUI()
        LanguageChange.WithdrawnList(this, binding)

        getReasonDataFromServer()
        createReasonData()
        getAppliedListOfService()

        viewModal.reasonList.observe(this){
            try {
                if (it.statusDesc == MultiServiceConstants.success){
                    if (it.result!!.size>0){
                        reasonArray.add(0, MultiServiceConstants.Select)
                        for (i in it.result.indices){
                            val keyValue = it.result[i].key
                            //Log.e("Key", keyValue)
                            reasonArray.add(keyValue)
                        }
                    }
                    //Log.e("Reason", reasonArray.toString())
                    setAdapter()
                }
            }catch (e: java.lang.Exception){
                e.printStackTrace()
                setAdapter()
            }
        }

        viewModal.appliedServiceList.observe(this) {
            try {
                if (dialog.isShowing)
                    dialog.dismiss()

                if (it.statusCd == MultiServiceConstants.DZ) {
                    if (it.appliedServiceResultModal!!.size > 0) {
                        totalArraySize = it.appliedServiceResultModal.size
                        updateAdapterValue(it.appliedServiceResultModal)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (dialog.isShowing)
                    dialog.dismiss()
            }
        }

        viewModal.errorM.observe(this) {
            if (dialog.isShowing)
                dialog.dismiss()
        }

        viewModal.validateServiceResponse.observe(this) {
            try {
                if (dialog.isShowing)
                    dialog.dismiss()
                if (it.status_code == MultiServiceConstants.ZERO_ONE) {
                    if (it.result[0].message == MultiServiceConstants.true_flag) {
                        showConfirmationPopup()
                    } else {
                        Toast.makeText(this, it.result[0].errorMsg, Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this, getString(R.string.please_try_again), Toast.LENGTH_SHORT)
                        .show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (dialog.isShowing)
                    dialog.dismiss()
            }
        }

        viewModal.submitWithDrawnResponse.observe(this){
            try {
                if (dialog.isShowing)
                    dialog.dismiss()
                if (it.status_code == MultiServiceConstants.ZERO_ONE){
                    if (it.status_desc == MultiServiceConstants.success){
                        popupMsgExit(it.result[0].message)
                    }else {
                        Toast.makeText(this, it.result[0].errorMsg, Toast.LENGTH_SHORT).show()
                    }

                }else {
                    Toast.makeText(this, getString(R.string.please_try_again), Toast.LENGTH_SHORT).show()
                }
            }catch (e: java.lang.Exception){
                e.printStackTrace()
                if (dialog.isShowing)
                    dialog.dismiss()
            }
        }
    }

    private fun getReasonDataFromServer() {
        try {
            if (dialog.isShowing){
                dialog.dismiss()
            }
            dialog.show()
            viewModal.getReasonList()
        }catch (err: Exception){
            err.printStackTrace()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun showConfirmationPopup() {
        val d = Dialog(this)
        d.setContentView(R.layout.confirm_dialog_service_withdrawn)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val serviceWithDrawnMsgTv = d.findViewById(R.id.serviceWithDrawnMsgTv) as TextView
        serviceWithDrawnMsgTv.text = langSession.getPrefsData(LanguageConstants.SELECTED_FOLLOWING_SERVICE_WITHDRAWN, getString(R.string.service_withdrawn_msg))
        val proceedMsgTv = d.findViewById(R.id.proceedMsgTv) as TextView
        proceedMsgTv.text = langSession.getPrefsData(LanguageConstants.WANT_TO_PROCEED, getString(R.string.are_you_want_to_proceed))
        val serviceWithDrawnList = d.findViewById(R.id.serviceWithDrawnList) as LinearLayout
        val cancelBtn = d.findViewById(R.id.cancelBtn) as MyTextView
        cancelBtn.text = langSession.getPrefsData(LanguageConstants.BUTTON_CANCEL, getString(R.string.cancel))
        val proceedBtn = d.findViewById(R.id.proceedBtn) as MyTextView
        proceedBtn.text = langSession.getPrefsData(LanguageConstants.BUTTON_PROCEED, getString(R.string.proceed))
        for (i in selectedListOfServices.indices) {
            val linearLayout = LinearLayout(this@SelectedWithdrawnList)
            linearLayout.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            linearLayout.orientation = LinearLayout.VERTICAL
            val textView = TextView(this)
            textView.setPadding(16, 5, 16, 5)
            textView.gravity = Gravity.CENTER
            textView.setTextColor(getColor(R.color.black))
            textView.textSize = 16F
            if (selectedListOfServices[i].appliedCov != MultiServiceConstants.NA)
                textView.text =
                    (i+1).toString() + ". " + selectedListOfServices[i].appliedService + " " + selectedListOfServices[i].appliedCov
            else {
                textView.text =
                    (i+1).toString() + ". " + selectedListOfServices[i].appliedService
            }
            linearLayout.addView(textView)
            serviceWithDrawnList.addView(linearLayout)
        }
        cancelBtn.setOnClickListener {
            d.dismiss()
        }

        proceedBtn.setOnClickListener {
            d.dismiss()
            callSubmitApi()
        }
        d.show()
    }

    private fun callSubmitApi() {
        try {
            dialog.show()
            val gson = Gson()
            val jsonElements = gson.toJsonTree(selectedListOfServices)
            viewModal.submitWithDrawn(MultiServiceConstants.ServiceWithdrawn, applicationNo, jsonElements)
        }catch (e: java.lang.Exception){
            e.printStackTrace()
        }
    }

    private fun createReasonData() {
//        reasonArray.add("Select")
//        reasonArray.add("Applied Service by Mistake or Unknowingly")
//        reasonArray.add("Due to DL Test failed not willing to continue with service")
//        reasonArray.add("Self Decision")
//        reasonArray.add("Relavent Document not available")

        confirmationArray.add("Select")
        confirmationArray.add("Yes")
        confirmationArray.add("No")
    }

    private fun setAdapter() {
        adapter = SelectedWithdrawnAdapter(
            this@SelectedWithdrawnList,
            listValue,
            reasonArray,
            confirmationArray,
            this@SelectedWithdrawnList
        )
        binding.selectedWithdrawnRv.layoutManager = LinearLayoutManager(this)
        binding.selectedWithdrawnRv.adapter = adapter
    }

    private fun updateAdapterValue(appliedServiceResultModal: java.util.ArrayList<AppliedServiceResultModal>) {
        adapter.updateValue(appliedServiceResultModal)
    }

    private fun getAppliedListOfService() {
        try {
            if (dialog.isShowing)
                dialog.dismiss()
            dialog.show()
            viewModal.getAppliedListOfService(applicationNo)
        } catch (err: Exception) {
            err.printStackTrace()
            if (dialog.isShowing)
                dialog.dismiss()
        }
    }

    private fun getIntentData() {
        applicantFullName = intent.getStringExtra(MultiServiceConstants.applicantFullName)!!
        applicationNo = intent.getStringExtra(MultiServiceConstants.applNo)!!
        applicantDob = intent.getStringExtra(MultiServiceConstants.applicantDob)!!

        if (Utility.isNotNullEmpty(applicantFullName))
            binding.fullNameValue.text = applicantFullName

        if (Utility.isNotNullEmpty(applicationNo))
            binding.applNoValue.text = applicationNo

        if (Utility.isNotNullEmpty(applicantDob))
            binding.dobValue.text = applicantDob
    }

    private fun initUI() {
        mContext = this@SelectedWithdrawnList
        sarathiSession = SarthiSession(mContext)
        langSession = LanguageKeySession(mContext)
        service = ServiceWithdrawn.getInstance(mContext)

        binding.mHeader.serviceLabel.text = sarathiSession.getName()
        binding.mHeader.backIcon.setOnClickListener {
            finish()
        }


        viewModal = ViewModelProvider(
            this,
            ServiceWithdrawnFactory(ServiceWithdrawnRepository(service))
        )[ServiceWithdrawnViewModal::class.java]

        binding.submitBtn.setOnClickListener {
            if (selectedListOfServices.size == 0) {
                Toast.makeText(
                    this@SelectedWithdrawnList,
                    langSession.getPrefsData(LanguageConstants.SELECT_REASON_SERVICE_WITHDRAWN, MultiServiceConstants.pls_select_conf),
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                if (totalArraySize != selectedListOfServices.size) {
                    Toast.makeText(
                        this@SelectedWithdrawnList,
                        langSession.getPrefsData(LanguageConstants.SELECT_REASON_SERVICE_WITHDRAWN, MultiServiceConstants.pls_select_conf),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    val gson = Gson()
                    val jsonElements = gson.toJsonTree(selectedListOfServices)
                    dialog.show()
                    viewModal.validateSelectedWithdrawn(
                        MultiServiceConstants.ServiceWithdrawn,
                        applicationNo,
                        jsonElements
                    )
                }

            }
        }

        binding.cancelBtn.setOnClickListener {
            val intent = Intent(this, ApplicationDetails::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    fun selectedDataSetting(
        position: Int,
        confirmationValue: String,
        remarks: String,
        appliedService: String,
        appliedCovs: String,
        status: String
    ) {
        if (confirmationValue != MultiServiceConstants.Select && remarks != MultiServiceConstants.Select) {
            val data = SelectedCovRequestModal(
                confirmationValue,
                remarks,
                appliedService,
                appliedCovs,
                status
            )
            if (selectedPos.size > 0) {
                if (selectedPos.contains(position) && selectedListOfServices.size > 0) {
                    selectedListOfServices[position] = data
                } else {
                    selectedPos.add(position)
                    selectedListOfServices.add(data)
                }
            } else {
                selectedPos.add(position)
                selectedListOfServices.add(data)
            }
        }
    }

    private fun popupMsgExit(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.setCanceledOnTouchOutside(false)
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK, MultiServiceConstants.OK
        )

        ok_button.setOnClickListener {
            d.dismiss()

            val intent = Intent(this, ApplicationDetails::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }

        d.show()
    }
}