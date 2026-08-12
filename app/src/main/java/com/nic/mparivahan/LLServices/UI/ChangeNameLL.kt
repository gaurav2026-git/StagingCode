package com.nic.mparivahan.LLServices.UI

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.widget.*
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.*
import com.nic.mparivahan.ClServices.Pojo.NewClPojo.SpinnerPojo
import com.nic.mparivahan.ClServices.View.NewCl.ClAdapters.NewClAdapter
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.*
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant.Companion.LL_CHANGE_NAME
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.LLMainScreen.LlApplicationNumber
import com.nic.mparivahan.LLMainScreen.LlDetails
import com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails.FetchLlDetails
import com.nic.mparivahan.LLServices.LlInterface
import com.nic.mparivahan.LLServices.LlModelFactory
import com.nic.mparivahan.LLServices.LlRepo
import com.nic.mparivahan.LLServices.LlViewModel
import com.nic.mparivahan.LLServices.SubmitServiceAssets.ChangeOfNameReq
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityChangeNameLlBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.model.duplicatedl.ReasonsMasterItem
import com.nic.mparivahan.dlservices.ui.sharedvm.DLSharedVM
import com.nic.mparivahan.dlservices.widget.CustomWegetLayout
import com.nic.mparivahan.dlservices.widget.StringPickerDialog
import java.text.SimpleDateFormat

class ChangeNameLL : BaseActivity() {

   lateinit var mBinding: ActivityChangeNameLlBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var sarathiSession: SarthiSession

    lateinit var llDetails: FetchLlDetails

    lateinit var mLlViewModel: LlViewModel
    lateinit var mLlInterface: LlInterface

    private lateinit var viewModel: DLSharedVM
    private var mReasonList: List<ReasonsMasterItem?>? = null
    private lateinit var langSession: LanguageKeySession
    private lateinit var sarthiSession: SarthiSession

    var code: Int = 0
    var relationCode: String = ""
    private lateinit var Mobile_no: String


    var form1FlagDLserReq: String = MultiServiceConstants.N
    var submitFormOne: String = MultiServiceConstants.N
    var aString: String = ""
    var bString: String = ""
    var cString: String = ""
    var dString: String = ""
    var eString: String = ""
    var fString: String = ""
    var gString: String = MultiServiceConstants.N

    private lateinit var selectedRtoCd: String
    private lateinit var selectedRtoName: String

    lateinit var mFormEligVM: FormEligVM
    lateinit var mFormsInterface: FromEligCheck

    lateinit var mSubmitFormVM: SubmitFormVM
    lateinit var mSubmitInterface: SubmitInterface

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_change_name_ll)

        mBinding = ActivityChangeNameLlBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        mContext = this@ChangeNameLL
        LanguageChange.changeNameInLl(this, mBinding)
        sarathiSession = SarthiSession(mContext)
        initFun()
        clickListner()

        mBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        mBinding.reset.setOnClickListener {
            finish()
        }

        mSubmitFormVM.mSubmitResponse.observe(this) {
            pDialog.dismiss()
            try {
                if (it.status_code == MultiServiceConstants.DZ) {
                    submitFormOne = MultiServiceConstants.Y
                    mBinding.idNextService.text = langSession.getPrefsData(
                            LanguageConstants.VAHAN_BTN_SUBMIT, MultiServiceConstants.Submit
                    )
                    pop_up_msg(it.foneObject[0].msg)
                } else {
                    pop_up_finish(it.foneObject[0].msg)
                }
            } catch (e: Exception) {

            }
        }

        mSubmitFormVM.errorMessage.observe(this) {
            pDialog.dismiss()
            pop_up_msg(
                    langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            getString(R.string.unable_to_get_details)
                    )
            )
        }


        viewModel.getReasonsTransWise.observe(this) {
            pDialog.dismiss()
            try {
                if (it.statusCode.equals(MultiServiceConstants.DZ)) {
                    mReasonList = it.reasonsMaster
                } else {
                    pop_up_msg(it.statusDesc)
                }
            } catch (e: Exception) {
                Toast.makeText(
                        this, langSession.getPrefsData(LanguageConstants.SERVICE_NOT_AVAIL, "")!!,
                        Toast.LENGTH_LONG
                ).show()
                e.printStackTrace()
            }

        }


        mLlViewModel.mSubmitLlServiceAPI.observe(this) {
            mBinding.idNextService.setInProgress(false)
            try {
                if (!it.applicationNumber.toString().isNullOrEmpty()) {
                    val intent = Intent(this, LlApplicationNumber::class.java)

                    intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                    intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
                    intent.putExtra(MultiServiceConstants.selectedRtoCd, selectedRtoCd)
                    intent.putExtra(MultiServiceConstants.selectedRtoName, selectedRtoName)
                    intent.putExtra(MultiServiceConstants.appNumber, it.applicationNumber.toString())

                    startActivity(intent)
                }
            } catch (e: Exception) {
            }
        }

        mLlViewModel.errorM.observe(this) {
            mBinding.idNextService.setInProgress(false)
            pop_up_msg(
                    langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            getString(R.string.unable_to_get_details)
                    )
            )

        }

        mBinding.txtFnameVal.addTextChangedListener(
                object : TextWatcher {
                    override fun beforeTextChanged(
                            s: CharSequence?,
                            start: Int,
                            count: Int,
                            after: Int
                    ) {

                    }

                    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                        if (s!!.isNotEmpty()
                        ) {
                            if (mBinding.txtMnameVal.text.toString().isNotEmpty()) {
                                mBinding.txtFullNameVal.setText(
                                        s.toString() + " " + mBinding.txtMnameVal.text.toString() + " " + mBinding.txtLastNameVal.text.toString()
                                )
                            } else
                                mBinding.txtFullNameVal.setText(
                                        s.toString() + " " + mBinding.txtMnameVal.text.toString() + mBinding.txtLastNameVal.text.toString()
                                )
                        }
                    }

                    override fun afterTextChanged(s: Editable?) {

                    }

                }
        )

        mBinding.txtMnameVal.addTextChangedListener(
                object : TextWatcher {
                    override fun beforeTextChanged(
                            s: CharSequence?,
                            start: Int,
                            count: Int,
                            after: Int
                    ) {

                    }

                    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                        if (s.toString().isNotEmpty()
                        ) {
                            mBinding.txtFullNameVal.setText(
                                    mBinding.txtFnameVal.text.toString() + " " + s.toString() + " " + mBinding.txtLastNameVal.text.toString()
                            )
                        }
                    }

                    override fun afterTextChanged(s: Editable?) {

                    }

                }
        )


        mBinding.txtLnameVal.addTextChangedListener(
                object : TextWatcher {
                    override fun beforeTextChanged(
                            s: CharSequence?,
                            start: Int,
                            count: Int,
                            after: Int
                    ) {

                    }

                    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                        if (s.toString().isNotEmpty()
                        ) {
                            if (mBinding.txtMnameVal.text.toString().isNotEmpty()) {
                                mBinding.txtFullNameVal.setText(
                                        mBinding.txtFnameVal.text.toString() + " " + mBinding.txtMnameVal.text.toString() + " " + s.toString()
                                )
                            } else {
                                mBinding.txtFullNameVal.setText(
                                        mBinding.txtFnameVal.text.toString() + " " + mBinding.txtMnameVal.text.toString() + s.toString()
                                )
                            }
                        }
                    }

                    override fun afterTextChanged(s: Editable?) {

                    }

                }
        )

        multiService()


    }

    private fun multiService() {
        try {
            mBinding.tvLlDetails.visibility = View.GONE
            mBinding.tvViewDetails.visibility = View.GONE

            mBinding.multiHead.serviceLabel.text = sarathiSession.getName()
            mBinding.multiHead.serviceLabelDl.paintFlags = mBinding.multiHead.serviceLabelDl.paintFlags or Paint.UNDERLINE_TEXT_FLAG
            mBinding.multiHead.serviceLabelDl.text = llDetails.learningLicence.trim()

            mBinding.multiHead.serviceLabelDl.setOnClickListener {
                try {
                    val intent = Intent(this, LlDetails::class.java)
                    intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                    startActivity(intent)
                } catch (e: Exception) {

                }
            }

        } catch (e: Exception) {

        }

    }

    private fun clickListner() {

        mBinding.tvViewDetails.setOnClickListener {
            try {
                val intent = Intent(this, LlDetails::class.java)
                intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                startActivity(intent)
            } catch (e: Exception) {
            }
        }

        mBinding.idNextService.setOnClickListener {

            if (mBinding.txtFnameVal.text.isNullOrEmpty()) {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                        getString(R.string.enter_first_name)), Toast.LENGTH_SHORT
                ).show()
            } else if (mBinding.txtFnameVal.text.length < 3) {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.enter_valid_3_first_name,
                        getString(R.string.enter_valid_3_first_name)), Toast.LENGTH_SHORT
                ).show()
            }
//            else if(mBinding.txtLnameVal.text.isNullOrEmpty()){
//                Toast.makeText(
//                    this, langSession.getPrefsData(
//                        LanguageConstants.PLEASE_ENTER_LAST_NAME,
//                        getString(R.string.enter_last_name)), Toast.LENGTH_SHORT
//                ).show()
//            }
            else if (mBinding.txtLnameVal.text.isNotEmpty() && mBinding.txtLnameVal.text.length < 3) {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.enter_valid_3_last_name,
                        getString(R.string.enter_valid_3_last_name)), Toast.LENGTH_SHORT
                ).show()
            } else if (mBinding.txtFullNameVal.text.isNullOrEmpty() || mBinding.txtFullNameVal.text.length < 3) {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.enter_valid_3_full_name,
                        getString(R.string.enter_valid_3_full_name)), Toast.LENGTH_SHORT
                ).show()
            } else if (relationCode == MultiServiceConstants.ZERO) {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.pls_enter_relation,
                        "Please enter relation"), Toast.LENGTH_SHORT
                ).show()

            } else if (mBinding.txtNameVal.text.isNullOrEmpty()) {
                Toast.makeText(
                        this, langSession.getPrefsData(LanguageConstants.PLEASE_ENTER_REL_FIRST_NAME,
                        getString(R.string.rel_first_name)), Toast.LENGTH_SHORT
                ).show()
            } else if (mBinding.txtNameVal.text.length < 3) {
                Toast.makeText(
                        this, langSession.getPrefsData(LanguageConstants.enter_valid_rel_3_first_name,
                        getString(R.string.enter_valid_rel_3_first_name)), Toast.LENGTH_SHORT
                ).show()
            }
//            else if(mBinding.txtLastNameVal.text.isNullOrEmpty()){
//                Toast.makeText(
//                    this, langSession.getPrefsData(LanguageConstants.PLEASE_ENTER_REL_LAST_NAME,
//                        getString(R.string.rel_last_name)), Toast.LENGTH_SHORT
//                ).show()
//            }
            else if (mBinding.txtLastNameVal.text.isNotEmpty() && mBinding.txtLastNameVal.text.length < 3) {
                Toast.makeText(
                        this, langSession.getPrefsData(LanguageConstants.enter_valid_rel_3_last_name,
                        getString(R.string.enter_valid_rel_3_last_name)), Toast.LENGTH_SHORT
                ).show()
            } else {
                if (CheckConnection.checkForInternet(this)) {

                    try {
                        mBinding.idNextService.setInProgress(true)
                        var request = generateData()
                        mLlViewModel.submitChangeNameService(this@ChangeNameLL, request)

                    } catch (e: Exception) {

                    }

//                    if (form1FlagDLserReq.equals(
//                            "YES",
//                            true
//                        ) && (submitFormOne.equals("N", true))
//                    ) {
//                        pop_up_form()
//                    } else {
//                        mBinding.idNextService.setInProgress(true)
//                        var request = generateData()
//                        mLlViewModel.submitChangeNameService(request)
//                    }
                } else {
                    Toast.makeText(
                            mContext,
                            langSession.getPrefsData(
                                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                    getString(R.string.kindly_check_your_internet_connection)
                            ),
                            Toast.LENGTH_LONG
                    ).show()
                }

            }
        }

        mBinding.idChangeDobReason.setOnClickListener {
            openReasonPicker()
        }
    }

    private fun generateData(): ChangeOfNameReq {

        var requestValue = ArrayList<String>()
        requestValue.add(MultiServiceConstants.changeOfName)

        var mdlName = ""
        var swdName = ""

        mdlName = if (mBinding.txtMnameVal.text.toString().trim().isNullOrEmpty()) {
            ""
        } else {
            mBinding.txtMnameVal.text.toString().trim()
        }

        swdName = if (mBinding.txtMdNameVal.text.toString().trim().isNullOrEmpty()) {
            ""
        } else {
            mBinding.txtMdNameVal.text.toString().trim()
        }

        var effectiveDate = SimpleDateFormat("dd-MM-yyyy").format(System.currentTimeMillis())


        return ChangeOfNameReq(
                MultiServiceConstants.UmangOD,
                MultiServiceConstants.OD_Dig,
                MultiServiceConstants.OD_IP,
                MultiServiceConstants.SarathiMobileService,
                llDetails.learningLicence.trim(),
                llDetails.DateOfBirth.trim(),
                llDetails.State.stCd,
                selectedRtoCd,
                MultiServiceConstants.NA,
                mBinding.txtFullNameVal.text.toString().trim(),
                mBinding.txtFnameVal.text.toString().trim(),
                mdlName,
                mBinding.txtLnameVal.text.toString().trim(),
                relationCode,
                mBinding.txtNameVal.text.toString().trim(),
                swdName,
                mBinding.txtLastNameVal.text.toString().trim(),
                mBinding.idChangeDobReason.text.toString(),
                effectiveDate,
                MultiServiceConstants.changeOfName,
                requestValue
        )
    }

    private fun initFun() {

        langSession = LanguageKeySession(this@ChangeNameLL)
        sarthiSession = SarthiSession(this@ChangeNameLL)

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
                langSession.getPrefsData(
                        LanguageConstants.label_challan_please_wait, MultiServiceConstants.pls_wait
                )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        mBinding.tvViewDetails.paintFlags = mBinding.tvViewDetails.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        mBinding.mHeader.serviceLabel.text = sarthiSession.getName()

        viewModel = ViewModelProvider(this)[DLSharedVM::class.java]

        try {
            Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
            llDetails = intent.getSerializableExtra(MultiServiceConstants.LLDetails) as FetchLlDetails
            selectedRtoCd = intent.getStringExtra(MultiServiceConstants.selectedRtoCd).toString()
            selectedRtoName = intent.getStringExtra(MultiServiceConstants.selectedRtoName).toString()
            mBinding.tvLlDetails.text = "LL No. : " + llDetails.learningLicence.trim()


            //mBinding.txtFullNameVal.setText(llDetails.FullName.trim())
        } catch (e: Exception) {
        }

        mLlInterface = LlInterface.getInstance(mContext)

        mLlViewModel = ViewModelProvider(
                this,
                LlModelFactory(LlRepo(mLlInterface))
        ).get(LlViewModel::class.java)


        var mRelationPojo = java.util.ArrayList<SpinnerPojo>()

        mRelationPojo.add(0, SpinnerPojo(MultiServiceConstants.ZERO, MultiServiceConstants.SEL_REL))
        mRelationPojo.add(1, SpinnerPojo(MultiServiceConstants.F, MultiServiceConstants.Father_name))
        mRelationPojo.add(2, SpinnerPojo(MultiServiceConstants.M, MultiServiceConstants.Mother_name))
        mRelationPojo.add(3, SpinnerPojo(MultiServiceConstants.H, MultiServiceConstants.Husband_Name))
        mRelationPojo.add(3, SpinnerPojo(MultiServiceConstants.G, MultiServiceConstants.Guardian_Name))

        val relationAdapter = NewClAdapter(this, mRelationPojo as java.util.ArrayList<SpinnerPojo?>?)
        mBinding.spnRelStatus.adapter = relationAdapter

        mBinding.spnRelStatus.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
            ) {
                relationCode = mRelationPojo[i].code
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }


        if (CheckConnection.checkForInternet(this)) {
            pDialog.show()
            viewModel.getReasonsTransWise(LL_CHANGE_NAME)
        } else {
            Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            getString(R.string.unable_to_get_details)
                    ),
                    Toast.LENGTH_SHORT
            ).show()
        }

        mFormsInterface = FromEligCheck.getInstanceFormOne(this@ChangeNameLL)

        mFormEligVM = ViewModelProvider(
                this,
                FormEligFactory(FormElRepo(mFormsInterface))
        ).get(FormEligVM::class.java)

        var request = checkFormData()
        mFormEligVM.formOneVM(request)

        mFormEligVM.mFormOnePojo.observe(this) {
            try {
                form1FlagDLserReq = it.form1FlagDLserReq
                if (form1FlagDLserReq == MultiServiceConstants.YES) {
                    mBinding.idNextService.text = langSession.getPrefsData(
                            LanguageConstants.BTN_DL_SERV_NEXT, MultiServiceConstants.Next
                    )
                } else {
                    mBinding.idNextService.text = langSession.getPrefsData(
                            LanguageConstants.VAHAN_BTN_SUBMIT, MultiServiceConstants.Submit
                    )
                }
            } catch (e: Exception) {
            }
        }

        mSubmitInterface = SubmitInterface.submitFormInstance(this@ChangeNameLL)

        mSubmitFormVM = ViewModelProvider(
                this,
                SubmitFormFactory(SubmitFormRepo(mSubmitInterface))
        ).get(SubmitFormVM::class.java)

    }

    fun pop_up_msg(message: String?) {
        message?.let {
            sarathiCustomDailog(
                    langSession.getPrefsData(
                            LanguageConstants.NEXTPARIVAHAN,
                            getString(R.string.app_name)
                    )!!, it, 1,
                    langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
            ) {}
        }
    }

    private fun openReasonPicker() {

        val reasons: java.util.ArrayList<String> = java.util.ArrayList()
        mReasonList?.forEach { reasons.add(it?.reasonName.toString()) }

        val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.Select_Reason, reasons)
        stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.ReasonPicker)

        stringPickerDialog.setOnSelectedListener(object : StringPickerDialog.OnSelectedListener {
            override fun onSelect(`val`: String?, which: Int) {
                code = mReasonList?.get(which)?.reasonCode!!
                mBinding.idChangeDobReason.setText(`val`)
                mBinding.idChangeDobReason.contentDescription = "" + code

            }
        })
    }

    private fun pop_up_form() {
        val d = Dialog(this)
        d.setContentView(R.layout.declaration_form)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        var nextRequest = d.findViewById(R.id.next_request) as CustomWegetLayout

        val aY = d.findViewById(R.id.a_y) as RadioButton
        val bY = d.findViewById(R.id.b_y) as RadioButton
        val cY = d.findViewById(R.id.c_y) as RadioButton
        val dY = d.findViewById(R.id.d_y) as RadioButton
        val eY = d.findViewById(R.id.e_y) as RadioButton
        val fY = d.findViewById(R.id.f_y) as RadioButton

        val aN = d.findViewById(R.id.a_n) as RadioButton
        val bN = d.findViewById(R.id.b_n) as RadioButton
        val cN = d.findViewById(R.id.c_n) as RadioButton
        val dN = d.findViewById(R.id.d_n) as RadioButton
        val eN = d.findViewById(R.id.e_n) as RadioButton
        val fN = d.findViewById(R.id.f_n) as RadioButton

        val form_dec_check = d.findViewById(R.id.form_dec_check) as CheckBox

        aY.setOnClickListener {
            aY.isChecked = true
            aN.isChecked = false
            aString = MultiServiceConstants.Y
        }

        bY.setOnClickListener {
            bY.isChecked = true
            bN.isChecked = false
            bString = MultiServiceConstants.Y
        }

        cY.setOnClickListener {
            cY.isChecked = true
            cN.isChecked = false
            cString = MultiServiceConstants.Y
        }

        dY.setOnClickListener {
            dY.isChecked = true
            dN.isChecked = false
            dString = MultiServiceConstants.Y
        }

        eY.setOnClickListener {
            eY.isChecked = true
            eN.isChecked = false
            eString = MultiServiceConstants.Y
        }

        fY.setOnClickListener {
            fY.isChecked = true
            fN.isChecked = false
            fString = MultiServiceConstants.Y
        }

        aN.setOnClickListener {
            aN.isChecked = true
            aY.isChecked = false
            aString = MultiServiceConstants.N
        }

        bN.setOnClickListener {
            bN.isChecked = true
            bY.isChecked = false
            bString = MultiServiceConstants.N
        }

        cN.setOnClickListener {
            cN.isChecked = true
            cY.isChecked = false
            cString = MultiServiceConstants.N
        }

        dN.setOnClickListener {
            dN.isChecked = true
            dY.isChecked = false
            dString = MultiServiceConstants.N
        }

        eN.setOnClickListener {
            eN.isChecked = true
            eY.isChecked = false
            eString = MultiServiceConstants.N
        }

        fN.setOnClickListener {
            fN.isChecked = true
            fY.isChecked = false
            fString = MultiServiceConstants.N
        }

        nextRequest.setOnClickListener {

            if (aString == "") {
                pop_up_form_valid(
                        mContext, MultiServiceConstants.Point_A
                )
            } else if (bString == "") {
                pop_up_form_valid(
                        mContext, MultiServiceConstants.Point_B
                )
            } else if (cString == "") {
                pop_up_form_valid(
                        mContext, MultiServiceConstants.Point_C
                )
            } else if (dString == "") {
                pop_up_form_valid(
                        mContext, MultiServiceConstants.Point_D
                )
            } else if (eString == "") {
                pop_up_form_valid(
                        mContext,
                        MultiServiceConstants.Point_E
                )
            } else if (fString == "") {
                pop_up_form_valid(
                        mContext,
                        MultiServiceConstants.Point_F
                )
            } else if (!form_dec_check.isChecked) {
                pop_up_form_valid(
                        mContext, MultiServiceConstants.declaration_confirmation
                )
            } else {
                d.dismiss()
                pDialog.show()
                var req = generateFormData()
                mSubmitFormVM.formViewModel(req)
            }
        }
        d.show()
    }

    private fun pop_up_form_valid(context: Context?, message: String?) {
        val d = Dialog(context!!)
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

    private fun checkFormData(): FormOneRequest {

        var requestValue = ArrayList<Int>()
        requestValue.add(574)

        return FormOneRequest(
                MultiServiceConstants.mobSARATHI,
                MultiServiceConstants.CON_PWD,
                MultiServiceConstants.CON_IP,
                MultiServiceConstants.sarathiservice,
                selectedRtoCd.trim(),
                requestValue
        )
    }

    private fun generateFormData(): SubmitRequest {

        var requestValue = ArrayList<String>()

        for (c in llDetails.covobj.indices) {
            requestValue.add(llDetails.covobj[c].covAbbr.trim())
        }

        return SubmitRequest(
                MultiServiceConstants.CON_ID_,
                MultiServiceConstants.CON_PWD_,
                MultiServiceConstants.CON_IP_,
                MultiServiceConstants.CON_NAME,
                llDetails.State.stCd,
                "G", "", llDetails.learningLicence.trim(),
                aString, bString, cString, dString, eString, fString, gString, "Y",
                requestValue
        )
    }


    fun pop_up_finish(message: String?) {
        val d = Dialog(this@ChangeNameLL)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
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
            val intent = Intent(this, DashBoard::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()

        }
        d.show()
    }

}