package com.nic.mparivahan.VahanServices.TransferOfPermit

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ArrayAdapter
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.TransferOfPermit.Repository.PermitTransferRepo
import com.nic.mparivahan.VahanServices.TransferOfPermit.Service.PermitTransferFactory
import com.nic.mparivahan.VahanServices.TransferOfPermit.Service.PermitTransferService
import com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal.SurrenderPurposeDetailModal
import com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal.VtPermitModal
import com.nic.mparivahan.VahanServices.TransferOfPermit.ViewModal.PermitTransferViewModal
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.displayServiceName
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.databinding.ActivityTransferPermitDetailsBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import org.json.JSONObject

class TransferOfPermitDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTransferPermitDetailsBinding
    lateinit var languageKeySession: LanguageKeySession
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false
    var serviceSelection_HashMap: HashMap<String, String> = HashMap()
    lateinit var session: VahanSession
    lateinit var viewModal: PermitTransferViewModal
    lateinit var service: PermitTransferService
    lateinit var pDialog: ProgressDialog
    private var surrenderPurposeArray: ArrayList<SurrenderPurposeDetailModal> =
        java.util.ArrayList()
    private var surrenderDescString: ArrayList<String> = ArrayList()
    private var orderDate: String = ""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTransferPermitDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        languageKeySession = LanguageKeySession(this)
        session = VahanSession(this)
        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        serviceSelection_HashMap =
            (intent.getSerializableExtra("map") as HashMap<String, String>?)!!

        service = PermitTransferService.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            languageKeySession.getPrefsData(
                LanguageConstants.label_challan_please_wait, this.getString(
                    R.string.loading_msg
                )
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        initUI(rcdetails)

        viewModal.surrenderPurposeSuccessModal.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

                if (it.apiMessage!!.statusCode == 200) {
                    surrenderPurposeArray = it.data
                    if (surrenderPurposeArray.size > 0)
                        setUpSurrenderArray(surrenderPurposeArray)
                } else if (it.apiMessage.statusCode == 400 || it.apiMessage.statusCode == 404) {
                    if (it.apiMessage.developerMessage!!.isNotEmpty()) {
                        msgPopUp(
                            this@TransferOfPermitDetailActivity,
                            it.apiMessage.developerMessage
                        )
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (pDialog.isShowing)
                    pDialog.dismiss()
            }
        }

        viewModal.permitDetailsSuccessModal.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

                if (it.apiMessage!!.statusCode == 200) {
                    if (Utility.isNotNullEmpty(it.data.vtPermit.order_dt)) {
                        orderDate = it.data.vtPermit.order_dt!!
                    }
                    setData(it.data.vtPermit)
                } else if (it.apiMessage.statusCode == 400 || it.apiMessage.statusCode == 404) {
                    if (it.apiMessage.developerMessage!!.isNotEmpty()) {
                        msgPopUp(
                            this@TransferOfPermitDetailActivity,
                            it.apiMessage.developerMessage
                        )
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (pDialog.isShowing)
                    pDialog.dismiss()
            }
        }

        viewModal.error.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()

            msgPopUp(
                this@TransferOfPermitDetailActivity,
                "Please try after sometime."
            )
        }

        viewModal.saveDraftPermitSuccessModal.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()

            try {
                if (it.apiMessage!!.statusCode == 200) {
                    Log.e("Session Code", session.getCode())
                    val purCodeValue: String =
                        if (session.getCode().equals(VContant.TRANSFER_PERMIT_CODE, true)) {
                            VContant.PERMIT_TRANSFER_PURPOSE_CODE
                        } else if (session.getCode().equals(VContant.TRANSFER_OF_PERMIT_DEATH_CASE, true)) {
                            VContant.PERMIT_TRANSFER_DEATH_PURPOSE_CODE
                        } else {
                            "46"
                        }
                    val intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                    intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.TRANSFER_PERMIT_CODE)
                    intent.putExtra(VContant.TRANSFER_PERMIT_CODE, it.data)
                    intent.putExtra(VContant.APP_NO, it.data?.applNo)
                    intent.putExtra("state_code", rcdetails.state_cd)
                    intent.putExtra("rc_number", rc_number)
                    intent.putExtra(VContant.PURPOSE_CODE, purCodeValue)
                    intent.putExtra("off_code", off_code)
                    intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("RcDetails", rcdetails)
                    intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                    intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                    startActivity(intent)
                    finish()
                } else if (it.apiMessage.statusCode == 400 || it.apiMessage.statusCode == 404 || it.apiMessage.statusCode == 500) {
                    if (it.apiMessage.developerMessage.isNotEmpty()) {
                        msgPopUp(
                            this@TransferOfPermitDetailActivity,
                            it.apiMessage.developerMessage
                        )
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun setData(vtPermit: VtPermitModal) {
        if (vtPermit.vmPermitType.permitTypeDescr.isNotEmpty()) {
            binding.permitTypeValueTv.text = vtPermit.vmPermitType.permitTypeDescr
        } else {
            binding.permitTypeValueTv.text = ""
        }

        if (vtPermit.vmPermitCategory.permitCatgDescr.isNotEmpty()) {
            binding.permitCategoryValueTv.text = vtPermit.vmPermitCategory.permitCatgDescr
        } else {
            binding.permitCategoryValueTv.text = ""
        }

        if (vtPermit.vmServiceType.serviceDescription.isNotEmpty() && !vtPermit.vmServiceType.serviceDescription.equals(
                "Select Services Type",
                true
            )
        ) {
            binding.serviceTypeLl.visibility = View.VISIBLE
            binding.serviceTypeValueTv.text = vtPermit.vmServiceType.serviceDescription
        } else {
            binding.serviceTypeLl.visibility = View.GONE
        }

        if (serviceSelection_HashMap.containsKey(VContant.TRANSFER_OF_PERMIT_DEATH_CASE)) {
            binding.relationshipTv.visibility = View.VISIBLE
            binding.relationShipEt.visibility = View.VISIBLE
        }

        if (vtPermit.vmPermitType.permitTypeDescr.isNotEmpty())
            binding.permitTypeValueTv.text = vtPermit.vmPermitType.permitTypeDescr

        if (vtPermit.pmtNo.isNotEmpty())
            binding.permitNoValueTv.text = vtPermit.pmtNo
    }

    private fun setUpSurrenderArray(surrenderPurposeArray: java.util.ArrayList<SurrenderPurposeDetailModal>) {
        for (i in surrenderPurposeArray.indices) {
            if (serviceSelection_HashMap.containsKey(VContant.TRANSFER_OF_PERMIT)) {
                if (surrenderPurposeArray[i].purCd.toString()
                        .equals(VContant.PERMIT_TRANSFER_PURPOSE_CODE, true)
                ) {
                    val desc = surrenderPurposeArray[i].descr
                    surrenderDescString.add(desc!!)
                    break
                }
            } else if (serviceSelection_HashMap.containsKey(VContant.TRANSFER_OF_PERMIT_DEATH_CASE)) {
                if (surrenderPurposeArray[i].purCd.toString()
                        .equals(VContant.PERMIT_TRANSFER_DEATH_PURPOSE_CODE, true)
                ) {
                    val desc = surrenderPurposeArray[i].descr
                    surrenderDescString.add(desc!!)
                    break
                }
            } else {
                if (surrenderPurposeArray[i].purCd.toString().equals(
                        VContant.PERMIT_TRANSFER_PURPOSE_CODE,
                        true
                    ) || surrenderPurposeArray[i].purCd.toString()
                        .equals(VContant.PERMIT_TRANSFER_DEATH_PURPOSE_CODE, true)
                ) {
                    continue
                }
                val desc = surrenderPurposeArray[i].descr
                surrenderDescString.add(desc!!)
            }

        }

        if (surrenderDescString.size > 0) {
            if (serviceSelection_HashMap.containsKey(VContant.TRANSFER_OF_PERMIT_SURRENDER)) {
                surrenderDescString.add(0, "Select Purpose")
            }

            val adapter = ArrayAdapter<Any?>(
                this,
                android.R.layout.simple_spinner_item, surrenderDescString as List<Any?>
            )
            adapter.setDropDownViewResource(
                android.R.layout
                    .simple_spinner_dropdown_item
            )
            binding.surrenderPurSpn.adapter = adapter
        }
    }

    private fun initUI(rcdetails: NrvDetails) {
        val service_name = displayServiceName(this, session)
        binding.topHolder.vahanServiceLable.text = service_name

        viewModal = ViewModelProvider(
            this, PermitTransferFactory(
                PermitTransferRepo(service)
            )
        )[PermitTransferViewModal::class.java]


        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        if (rcdetails !== null) {
            getSurrenderPurposeList(rcdetails.state_cd)
            getPermitDetails(rcdetails.rc_regn_no!!)
            if (Utility.isNotNullEmpty(rcdetails.offName)) {
                binding.allotmentOfficeValueTv.text = rcdetails.offName
            } else {
                binding.allomentOfficeLl.visibility = View.GONE
            }
        }

        binding.idNextService.setOnClickListener {
            if (binding.remarkEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.VAHAN_REMARK, this.getString(
                            R.string.vahan_remark
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.relationShipEt.visibility == View.VISIBLE && binding.relationShipEt.text.toString()
                    .isEmpty()
            ) {
                Toast.makeText(this, getString(R.string.enter_relation_name), Toast.LENGTH_SHORT)
                    .show()
            } else {
                callSaveToDraftApi()
            }
        }

        binding.reset.setOnClickListener {
            onBackPressed()
        }


    }

    private fun callSaveToDraftApi() {
        try {
            val purCodeValue: String =
                if (session.getCode().equals(VContant.TRANSFER_PERMIT_CODE, true)) {
                    VContant.PERMIT_TRANSFER_PURPOSE_CODE
                } else if (session.getCode().equals(VContant.TRANSFER_OF_PERMIT_DEATH_CASE, true)) {
                    VContant.PERMIT_TRANSFER_DEATH_PURPOSE_CODE
                } else {
                    "46"
                }
            var orderDateValue = ""
            if (Utility.isNotNullEmpty(orderDate)) {
                orderDateValue = orderDate
            } else {
                orderDateValue = Contstant.getCurrenTime()
            }
            val json = JSONObject()
            json.put("rcptNo", "")
            json.put("orderDt", "")
            json.put("applNo", "")
            json.put("opDt", "")
            json.put("orderBy", orderDateValue)
            json.put("orderNo", "")
            json.put("excemptedFlag", "")
            json.put("newRegnNo", "")
            json.put("userCd", rcdetails.rc_mobile_no)
            json.put("stateCd", rcdetails.state_cd)
            json.put("toBeSurrPurCd", "26")
            json.put("relationWithPmtHolder", binding.relationShipEt.text.toString())
            json.put("regnNo", rc_number)
            json.put("remarks", binding.remarkEt.text.toString())
            json.put("pmtNo", binding.permitNoValueTv.text.toString())
            json.put("purCd", "41")
            json.put("offCd", off_code)
            json.put("transPurCd", purCodeValue)

            pDialog.show()
            viewModal.saveApplicationInDraft(json)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun getPermitDetails(rcNo: String) {
        try {
            pDialog.show()
            viewModal.getPermitDetails(rcNo)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun getSurrenderPurposeList(stateCd: String?) {
        try {
            if (stateCd != null) {
                pDialog.show()
                viewModal.getSurrenderPurposeList(stateCd)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onBackPressed() {
        //super.onBackPressed()
        VUtility.exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }

    fun msgPopUp(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val tv_title: TextView = d.findViewById(R.id.tv_title)
        txt_dialog.text = message

        val langSession = LanguageKeySession(context)
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))


        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }
}