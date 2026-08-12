package com.nic.mparivahan.LLServices.UI

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.*
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.*
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.LLMainScreen.LlApplicationNumber
import com.nic.mparivahan.LLMainScreen.LlDetails
import com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails.FetchLlDetails
import com.nic.mparivahan.LLServices.LlInterface
import com.nic.mparivahan.LLServices.LlModelFactory
import com.nic.mparivahan.LLServices.LlRepo
import com.nic.mparivahan.LLServices.LlViewModel
import com.nic.mparivahan.LLServices.SubmitServiceAssets.DuplicateLlRequest
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityDuplicateLlBinding
import com.nic.mparivahan.dlservices.widget.CustomWegetLayout

class DuplicateLL : AppCompatActivity() {

    lateinit var mBinding: ActivityDuplicateLlBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var session: LanguageKeySession
    lateinit var sarathiSession: SarthiSession

    lateinit var mLlViewModel: LlViewModel
    lateinit var mLlInterface: LlInterface
    lateinit var langSession: LanguageKeySession
    lateinit var llDetails: FetchLlDetails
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

    lateinit var mSubmitFormVM: SubmitFormVM
    lateinit var mSubmitInterface: SubmitInterface

    lateinit var mFormEligVM: FormEligVM
    lateinit var mFormsInterface: FromEligCheck

    private lateinit var selectedRtoCd: String
    private lateinit var selectedRtoName: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_duplicate_ll)

        mBinding = ActivityDuplicateLlBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        initFun()
        clickEvents()
        LanguageChange.duplicateLl(this, mBinding)

        mBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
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
                    intent.putExtra(MultiServiceConstants.appNumber, it.applicationNumber)
                    startActivity(intent)
                }
            } catch (e: Exception) {
            }
        }

        mLlViewModel.errorM.observe(this) {
            mBinding.idNextService.setInProgress(false)
            pop_up_msg(
                this@DuplicateLL,
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )

        }

        mSubmitFormVM.mSubmitResponse.observe(this) {
            pDialog.dismiss()
            try {
                if (it.status_code == MultiServiceConstants.DZ) {
                    submitFormOne = MultiServiceConstants.Y
                    mBinding.idNextService.text = langSession.getPrefsData(
                        LanguageConstants.VAHAN_BTN_SUBMIT, MultiServiceConstants.Submit
                    )
                    pop_up_msg(this@DuplicateLL, it.foneObject[0].msg)
                } else {
                    pop_up_finish(this@DuplicateLL, it.foneObject[0].msg)
                }
            } catch (e: Exception) {

            }
        }

        mSubmitFormVM.errorMessage.observe(this) {
            pDialog.dismiss()
            pop_up_msg(
                this@DuplicateLL, langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )
        }

        multiService()
    }

    private fun multiService() {
        try{
            mBinding.tvClDetails.visibility = View.GONE
            mBinding.tvViewDetails.visibility = View.GONE

            mBinding.multiHead.serviceLabel.text = sarathiSession.getName()
            mBinding.multiHead.serviceLabelDl.paintFlags = mBinding.multiHead.serviceLabelDl.paintFlags or Paint.UNDERLINE_TEXT_FLAG
            mBinding.multiHead.serviceLabelDl.text = llDetails.learningLicence.trim()

            mBinding.multiHead.serviceLabelDl.setOnClickListener {
                try{
                    val intent = Intent(this, LlDetails::class.java)
                    intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                    startActivity(intent)
                }catch (e : Exception){

                }
            }

        }catch (e : Exception){

        }

    }

    private fun clickEvents() {

        mBinding.reset.setOnClickListener {
            finish()
        }

        mBinding.tvViewDetails.setOnClickListener {
            try{
                val intent = Intent(this, LlDetails::class.java)
                intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                startActivity(intent)               
            }catch (e : Exception){}
        }

                mBinding.idNextService.setOnClickListener {
            if (mBinding.dupdlOptional.text.toString().trim().isNullOrEmpty()) {
                pop_up_msg(
                    mContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_DL_SERV_ENTER_REAS_MANUL,
                        getString(R.string.enter_Reason)
                    )
                )
            } else if (mBinding.dupdlOptional.text.toString().length < 10) {
                pop_up_msg(mContext, getString(R.string.pls_enter_valid_reason))
            } else {
                if (CheckConnection.checkForInternet(this)) {
                    try{
                        mBinding.idNextService.setInProgress(true)
                        var request = generateData()
                        mLlViewModel.submitDupLlService(this@DuplicateLL, request)

                    }catch (e : Exception){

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
//                        mLlViewModel.submitDupLlService(request)
//                    }
                } else {
                    Toast.makeText(
                        mContext,
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                            getString(R.string.kindly_check_your_internet_connection)
                        ),
                        Toast.LENGTH_LONG
                    ).show()
                }

            }
        }
    }

    private fun generateData(): DuplicateLlRequest {

        var requestValue = ArrayList<String>()
        requestValue.add("duplicateLL")

        return DuplicateLlRequest(
                MultiServiceConstants.UmangOD,
                MultiServiceConstants.OD_Dig,
                MultiServiceConstants.OD_IP,
                MultiServiceConstants.SarathiMobileService,
            llDetails.learningLicence.trim(),
            llDetails.DateOfBirth.trim(),
            llDetails.State.stCd, selectedRtoCd, MultiServiceConstants.duplicateLL,
            mBinding.dupdlOptional.text.toString().trim(),
            requestValue
        )
    }

    private fun initFun() {
        mContext = this@DuplicateLL
        session = LanguageKeySession(mContext)
        sarathiSession = SarthiSession(mContext)
        langSession = LanguageKeySession(mContext)

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)


        mBinding.mHeader.serviceLabel.text = sarathiSession.getName()

        mBinding.tvViewDetails.paintFlags =
            mBinding.tvViewDetails.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        mLlInterface = LlInterface.getInstance(mContext)

        mLlViewModel = ViewModelProvider(
            this,
            LlModelFactory(LlRepo(mLlInterface))
        ).get(LlViewModel::class.java)



        try {
            Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
            selectedRtoCd = intent.getStringExtra(MultiServiceConstants.selectedRtoCd).toString()
            selectedRtoName = intent.getStringExtra(MultiServiceConstants.selectedRtoName).toString()
            llDetails = intent.getSerializableExtra(MultiServiceConstants.LLDetails) as FetchLlDetails
            mBinding.tvClDetails.text = "LL No. : " + llDetails.learningLicence.trim()
        } catch (e: Exception) {
        }


        mFormsInterface = FromEligCheck.getInstanceFormOne(this@DuplicateLL)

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

        mSubmitInterface = SubmitInterface.submitFormInstance(this@DuplicateLL)

        mSubmitFormVM = ViewModelProvider(
            this,
            SubmitFormFactory(SubmitFormRepo(mSubmitInterface))
        ).get(SubmitFormVM::class.java)

    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK, MultiServiceConstants.OK
        )

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    fun pop_up_finish(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            MultiServiceConstants.OK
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


    private fun checkFormData(): FormOneRequest {

        var requestValue = ArrayList<Int>()
        requestValue.add(502)

        return FormOneRequest(
                MultiServiceConstants.mobSARATHI,
                MultiServiceConstants.CON_PWD,
                MultiServiceConstants.CON_IP,
                MultiServiceConstants.sarathiservice,
            selectedRtoCd,
            requestValue
        )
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
}