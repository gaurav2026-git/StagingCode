package com.nic.mparivahan.ClServices.View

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
import android.widget.AdapterView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.ClServices.Factory.ClModeFactory
import com.nic.mparivahan.ClServices.Pojo.NewClPojo.SpinnerPojo
import com.nic.mparivahan.ClServices.Repository.ClDlRepo
import com.nic.mparivahan.ClServices.View.NewCl.ClAdapters.NewClAdapter
import com.nic.mparivahan.ClServices.ViewModel.ClDlViewModel
import com.nic.mparivahan.ClServicesMainScreens.ClDetailsTop
import com.nic.mparivahan.ClServicesMainScreens.ClSubmitScreen
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityChangeNameClBinding
import com.nic.mparivahan.dlservices.data.model.duplicatedl.ReasonsMasterItem
import com.nic.mparivahan.dlservices.ui.sharedvm.DLSharedVM
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.StringPickerDialog

class ChangeNameCl : AppCompatActivity() {

    lateinit var mBinding: ActivityChangeNameClBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var session: LanguageKeySession
    lateinit var sarathiSession: SarthiSession

    lateinit var dlValue: String
    lateinit var dobValue: String
    lateinit var fatherName: String
    lateinit var clName: String
    lateinit var clPhoto: String

    lateinit var rtoCode: String
    lateinit var stateCode: String
    lateinit var rtoName: String
    lateinit var relationTypeEntry: String
    lateinit var Mobile_no: String

    lateinit var mClDlViewModel: ClDlViewModel
    lateinit var mClInter: ClInter

    var middleName = ""
    var relMiddleName = ""

    var address: String = ""
    var issuing_authority: String = ""
    var validity: String = ""
    var cl_Status: String = ""

    private lateinit var viewModel: DLSharedVM
    private var mReasonList: List<ReasonsMasterItem?>? = null
    var code: Int = 0
    var relationCode: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_change_name_cl)

        mBinding = ActivityChangeNameClBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        initFun()
        listner()

        mBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        mBinding.reset.setOnClickListener {
            finish()
        }

        LanguageChange.changeNameInCl(this, mBinding)

        mClDlViewModel.errorM.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            pop_up_msg(
                session.getPrefsData(
                    LanguageConstants.LABEL_UNABLE_DETAILS,
                    getString(R.string.unable_to_get_details)
                )!!
            )
        })


        mClDlViewModel.mServiceSubmitResponse.observe(this) {
            Log.d("nameResponse", it.toString())
            pDialog.dismiss()
            try {
                when {
                    it.status_code.equals(MultiServiceConstants.DZ, true) -> {

                        if (it.ClServiceAckknowledgement[0].applicationNo.isNullOrEmpty()) {
                            pop_up_msg(
                                session.getPrefsData(
                                    LanguageConstants.SERVICE_NOT_AVAIL,
                                    MultiServiceConstants.went_wrong
                                )
                            )
                        } else {
                            try {
                                val intent = Intent(this, ClSubmitScreen::class.java)
                                intent.putExtra(
                                    MultiServiceConstants.appNumber,
                                    it.ClServiceAckknowledgement[0].applicationNo
                                )
                                intent.putExtra(MultiServiceConstants.dlValue, dlValue)
                                intent.putExtra(MultiServiceConstants.dobValue, dobValue)
                                intent.putExtra(MultiServiceConstants.fatherName, fatherName)
                                intent.putExtra(MultiServiceConstants.clName, clName)
                                intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
                                intent.putExtra(MultiServiceConstants.stateCode, stateCode)
                                intent.putExtra(MultiServiceConstants.rtoCode, rtoCode)
                                intent.putExtra(MultiServiceConstants.rtoName, rtoName)
                                intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)

                                intent.putExtra(MultiServiceConstants.address, address).toString()
                                intent.putExtra(
                                    MultiServiceConstants.issuing_authority,
                                    issuing_authority
                                ).toString()
                                intent.putExtra(MultiServiceConstants.validity, validity).toString()
                                intent.putExtra(MultiServiceConstants.cl_Status, cl_Status)
                                    .toString()

                                startActivity(intent)

                            } catch (e: Exception) {
                            }

                        }

                    }

                    it.status_code.equals(MultiServiceConstants.ZERO_ONE, true) -> {
                        pop_up_msg(it.status_desc)
                    }

                    else -> {
                        pop_up_msg(
                            session.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                MultiServiceConstants.went_wrong
                            )
                        )
                    }
                }
            } catch (e: Exception) {
                pop_up_msg(
                    session.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL, MultiServiceConstants.went_wrong
                    )
                )
            }
        }

        mBinding.spnRelStatus.setSelection(1)


        if (CheckConnection.checkForInternet(this)) {
            viewModel.getReasonsTransWise(MultiServiceConstants.FFN)
        } else {
            Toast.makeText(
                applicationContext,
                session.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                ),
                Toast.LENGTH_SHORT
            ).show()
        }

        viewModel.getReasonsTransWise.observe(this) {

            try {
                if (it.statusCode.equals(MultiServiceConstants.DZ)) {
                    mReasonList = it.reasonsMaster
                } else {
                    pop_up_msg(it.statusDesc)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        mBinding.idChangeDobReason.setOnClickListener {
            openReasonPicker()
        }

        multiService()

    }

    private fun multiService() {
        mBinding.multiHead.serviceLabel.text = sarathiSession.getName()
        mBinding.multiHead.serviceLabelDl.paintFlags =
            mBinding.multiHead.serviceLabelDl.paintFlags or
                    Paint.UNDERLINE_TEXT_FLAG
        mBinding.multiHead.serviceLabelDl.text = dlValue.trim()

        mBinding.multiHead.serviceLabelDl.setOnClickListener {

            try {
                val intent = Intent(this, ClDetailsTop::class.java)
                intent.putExtra(MultiServiceConstants.dlValue, dlValue)
                intent.putExtra(MultiServiceConstants.dobValue, dobValue)
                intent.putExtra(MultiServiceConstants.fatherName, fatherName)
                intent.putExtra(MultiServiceConstants.clName, clName)
                intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
                intent.putExtra(MultiServiceConstants.address, address).toString()
                intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority)
                    .toString()
                intent.putExtra(MultiServiceConstants.validity, validity).toString()
                intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

                startActivity(intent)

            } catch (e: Exception) {

            }
        }
    }

    private fun listner() {

        mBinding.tvViewDetails.setOnClickListener {
            val intent = Intent(this, ClDetailsTop::class.java)
            intent.putExtra(MultiServiceConstants.dlValue, dlValue)
            intent.putExtra(MultiServiceConstants.dobValue, dobValue)
            intent.putExtra(MultiServiceConstants.fatherName, fatherName)
            intent.putExtra(MultiServiceConstants.clName, clName)
            intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
            intent.putExtra(MultiServiceConstants.address, address).toString()
            intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
            intent.putExtra(MultiServiceConstants.validity, validity).toString()
            intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

            startActivity(intent)
        }

        mBinding.idNextService.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {

                when {
                    code == 0 -> {
                        Toast.makeText(
                            this, session.getPrefsData(
                                LanguageConstants.LABEL_SELECT_REASON,
                                getString(R.string.sel_rsn)
                            ), Toast.LENGTH_LONG
                        ).show()

                    }

                    mBinding.idDupdl.isVisible && mBinding.dupdlOptional.text.length < 3 -> {
                        Toast.makeText(
                            this, session.getPrefsData(
                                LanguageConstants.LABEL_DL_SERV_ENTER_REAS_MANUL,
                                getString(R.string.enter_Reason)
                            ), Toast.LENGTH_LONG
                        ).show()

                    }

                    mBinding.txtFnameVal.text.isNullOrEmpty() -> {
                        Toast.makeText(
                            this, session.getPrefsData(
                                LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                                getString(R.string.enter_first_name)
                            ), Toast.LENGTH_SHORT
                        ).show()

                    }

                    mBinding.txtFnameVal.text.length < 3 -> {
                        Toast.makeText(
                            this, session.getPrefsData(
                                LanguageConstants.enter_valid_3_first_name,
                                getString(R.string.enter_valid_3_first_name)
                            ), Toast.LENGTH_SHORT
                        ).show()

                    }
//                    mBinding.txtLnameVal.text.isNullOrEmpty() -> {
//                        Toast.makeText(
//                            this, session.getPrefsData(
//                                LanguageConstants.PLEASE_ENTER_LAST_NAME,
//                                getString(R.string.enter_last_name)
//                            ), Toast.LENGTH_SHORT
//                        ).show()
//
//                    }
//                    mBinding.txtLnameVal.text.length < 3 -> {
//                        Toast.makeText(
//                            this, session.getPrefsData(
//                                LanguageConstants.PLEASE_ENTER_VALID_LAST_NAME,
//                                getString(R.string.enter_valid_last_name)
//                            ), Toast.LENGTH_SHORT
//                        ).show()
//                    }
                    mBinding.txtFullNameVal.text.isEmpty() -> {
                        Toast.makeText(
                            this, session.getPrefsData(
                                LanguageConstants.PLEASE_ENTER_FULL_NAME,
                                getString(R.string.enter_full_name)
                            ), Toast.LENGTH_SHORT
                        ).show()
                    }

                    mBinding.txtFullNameVal.text.length < 3 -> {
                        Toast.makeText(
                            this, session.getPrefsData(
                                LanguageConstants.enter_valid_3_full_name,
                                getString(R.string.enter_valid_3_full_name)
                            ), Toast.LENGTH_SHORT
                        ).show()
                    }
                    /*
                                        relationTypeEntry.equals("N", true) -> {
                                            pop_up_msg("Please select relation type")
                                        }
                    */
                    relationCode == "0" -> {
                        Toast.makeText(
                            this, session.getPrefsData(
                                LanguageConstants.pls_enter_relation,
                                MultiServiceConstants.enter_Relation
                            ), Toast.LENGTH_SHORT
                        ).show()
                    }

                    mBinding.txtNameVal.text.isNullOrEmpty() -> {
                        Toast.makeText(
                            this, session.getPrefsData(
                                LanguageConstants.PLEASE_ENTER_REL_FIRST_NAME,
                                getString(R.string.rel_first_name)
                            ), Toast.LENGTH_SHORT
                        ).show()

                    }

                    mBinding.txtNameVal.text.length < 3 -> {
                        Toast.makeText(
                            this, session.getPrefsData(
                                LanguageConstants.PLEASE_ENTER_REL_VALID_FIRST_NAME,
                                getString(R.string.rel_valid_first_name)
                            ), Toast.LENGTH_SHORT
                        ).show()

                    }
//                    mBinding.txtLastNameVal.text.isNullOrEmpty() -> {
//                        Toast.makeText(
//                            this, session.getPrefsData(
//                                LanguageConstants.PLEASE_ENTER_REL_LAST_NAME,
//                                getString(R.string.rel_last_name)
//                            ), Toast.LENGTH_SHORT
//                        ).show()
//                    }
//                    mBinding.txtLastNameVal.text.length < 3 -> {
//                        Toast.makeText(
//                            this, session.getPrefsData(
//                                LanguageConstants.PLEASE_ENTER_REL_VALID_LAST_NAME,
//                                getString(R.string.rel_valid_last_name)
//                            ), Toast.LENGTH_SHORT
//                        ).show()
//                    }
                    else -> {

                        if (mBinding.txtMnameVal.text.toString().isNullOrEmpty()) {
                            middleName = ""
                        } else {
                            middleName = mBinding.txtMnameVal.text.toString()
                        }

                        if (mBinding.txtMdNameVal.text.toString().isNullOrEmpty()) {
                            relMiddleName = ""
                        } else {
                            relMiddleName = mBinding.txtMdNameVal.text.toString()
                        }

                        pop_up_confirm(
                            mContext, session.getPrefsData(
                                LanguageConstants.LABEL_WANT_TO_PROCEED,
                                MultiServiceConstants.sure_to_proceed
                            )
                        )
                    }
                }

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

    private fun initFun() {

        mContext = this@ChangeNameCl
        session = LanguageKeySession(mContext)
        sarathiSession = SarthiSession(mContext)

        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)



        viewModel = ViewModelProvider(this)[DLSharedVM::class.java]

        try {
            dobValue = intent.getStringExtra(MultiServiceConstants.dobValue).toString()
            dlValue = intent.getStringExtra(MultiServiceConstants.dlValue).toString()
            fatherName = intent.getStringExtra(MultiServiceConstants.fatherName).toString()
            clName = intent.getStringExtra(MultiServiceConstants.clName).toString()
            clPhoto = intent.getStringExtra(MultiServiceConstants.clPhoto).toString()

            rtoCode = intent.getStringExtra(MultiServiceConstants.rtoCode).toString()
            rtoName = intent.getStringExtra(MultiServiceConstants.rtoName).toString()
            stateCode = intent.getStringExtra(MultiServiceConstants.stateCode).toString()
            Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()

            mBinding.mHeader.serviceLabel.text = sarathiSession.getName()
            mBinding.tvClDetails.text = session.getPrefsData(
                LanguageConstants.CL_NO,
                MultiServiceConstants.CL_No
            ) + " " + dlValue

            if (clPhoto.isNullOrEmpty()) {
                mBinding.mHeader.roundCardView.visibility = View.GONE
            } else {
                mBinding.mHeader.roundCardView.visibility = View.VISIBLE
                mBinding.mHeader.ivReportTrafficViolationIcon.setImageBitmap(
                    Utility.decodeBase64Bitmap(
                        clPhoto
                    )
                )
            }

            address = intent.getStringExtra(MultiServiceConstants.address).toString()
            issuing_authority =
                intent.getStringExtra(MultiServiceConstants.issuing_authority).toString()
            validity = intent.getStringExtra(MultiServiceConstants.validity).toString()
            cl_Status = intent.getStringExtra(MultiServiceConstants.cl_Status).toString()


        } catch (e: Exception) {

        }

        mClInter = ClInter.getInstance(mContext)

        mClDlViewModel = ViewModelProvider(
            this,
            ClModeFactory(ClDlRepo(mClInter))
        ).get(ClDlViewModel::class.java)

        var mRelationPojo = java.util.ArrayList<SpinnerPojo>()

        mRelationPojo.add(0, SpinnerPojo(MultiServiceConstants.ZERO, MultiServiceConstants.SEL_REL))
        mRelationPojo.add(
            1,
            SpinnerPojo(MultiServiceConstants.F, MultiServiceConstants.Father_name)
        )
        mRelationPojo.add(
            2,
            SpinnerPojo(MultiServiceConstants.M, MultiServiceConstants.Mother_name)
        )
        mRelationPojo.add(
            3,
            SpinnerPojo(MultiServiceConstants.H, MultiServiceConstants.Husband_Name)
        )
        mRelationPojo.add(
            3,
            SpinnerPojo(MultiServiceConstants.G, MultiServiceConstants.Guardian_Name)
        )


        val relationAdapter = NewClAdapter(this, mRelationPojo as ArrayList<SpinnerPojo?>?)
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
        tv_title.text =
            session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par)
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, MultiServiceConstants.OK)

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun pop_up_confirm(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.confirmation_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val pop_up_msg = d.findViewById(R.id.pop_up_msg) as TextView
        val pop_up_proceed = d.findViewById(R.id.pop_up_proceed) as TextView
        val pop_up_cancel = d.findViewById(R.id.pop_up_cancel) as TextView
        pop_up_msg.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text =
            session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par)
        pop_up_proceed.text =
            session.getPrefsData(LanguageConstants.RADIO_DL_SERV_YES, MultiServiceConstants.Proceed)
        pop_up_cancel.text =
            session.getPrefsData(LanguageConstants.RADIO_DL_SERV_NO, MultiServiceConstants.Cancel)

        pop_up_cancel.setOnClickListener {
            d.dismiss()
        }

        pop_up_proceed.setOnClickListener {

            d.dismiss()
            try {
                pDialog.show()
                mClDlViewModel.changeNameService(
                    this@ChangeNameCl,
                    stateCode,
                    rtoCode,
                    mBinding.txtFnameVal.text.toString(),
                    middleName,
                    mBinding.txtLnameVal.text.toString(),
                    mBinding.txtNameVal.text.toString(),
                    relMiddleName,
                    mBinding.txtLastNameVal.text.toString(),
                    relationCode,
                    mBinding.txtFullName.text.toString(),
                    mBinding.txtNameVal.text.toString() + " " + mBinding.txtMdNameVal.text.toString() + " " + mBinding.txtLastNameVal.text.toString(),
                    MultiServiceConstants.FFN, dlValue, dobValue
                )

            } catch (e: Exception) {
            }

        }
        d.show()
    }

    private fun openReasonPicker() {

        val reasons: ArrayList<String> = ArrayList()
        mReasonList?.forEach { reasons.add(it?.reasonName.toString()) }

        val stringPickerDialog =
            StringPickerDialog.newInstance(MultiServiceConstants.Select_Reason, reasons)
        stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.ReasonPicker)

        stringPickerDialog.setOnSelectedListener(object : StringPickerDialog.OnSelectedListener {
            override fun onSelect(`val`: String?, which: Int) {
                code = mReasonList?.get(which)?.reasonCode!!
                mBinding.idChangeDobReason.setText(`val`)
                mBinding.idChangeDobReason.contentDescription = "" + code

                if (mBinding.idChangeDobReason.text.toString()
                        .equals(MultiServiceConstants.Miscellaneous, true)
                ) {
                    mBinding.idDupdl.visibility = View.VISIBLE
                } else {
                    mBinding.idDupdl.visibility = View.GONE
                }
            }
        })
    }

}