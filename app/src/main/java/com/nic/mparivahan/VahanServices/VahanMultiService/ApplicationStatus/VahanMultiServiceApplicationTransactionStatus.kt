package com.nic.mparivahan.VahanServices.VahanMultiService.ApplicationStatus

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanApplicationStatusDeatils
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Tax.PayTaxActivity
import com.nic.mparivahan.VahanServices.SingletonInstance.InstanceObj
import com.nic.mparivahan.VahanServices.SlotAppointmentBookingActivity
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanPendingTransactionPayment
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanPendingTransactionPaymentRe
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.OwnerConvertRcDetails
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.UPLOADDOC
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.isAvaliable
import com.nic.mparivahan.VahanServices.VahanModel.ApplStatusTransListModel
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.OwnerDetailPuccPermit
import com.nic.mparivahan.VahanServices.VahanModel.RequireDataForBePaymet
import com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel.MultiServiceBeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel.MultiServiceDto
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiSelectionViewModel
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServicRepository
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiService
import com.nic.mparivahan.VahanServices.VahanMultiService.Payment.VahanMultiServicePayment
import com.nic.mparivahan.VahanServices.VahanMultiService.VahanModelFactory
import com.nic.mparivahan.VahanServices.VahanMultiService.VahanMultiDmsAPI
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationRepository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository
import com.nic.mparivahan.VahanServices.VahanService.ApplicationService
import com.nic.mparivahan.VahanServices.VahanService.ApplicationServiceOtp
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanService.VahanServiceConnection
import com.nic.mparivahan.VahanServices.VahanView.VahanDmsAPI
import com.nic.mparivahan.VahanServices.VahanView.VahanGenerateOTPScreenV1
import com.nic.mparivahan.VahanServices.VahanView.VahanProcessWithAdharV1
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewM
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewMFactory
import com.nic.mparivahan.databinding.LayoutAplicationTransactionStatusBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import org.json.JSONArray
import org.json.JSONObject
import java.lang.reflect.Type

class VahanMultiServiceApplicationTransactionStatus : AppCompatActivity() {
    private val mContext: Context = VahanApplicationTransactionStatus@ this
    private lateinit var binding: LayoutAplicationTransactionStatusBinding
    private var applNo: String = ""
    private var ownerName: String = ""
    private var stateCd: String = ""
    private var registratioNo: String = ""
    private var paymentUrl: String = ""
    lateinit var nrvDetails: NrvDetails
    var p_code: String = "0"
    private var transList = ArrayList<ApplStatusTransListModel>()
    private lateinit var otpRetrofitService: ApplicationServiceOtp
    private var stateList: HashMap<String, String> = HashMap()
    var facelesstransaction: Boolean = false
    var appointmentpending: Boolean = false
    lateinit var pDialog: ProgressDialog
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    var reqBeforPayment: RequireDataForBePaymet? = null
    var pur_code: String = "0"
    var purCodeForTo: String = "0"
    lateinit var viewModel1: VahanViewM
    lateinit var retrofitService1: VahanServiceConnection
    var isdocuploadpending: Boolean = false
    var isrtorejection: Boolean = false
    lateinit var slotService: VahanProService
    lateinit var slotViewModel: VahanProViewModle
    var current_status: String = " "
    var authStatus: String = "M"
    lateinit var status: String
    lateinit var total_amount: String
    var slotFlag: Boolean = false
    var paymentFlag: Boolean = false
    var isAppPending: Boolean = false
    var appointmentRequired: Boolean = true
    lateinit var off_code: String
    private lateinit var viewModelPayment: ApplViewModel
    private lateinit var paymentService: ApplicationService
    lateinit var paymentRequest: BeforePaymentRequest
    var mutipaymentRequest: MultiServiceBeforePaymentRequest? = null
    lateinit var viewModelMulti: MultiSelectionViewModel
    lateinit var multiService: MultiService
    var multiServiceList: ArrayList<String>? = ArrayList<String>()
    var chassino: String = " "
    private var launcher: ActivityResultLauncher<Intent>? = null
    var methorName: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_aplication_transaction_status)
        binding = LayoutAplicationTransactionStatusBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        slotService = VahanProService.getInstance(this)
        otpRetrofitService = ApplicationServiceOtp.getInstance(this)
        paymentService = ApplicationService.getInstance(this)
        slotViewModel =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(slotService))
            )[VahanProViewModle::class.java]
        viewModelPayment = ViewModelProvider(
            this,
            VahanApplViewFactory(ApplicationRepository(paymentService))
        )[ApplViewModel::class.java]
        multiService = MultiService.getInstance(this)
        viewModelMulti =
            ViewModelProvider(
                this,
                VahanModelFactory(MultiServicRepository(multiService))
            )[MultiSelectionViewModel::class.java]
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        retrofitService = VahanProService.getInstance(this)
        retrofitService1 = VahanServiceConnection.getInstance(this)
        viewModel1 =
            ViewModelProvider(
                this,
                VahanViewMFactory(VahanRepository(retrofitService1))
            )[VahanViewM::class.java]
        viewModel =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(retrofitService))
            )[VahanProViewModle::class.java]
        vahanApplicationStatusDeatils(this, binding)

        if (intent != null) {
            applNo = intent.getStringExtra("applicationNo")!!
            ownerName = intent.getStringExtra("ownerName")!!
            stateCd = intent.getStringExtra("stateCd")!!
            registratioNo = intent.getStringExtra("regNo")!!

            val type: Type = object : TypeToken<ArrayList<ApplStatusTransListModel>>() {}.type
            transList = Gson().fromJson(
                intent.getStringExtra("transList"),
                type
            ) as ArrayList<ApplStatusTransListModel>
            val currentl = transList[0].currentlist[0].chassisNo
            chassino = currentl!!.substring(currentl.length!!.minus(5), currentl.length)
        }

        createStateList()
        initUI()

        launcher = registerForActivityResult<Intent, ActivityResult>(
            ActivityResultContracts.StartActivityForResult()
        )
        { result: ActivityResult ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data
                methorName = data!!.getStringExtra(VContant.M_VALUE).toString()
                pDialog.show()
                var ownerRcPurCode = pur_code
                if (!purCodeForTo.equals("0", true)) {
                    ownerRcPurCode = purCodeForTo
                }
                Log.d("Result Purpose Code", ownerRcPurCode)
                viewModel.getRcDetailsApplStatus(this, registratioNo, stateCd, chassino, ownerRcPurCode)
            }
        }
        viewModelPayment.pendingTransTaxBreakUpSuccessModel.observe(this) {
            try {
                val jsonObj = JSONObject()
                jsonObj.put("renderChckBtn", it.renderChckBtn)
                jsonObj.put("renderFeeTable", it.renderFeeTable)
                jsonObj.put("renderTaxTable", it.renderTaxTable)
                jsonObj.put("state_cd", it.tax_pay_dobj[0].state_cd)

                val taxPayObj = JSONObject()
                taxPayObj.put("applNo", it.tax_pay_dobj[0].applNo)
                taxPayObj.put("finalTaxAmount", it.tax_pay_dobj[0].finalTaxAmount)
                taxPayObj.put("no_adv_units", it.tax_pay_dobj[0].no_adv_units)
                taxPayObj.put("off_cd", it.tax_pay_dobj[0].off_cd)
                taxPayObj.put("pur_cd", it.tax_pay_dobj[0].pur_cd)
                taxPayObj.put("regnNo", it.tax_pay_dobj[0].regnNo)
                taxPayObj.put("state_cd", it.tax_pay_dobj[0].state_cd)
                taxPayObj.put("taxPurcdDesc", it.tax_pay_dobj[0].taxPurcdDesc)
                taxPayObj.put("totalAmount", it.tax_pay_dobj[0].totalAmount)
                taxPayObj.put("totalPaybaleInterest", it.tax_pay_dobj[0].totalPaybaleInterest)
                taxPayObj.put("totalPaybalePenalty", it.tax_pay_dobj[0].totalPaybalePenalty)
                taxPayObj.put("totalPaybaleTax", it.tax_pay_dobj[0].totalPaybaleTax)
                taxPayObj.put("totalPaybaleTax1", it.tax_pay_dobj[0].totalPaybaleTax1)
                taxPayObj.put("totalPaybaleTax2", it.tax_pay_dobj[0].totalPaybaleTax2)
                taxPayObj.put("totalAmount", it.tax_pay_dobj[0].totalAmount)

                val taxPayArray = JSONArray()
                taxPayArray.put(taxPayObj)
                jsonObj.put("tax_pay_dobj", taxPayArray)

                //viewModelPayment.verifyPendingTransFromBank(this, jsonObj)
                viewModelPayment.verifyPendingTransFromBankNew(this, jsonObj)
            } catch (e: Exception) {

                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                showErrorMsg("Unable to proceed further, Please try after sometime")
                e.printStackTrace()
            }
        }

        viewModelPayment.pendingTransTaxBreakUpError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            if (!it.equals("Error")) {
                showErrorMsg(it)
            } else {
                showErrorMsg("Unable to proceed further, Please try after sometime")
            }

        }

        binding.idStatusDocumentDownload.setOnClickListener {
            binding.idStatusDocumentDownload.visibility = View.GONE
            val d = Dialog(mContext, android.R.style.Theme_Black_NoTitleBar_Fullscreen)
            d.setContentView(R.layout.layout_download_documents)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            val img_dialog_cancel: ImageView = d.findViewById(R.id.id_statusDocumentCancel)
            img_dialog_cancel.setOnClickListener {
                d.dismiss()
                binding.idStatusDocumentDownload.visibility = View.VISIBLE
            }
            d.show()
        }

        binding.uploadButton.setOnClickListener {
            try {
                if (isAppPending || current_status.contains("ONLINE TRANSACTION FAIL")) {
                    showErrorMsg("Fee payment is pending, Kindly complete fee payment")
                } else {
                    passAuth(authStatus, pur_code, VContant.UPLOADDOC)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


        binding.slotButton.setOnClickListener {
            try {
                if (!isdocuploadpending) {
                    passAuth(authStatus, pur_code, VContant.BOOKSLOT)
                } else {
                    showErrorMsg("Document upload is pending, Kindly complete document upload")
                }


            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        // for fee payment -- >
        binding.feePayment.setOnClickListener {

            try {
                passAuth(authStatus, pur_code, VContant.PAYMENT)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModelMulti.multiBeforePaymentError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            pDialog.dismiss()

            if (it.equals("Error")) {
                validate(
                    this,
                    getString(R.string.service_unavable_please_try)
                )

            } else if (it.contains("re-verify")) {
                redirectToCheckPending(it, this)
            } else {
                validate2(
                    this,
                    it.toString()
                )
            }
        }


        viewModelMulti.multiBeforePayment.observe(this) {
            pDialog.dismiss()
            if (it.apiMessage.statusCode == 200) {
                try {
                    val int_payment = Intent(this, VahanMultiServicePayment::class.java)
                    int_payment.putExtra(
                        VContant.NEXGEN_INTENT_CODE,
                        intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                    )
                    if (authStatus.equals("Mobile")) {
                        int_payment.putExtra(VContant.NEXGEN_isFACELESS, false)
                    } else {
                        int_payment.putExtra(VContant.NEXGEN_isFACELESS, true)
                    }
                    int_payment.putExtra("state_code", stateCd)
                    int_payment.putExtra("rc_number", registratioNo)
                    int_payment.putExtra("purpose_code", VContant.MULTISERVICE_PURPOSE_CODE)
                    int_payment.putExtra("URL", it.data.pgiUrl)
                    int_payment.putExtra(VContant.FINAL_SUBMIT, mutipaymentRequest)
                    int_payment.putExtra("RC", registratioNo)
                    int_payment.putExtra("RcDetails", nrvDetails)
                    int_payment.putExtra(VContant.NEXGEN_addahar_name, " ")
                    int_payment.putExtra(VContant.NEXGEN_addahar_address, " ")
                    int_payment.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, multiServiceList)
                    int_payment.putExtra("PaymentType", it.data.transType)
                    val finalEncData = when {
                        !it.data.encData.isNullOrEmpty() -> it.data.encData
                        !it.data.encryptedData.isNullOrEmpty() -> it.data.encryptedData
                        else -> ""
                    }
                    int_payment.putExtra("EncData", finalEncData)
                    startActivity(int_payment)
                    finish()
                } catch (e: Exception) {
                    e.printStackTrace()
                }

            }

        }


        viewModel.PaymentBeforeLiveDataError.observe(this) {

            pDialog.dismiss()

            if (it.equals("Error")) {
                validate(
                    this,
                    getString(R.string.service_unavable_please_try)
                )

            } else if (it.contains("re-verify")) {
                redirectToCheckPending(it, this)
            } else {
                validate2(
                    this,
                    it.toString()
                )
            }
        }

        /*
        New Check TO Bank Response
         */

        viewModelPayment.verifyBankTransactionSuccessModelNew.observe(this) {
            paymentUrl = it.data.pgiUrl
            val p_code: String = if (pur_code.contains(".0")) {
                pur_code.substring(0, pur_code.length - 2).trim()
            } else {
                pur_code.trim()
            }
            paymentFlag = true
            val int_payment = Intent(this, VahanPendingTransactionPaymentRe::class.java)
            int_payment.putExtra("App_no", applNo)
            int_payment.putExtra("rc_number", registratioNo)
            int_payment.putExtra("purpose_code", pur_code)
            int_payment.putExtra("URL", it.data.pgiUrl)
            int_payment.putExtra("RC", registratioNo)
            int_payment.putExtra("PaymentType", it.data.transType)
            val finalEncData = when {
                !it.data.encData.isNullOrEmpty() -> it.data.encData
                !it.data.encryptedData.isNullOrEmpty() -> it.data.encryptedData
                else -> ""
            }
            int_payment.putExtra("EncData", finalEncData)
            startActivity(int_payment)
            finish()
            //slotViewModel.getRcDetails(this, registratioNo, stateCd, p_code, chassino)
        }

        viewModelPayment.verifyBankTransactionSuccessModel.observe(this) {
            paymentUrl = it.returnUrl
            val p_code: String = if (pur_code.contains(".0")) {
                pur_code.substring(0, pur_code.length - 2).trim()
            } else {
                pur_code.trim()
            }
            paymentFlag = true
            slotViewModel.getRcDetails(this, registratioNo, stateCd, p_code, chassino)
        }

        slotViewModel.rcListError1.observe(this)
        {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
        }
        viewModelPayment.verifyBankTransactionErrorModel.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            if (!it.equals("Error")) {
                showErrorMsg(it)
            } else {
                showErrorMsg("Not able to verify payment from bank. Please try again later")
            }
        }
        viewModel.getBeforeLiveData.observe(this) {
            // pDialog.dismiss()
            if (it != null) {
                reqBeforPayment = it
                if (pur_code.contains(".0")) {
                    p_code = pur_code.substring(0, pur_code.length - 2).trim()
                } else {
                    p_code = pur_code.trim()
                }

                if (!paymentFlag) {
                    if (slotFlag) {
                        val paymentRequest: BeforePaymentRequest = BeforePaymentRequest(
                            null,
                            null,
                            "",
                            applNo,
                            null,
                            0,
                            null,
                            " ",
                            " ",
                            null,
                            null,
                            0,
                            " ",
                            0,
                            " ",
                            " ",
                            null,
                            it.off_cd.toString(),
                            " ",
                            " ",
                            " ",
                            p_code,
                            reqBeforPayment?.rcpt_dt.toString(),
                            reqBeforPayment?.return_rcpt_no.toString(),
                            reqBeforPayment?.rcpt_amt!!.toDouble(),
                            0,
                            it.regn_no,
                            reqBeforPayment?.state_cd.toString(),
                            " ",
                            " ",
                            " ",
                            nrvDetails.rc_vh_class_cd?.toInt(),
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null, null
                        )
                        /*try {
                            doFinalSumbit(paymentRequest)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }*/
                        checkPaymentStatus(applNo)
                    } else {
                        val multiService: MultiServiceDto = MultiServiceDto(
                            null,
                            VContant.convertStringListToInteger(multiServiceList),
                            registratioNo,
                            stateCd,
                            0
                        )
                        if (authStatus.equals("Mobile", true)) {
                            mutipaymentRequest = MultiServiceBeforePaymentRequest(
                                " ",
                                "M",
                                applNo,
                                true,
                                null,
                                " ",
                                22,
                                null,
                                null,
                                "",
                                "",
                                false,
                                null,
                                null,
                                0,
                                "",
                                1,
                                "",
                                false,
                                "",
                                multiService,
                                false,
                                off_code.toInt(),
                                Contstant.getCurrenTime(),
                                "",
                                "",
                                VContant.convertStringListToInteger(multiServiceList),
                                VContant.MULTISERVICE_PURPOSE_CODE.toInt(),
                                reqBeforPayment?.rcpt_dt.toString(),
                                reqBeforPayment?.return_rcpt_no.toString(),
                                reqBeforPayment?.rcpt_amt!!,
                                0,
                                registratioNo,
                                0,
                                stateCd,
                                "",
                                "",
                                "L",
                                null,
                                1
                            )
                        } else {
                            mutipaymentRequest = MultiServiceBeforePaymentRequest(
                                " ",
                                "A",
                                applNo,
                                true,
                                null,
                                " ",
                                22,
                                null,
                                null,
                                "",
                                "",
                                false,
                                null,
                                null,
                                0,
                                "",
                                1,
                                "",
                                false,
                                "",
                                multiService,
                                false,
                                off_code.toInt(),
                                Contstant.getCurrenTime(),
                                "",
                                "",
                                VContant.convertStringListToInteger(multiServiceList),
                                VContant.MULTISERVICE_PURPOSE_CODE.toInt(),
                                reqBeforPayment?.rcpt_dt.toString(),
                                reqBeforPayment?.return_rcpt_no.toString(),
                                reqBeforPayment?.rcpt_amt!!,
                                0,
                                registratioNo,
                                0,
                                stateCd,
                                "",
                                "",
                                "L",
                                null,
                                1
                            )
                        }
                        val intent = Intent(this, VahanMultiDmsAPI::class.java)
                        intent.putExtra("state_code", nrvDetails.state_cd)
                        intent.putExtra("App_no", applNo)
                        intent.putExtra("rc_number", registratioNo)
                        intent.putExtra("purpose_code", p_code.toString())
                        intent.putExtra("off_code", nrvDetails.rc_off_cd)
                        intent.putExtra(VContant.FINAL_SUBMIT, mutipaymentRequest)

                        if (authStatus.equals("Mobile")) {
                            intent.putExtra(VContant.NEXGEN_isFACELESS, false)
                        } else {
                            intent.putExtra(VContant.NEXGEN_isFACELESS, true)
                        }
                        intent.putExtra("RC", registratioNo)
                        intent.putExtra("RcDetails", nrvDetails)
                        intent.putExtra("vahlogReptDate", reqBeforPayment?.rcpt_dt.toString())
                        intent.putExtra("vahlogFeeAmt", reqBeforPayment!!.rcpt_amt.toDouble())
                        intent.putExtra("vahlogReptNo", reqBeforPayment!!.return_rcpt_no)
                        intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
                        intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
                        intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, multiServiceList)
                        startActivity(intent)
                        finish()
                    }
                } else {
                    try {
                        val paymentRequest = BeforePaymentRequest(
                            null,
                            null,
                            "",
                            applNo,
                            null,
                            0,
                            null,
                            " ",
                            " ",
                            null,
                            null,
                            0,
                            " ",
                            0,
                            " ",
                            " ",
                            null,
                            it.off_cd.toString(),
                            " ",
                            " ",
                            " ",
                            pur_code,
                            "",
                            "",
                            0.0,
                            0,
                            it.regn_no,
                            stateCd,
                            " ",
                            " ",
                            " ",
                            nrvDetails.rc_vh_class_cd?.toInt(),
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null, null
                        )

                        val int_payment = Intent(this, VahanPendingTransactionPayment::class.java)
                        int_payment.putExtra(VContant.NEXGEN_INTENT_CODE, "")
                        int_payment.putExtra(VContant.NEXGEN_isFACELESS, false)
                        int_payment.putExtra("App_no", applNo)
                        int_payment.putExtra("state_code", it.state_cd)
                        int_payment.putExtra("rc_number", it.regn_no)
                        int_payment.putExtra("purpose_code", p_code)
                        int_payment.putExtra("URL", paymentUrl)
                        int_payment.putExtra(VContant.FINAL_SUBMIT, paymentRequest)
                        int_payment.putExtra("RC", it.regn_no)
                        int_payment.putExtra("RcDetails", nrvDetails)
                        int_payment.putExtra(VContant.NEXGEN_addahar_name, "")
                        int_payment.putExtra(VContant.NEXGEN_addahar_address, "")
                        startActivity(int_payment)
                        finish()

                    } catch (e: Exception) {
                        e.printStackTrace()
                        if (pDialog.isShowing) {
                            pDialog.dismiss()
                        }
                        showErrorMsg(getString(R.string.service_unavable_please_try))
                    }
                }

            }
        }

        viewModel.getBeforeLiveDataError.observe(this) {
            pDialog.dismiss()

        }

        //for beforePayment  -- >
        viewModel.getBeforeLiveData1.observe(this) {
            pDialog.dismiss()
            if (it != null) {
                try {
                    reqBeforPayment = it
                    total_amount = it.rcpt_amt.toString()
                    paymentRequest = BeforePaymentRequest(
                        null,
                        null,
                        "",
                        applNo,
                        null,
                        0,
                        null,
                        " ",
                        " ",
                        null,
                        null,
                        0,
                        " ",
                        0,
                        " ",
                        " ",
                        null,
                        it.off_cd.toString(),
                        " ",
                        " ",
                        " ",
                        p_code,
                        reqBeforPayment?.rcpt_dt.toString(),
                        reqBeforPayment?.return_rcpt_no.toString(),
                        reqBeforPayment?.rcpt_amt!!.toDouble(),
                        0,
                        it.regn_no,
                        reqBeforPayment?.state_cd.toString(),
                        " ",
                        " ",
                        " ",
                        nrvDetails.rc_vh_class_cd?.toInt(),
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null, null, null
                    )
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

        }

        viewModel.getBeforeLiveData1Error.observe(this) {
            pDialog.dismiss()
        }
        //for Application Status--
        viewModel.rclist2.observe(this) {
            try {
                if (!it.regn_no.isNullOrEmpty()) {

                    val ownerdetails: OwnerDetailPuccPermit = it
                    val ownerdetailsCopy = ownerdetails.copy(chasi_no = chassino)
                    nrvDetails = OwnerConvertRcDetails(ownerdetailsCopy)
                    if (!DashUtils.is_Null(nrvDetails.rc_off_cd.toString())) {
                        off_code = nrvDetails.rc_off_cd.toString()
                    }
                    viewModel.getfeesdetails(
                        this,
                        registratioNo,
                        stateCd.trim(),
                        pur_code.toString().trim()
                    )
                    Log.e("MethorName", methorName)
                    if (methorName.equals(VContant.PAYMENT, true)) {
                        p_code = pur_code
                        payment()
                    }
                    if (methorName.equals(VContant.UPLOADDOC, true)) {
                        uploadDoc()
                    }
                    if (methorName.equals(VContant.BOOKSLOT, true)) {
                        bookSlot()
                    }
                } else {
                    pDialog.dismiss()
                }
            } catch (e: Exception) {
                pDialog.dismiss()
                e.printStackTrace()
            }

        }

        viewModel1.rcListError.observe(this)
        {
            pDialog.dismiss()
        }



        viewModel.feesModleLiveData.observe(this) {

            pDialog.dismiss()
            try {
                total_amount = it[0].totalAmount.toString()
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }


        viewModel.feesModleLiveData_Error.observe(this) {

            pDialog.dismiss()
        }

    }

    override fun onResume() {
        super.onResume()
        slotViewModel.rclist1.observe(this) {
            try {
                if (!it.regn_no.isNullOrEmpty()) {
                    val ownerdetails: OwnerDetailPuccPermit = it
                    val ownerdetailsCopy = ownerdetails.copy(chasi_no = chassino)
                    nrvDetails = OwnerConvertRcDetails(ownerdetailsCopy)
                    if (p_code.equals(VContant.Tax_PURPOSE_CODE)) {
                        redirectToTaxPayment(nrvDetails.rc_chasi_no.toString())
                    } else {
                        if (!paymentFlag) {
                            if (slotFlag) {
                                checkPaymentStatus(applNo)
                            } else {
                                val multiService: MultiServiceDto = MultiServiceDto(
                                    null,
                                    VContant.convertStringListToInteger(multiServiceList),
                                    registratioNo,
                                    stateCd,
                                    0
                                )
                                if (authStatus.equals("Mobile", true)) {
                                    mutipaymentRequest = MultiServiceBeforePaymentRequest(
                                        " ",
                                        "M",
                                        applNo,
                                        true,
                                        null,
                                        " ",
                                        22,
                                        null,
                                        null,
                                        "",
                                        "",
                                        false,
                                        null,
                                        null,
                                        0,
                                        "",
                                        1,
                                        "",
                                        false,
                                        "",
                                        multiService,
                                        false,
                                        off_code.toInt(),
                                        Contstant.getCurrenTime(),
                                        "",
                                        "",
                                        VContant.convertStringListToInteger(multiServiceList),
                                        VContant.MULTISERVICE_PURPOSE_CODE.toInt(),
                                        reqBeforPayment?.rcpt_dt.toString(),
                                        reqBeforPayment?.return_rcpt_no.toString(),
                                        reqBeforPayment?.rcpt_amt!!,
                                        0,
                                        registratioNo,
                                        0,
                                        stateCd,
                                        "",
                                        "",
                                        "L",
                                        null,
                                        1
                                    )
                                } else {
                                    mutipaymentRequest = MultiServiceBeforePaymentRequest(
                                        " ",
                                        "A",
                                        applNo,
                                        true,
                                        null,
                                        " ",
                                        22,
                                        null,
                                        null,
                                        "",
                                        "",
                                        false,
                                        null,
                                        null,
                                        0,
                                        "",
                                        1,
                                        "",
                                        false,
                                        "",
                                        multiService,
                                        false,
                                        off_code.toInt(),
                                        Contstant.getCurrenTime(),
                                        "",
                                        "",
                                        VContant.convertStringListToInteger(multiServiceList),
                                        VContant.MULTISERVICE_PURPOSE_CODE.toInt(),
                                        reqBeforPayment?.rcpt_dt.toString(),
                                        reqBeforPayment?.return_rcpt_no.toString(),
                                        reqBeforPayment?.rcpt_amt!!,
                                        0,
                                        registratioNo,
                                        0,
                                        stateCd,
                                        "",
                                        "",
                                        "L",
                                        null,
                                        1
                                    )

                                }

                                val intent = Intent(this, VahanMultiDmsAPI::class.java)
                                intent.putExtra("state_code", it.state_cd)
                                intent.putExtra("App_no", applNo)
                                intent.putExtra("rc_number", registratioNo)
                                intent.putExtra("purpose_code", p_code.toString())
                                intent.putExtra("off_code", it.off_cd.toString())
                                intent.putExtra(VContant.FINAL_SUBMIT, mutipaymentRequest)

                                if (authStatus.equals("Mobile")) {
                                    intent.putExtra(VContant.NEXGEN_isFACELESS, false)
                                } else {
                                    intent.putExtra(VContant.NEXGEN_isFACELESS, true)
                                }
                                intent.putExtra("RC", registratioNo)
                                intent.putExtra("RcDetails", nrvDetails)
                                intent.putExtra(
                                    "vahlogReptDate",
                                    reqBeforPayment?.rcpt_dt.toString()
                                )
                                intent.putExtra(
                                    "vahlogFeeAmt",
                                    reqBeforPayment!!.rcpt_amt.toDouble()
                                )
                                intent.putExtra("vahlogReptNo", reqBeforPayment!!.return_rcpt_no)
                                intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
                                intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
                                intent.putExtra(
                                    VContant.MULTI_SELECT_SERVICE_ARRAY,
                                    multiServiceList
                                )
                                startActivity(intent)
                                finish()
                            }
                        } else {

                            if (pur_code.contains(".0")) {
                                p_code = pur_code.substring(0, pur_code.length - 2).trim()
                            } else {
                                p_code = pur_code.trim()
                            }

                            try {
                                if (!it.regn_no.isNullOrEmpty()) {

                                    val ownerdetails: OwnerDetailPuccPermit = it
                                    val ownerdetailsCopy = ownerdetails.copy(chasi_no = chassino)
                                    nrvDetails = OwnerConvertRcDetails(ownerdetailsCopy)

                                    val paymentRequest = BeforePaymentRequest(
                                        null,
                                        null,
                                        "",
                                        applNo,
                                        null,
                                        0,
                                        null,
                                        " ",
                                        " ",
                                        null,
                                        null,
                                        0,
                                        " ",
                                        0,
                                        " ",
                                        " ",
                                        null,
                                        it.off_cd.toString(),
                                        " ",
                                        " ",
                                        " ",
                                        pur_code,
                                        "",
                                        "",
                                        0.0,
                                        0,
                                        it.regn_no,
                                        stateCd,
                                        " ",
                                        " ",
                                        " ",
                                        nrvDetails.rc_vh_class_cd?.toInt(),
                                        null,
                                        null,
                                        null,
                                        null,
                                        null,
                                        null,
                                        null,
                                        null,
                                        null,
                                        null, null, null
                                    )

                                    val int_payment =
                                        Intent(this, VahanPendingTransactionPayment::class.java)
                                    int_payment.putExtra(VContant.NEXGEN_INTENT_CODE, "")
                                    int_payment.putExtra(VContant.NEXGEN_isFACELESS, false)
                                    int_payment.putExtra("App_no", applNo)
                                    int_payment.putExtra("state_code", it.state_cd)
                                    int_payment.putExtra("rc_number", it.regn_no)
                                    int_payment.putExtra("purpose_code", p_code)
                                    int_payment.putExtra("URL", paymentUrl)
                                    int_payment.putExtra(VContant.FINAL_SUBMIT, paymentRequest)
                                    int_payment.putExtra("RC", it.regn_no)
                                    int_payment.putExtra("RcDetails", nrvDetails)
                                    int_payment.putExtra(VContant.NEXGEN_addahar_name, "")
                                    int_payment.putExtra(VContant.NEXGEN_addahar_address, "")
                                    startActivity(int_payment)
                                    finish()
                                } else {
                                    showErrorMsg(getString(R.string.service_unavable_please_try))
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                                if (pDialog.isShowing) {
                                    pDialog.dismiss()
                                }
                                showErrorMsg(getString(R.string.service_unavable_please_try))
                            }
                        }
                    }
                } else {
                    pDialog.dismiss()
                }

            } catch (e: Exception) {
                pDialog.dismiss()
                e.printStackTrace()
            }

        }

        viewModel1.rcListError.observe(this)
        {

            pDialog.dismiss()
            validate(this, getString(R.string.service_unavable_please_try))
        }


        //SLOT BOOKING -->
        slotViewModel.slotUserDataResponseData.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

                val intent = Intent(this, SlotAppointmentBookingActivity::class.java)
                intent.putExtra("appl_no", it.appl_no)
                intent.putExtra("stateCd", it.state_cd)
                intent.putExtra("purCd", p_code)
                intent.putExtra("offCd", it.off_cd)
                intent.putExtra("rcNo", it.regn_no)
                intent.putExtra("vehicleClass", it.owner_dobj.vh_class)
                intent.putExtra("vehicleCat", it.owner_dobj.vch_catg)
                intent.putExtra("ownerName", it.owner_dobj.owner_name)
                intent.putExtra("vehicleClassDes", it.owner_dobj.vh_class_desc)
                intent.putStringArrayListExtra("availableDates", it.availableDates)
                intent.putStringArrayListExtra("alreadyBookedDates", it.alreadyBookedDates)
                intent.putStringArrayListExtra("holidayDeclareDates", it.holidayDeclareDates)
                intent.putExtra("RC", registratioNo)
                intent.putExtra("RcDetails", nrvDetails)
                intent.putExtra(VContant.NEXGEN_isFACELESS, false)
                intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
                intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
                startActivity(intent)
                finish()

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        slotViewModel.slotUserDataErrorData.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

                if (it.equals("Internet Issue", true)) {
                    Toast.makeText(
                        this,
                        getString(R.string.no_internet),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    if (it.isNullOrBlank()) {
                        popUpErrorSlotMsg(getString(R.string.service_unavable_please_try))

                    } else {
                        popUpErrorSlotMsg(it)

                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        slotViewModel.rclistError2.observe(this) {

            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
        }
    }

    @SuppressLint("SetTextI18n", "UseCompatLoadingForDrawables")
    private fun initUI() {
        val languageSession = LanguageKeySession(this)

        binding.applicantLl.visibility = View.GONE
        var applDate = ""
        binding.applicationStatusHeader.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.applicationStatusHeader.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }

        if (transList.size > 0) {
            for (value in transList.indices) {
                if (transList[value].currentlist.size > 0) {
                    val currentl = transList[0].currentlist
                    pur_code = currentl[0].purCd.toString()
                    if (currentl[0].purCdDescr.contains("Transfer of Ownership", true)) {
                        purCodeForTo = VContant.TO_BUYER_PURPOSE_CODE
                    }
                    off_code = currentl[0].curr_off_cd.toString()
                    authStatus = currentl[0].auth_mode.toString()
                    current_status = currentl[0].statusDesc


                    val multiServicePurCode = ArrayList<String>()
                    val multiServicePurdec = ArrayList<String>()

                    for (item in currentl.indices) {
                        Log.e("Pending2", "11")
                        if (isAvaliable(currentl[item].purCd.toString()) && currentl[item].isdraftpending == true) {
                            binding.parentLayout.visibility = View.VISIBLE
                            applDate = currentl[item].appl_dt
                            registratioNo = currentl[item].regno
                            facelesstransaction = currentl[item].facelesstransaction
                            isdocuploadpending = currentl[item].isdocuploadpending
                            isrtorejection = currentl[item].isrtorejection
                            current_status = currentl[item].statusDesc
                            appointmentpending = currentl[item].appointmentpending
                            isAppPending = currentl[item].isdraftpending
                            appointmentRequired = currentl[item].appointmentRequired
                            authStatus = currentl[item].auth_mode.toString()
                            val purdec = currentl[item].purCdDescr
                            val rto_name = currentl[item].offName
                            val publicKey = currentl[item].publicRemark

                            if (currentl[item].curr_off_cd.toString().contains(".")) {
                                off_code = currentl[item].curr_off_cd.toString().substring(0, 2)
                            } else {
                                off_code = currentl[item].curr_off_cd.toString()
                            }

                            if (DashUtils.is_Null(publicKey)) {
                                binding.appStatus.text = current_status
                            } else {
                                binding.appStatus.text = current_status + ", " + publicKey
                            }
                            if (DashUtils.is_Null(rto_name)) {
                                binding.RTO.text = "--"
                            } else {
                                binding.RTO.text = rto_name
                            }

                            pur_code = currentl[item].purCd.toString()
                            if (purdec.contains("Transfer of Ownership", true)) {
                                purCodeForTo = VContant.TO_BUYER_PURPOSE_CODE
                            }
                            if (registratioNo.isNotEmpty()) {
                                binding.registrationNoValue.text = registratioNo
                            }

                            multiServicePurdec.add(purdec)
                            multiServicePurCode.add(pur_code)
                            multiServiceList!!.add(pur_code)
                            binding.appliedService.text = multiServicePurdec.joinToString(", ")

                        } else if (isAvaliable(currentl[item].purCd.toString())) {
                            binding.parentLayout.visibility = View.VISIBLE
                            applDate = currentl[item].appl_dt
                            registratioNo = currentl[item].regno
                            facelesstransaction = currentl[item].facelesstransaction
                            isdocuploadpending = currentl[item].isdocuploadpending
                            isrtorejection = currentl[item].isrtorejection
                            current_status = currentl[item].statusDesc
                            appointmentpending = currentl[item].appointmentpending
                            appointmentRequired = currentl[item].appointmentRequired
                            val purdec = currentl[item].purCdDescr
                            val rto_name = currentl[item].offName
                            binding.appliedService.text = purdec
                            val publicKey = currentl[item].publicRemark
                            binding.appStatus.text = current_status

                            if (DashUtils.is_Null(publicKey)) {
                                binding.appStatus.text = current_status
                            } else {
                                binding.appStatus.text = current_status + ", " + publicKey
                            }

                            if (currentl[item].curr_off_cd.toString().contains(".")) {
                                off_code = currentl[item].curr_off_cd.toString().substring(0, 2)
                            } else {
                                off_code = currentl[item].curr_off_cd.toString()
                            }

                            if (DashUtils.is_Null(rto_name)) {
                                binding.RTO.text = "--"
                            } else {
                                binding.RTO.text = rto_name
                            }

                            pur_code = currentl[item].purCd.toString()
                            if (purdec.contains("Transfer of Ownership", true)) {
                                purCodeForTo = VContant.TO_BUYER_PURPOSE_CODE
                            }

                            if (registratioNo.isNotEmpty()) {
                                binding.registrationNoValue.text = registratioNo
                            }
                            multiServicePurdec.add(purdec)
                            multiServicePurCode.add(pur_code)
                            multiServiceList!!.add(pur_code)
                            binding.appliedService.text = multiServicePurdec.joinToString(", ")
                        }
                    }

                    try {
                        //  isrtorejection = true
                        if (transList[value].currentlist != null) {
                            if (transList[value].currentlist.size > 0) {
                                if (pur_code.equals("58", true) || pur_code.equals("58.0", true)) {
                                    binding.uploadLayout.visibility = View.GONE
                                    binding.slotLayout.visibility = View.GONE

                                    if (current_status.contains("ONLINE TRANSACTION FAIL") || current_status.contains(
                                            "TRANSACTION FAILED"
                                        )
                                    ) {
                                        binding.feeLayout.visibility = View.VISIBLE

                                    }
                                    if (current_status.contains("PENDING IN DRAFT") || current_status.contains(
                                            "ONLINE TRANSACTION PENDING"
                                        )
                                    ) {
                                        binding.feeLayout.visibility = View.VISIBLE
                                    }
                                } else if (current_status.contains("ONLINE TRANSACTION FAIL") || current_status.contains(
                                        "TRANSACTION FAILED"
                                    )
                                ) {
                                    binding.feeLayout.visibility = View.VISIBLE
                                    binding.uploadLayout.visibility = View.VISIBLE
                                    binding.slotLayout.visibility = View.VISIBLE
                                    binding.uploadButton.isEnabled = false
                                    binding.slotButton.isEnabled = false
                                    binding.uploadButton.alpha = .5f
                                    binding.slotButton.alpha = .5f
                                } else if (current_status.contains("PENDING IN DRAFT") || current_status.contains(
                                        "ONLINE TRANSACTION PENDING"
                                    )
                                ) {
                                    isAppPending = true
                                    isdocuploadpending = true
                                    binding.feeLayout.visibility = View.VISIBLE
                                    binding.uploadLayout.visibility = View.VISIBLE
                                    binding.slotLayout.visibility = View.VISIBLE
                                    binding.uploadButton.isEnabled = false
                                    binding.slotButton.isEnabled = false
                                    binding.uploadButton.alpha = .5f
                                    binding.slotButton.alpha = .5f

                                } else if (current_status.contains("DOCUMENT UPLOAD PENDING AT ONLINE") || isdocuploadpending == true) {
                                    binding.feeLayout.visibility = View.VISIBLE
                                    binding.feeSuccess.visibility = View.VISIBLE
                                    binding.feeText.text = languageSession.getPrefsData(
                                        LanguageConstants.LBL_COMPLETED,
                                        this.getString(R.string.completed)
                                    )
                                    binding.feePayment.visibility = View.GONE
                                    binding.feeText.setTextColor(getColor(R.color.green500))
                                    binding.circleImageOne.setBackgroundDrawable(getDrawable(R.drawable.circle_blue))
                                    binding.circleImageOne.setTextColor(getColor(R.color.white))

                                    binding.uploadLayout.visibility = View.VISIBLE
                                    binding.uploadTxt.visibility = View.VISIBLE
                                    binding.uploadButton.visibility = View.VISIBLE
                                    // binding.slotLayout.visibility = View.VISIBLE

                                    if (facelesstransaction == false && appointmentpending == true && appointmentRequired == true) {
                                        binding.slotLayout.visibility = View.VISIBLE
                                        binding.slotButton.visibility = View.VISIBLE
                                    } else {
                                        binding.slotLayout.visibility = View.GONE
                                    }

                                }

                                // need to be integrate document uploded status
                                else if (isdocuploadpending == false && facelesstransaction == true) {
                                    binding.feeLayout.visibility = View.VISIBLE
                                    binding.uploadLayout.visibility = View.VISIBLE
                                    binding.uploadTxt.visibility = View.VISIBLE
                                    binding.uploadButton.visibility = View.VISIBLE

                                    binding.feeLayout.visibility = View.VISIBLE
                                    binding.feeSuccess.visibility = View.VISIBLE
                                    binding.feeText.text = languageSession.getPrefsData(
                                        LanguageConstants.LBL_COMPLETED,
                                        this.getString(R.string.completed)
                                    )
                                    binding.feeText.setTextColor(getColor(R.color.green500))
                                    binding.circleImageOne.setBackgroundDrawable(getDrawable(R.drawable.circle_blue))
                                    binding.circleImageOne.setTextColor(getColor(R.color.white))
                                    binding.feePayment.visibility = View.GONE


                                    binding.uploadTxt.text = languageSession.getPrefsData(
                                        LanguageConstants.LBL_COMPLETED,
                                        this.getString(R.string.completed)
                                    )
                                    binding.uploadTxt.setTextColor(getColor(R.color.green500))
                                    binding.circleImageTwo.setBackgroundDrawable(getDrawable(R.drawable.circle_blue))
                                    binding.circleImageTwo.setTextColor(getColor(R.color.white))
                                    binding.uploadSuccuss.visibility = View.VISIBLE
                                    binding.uploadButton.visibility = View.GONE

                                    if (facelesstransaction) {
                                        binding.slotLayout.visibility = View.GONE
                                    } else {
                                        binding.slotLayout.visibility = View.VISIBLE
                                    }

                                } else if (isdocuploadpending == false && facelesstransaction == false && appointmentpending == true) {
                                    binding.feeLayout.visibility = View.VISIBLE
                                    binding.uploadLayout.visibility = View.VISIBLE
                                    binding.uploadTxt.visibility = View.VISIBLE
                                    binding.uploadButton.visibility = View.VISIBLE
                                    // binding.slotLayout.visibility = View.VISIBLE

                                    binding.feeLayout.visibility = View.VISIBLE
                                    binding.feeSuccess.visibility = View.VISIBLE
                                    binding.feeText.text = languageSession.getPrefsData(
                                        LanguageConstants.LBL_COMPLETED,
                                        this.getString(R.string.completed)
                                    )
                                    binding.feeText.setTextColor(getColor(R.color.green500))
                                    binding.circleImageOne.setBackgroundDrawable(getDrawable(R.drawable.circle_blue))
                                    binding.circleImageOne.setTextColor(getColor(R.color.white))
                                    binding.feePayment.visibility = View.GONE


                                    binding.uploadTxt.text = languageSession.getPrefsData(
                                        LanguageConstants.LBL_COMPLETED,
                                        this.getString(R.string.completed)
                                    )
                                    binding.uploadTxt.setTextColor(getColor(R.color.green500))
                                    binding.circleImageTwo.setBackgroundDrawable(getDrawable(R.drawable.circle_blue))
                                    binding.circleImageTwo.setTextColor(getColor(R.color.white))
                                    binding.uploadSuccuss.visibility = View.VISIBLE
                                    binding.uploadButton.visibility = View.GONE
                                    binding.slotLayout.visibility = View.VISIBLE
                                    binding.slotButton.visibility = View.VISIBLE
                                } else if (isdocuploadpending == false && isrtorejection == true && appointmentpending == false) {

                                    binding.feeLayout.visibility = View.VISIBLE
                                    binding.uploadLayout.visibility = View.VISIBLE
                                    binding.uploadTxt.visibility = View.VISIBLE
                                    binding.uploadButton.visibility = View.VISIBLE
                                    // binding.slotLayout.visibility = View.VISIBLE

                                    binding.feeLayout.visibility = View.VISIBLE
                                    binding.feeSuccess.visibility = View.VISIBLE
                                    binding.feeText.text = languageSession.getPrefsData(
                                        LanguageConstants.LBL_COMPLETED,
                                        this.getString(R.string.completed)
                                    )
                                    binding.feeText.setTextColor(getColor(R.color.green500))
                                    binding.circleImageOne.setBackgroundDrawable(getDrawable(R.drawable.circle_blue))
                                    binding.circleImageOne.setTextColor(getColor(R.color.white))
                                    binding.feePayment.visibility = View.GONE

                                    binding.uploadTxt.text = languageSession.getPrefsData(
                                        LanguageConstants.LBL_REJECTED,
                                        this.getString(R.string.rejected)
                                    )
                                    binding.uploadButton.visibility = View.VISIBLE
                                    binding.uploadButton.text = languageSession.getPrefsData(
                                        LanguageConstants.LBL_REUPLOAD,
                                        this.getString(R.string.reupload)
                                    )

                                    if (facelesstransaction) {
                                        binding.slotLayout.visibility = View.GONE
                                    } else {
                                        binding.slotText.text = languageSession.getPrefsData(
                                            LanguageConstants.LBL_COMPLETED,
                                            this.getString(R.string.completed)
                                        )
                                        binding.slotText.setTextColor(getColor(R.color.green500))
                                        binding.circleImageThree.setBackgroundDrawable(getDrawable(R.drawable.circle_blue))
                                        binding.circleImageThree.setTextColor(getColor(R.color.white))
                                        binding.slotSuccuss.visibility = View.VISIBLE
                                        binding.slotButton.visibility = View.GONE
                                        binding.slotLayout.visibility = View.VISIBLE
                                    }

                                } else if (isdocuploadpending == false && isrtorejection == false && appointmentpending == false && isAppPending == false) {

                                    binding.feeLayout.visibility = View.VISIBLE
                                    binding.uploadLayout.visibility = View.VISIBLE
                                    binding.feeLayout.visibility = View.VISIBLE
                                    binding.feeSuccess.visibility = View.VISIBLE
                                    binding.feeText.text = languageSession.getPrefsData(
                                        LanguageConstants.LBL_COMPLETED,
                                        this.getString(R.string.completed)
                                    )
                                    binding.feePayment.visibility = View.GONE
                                    binding.feeText.setTextColor(getColor(R.color.green500))
                                    binding.circleImageOne.setBackgroundDrawable(getDrawable(R.drawable.circle_blue))
                                    binding.circleImageOne.setTextColor(getColor(R.color.white))


                                    binding.uploadTxt.text = languageSession.getPrefsData(
                                        LanguageConstants.LBL_COMPLETED,
                                        this.getString(R.string.completed)
                                    )
                                    binding.uploadTxt.setTextColor(getColor(R.color.green500))
                                    binding.circleImageTwo.setBackgroundDrawable(getDrawable(R.drawable.circle_blue))
                                    binding.circleImageTwo.setTextColor(getColor(R.color.white))
                                    binding.uploadSuccuss.visibility = View.VISIBLE
                                    binding.uploadButton.visibility = View.GONE

                                    if (facelesstransaction || appointmentRequired == false) {
                                        binding.slotLayout.visibility = View.GONE
                                    } else {

                                        binding.slotText.text = languageSession.getPrefsData(
                                            LanguageConstants.LBL_COMPLETED,
                                            this.getString(R.string.completed)
                                        )
                                        binding.slotText.setTextColor(getColor(R.color.green500))
                                        binding.circleImageThree.setBackgroundDrawable(getDrawable(R.drawable.circle_blue))
                                        binding.circleImageThree.setTextColor(getColor(R.color.white))
                                        binding.slotSuccuss.visibility = View.VISIBLE
                                        binding.slotButton.visibility = View.GONE
                                        binding.slotLayout.visibility = View.VISIBLE
                                    }
                                }
                            }
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()

                        validate(
                            this,
                            languageSession.getPrefsData(
                                LanguageConstants.NO_DETAIL_AVAILBALE,
                                this.getString(R.string.no_detals_avaliable)
                            )
                        )

                    }
                }
            }
            if (applDate.isNotEmpty()) {
                binding.applDateTv.text = applDate
            }

            if (!purCodeForTo.equals("0", true)) {
                binding.noteForTO.visibility = View.VISIBLE
                if (authStatus.equals("Mobile", true)){
                    binding.noteForTO.text = "Note: " + getString(R.string.to_note_for_mobile)
                } else {
                    binding.noteForTO.text = "Note: " + getString(R.string.to_note_for_aadhar)
                }

            }

            pDialog.show()
            var ownerRcPurCode = pur_code
            if (!purCodeForTo.equals("0", true)) {
                ownerRcPurCode = purCodeForTo
            }
            viewModel.getRcDetailsApplStatus(this, registratioNo, stateCd, chassino, ownerRcPurCode)
        }

        if (applNo.isNotEmpty()) {
            binding.applNoTv.text = applNo
        }

        if (ownerName.isNotEmpty()) {
            binding.applicantNameTv.text = ownerName
        }

        if (stateCd.isNotEmpty()) {
            val itr = stateList.keys.iterator()
            while (itr.hasNext()) {
                val key = itr.next()
                val value = stateList[key]

                if (key == stateCd) {
                    binding.stateNameTv.text = value
                    return
                } else {
                    binding.stateNameTv.text = stateCd
                }
            }

        }

    }


    private fun openHomeActivity() {
        finish()
    }

    override fun onBackPressed() {
        val languageSession = LanguageKeySession(this)
        exitAppPopUpStatus(
            this,
            languageSession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )

    }

    fun passAuth(authMode: String, purCode: String, m_value: String) {
        if (off_code.toString().contains(".")) {
            val offd = off_code.toDouble()
            off_code = offd.toInt().toString()
        } else {
            off_code = off_code.toString()
        }
        if (authMode.trim().equals("Mobile", true)) {
            try {
                val servSerlection = HashMap<String, String>()
                servSerlection.clear()
                servSerlection.put(VContant.M_VALUE, m_value)
                val intent = Intent(this, VahanGenerateOTPScreenV1::class.java)
                val genrateData = InstanceObj.getGenDataObj(
                    registratioNo, servSerlection, off_code, stateCd, chassino,
                    VContant.APPLICATION_SCREEN, purCode
                )
                intent.putExtra(VContant.MOBAUTH, genrateData)
                if (!purCodeForTo.equals("0", true)) {
                    intent.putExtra(VContant.PASS_TO_PUR_CODE_BUYER, purCodeForTo)
                }
                if (Utility.isNotNullEmpty(applNo)) {
                    intent.putExtra(VContant.APP_NO, applNo)
                }
                launcher!!.launch(intent)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        } else {
            try {
                val servSerlection = HashMap<String, String>()
                servSerlection.clear()
                servSerlection.put(VContant.M_VALUE, m_value)
                val intent = Intent(this, VahanProcessWithAdharV1::class.java)
                val genrateData = InstanceObj.getGenDataObj(
                    registratioNo, servSerlection, off_code, stateCd, chassino,
                    VContant.APPLICATION_SCREEN, purCode
                )
                intent.putExtra(VContant.AAHARAUTH, genrateData)
                if (!purCodeForTo.equals("0", true)) {
                    intent.putExtra(VContant.PASS_TO_PUR_CODE_BUYER, purCodeForTo)
                }
                if (Utility.isNotNullEmpty(applNo)) {
                    intent.putExtra(VContant.APP_NO, applNo)
                }
                launcher!!.launch(intent)
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
    }


    private fun createStateList() {
        stateList["AN"] = "Andaman and Nicobar Islands"
        stateList["AP"] = "Andhra Pradesh"
        stateList["AR"] = "Arunachal Pradesh"
        stateList["AS"] = "Assam"
        stateList["BR"] = "Bihar"
        stateList["CG"] = "Chhattisgarh"
        stateList["CH"] = "Chandigarh"
        stateList["DH"] = "Dadra and Nagar Haveli"
        stateList["DD"] = "Daman and Diu"
        stateList["DL"] = "Delhi"
        stateList["GA"] = "Goa"
        stateList["GJ"] = "Gujarat"
        stateList["HR"] = "Haryana"
        stateList["HP"] = "Himachal Pradesh"
        stateList["JK"] = "Jammu and Kashmir"
        stateList["JH"] = "Jharkhand"
        stateList["KA"] = "Karnataka"
        stateList["KL"] = "Kerala"
        stateList["LD"] = "Lakshadweep"
        stateList["MP"] = "Madhya Pradesh"
        stateList["MH"] = "Maharashtra"
        stateList["MN"] = "Manipur"
        stateList["ML"] = "Meghalaya"
        stateList["MZ"] = "Mizoram"
        stateList["NL"] = "Nagaland"
        stateList["OR"] = "Odisha"
        stateList["PY"] = "Puducherry"
        stateList["PB"] = "Punjab"
        stateList["RJ"] = "Rajasthan"
        stateList["SK"] = "Sikkim"
        stateList["TN"] = "Tamil Nadu"
        stateList["TS"] = "Telangana"
        stateList["TR"] = "Tripura"
        stateList["UK"] = "Uttarakhand"
        stateList["UP"] = "Uttar Pradesh"
        stateList["WB"] = "West Bengal"
    }


    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }
        d.show()
    }

    fun validate2(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            //finish()
        }
        d.show()
    }


    private fun checkPaymentStatus(appl_no: String) {
        try {
            slotViewModel.checkSlotEligility(this, appl_no)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


    @SuppressLint("SetTextI18n")
    private fun popUpErrorSlotMsg(it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)
        cancle.visibility = View.GONE
        ok_button.text = "Ok"

        ok_button.background = ContextCompat.getDrawable(this, R.drawable.shape_red)
        ok_button.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = it

        ok_button.setOnClickListener {
            d.dismiss()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    @SuppressLint("SetTextI18n")
    private fun showErrorMsg(it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)
        cancle.visibility = View.GONE
        ok_button.text = "Ok"

        ok_button.background = ContextCompat.getDrawable(this, R.drawable.shape_red)
        ok_button.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = it

        ok_button.setOnClickListener {
            d.dismiss()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    fun exitAppPopUpStatus(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)
        val tv_title: TextView = d.findViewById(R.id.tv_title)

        val langSession = LanguageKeySession(context)
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))
        cancle.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_BTN_CANCEL,
            context.getString(R.string.cancel)
        )
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            (context as Activity).finish()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    @SuppressLint("SetTextI18n")
    private fun redirectToCheckPending(it: String?, context: Context) {
        val d = Dialog(this)
        d.setContentView(R.layout.redirect_check_pending)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)
        val title: TextView = d.findViewById(R.id.tv_title)
        val languageKeySession = LanguageKeySession(context)
        ok_button.text =
            languageKeySession.getPrefsData(LanguageConstants.button_proceed, "Procced")
        title.text =
            languageKeySession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        cancle.text = languageKeySession.getPrefsData(
            LanguageConstants.VAHAN_BTN_CANCEL,
            context.getString(R.string.cancel)
        )
        ok_button.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = "$it\n Click Proceed to re-verify"

        ok_button.setOnClickListener {
            d.dismiss()
            try {
                pDialog.show()
                viewModelPayment.getTaxBreakForPendingTrans(
                    this,
                    p_code,
                    applNo,
                    off_code,
                    stateCd,
                    registratioNo
                )
            } catch (e: Exception) {
                pDialog.dismiss()
            }
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    fun redirectToTaxPayment(rc_chasi_no: String) {
        val serviceSelectionHashMap: HashMap<String, String> = HashMap()
        serviceSelectionHashMap[VContant.PAY_TAX] = VContant.PAY_TAX_CODE

        intent = Intent(this, PayTaxActivity::class.java)
        intent.putExtra("RC", registratioNo)
        intent.putExtra("State", stateCd)
        intent.putExtra("map", serviceSelectionHashMap)
        intent.putExtra("off_code", off_code)
        intent.putExtra("chassis_no", rc_chasi_no.substring(rc_chasi_no.toString().length - 5))
        intent.putExtra(VContant.NEXGEN_isFACELESS, false)
        intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
        intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
        startActivity(intent)
        finish()
    }

    // Upload doc -->
    private fun uploadDoc() {
        if (!isAppPending) {
            if (!isrtorejection) {
                pDialog.show()
                viewModel.getBeforePayment(this, applNo)
            } else {
                if (p_code == VContant.Tax_PURPOSE_CODE) {
                    redirectToTaxPayment(nrvDetails.rc_chasi_no.toString())
                } else {
                    val multiService: MultiServiceDto = MultiServiceDto(
                        null,
                        VContant.convertStringListToInteger(multiServiceList),
                        registratioNo,
                        stateCd,
                        0
                    )
                    if (authStatus.equals("Mobile", true)) {
                        mutipaymentRequest = MultiServiceBeforePaymentRequest(
                            " ",
                            "M",
                            applNo,
                            true,
                            null,
                            " ",
                            22,
                            null,
                            null,
                            "",
                            "",
                            false,
                            null,
                            null,
                            0,
                            "",
                            1,
                            "",
                            false,
                            "",
                            multiService,
                            false,
                            off_code.toInt(),
                            Contstant.getCurrenTime(),
                            "",
                            "",
                            VContant.convertStringListToInteger(multiServiceList),
                            VContant.MULTISERVICE_PURPOSE_CODE.toInt(),
                            reqBeforPayment?.rcpt_dt.toString(),
                            reqBeforPayment?.return_rcpt_no.toString(),
                            reqBeforPayment?.rcpt_amt!!,
                            0,
                            registratioNo,
                            0,
                            stateCd,
                            "",
                            "",
                            "L",
                            null,
                            1
                        )
                    } else {
                        mutipaymentRequest = MultiServiceBeforePaymentRequest(
                            " ",
                            "A",
                            applNo,
                            true,
                            null,
                            " ",
                            22,
                            null,
                            null,
                            "",
                            "",
                            false,
                            null,
                            null,
                            0,
                            "",
                            1,
                            "",
                            false,
                            "",
                            multiService,
                            false,
                            off_code.toInt(),
                            Contstant.getCurrenTime(),
                            "",
                            "",
                            VContant.convertStringListToInteger(multiServiceList),
                            VContant.MULTISERVICE_PURPOSE_CODE.toInt(),
                            reqBeforPayment?.rcpt_dt.toString(),
                            reqBeforPayment?.return_rcpt_no.toString(),
                            reqBeforPayment?.rcpt_amt!!,
                            0,
                            registratioNo,
                            0,
                            stateCd,
                            "",
                            "",
                            "L",
                            null,
                            1
                        )
                    }
                    val intent = Intent(this, VahanMultiDmsAPI::class.java)
                    intent.putExtra("state_code", nrvDetails.state_cd)
                    intent.putExtra("App_no", applNo)
                    intent.putExtra("rc_number", registratioNo)
                    intent.putExtra("purpose_code", p_code.toString())
                    intent.putExtra("off_code", nrvDetails.rc_off_cd)
                    intent.putExtra(VContant.FINAL_SUBMIT, mutipaymentRequest)

                    if (authStatus.equals("Mobile")) {
                        intent.putExtra(VContant.NEXGEN_isFACELESS, false)
                    } else {
                        intent.putExtra(VContant.NEXGEN_isFACELESS, true)
                    }
                    intent.putExtra("RC", registratioNo)
                    intent.putExtra("RcDetails", nrvDetails)
                    intent.putExtra("vahlogReptDate", reqBeforPayment?.rcpt_dt.toString())
                    intent.putExtra("vahlogFeeAmt", reqBeforPayment!!.rcpt_amt.toDouble())
                    intent.putExtra("vahlogReptNo", reqBeforPayment!!.return_rcpt_no)
                    intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
                    intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
                    intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, multiServiceList)
                    startActivity(intent)
                    finish()
                }


            }
        } else {
            pDialog.dismiss()
        }

    }


    private fun payment() {
        if (methorName.equals(VContant.PAYMENT, true)) {
            try {
                if (isAppPending || current_status.contains("ONLINE TRANSACTION FAIL")) {
                    if (p_code.equals(VContant.Tax_PURPOSE_CODE)) {
                        redirectToTaxPayment(nrvDetails.rc_chasi_no.toString())
                    } else {
                        if (!DashUtils.is_Null(authStatus)) {
                            if (authStatus.equals("Mobile")) {
                                pDialog.show()
                                val multiService: MultiServiceDto = MultiServiceDto(
                                    null,
                                    VContant.convertStringListToInteger(multiServiceList),
                                    registratioNo,
                                    stateCd,
                                    0
                                )
                                mutipaymentRequest = MultiServiceBeforePaymentRequest(
                                    " ",
                                    "M",
                                    applNo,
                                    true,
                                    null,
                                    " ",
                                    22,
                                    null,
                                    null,
                                    "",
                                    "",
                                    false,
                                    null,
                                    null,
                                    0,
                                    "",
                                    1,
                                    "",
                                    false,
                                    "",
                                    multiService,
                                    false,
                                    off_code.toInt(),
                                    Contstant.getCurrenTime(),
                                    "",
                                    "",
                                    VContant.convertStringListToInteger(multiServiceList),
                                    VContant.MULTISERVICE_PURPOSE_CODE.toInt(),
                                    "",
                                    "",
                                    0,
                                    0,
                                    registratioNo,
                                    0,
                                    stateCd,
                                    "",
                                    "",
                                    "L",
                                    null,
                                    1
                                )
                                viewModelMulti.getBeforePaymentUrl(mutipaymentRequest!!)
                            } else {
                                pDialog.show()
                                val multiService: MultiServiceDto = MultiServiceDto(
                                    null,
                                    VContant.convertStringListToInteger(multiServiceList),
                                    registratioNo,
                                    stateCd,
                                    0
                                )
                                mutipaymentRequest = MultiServiceBeforePaymentRequest(
                                    " ",
                                    "M",
                                    applNo,
                                    true,
                                    null,
                                    " ",
                                    22,
                                    null,
                                    null,
                                    "",
                                    "",
                                    false,
                                    null,
                                    null,
                                    0,
                                    "",
                                    1,
                                    "",
                                    false,
                                    "",
                                    multiService,
                                    false,
                                    off_code.toInt(),
                                    Contstant.getCurrenTime(),
                                    "",
                                    "",
                                    VContant.convertStringListToInteger(multiServiceList),
                                    VContant.MULTISERVICE_PURPOSE_CODE.toInt(),
                                    "",
                                    "",
                                    0,
                                    0,
                                    registratioNo,
                                    0,
                                    stateCd,
                                    "",
                                    "",
                                    "L",
                                    null,
                                    1
                                )
                                viewModelMulti.getBeforePaymentUrl(mutipaymentRequest!!)
                            }
                        }
                    }
                } else {
                    pDialog.show()
                    viewModelPayment.getTaxBreakForPendingTrans(
                        this,
                        p_code,
                        applNo,
                        off_code,
                        stateCd,
                        registratioNo
                    )
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun bookSlot() {
        if (!isAppPending) {
            if (!isdocuploadpending) {
                Log.d("Inside Book Slot", "true")
                slotFlag = true
                pDialog.show()
                viewModel.getBeforePayment(this, applNo)
            } else {
                showErrorMsg("Document upload is pending, Kindly complete document upload")
            }
        } else {
            showErrorMsg("Fee payment is pending, Kindly complete fee payment")
        }
    }


}