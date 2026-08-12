package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanEkyc.AadharModle.DoAadhaarResponse
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.getClassNameByPurCodeForTO
import com.nic.mparivahan.VahanServices.VahanModel.ChaangeOfAddressStatus
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.ServiceListTO
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiAdapter.VahanMultiSerAdapterTo
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiSelectInterface
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiSelectionViewModel
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServicRepository
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiService
import com.nic.mparivahan.VahanServices.VahanMultiService.VahanModelFactory
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer.DetailView.HypothecationTerminationViewDetails
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer.DetailView.IssueOfDuplicateDetailView
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer.TOBuyerApplication.TOBuyerModel.TOFetchApplicationDetails
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.MultiServiceDraftTO
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.MultiservicelayoutBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import java.util.Calendar

class TOBuyerSelectionScreen : AppCompatActivity(), MultiSelectInterface {
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var binding: MultiservicelayoutBinding
    lateinit var pDialog: ProgressDialog
    var cal = Calendar.getInstance()
    lateinit var change_ofAddress: ChaangeOfAddressStatus
    var state_code: String? = null
    lateinit var formated_date: String
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var applNo: String = ""
    var isFaceless: Boolean = false
    lateinit var languageKeySession: LanguageKeySession
    lateinit var viewModel: MultiSelectionViewModel
    lateinit var retrofitService: MultiService
    val serviceListArray: ArrayList<ServiceListTO> = ArrayList()
    var currentPurCode: String = "0"
    var CurrentPosition: Int = 0
    lateinit var selectionAdapter: VahanMultiSerAdapterTo
    var ToBuyerObject: TOFetchApplicationDetails? = null
    var getAddharrdetails: DoAadhaarResponse? = null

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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.multiservicelayout)
        binding = MultiservicelayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        languageKeySession = LanguageKeySession(this)
        retrofitService = MultiService.getInstance(this)
        viewModel =
            ViewModelProvider(this, VahanModelFactory(MultiServicRepository(retrofitService))).get(
                MultiSelectionViewModel::class.java
            )
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        applNo = intent.getStringExtra("applNo").toString()
        ToBuyerObject = intent.getSerializableExtra("Buyerdetails") as TOFetchApplicationDetails
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        off_code = intent.getStringExtra("off_code").toString()
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        rc_number = rcdetails.rc_regn_no.toString()
        try {
            if (intent.hasExtra("AadhaarDetails")) {
                getAddharrdetails =
                    intent.getSerializableExtra("AadhaarDetails") as DoAadhaarResponse
            }
            Log.e("TestDrive--> ", getAddharrdetails.toString())

        } catch (e: Exception) {
            e.printStackTrace()
        }

        languageKeySession = LanguageKeySession(this)
        state_code = rcdetails.state_cd
        binding.topHolder.multiServiceLabel.visibility = View.GONE
        val strUnderLine = SpannableString(rc_number)
        strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)

        binding.topHolder.vahanServiceLable.text = languageKeySession.getPrefsData(
            LanguageConstants.toBuyerHeader,
            "Transfer of Ownership" + "(Buyer)"
        ).toString()
        binding.topHolder.multiServiceLabel.text = strUnderLine
        binding.vahanRecyclerView.setLayoutManager(GridLayoutManager(this, 3))
        binding.topHolder.multiServiceLabel.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
            startActivity(intent)
        }

        if (ToBuyerObject != null) {
            init()
        }
        //  Submit - action - >
        binding.submitButton.setOnClickListener {
            try {
                val selectPurCode: ArrayList<String> = ArrayList<String>()
                for (item in serviceListArray.indices) {
                    if (serviceListArray[item].selectService == true) {
                        if (VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE.equals(serviceListArray[item].purposeCode.toString()) || VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE.equals(
                                serviceListArray[item].purposeCode.toString()
                            ) || (VContant.DUPLICATE_RC_PURPOSE_CODE.equals(serviceListArray[item].purposeCode.toString()) && serviceListArray[item].isEnable == true)
                        ) {
                            selectPurCode.add(serviceListArray[item].purposeCode.toString())
                        }
                    }
                }
                if (selectPurCode.size > 0) {
                    val sellerObj = ToBuyerObject
                    val multiServiceobj = MultiServiceDraftTO(
                        applNo,
                        sellerObj?.data?.authMode,
                        null,
                        "",
                        null,
                        sellerObj?.data?.durcdto,
                        null,
                        sellerObj?.data?.hptDto,
                        rcdetails.rc_off_cd!!.toInt(),
                        null,
                        sellerObj?.data?.purposeCode!!,
                        rc_number,
                        rcdetails.state_cd,
                        "B",
                        sellerObj.data.transferOwnershipDto,
                        null
                    )
                    Log.e("TestDrive--> ", getClassNameByPurCodeForTO(selectPurCode.get(0), "B"))

                    if (multiServiceobj.purposeCode.contains(VContant.DUPLICATE_RC_PURPOSE_CODE.toInt()) || multiServiceobj.purposeCode.contains(
                            VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE.toInt()
                        )
                    ) {
                        if (multiServiceobj.purposeCode.contains(VContant.DUPLICATE_RC_PURPOSE_CODE.toInt())) {
                            val intent = Intent(this, IssueOfDuplicateDetailView::class.java)
                            intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, selectPurCode)
                            intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiServiceobj)
                            intent.putExtra("AadhaarDetails", getAddharrdetails)
                            intent.putExtra("RC", rcdetails.rc_regn_no)
                            intent.putExtra("RcDetails", rcdetails)
                            intent.putExtra("off_code", rcdetails.rc_off_cd)
                            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                            startActivity(intent)
                        } else if (multiServiceobj.purposeCode.contains(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE.toInt())) {
                            val intent =
                                Intent(this, HypothecationTerminationViewDetails::class.java)
                            intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, selectPurCode)
                            intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiServiceobj)
                            intent.putExtra("AadhaarDetails", getAddharrdetails)
                            intent.putExtra("RC", rcdetails.rc_regn_no)
                            intent.putExtra("RcDetails", rcdetails)
                            intent.putExtra("off_code", rcdetails.rc_off_cd)
                            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                            startActivity(intent)
                        }
                    } else {
                        val intent = Intent()
                        val redirectClassname = Class.forName(
                            "com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer." + getClassNameByPurCodeForTO(
                                selectPurCode.get(0),
                                "B"
                            )
                        )
                        Log.d("Redirect Class", redirectClassname.toString())
                        intent.setClass(this, redirectClassname)
                        intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, selectPurCode)
                        intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiServiceobj)
                        intent.putExtra("AadhaarDetails", getAddharrdetails)
                        intent.putExtra("RC", rcdetails.rc_regn_no)
                        intent.putExtra("RcDetails", rcdetails)
                        intent.putExtra("off_code", rcdetails.rc_off_cd)
                        intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                        intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                        intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                        startActivity(intent)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        binding.resetButton.setOnClickListener {
            serviceListArray.clear()
            intList()
            selectionAdapter.notifyDataSetChanged()
        }

        binding.topHolder.mvvmBack.setOnClickListener {
            exitAppPopUp(
                this,
                languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }
    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    fun exitAppPopUp(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)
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

    fun init() {
        intList()
        selectionAdapter = VahanMultiSerAdapterTo(serviceListArray, this, this)
        binding.vahanRecyclerView.adapter = selectionAdapter
    }

    fun intList() {
        var isDuplicateRC: Boolean = false
        if (ToBuyerObject != null) {
            Log.e("PList", ToBuyerObject.toString())
            val sellerSelPurposeList = ToBuyerObject?.data?.purposeCode
            Log.d("Seller Pur List", sellerSelPurposeList.toString())
            for (item in sellerSelPurposeList?.indices!!) {
                if (!sellerSelPurposeList[item].toString()
                        .equals(VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE) && Utility.isNotNullEmpty(
                        state_code
                    ) && !state_code.equals("GJ", true)
                ) {
                    serviceListArray.add(ServiceListTO(sellerSelPurposeList[item], true, false))
                    if (sellerSelPurposeList[item].toString()
                            .equals(VContant.DUPLICATE_RC_PURPOSE_CODE)
                    ) {
                        isDuplicateRC = true
                    }
                }
            }
        }
        if (!isDuplicateRC && Utility.isNotNullEmpty(state_code) && !state_code.equals("GJ")) {
            serviceListArray.add(
                ServiceListTO(
                    VContant.DUPLICATE_RC_PURPOSE_CODE.toInt(),
                    false,
                    true
                )
            )
        }
        serviceListArray.add(
            ServiceListTO(
                VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE.toInt(),
                false,
                true
            )
        )
        serviceListArray.add(
            ServiceListTO(
                VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE.toInt(),
                true,
                false
            )
        )
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onSelectService(purposeCode: String?, position: Int) {
        currentPurCode = purposeCode!!
        CurrentPosition = position
        val purposeCodeList: ArrayList<String> = ArrayList<String>()
        if (serviceListArray.size > 0) {
            for (item in serviceListArray.indices) {
                if (serviceListArray[item].selectService == true) {
                    purposeCodeList.add(serviceListArray[item].purposeCode.toString())
                }
            }
            if (purposeCodeList.size == 0) {
                purposeCodeList.add(currentPurCode)
            }
            purposeCodeList.add(currentPurCode)
            val setPur: Set<String> = HashSet<String>(purposeCodeList)
            purposeCodeList.clear()
            purposeCodeList.addAll(setPur)
        } else {
            purposeCodeList.add(currentPurCode)
        }

        val serObj = ServiceListTO(currentPurCode.toInt(), false, true)
        val a1: Int = serviceListArray.indexOf(serObj)
        val erObj = ServiceListTO(currentPurCode.toInt(), true, true)
        serviceListArray.removeAt(a1)
        serviceListArray.add(a1, erObj)
        selectionAdapter.notifyDataSetChanged()
        // reqForCombination(rcdetails,purposeCodeList)
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onDeSelectService(purposeCode: String?, position: Int) {
        val serObj = ServiceListTO(purposeCode!!.toInt(), true, true)
        val a1: Int = serviceListArray.indexOf(serObj)
        val serObj1 = ServiceListTO(purposeCode.toInt(), false, true)
        serviceListArray[a1] = serObj1
        selectionAdapter.notifyDataSetChanged()
    }

    fun validate(context: Context, message: String?) {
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
            // finish()
        }
        d.show()
    }

    /*fun getArraylistForHeader(serviceListArray :ArrayList<ServiceList>):ArrayList<String>
    {
        var arrayList = ArrayList<String>()
        if(serviceListArray.size>0)
        {
            for(item in serviceListArray.indices)
            {
                arrayList.add(serviceListArray[item].purposeCode.toString())
            }
        }
        return arrayList
    }*/


}