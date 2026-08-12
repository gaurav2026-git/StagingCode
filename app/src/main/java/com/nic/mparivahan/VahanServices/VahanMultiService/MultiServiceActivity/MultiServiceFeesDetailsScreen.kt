package com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.Window
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Conts.Contstant.Companion.getCurrenTime
import com.nic.mparivahan.Conts.LanguageChange.Companion.fees_details_screen_multi
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.ChaangeOfAddressStatus
import com.nic.mparivahan.VahanServices.VahanModel.DistictModleItem
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox.MyCustomAlertDiaolg
import com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel.MultiServiceBeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel.MultiServiceDto
import com.nic.mparivahan.VahanServices.VahanMultiService.FeeModel.FeeRequest
import com.nic.mparivahan.VahanServices.VahanMultiService.FeeModel.Fees
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.MultiServiceDraft
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.FessMultiModel
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiAdapter.FeeMainAdapter
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiSelectionViewModel
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServicRepository
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiService
import com.nic.mparivahan.VahanServices.VahanMultiService.Payment.VahanMultiServicePayment
import com.nic.mparivahan.VahanServices.VahanMultiService.VahanModelFactory
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.MultiserviceFeelayoutBinding

class MultiServiceFeesDetailsScreen : AppCompatActivity() {
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var pDialog: ProgressDialog
    var confirm_details: ChaangeOfAddressStatus? = null
    lateinit var binding: MultiserviceFeelayoutBinding
    lateinit var rc_no: String
    lateinit var purpose_code: String
    lateinit var service_name: String
    lateinit var off_code: String
    lateinit var paymentRequest: MultiServiceBeforePaymentRequest
    var isFaceless: Boolean = false
    var total_amount: String = "0.0"
    var chasi_no: String? = null

    lateinit var viewModelMulti: MultiSelectionViewModel
    lateinit var multiService: MultiService

    override fun onBackPressed() {
        exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            if (keyCode == KeyEvent.KEYCODE_BACK) {
                exitAppPopUp(
                    this,
                    languageKeySession.getPrefsData(
                        LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                        this.getString(R.string.are_you_sure_you_want_to_leave)
                    )
                )
                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }

    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    lateinit var rcdetails: NrvDetails
    lateinit var languageKeySession: LanguageKeySession

    var multiServiceList: ArrayList<String>? = ArrayList()
    var multiServiceobj: MultiServiceDraft? = null

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.multiservice_feelayout)
        binding = MultiserviceFeelayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        fees_details_screen_multi(this, binding)
        languageKeySession = LanguageKeySession(this)
        retrofitService = VahanProService.getInstance(this)

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel =
            ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService)))[VahanProViewModle::class.java]
        multiService = MultiService.getInstance(this)
        viewModelMulti =
            ViewModelProvider(this, VahanModelFactory(MultiServicRepository(multiService)))[MultiSelectionViewModel::class.java]
        multiServiceobj =
            intent.getSerializableExtra(VContant.MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraft
        multiServiceList =
            intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        val layoutManager = LinearLayoutManager(this)
        binding.feeRecycle.setLayoutManager(layoutManager)
        binding.feeRecycle.setHasFixedSize(true)
        Log.e("IsFaceless-> ", isFaceless.toString())
        binding.topHolder.multiServiceLabel.visibility = View.VISIBLE
        val strUnderLine = SpannableString(rcdetails.rc_regn_no.toString())
        strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)
        binding.topHolder.multiServiceLabel.text = strUnderLine

        if (multiServiceList?.contains(VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE) == true) {
            binding.topHolder.vahanServiceLable.text = "Transfer of OwnerShip" + "(Buyer)"
        } else {
            if (multiServiceList!!.size > 1) {
                val ServicetitleUnderLine = SpannableString(
                    languageKeySession.getPrefsData(
                        LanguageConstants.rcServices,
                        getString(R.string.rc_service)
                    )
                )
                ServicetitleUnderLine.setSpan(UnderlineSpan(), 0, ServicetitleUnderLine.length, 0)
                binding.topHolder.vahanServiceLable.text = ServicetitleUnderLine
            } else {
                binding.topHolder.vahanServiceLable.text =
                    getMutliSeviceNameString(multiServiceList)
            }
        }


        if (isFaceless) {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        VContant.setVisbility(isFaceless, binding.rcInd.appMent)
        try {
            binding.vehicleView.paintFlags = binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG
            binding.topHolder.multiServiceLabel.setOnClickListener {
                val intent = Intent(this, VahanVehicleDetailsService::class.java)
                intent.putExtra("RC", rcdetails.rc_regn_no)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
            }

            binding.topHolder.vahanServiceLable.setOnClickListener {
                try {
                    MyCustomAlertDiaolg.myCustomAlert(this, multiServiceList)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }
        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }
        pDialog.show()


        val feesRequest = FeeRequest(
            VContant.convertStringListToInteger(multiServiceList),
            rcdetails.rc_regn_no.toString(),
            rcdetails.state_cd.toString()
        )
        viewModelMulti.getMultiServiceFees(feesRequest)

        viewModelMulti.FeeRespose.observe(this) {
            pDialog.dismiss()
            try {
                binding.linearParent.visibility = View.VISIBLE
                val feeArray: ArrayList<FessMultiModel> = ArrayList<FessMultiModel>()
                val feesList = it.feesList
                Log.e("DATA", feesList.toString())
                var serviceName: String = " "
                for (item in feesList!!.indices) {
                    if (feesList[item].size > 1) {
                        for (coun in feesList[item].indices) {
                            if (VContant.isAvaliable(feesList[item].get(coun).purCd.toString())) {
                                serviceName = feesList[item].get(coun).feeHeadDescr.toString()
                                break
                            }
                        }
                        val feeMultiObj = FessMultiModel(serviceName, feesList[item])
                        feeArray.add(feeMultiObj)
                    } else {
                        if (!DashUtils.is_Null(feesList[item].get(0).servicecharge)) {
                            if (feesList[item].get(0).servicecharge?.toInt()!! > 0) {
                                val arrayList: ArrayList<Fees> = ArrayList<Fees>()
                                arrayList.addAll(feesList[item])

                                val feeObj: Fees = feesList[item].get(0)
                                val feeObjCopy: Fees = feeObj.copy(
                                    feeAmount = feeObj.servicecharge!!.toInt(),
                                    feeHeadDescr = "Service Charge",
                                    purCd = 0
                                )
                                arrayList.add(feeObjCopy)

                                val feeMultiObj = FessMultiModel(
                                    feesList[item].get(0).feeHeadDescr.toString(),
                                    arrayList
                                )
                                feeArray.add(feeMultiObj)
                            } else {
                                val feeMultiObj = FessMultiModel(
                                    feesList[item].get(0).feeHeadDescr.toString(),
                                    feesList[item]
                                )
                                feeArray.add(feeMultiObj)
                            }
                        } else {
                            val feeMultiObj = FessMultiModel(
                                feesList[item].get(0).feeHeadDescr.toString(),
                                feesList[item]
                            )
                            feeArray.add(feeMultiObj)
                        }
                    }
                }

                binding.recycleUnderLayout.visibility = View.VISIBLE
                binding.feeRecycleLayout.visibility = View.VISIBLE
                // binding.serviceName.text = it[0].feeHeadDescr
                binding.totalAmountRec.text = it.totalAmount.toString()
//  var adapter = MultiFeeAdapter(feeArray,this)
                val fee_adapter = FeeMainAdapter(feeArray, this)
                binding.feeRecycle.adapter = fee_adapter
            } catch (e: Exception) {
                e.printStackTrace()
                binding.linearParent.visibility = View.GONE
                validation_pop_up(
                    this,
                    "Unable to get the fee details, Please try after some time!"
                )
            }

        }


        viewModelMulti.FeeResposeError.observe(this) {
            pDialog.dismiss()
            validation_pop_up(this, "Unable to get the fee details, Please try after some time!")
        }

        binding.submitCod.setOnClickListener {
            try {
                val vahanSession = VahanSession(this)
                val multiService: MultiServiceDto = MultiServiceDto(
                    null,
                    VContant.convertStringListToInteger(multiServiceList),
                    rcdetails.rc_regn_no,
                    rcdetails.state_cd,
                    0
                )

                pDialog.show()
                if (isFaceless) {
                    paymentRequest = MultiServiceBeforePaymentRequest(
                        vahanSession.getAadharTran(),
                        "A",
                        multiServiceobj!!.applNo.toString(),
                        true,
                        multiServiceobj!!.channgeOfAdressDto,
                        rcdetails.rc_chasi_no.toString(),
                        22,
                        multiServiceobj!!.durcdto,
                        null,
                        "",
                        "",
                        false,
                        multiServiceobj!!.hpaDto,
                        multiServiceobj!!.hptDto,
                        0,
                        "",
                        1,
                        "",
                        false,
                        "",
                        multiService,
                        false,
                        multiServiceobj!!.officeCode,
                        getCurrenTime(),
                        "",
                        "",
                        VContant.convertStringListToInteger(multiServiceList),
                        VContant.MULTISERVICE_PURPOSE_CODE.toInt(),
                        "",
                        "",
                        0,
                        0,
                        rcdetails.rc_regn_no.toString(),
                        0,
                        rcdetails.state_cd.toString(),
                        "",
                        "",
                        "L",
                        multiServiceobj!!.transferOwnershipDto,
                        rcdetails.rc_vh_class_cd?.toInt()
                    )
                    viewModelMulti.getBeforePaymentUrl(paymentRequest)
                } else {
                    paymentRequest = MultiServiceBeforePaymentRequest(
                        vahanSession.getAadharTran(),
                        "M",
                        multiServiceobj!!.applNo.toString(),
                        true,
                        multiServiceobj!!.channgeOfAdressDto,
                        rcdetails.rc_chasi_no.toString(),
                        22,
                        multiServiceobj!!.durcdto,
                        null,
                        "",
                        "",
                        false,
                        multiServiceobj!!.hpaDto,
                        multiServiceobj!!.hptDto,
                        0,
                        "",
                        1,
                        "",
                        false,
                        "",
                        multiService,
                        false,
                        multiServiceobj!!.officeCode,
                        getCurrenTime(),
                        "",
                        "",
                        VContant.convertStringListToInteger(multiServiceList),
                        VContant.MULTISERVICE_PURPOSE_CODE.toInt(),
                        "",
                        "",
                        0,
                        0,
                        rcdetails.rc_regn_no.toString(),
                        0,
                        rcdetails.state_cd.toString(),
                        "",
                        "",
                        "L",
                        multiServiceobj!!.transferOwnershipDto,
                        rcdetails.rc_vh_class_cd?.toInt()
                    )
                    viewModelMulti.getBeforePaymentUrl(paymentRequest)
                }
            } catch (e: Exception) {
                pDialog.dismiss()
                e.printStackTrace()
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
                    int_payment.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    int_payment.putExtra("state_code", rcdetails.state_cd)
                    int_payment.putExtra("rc_number", rcdetails.rc_regn_no)
                    int_payment.putExtra("purpose_code", VContant.MULTISERVICE_PURPOSE_CODE)
                    int_payment.putExtra("URL", it.data.pgiUrl)
                    int_payment.putExtra(VContant.FINAL_SUBMIT, paymentRequest)
                    int_payment.putExtra("RC", rcdetails.rc_regn_no)
                    int_payment.putExtra("RcDetails", rcdetails)
                    int_payment.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                    int_payment.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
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

        viewModelMulti.multiBeforePaymentError.observe(this) {
            pDialog.dismiss()
            if (it.equals("Error")) {
                validate(
                    this,
                    getString(R.string.service_unavable_please_try)
                )
            } else {
                validate(this, it.toString())
            }

        }

    }

    override fun onResume() {
        super.onResume()
        viewModel.disLiveData_per.observe(this) {
            pDialog.dismiss()
            try {
                val dis_list: ArrayList<DistictModleItem> = it
                for (item in dis_list.indices) {
                    if (dis_list[item].dist_cd.toString()
                            .equals(confirm_details!!.c_district.toString(), true)
                    ) {

                        val new_address =
                            confirm_details!!.c_add1 + ", " + confirm_details!!.c_add2 + ", " + confirm_details!!.c_add3 + ", " + dis_list[item].descr + ", " +
                                    VContant.createStateList(rcdetails.rc_c_state.toString()) + ", " + confirm_details!!.c_pincode

                        val new_per_address =
                            confirm_details!!.p_add1 + ", " + confirm_details!!.p_add2 + ", " + confirm_details!!.p_add3 + ", " + dis_list[item].descr + ", " +
                                    VContant.createStateList(rcdetails.rc_c_state.toString()) + ", " + confirm_details!!.p_pincode

                        binding.currentAddress.text = new_address.toString()
                        binding.permenentAddress.text = new_per_address.toString()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                val new_address =
                    confirm_details!!.c_add1 + ", " + confirm_details!!.c_add2 + ", " + confirm_details!!.c_add3 + ", " + confirm_details!!.c_district + ", " +
                            confirm_details!!.c_state + ", " + confirm_details!!.c_pincode

                val new_per_address =
                    confirm_details!!.p_add1 + ", " + confirm_details!!.p_add2 + ", " + confirm_details!!.p_add3 + ", " + confirm_details!!.p_district + ", " +
                            confirm_details!!.p_state + ", " + confirm_details!!.p_pincode

                binding.currentAddress.text = new_address.toString()
                binding.permenentAddress.text = new_per_address.toString()
            }

        }

    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }


    fun validation_pop_up(context: Context, title: String) {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.mvvm_number_dialog)
        val body: TextView = dialog.findViewById(R.id.txt_dialog)
        body.text = title
        val yesBtn: TextView = dialog.findViewById(R.id.ok)
        yesBtn.setOnClickListener {
            dialog.dismiss()
            finish()
        }
        dialog.show()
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
            //finish()
        }
        d.show()
    }

    // exit the app alert pop -- >
    fun exitAppPopUp(context: Context, message: String?) {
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
            finish()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    fun getMutliSeviceNameString(multiServiceList: ArrayList<String>?): String {
        val array = ArrayList<String>()
        if (multiServiceList!!.size > 0) {
            for (item in multiServiceList.indices) {
                val purCode = multiServiceList[item]
                array.add(VContant.getServiceName(this, purCode))
            }
        }
        val servicenames = array.joinToString(", ")
        return servicenames
    }
}
