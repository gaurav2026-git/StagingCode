package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerView

import android.app.Activity
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.SpannableString
import android.text.format.DateFormat
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.AdapterView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.Contstant.Companion.getCurrenTime
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanTransferofOwnerShipTo
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanLog.SaveVahanlog
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiSelectionViewModel
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServicRepository
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiService
import com.nic.mparivahan.VahanServices.VahanMultiService.VahanModelFactory
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.AadhaarVerification.ToGenerateOTPScreenForResult
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.MultiServiceDraftTO
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.TransferOwnershipDto
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOAdapter.OwnerCategoryAdapter
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOAdapter.OwnerShipTypeAdapter
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonRepository.TOCommonRepository
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonRepository.TOCommonViewFactory
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonService.TOCommonService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonViewModel.TOCommonViewModel
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeAdapter.TOPurposeAdapterNew
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeRepository.TOPurposeRepository
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeResponseData.Data
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeService.TOPurposeService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeService.TOPurposeViewFactory
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeViewModel.TOPurposeViewModel
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.ToCommonModel2.OwnerCatagory
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.ToCommonModel2.OwnerShipType
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.TransferOfOwnershipSellerBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale


class TransferOfOwnerShipActivitySeller : AppCompatActivity() {
    lateinit var binding: TransferOfOwnershipSellerBinding
    lateinit var viewModelTO: TOCommonViewModel
    lateinit var retrofitServiceTO: TOCommonService
    lateinit var viewModelPurposeTO: TOPurposeViewModel
    lateinit var retrofitServicePurposeTO: TOPurposeService
    var cal = Calendar.getInstance()
    public lateinit var formated_date: String
    var isFaceless: Boolean = false
    lateinit var rc_number: String
    lateinit var off_code: String
    lateinit var chasis_no: String
    lateinit var chasis_no5: String
    lateinit var reg_no: String
    lateinit var office_code: String
    lateinit var rcdetails: NrvDetails
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    lateinit var languageSession: LanguageKeySession
    lateinit var pDialog: ProgressDialog
    lateinit var purposeGet: String
    lateinit var ownershipTypeGet: String
    lateinit var newOwnerCatagoryGet: String

    lateinit var viewModelMulti: MultiSelectionViewModel
    lateinit var multiService: MultiService
    var serviceSelectionHashMap: HashMap<String, String> = HashMap()
    var multiServiceList: java.util.ArrayList<String>? = java.util.ArrayList<String>()
    var multiServiceobj: MultiServiceDraftTO? = null
    var draftObj: MultiServiceDraftTO? = null

    override fun onBackPressed() {
        VUtility.exitAppPopUp(
            this, languageSession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE, this.getString(
                    R.string.are_you_sure_you_want_to_leave
                )
            )
        )
    }

    val messageLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult())
        {
            Log.e("Test", "Working...")
            if (it.resultCode == Activity.RESULT_OK) {
                if (isFaceless) {
                    val ownerType = binding.ownershipType.selectedItem as OwnerShipType
                    val ownerCatagory = binding.newOwnerCategory.selectedItem as OwnerCatagory

                    val todraft = TransferOwnershipDto(
                        " ",
                        "A",
                        chasis_no5,
                        "",
                        "",
                        "",
                        0,
                        0,
                        rcdetails.state_cd.toString(),
                        binding.emailId.text.toString(),
                        binding.fatherHusbandName.text.toString(),
                        " ",
                        false,
                        binding.mobileNumber.text.toString(),
                        getCurrenTime(),
                        office_code.toInt(),
                        getCurrenTime(),
                        ownerCatagory.catgCode,
                        ownerCatagory.catgDescription,
                        ownerType.owCode,
                        ownerType.codeDescription,
                        " ",
                        binding.newOwnerName.text.toString(),
                        rcdetails.rc_owner_srNo?.plus(1)!!.toInt(),
                        binding.panNumber.text.toString(),
                        "",
                        "",
                        "",
                        0,
                        0,
                        "",
                        VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE.toInt(),
                        "SALE",
                        rcdetails.rc_regn_no,
                        binding.saleAmount.text.toString().toLong(),
                        binding.saleDate.text.toString(),
                        "",
                        rcdetails.state_cd.toString(),
                        getCurrenTime()
                    )

                    draftObj = multiServiceobj!!.copy(
                        transferOwnershipDto = todraft,
                        sellerOrBuyer = "S",
                        authMode = "A",
                        mobileNo = binding.mobileNumber.text.toString(),
                        stateCode = rcdetails.state_cd.toString()
                    )
                    val gson = Gson()
                    val requestParam = gson.toJson(draftObj)
                    pDialog.show()
                    viewModelMulti.sellerDraft(requestParam, isFaceless)

                } else {
                    val ownerType = binding.ownershipType.selectedItem as OwnerShipType
                    val ownerCatagory = binding.newOwnerCategory.selectedItem as OwnerCatagory
                    val todraft = TransferOwnershipDto(
                        " ",
                        "M",
                        chasis_no5,
                        "",
                        "",
                        "",
                        0,
                        0,
                        rcdetails.state_cd.toString(),
                        binding.emailId.text.toString(),
                        binding.fatherHusbandName.text.toString(),
                        " ",
                        false,
                        binding.mobileNumber.text.toString(),
                        getCurrenTime(),
                        office_code.toInt(),
                        getCurrenTime(),
                        ownerCatagory.catgCode,
                        ownerCatagory.catgDescription,
                        ownerType.owCode,
                        ownerType.codeDescription,
                        " ",
                        binding.newOwnerName.text.toString(),
                        rcdetails.rc_owner_srNo?.plus(1)!!.toInt(),
                        binding.panNumber.text.toString(),
                        "",
                        "",
                        "",
                        0,
                        0,
                        "",
                        VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE.toInt(),
                        "SALE",
                        rcdetails.rc_regn_no,
                        binding.saleAmount.text.toString().toLong(),
                        binding.saleDate.text.toString(),
                        "",
                        rcdetails.state_cd.toString(),
                        getCurrenTime()
                    )

                    draftObj = multiServiceobj!!.copy(
                        transferOwnershipDto = todraft,
                        sellerOrBuyer = "S",
                        authMode = "M",
                        mobileNo = binding.mobileNumber.text.toString(),
                        stateCode = rcdetails.state_cd.toString()
                    )
                    val gson = Gson()
                    val requestParam = gson.toJson(draftObj)
                    pDialog.show()
                    viewModelMulti.sellerDraft(requestParam, isFaceless)
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = TransferOfOwnershipSellerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        multiService = MultiService.getInstance(this)
        viewModelMulti =
            ViewModelProvider(this, VahanModelFactory(MultiServicRepository(multiService))).get(
                MultiSelectionViewModel::class.java
            )
        vahanTransferofOwnerShipTo(this, binding)
        retrofitServiceTO = TOCommonService.getInstance(this)
        retrofitServicePurposeTO = TOPurposeService.getInstance(this)
        languageSession = LanguageKeySession(this)
        off_code = intent.getStringExtra("off_code").toString()
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        multiServiceobj =
            intent.getSerializableExtra(VContant.MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraftTO
        multiServiceList =
            intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as java.util.ArrayList<String>?

        chasis_no = rcdetails.rc_chasi_no.toString()
        Log.d("Chassis No", chasis_no)
        office_code = rcdetails.rc_off_cd.toString()
        reg_no = rcdetails.rc_regn_no.toString()
        chasis_no5 = chasis_no.substring(chasis_no.length - 5)
        languageSession = LanguageKeySession(this)
        binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
            LanguageConstants.toSellerHeader,
            "Transfer of Ownership" + "(Seller)"
        ).toString()
        binding.topHolder.multiServiceLabel.visibility = View.VISIBLE
        binding.topHolder.multiServiceLabel.text = rc_number
        val strUnderLine = SpannableString(rc_number)
        strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)
        binding.topHolder.multiServiceLabel.text = strUnderLine
        binding.topHolder.multiServiceLabel.setOnClickListener(View.OnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        })

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            languageSession.getPrefsData(
                LanguageConstants.label_challan_please_wait, this.getString(
                    R.string.loading_msg
                )
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModelTO =
            ViewModelProvider(this, TOCommonViewFactory(TOCommonRepository(retrofitServiceTO))).get(
                TOCommonViewModel::class.java
            )

        viewModelPurposeTO = ViewModelProvider(
            this,
            TOPurposeViewFactory(TOPurposeRepository(retrofitServicePurposeTO))
        )[TOPurposeViewModel::class.java]


        val dateSetListenerNominee =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                val myFormat = "dd-MM-yyyy"
                val sdf = SimpleDateFormat(myFormat, Locale.US)

                val day = DateFormat.format("dd", cal.getTime()) as String
                val month = DateFormat.format("MM", cal.getTime()) as String
                val year = DateFormat.format("yyyy", cal.getTime()) as String
                formated_date = year + "-" + month + "-" + day
                binding.saleDate.text = formated_date.toString()

            }
        binding.saleDate.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                this@TransferOfOwnerShipActivitySeller,
                dateSetListenerNominee,
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            )
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)
        }

        try {
            pDialog.show()
            viewModelTO.getCommonData()
        } catch (e: Exception) {
            e.printStackTrace()
        }
        try {
            viewModelPurposeTO.getPuroposeData(rcdetails.state_cd.toString())
        } catch (e: Exception) {
            e.printStackTrace()
        }

        binding.topHolder.mvvmBack.setOnClickListener {
            VUtility.exitAppPopUp(
                this,
                languageSession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )
        }

        viewModelTO.commonLiveDataSuccess.observe(this) {
            pDialog.dismiss()
            try {
                val serialno = rcdetails.rc_owner_srNo?.plus(1)
                binding.enterNewOwner.setText(serialno.toString())
                val ownerCategoryList: ArrayList<OwnerCatagory> = it.data.ownerCatagory
                ownerCategoryList.add(0, OwnerCatagory(0, "Select Owner Category"))
                val adapter = OwnerCategoryAdapter(this, ownerCategoryList)
                binding.newOwnerCategory.adapter = adapter

                val ownerShipTypeList: ArrayList<OwnerShipType> = it.data.ownerShipType
                ownerShipTypeList.add(0, OwnerShipType("Select Ownership Type", 0))
                val adapteroownerShipType = OwnerShipTypeAdapter(this, ownerShipTypeList)
                binding.ownershipType.adapter = adapteroownerShipType

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModelTO.commonLiveDataFailure.observe(this) {
            pDialog.dismiss()
        }
        viewModelPurposeTO.purposeLiveDataSuccess.observe(this) {
            try {
                val purposeList: ArrayList<Data>? = it.data
                purposeList?.add(0, Data(0, "Select Purpose", "0"))
                val adapterpurpose = TOPurposeAdapterNew(this, purposeList)
                binding.purpose.adapter = adapterpurpose
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        binding.purpose.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                purposeGet = parent?.getItemAtPosition(position).toString()
                Log.e("whichPurpose", purposeGet)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {

            }

        }
        binding.ownershipType.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                ownershipTypeGet = parent?.getItemAtPosition(position).toString()
                Log.e("whichPurpose2", ownershipTypeGet)

            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }

        }
        binding.newOwnerCategory.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    newOwnerCatagoryGet = parent?.getItemAtPosition(position).toString()
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {

                }
            }

        binding.nextPage.setOnClickListener {

            val ownerType = binding.ownershipType.selectedItem as OwnerShipType
            var ownerCatagory = binding.newOwnerCategory.selectedItem as OwnerCatagory
            if (binding.purpose.selectedItemPosition == 0) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.TO_VALIDATION_PURPOSE, this.getString(
                            R.string.to_validation_purpose
                        )
                    ), Toast.LENGTH_SHORT
                ).show()

            } else if (binding.ownershipType.selectedItemPosition == 0) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.TO_VALIDATION_OWNERSHIPTYPE, this.getString(
                            R.string.to_validation_ownershipType
                        )
                    ), Toast.LENGTH_SHORT
                ).show()

            } else if (binding.newOwnerCategory.selectedItemPosition == 0) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.TO_VALIDATION_NEWOWNERCAT, this.getString(
                            R.string.to_validation_newOwnerCat
                        )
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (binding.newOwnerName.text.length < 2) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.TO_VALIDATION_NEWOWNERNAME, this.getString(
                            R.string.to_validation_newOwnerName
                        )
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (binding.fatherHusbandName.text.length == 0 && ownerType.codeDescription.equals(
                    "INDIVIDUAL",
                    true
                )
            ) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_FATHER_HUSBAND_NAME, this.getString(
                            R.string.please_enter_father_husband_name
                        )
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (binding.saleAmount.text.length < 1) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.TO_VALIDATION_SALEAMOUNT, this.getString(
                            R.string.to_validation_saleAmount
                        )
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (binding.saleAmount.text.toString().get(0).equals('0', true)) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_VALID_SALE_AMOUNT, this.getString(
                            R.string.please_enter_valid_sale_amount
                        )
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (binding.saleDate.text.length < 2) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.TO_VALIDATION_SALEDATE, this.getString(
                            R.string.please_enter_valid_sale_amount
                        )
                    ), Toast.LENGTH_SHORT
                ).show()

            } else if (!UtilityUserAccout.isMobileValid(binding.mobileNumber.text.toString())) {
                val toast = Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.LABEL_ENTER_VALID_MOBILE_NO, this.getString(
                            R.string.please_enter_the_valid
                        )
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()
            } else if (binding.emailId.length() > 0 && !UtilityUserAccout.isValidString(binding.emailId.text.toString())) {
                val toast = Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.LABLE_LOG_ENTR_VALID_EMAIL, this.getString(
                            R.string.label_log_entr_valid_email
                        )
                    ), Toast.LENGTH_LONG
                )
                toast.show()
            } else {
                if (isFaceless) {
                    serviceSelectionHashMap[VContant.TRANFER_OF_OWNERSHIP] =
                        VContant.TRANFER_OF_OWNERSHIP_CODE
                    val intent = Intent(this, ToGenerateOTPScreenForResult::class.java)
                    intent.putExtra("stateCd", rcdetails.state_cd)
                    intent.putExtra("off_code", off_code)
                    intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    intent.putExtra("RcDetails", rcdetails)
                    intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
                    intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
                    intent?.putExtra("MobNo", binding.mobileNumber.text.toString())
                    intent.putExtra("ServiceName", "Transfer of OwnerShip (Seller)")
                    messageLauncher.launch(intent)
                } else {
                    val intent = Intent(this, ToGenerateOTPScreenForResult::class.java)
                    intent.putExtra("stateCd", rcdetails.state_cd)
                    intent.putExtra("off_code", off_code)
                    intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    intent.putExtra("RcDetails", rcdetails)
                    intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
                    intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
                    intent?.putExtra("MobNo", binding.mobileNumber.text.toString())
                    intent.putExtra("ServiceName", "Transfer of OwnerShip (Seller)")
                    messageLauncher.launch(intent)
                }
            }
        }

        binding.resetPage.setOnClickListener {
            binding.newOwnerName.setText("")
            binding.fatherHusbandName.setText("")
            binding.saleAmount.setText("")
            binding.panNumber.setText("")
            binding.emailId.setText("")
            binding.mobileNumber.setText("")
        }

        viewModelMulti.SellerResponseLivedata.observe(this)
        {
            pDialog.dismiss()
            if (it.apiMessage?.statusCode == 200) {
                try {
                    SaveVahanlog.SaveVahanLogService(
                        this,
                        rcdetails,
                        isFaceless,
                        it.data?.applNo.toString(),
                        "5",
                        rc_number.substring(0, 4)
                    )
                } catch (e: Exception) {
                    e.printStackTrace()
                }

                val intent = Intent(this, TransferOfOwnerShipConfirmationScreen::class.java)
                intent.putExtra(VContant.APP_NO, it.data?.applNo)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, multiServiceList)
                startActivity(intent)
                finishAffinity()
            } else {
                validate(this, it.apiMessage?.developerMessage)
            }
        }

        viewModelMulti.SellerResponseLivedataError.observe(this)
        {
            pDialog.dismiss()
            if (!it.equals("error", ignoreCase = true)) {
                validate(this, it)
            } else {
                validate(this, it)
            }
        }
    }

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView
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