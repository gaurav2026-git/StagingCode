package com.nic.mparivahan.LLServices.UI

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.*
import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.ClServices.Factory.ClModeFactory
import com.nic.mparivahan.ClServices.Repository.ClDlRepo
import com.nic.mparivahan.ClServices.ViewModel.ClDlViewModel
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
import com.nic.mparivahan.LLServices.SubmitServiceAssets.ChangeAddressLlReq
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityChangeAddressLlBinding
import com.nic.mparivahan.databinding.ActivityDuplicateLlBinding
import com.nic.mparivahan.dlservices.data.model.*
import com.nic.mparivahan.dlservices.ui.coa.ChangeOfAddressVM
import com.nic.mparivahan.dlservices.utilities.DL_RENEWAL_CURRENT_ADDRESS
import com.nic.mparivahan.dlservices.utilities.DL_RENEWAL_PERMANENT_ADDRESS
import com.nic.mparivahan.dlservices.widget.CustomWegetLayout
import com.nic.mparivahan.dlservices.widget.StringPickerDialog
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants

class ChangeAddressLL : AppCompatActivity() {

   lateinit var llDetails: FetchLlDetails

    lateinit var mBinding: ActivityChangeAddressLlBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var session: LanguageKeySession
    lateinit var sarathiSession: SarthiSession

    private var mStateList: List<StateMasterItem?>? = null
    private var mCurrDistList: List<DistrictsMasterItem?>? = null
    private var mPermDistList: List<DistrictsMasterItem?>? = null
    private var mCurrTalukaList: List<TalukaMasterItem?>? = null
    private var mPermTalukaList: List<TalukaMasterItem?>? = null
    private var mCurrVillageOrTownList: List<VillageOrTownMasterItem?>? = null
    private var mPermVillageOrTownList: List<VillageOrTownMasterItem?>? = null

    var presentAdd = DlAddress("", "", "", "", "", "", "", "")
    var permanentAdd = DlAddress("", "", "", "", "", "", "", "")

    private var isCurrentOrPermanentAddress: String = ""

    private lateinit var viewModel: ChangeOfAddressVM

    lateinit var mClDlViewModel: ClDlViewModel
    lateinit var mClInter: ClInter

    lateinit var currStateCd: String
    lateinit var perStateCd: String

    lateinit var mLlViewModel: LlViewModel
    lateinit var mLlInterface: LlInterface
    private lateinit var Mobile_no: String

    lateinit var mFormEligVM: FormEligVM
    lateinit var mFormsInterface: FromEligCheck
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

    lateinit var mSubmitFormVM: SubmitFormVM
    lateinit var mSubmitInterface: SubmitInterface

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_change_address_ll)

        mBinding = ActivityChangeAddressLlBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        mContext = this@ChangeAddressLL
        LanguageChange.addressChangeLl(this, mBinding)

        initFun()
        apiCallingFun()
        apiResponseFun()
        listener()

        mLlViewModel.mSubmitLlServiceAPI.observe(this) {
            mBinding.submitRequest.setInProgress(false)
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
            mBinding.submitRequest.setInProgress(false)
            pop_up_msg(
                    session.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            getString(R.string.unable_to_get_details)
                    )
            )
        }

        multiService()
    }

    private fun multiService() {
        try {
            mBinding.tvClDetails.visibility = View.GONE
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

    private fun initFun() {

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

        mBinding.mHeader.serviceLabel.text = sarathiSession.getName()

        mBinding.tvViewDetails.paintFlags = mBinding.tvClDetails.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        mClInter = ClInter.getInstance(mContext)

        mClDlViewModel = ViewModelProvider(
                this,
                ClModeFactory(ClDlRepo(mClInter))
        ).get(ClDlViewModel::class.java)

        mLlInterface = LlInterface.getInstance(mContext)

        mLlViewModel = ViewModelProvider(
                this,
                LlModelFactory(LlRepo(mLlInterface))
        ).get(LlViewModel::class.java)


        if (intent != null) {
            Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
            llDetails = intent.getSerializableExtra(MultiServiceConstants.LLDetails) as FetchLlDetails
            selectedRtoCd = intent.getStringExtra(MultiServiceConstants.selectedRtoCd).toString()
            selectedRtoName = intent.getStringExtra(MultiServiceConstants.selectedRtoName).toString()

            mBinding.tvClDetails.text = "LL No. : " + llDetails.learningLicence.trim()

            mBinding.dlCurrentAddressStateEt.setText(llDetails.State.StateName)
            mBinding.dlPermanentAddressStateEt.setText(llDetails.State.StateName)

        }

        mBinding.tvViewDetails.setOnClickListener {
            try {
                val intent = Intent(this, LlDetails::class.java)
                intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                startActivity(intent)
            } catch (e: Exception) {
            }
        }

        mFormsInterface = FromEligCheck.getInstanceFormOne(this@ChangeAddressLL)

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
                    mBinding.submitRequest.text = session.getPrefsData(
                            LanguageConstants.BTN_DL_SERV_NEXT, MultiServiceConstants.Next
                    )
                } else {
                    mBinding.submitRequest.text = session.getPrefsData(
                            LanguageConstants.VAHAN_BTN_SUBMIT, MultiServiceConstants.Submit
                    )
                }

            } catch (e: Exception) {
            }
        }

        mSubmitInterface = SubmitInterface.submitFormInstance(this@ChangeAddressLL)

        mSubmitFormVM = ViewModelProvider(
                this,
                SubmitFormFactory(SubmitFormRepo(mSubmitInterface))
        ).get(SubmitFormVM::class.java)

    }

    private fun apiCallingFun() {
        viewModel = ViewModelProvider(this).get(ChangeOfAddressVM::class.java)

        /*
                if (CheckConnection.checkForInternet(this)) {
                    pDialog.show()
                    viewModel.getState()
                } else {
                    Toast.makeText(
                        mContext,
                        "Please Check Your Internet connection",
                        Toast.LENGTH_LONG
                    ).show()
                }
        */

        if (CheckConnection.checkForInternet(this)) {
            viewModel.getDistrict(llDetails.State.stCd.trim())
        } else {
            Toast.makeText(
                    applicationContext, session.getPrefsData(
                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                    getString(R.string.kindly_check_your_internet_connection)
            ), Toast.LENGTH_LONG
            ).show()
        }


    }

    private fun apiResponseFun() {

        viewModel.dlStateResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode == MultiServiceConstants.DZ) {
                    if (it.stateMaster?.isNotEmpty() == true) {
                        mStateList = it.stateMaster
                    }
                } else {
                    pop_up_msg(
                            session.getPrefsData(
                                    LanguageConstants.NO_DETAILS,
                                    getString(R.string.no_Details_are_avail)
                            )
                    )
                }
            } catch (e: Exception) {
                pop_up_msg(
                        session.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        }

        viewModel.dlDistResponse.observe(this) {

            try {
                pDialog.dismiss()
                if (it?.statusCode == MultiServiceConstants.DZ) {
                    mCurrDistList = it.distMaster
                    mPermDistList = it.distMaster
                } else {
                    pop_up_msg(
                            session.getPrefsData(
                                    LanguageConstants.NO_DETAILS,
                                    getString(R.string.unable_to_get_details)
                            )
                    )
                }
            } catch (e: Exception) {
                pop_up_msg(
                        session.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        }

        viewModel.dlTalukaResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it?.statusCode == MultiServiceConstants.DZ) {
                    if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS)
                        mCurrTalukaList = it.takulaMaster
                    else
                        mPermTalukaList = it.takulaMaster
                } else if (it?.statusCode == MultiServiceConstants.ZERO_ONE) {
                    pop_up_msg(session.getPrefsData(LanguageConstants.NO_TALUKA_FOUND, MultiServiceConstants.NO_TALUKA_FOUND))
                } else {
                    pop_up_msg(
                            session.getPrefsData(
                                    LanguageConstants.NO_DETAILS,
                                    getString(R.string.unable_to_get_details)
                            )
                    )
                }
                Log.e("dl_taluka", it.toString())

            } catch (e: Exception) {
                pop_up_msg(
                        session.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        }

        viewModel.dlVillageOrTownResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it?.statusCode == MultiServiceConstants.DZ) {
                    if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS)
                        mCurrVillageOrTownList = it.villageMaster
                    else
                        mPermVillageOrTownList = it.villageMaster
                } else {
                    pop_up_msg(session.getPrefsData(LanguageConstants.NO_VILL_FOUND, MultiServiceConstants.NO_VILL_FOUND))
                }

            } catch (e: Exception) {
                pop_up_msg(
                        session.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        }

        mSubmitFormVM.mSubmitResponse.observe(this) {
            pDialog.dismiss()
            try {
                if (it.status_code == MultiServiceConstants.DZ) {
                    submitFormOne = MultiServiceConstants.Y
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
                    session.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            getString(R.string.unable_to_get_details)
                    )
            )
        }

    }

    private fun listener() {
        mBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        /*
                mBinding.dlCurrentAddressStateEt.setOnClickListener {

                    if (CheckConnection.checkForInternet(this)) {
                        openStatePicker(
                            DL_RENEWAL_CURRENT_ADDRESS
                        )
                    } else {
                        Toast.makeText(
                            mContext,
                            "Please Check Your Internet connection",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
        */

        mBinding.dlCurrentAddressDistEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openDistPicker(
                        DL_RENEWAL_CURRENT_ADDRESS
                )
            } else {
                Toast.makeText(
                        mContext, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
                ).show()
            }
        }

        mBinding.dlCurrentAddressCityEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openTalukaPicker(
                        DL_RENEWAL_CURRENT_ADDRESS
                )
            } else {
                Toast.makeText(
                        mContext, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
                ).show()
            }

        }

        mBinding.dlSelectVillaTownEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openVillageOrTownPicker(
                        DL_RENEWAL_CURRENT_ADDRESS
                )
            } else {
                Toast.makeText(
                        mContext, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
                ).show()
            }
        }

        mBinding.villageTownRg.setOnCheckedChangeListener { group, checkedId ->
            if (mCurrTalukaList?.isNotEmpty() == true) {
                when (checkedId) {
                    R.id.village_rb -> getCurrentVillageOrTownList(MultiServiceConstants.R)
                    R.id.town_rb -> getCurrentVillageOrTownList(MultiServiceConstants.U)
                }
            }

        }

        /*
                mBinding.dlPermanentAddressStateEt.setOnClickListener {
                    if (CheckConnection.checkForInternet(this)) {
                        openStatePicker(
                            DL_RENEWAL_PERMANENT_ADDRESS
                        )

                    } else {
                        Toast.makeText(
                            mContext,
                            "Please Check Your Internet connection",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
        */

        mBinding.dlPermanentAddressDistEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openDistPicker(
                        DL_RENEWAL_PERMANENT_ADDRESS
                )
            } else {
                Toast.makeText(
                        mContext, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
                ).show()
            }

        }

        mBinding.dlPermanentAddressCityEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openTalukaPicker(
                        DL_RENEWAL_PERMANENT_ADDRESS
                )

            } else {
                Toast.makeText(
                        mContext, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
                ).show()

            }
        }

        mBinding.dlPermanentSelectVillaTownEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openVillageOrTownPicker(
                        DL_RENEWAL_PERMANENT_ADDRESS
                )
            } else {
                Toast.makeText(
                        mContext, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
                ).show()

            }

        }

        mBinding.dlPermanentVillageTownRg.setOnCheckedChangeListener { group, checkedId ->
            if (mPermTalukaList?.isNotEmpty() == true) {
                when (checkedId) {
                    R.id.dl_permanent_village_rb -> getPermanentVillageOrTownList(MultiServiceConstants.R)
                    R.id.dl_permanent_town_rb -> getPermanentVillageOrTownList(MultiServiceConstants.U)
                }
            }

        }

        mBinding.sameAsCurrentAddressCb.setOnCheckedChangeListener { buttonView, isChecked ->
            try {
                if (isChecked) {
                    sameAsCurrentAddress()


                    mBinding.dlPermanentAddressStateEt.isEnabled = false
                    mBinding.dlPermanentAddressDistEt.isEnabled = false
                    mBinding.dlPermanentAddressCityEt.isEnabled = false
                    mBinding.dlPermanentSelectVillaTownEt.isEnabled = false
                    mBinding.dlParmanentVillaTownLandmarkEt.isEnabled = false
                    mBinding.dlParmanentHouseNumberEt.isEnabled = false
                    mBinding.dlParmanentVillaTownStreetEt.isEnabled = false
                    mBinding.dlParmanentVillaTownPincodeEt.isEnabled = false

                } else {
                    mBinding.dlPermanentAddressStateEt.isEnabled = true
                    mBinding.dlPermanentAddressDistEt.isEnabled = true
                    mBinding.dlPermanentAddressCityEt.isEnabled = true
                    mBinding.dlPermanentSelectVillaTownEt.isEnabled = true
                    mBinding.dlParmanentVillaTownLandmarkEt.isEnabled = true
                    mBinding.dlParmanentHouseNumberEt.isEnabled = true
                    mBinding.dlParmanentVillaTownStreetEt.isEnabled = true
                    mBinding.dlParmanentVillaTownPincodeEt.isEnabled = true


                    permanentAdd = DlAddress("", "", "", "", "", "", "", "")

                    mBinding.dlPermanentAddressDistEt.setText("")
                    mBinding.dlPermanentAddressCityEt.setText("")
                    mBinding.dlPermanentSelectVillaTownEt.setText("")
                    mBinding.dlParmanentVillaTownLandmarkEt.setText("")
                    mBinding.dlParmanentHouseNumberEt.setText("")
                    mBinding.dlParmanentVillaTownStreetEt.setText("")
                    mBinding.dlParmanentVillaTownPincodeEt.setText("")
                }

                mBinding.permanentAddress = permanentAdd
                mBinding.notifyChange()

            } catch (e: Exception) {

            }
        }

        mBinding.submitRequest.setOnClickListener {

            if (isValidFormData()) {
                if (CheckConnection.checkForInternet(this)) {
//                    if (form1FlagDLserReq.equals(
//                            "YES",
//                            true
//                        ) && (submitFormOne.equals("N", true))
//                    ) {
//                        pop_up_form()
//                    } else {
//                        mBinding.submitRequest.setInProgress(true)
//                        var request = generateData()
//                        mLlViewModel.changeAddressService(request)
//                    }
                    try {

                    } catch (e: Exception) {

                    }
                    mBinding.submitRequest.setInProgress(true)
                    var request = generateData()
                    mLlViewModel.changeAddressService(this@ChangeAddressLL, request)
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

    private fun openStatePicker(fromWhere: String) {
        try {
            isCurrentOrPermanentAddress = fromWhere

            val states: ArrayList<String> = ArrayList()
            mStateList?.forEach { states.add(it?.stateName.toString()) }

            val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.Select_State, states)
            stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.StatePicker)

            stringPickerDialog.setOnSelectedListener(object :
                    StringPickerDialog.OnSelectedListener {
                override fun onSelect(`val`: String?, which: Int) {
                    when (isCurrentOrPermanentAddress) {
                        DL_RENEWAL_CURRENT_ADDRESS -> {
                            try {
                                currStateCd = mStateList?.get(which)?.stateCode!!

                                mBinding.dlCurrentAddressStateEt.setText(`val`)
                                mBinding.dlCurrentAddressStateEt.contentDescription = currStateCd

                                clearCurrentDist()
                                currStateCd?.let {
                                    pDialog.dismiss()
                                    viewModel.getDistrict(it)
                                }
                            } catch (e: Exception) {
                            }

                        }

                        DL_RENEWAL_PERMANENT_ADDRESS -> {
                            try {
                                perStateCd = mStateList?.get(which)?.stateCode!!

                                mBinding.dlPermanentAddressStateEt.setText(`val`)
                                mBinding.dlPermanentAddressStateEt.contentDescription = perStateCd

                                clearPermanentDist()
                                perStateCd?.let {
                                    pDialog.dismiss()
                                    viewModel.getDistrict(it)
                                }
                            } catch (e: Exception) {
                            }
                        }
                    }

                }
            })
        } catch (e: Exception) {

        }
    }

    private fun openDistPicker(fromWhere: String) {
        try {
            isCurrentOrPermanentAddress = fromWhere

            val dists: ArrayList<String> = ArrayList()
            if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS) {
                mCurrDistList?.forEach { dists.add(it?.distName.toString()) }
            } else {
                mPermDistList?.forEach { dists.add(it?.distName.toString()) }
            }

            val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.Select_Districts, dists)
            stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.DistPicker)

            stringPickerDialog.setOnSelectedListener(object :
                    StringPickerDialog.OnSelectedListener {
                override fun onSelect(`val`: String?, which: Int) {
                    when (isCurrentOrPermanentAddress) {
                        DL_RENEWAL_CURRENT_ADDRESS -> {
                            val code = mCurrDistList?.get(which)?.distCode
                            mBinding.dlCurrentAddressDistEt.setText(`val`)
                            mBinding.dlCurrentAddressDistEt.contentDescription = code
                            presentAdd.district = code
                            clearCurrentTaluka()
                            code?.let {
                                pDialog.dismiss()
                                viewModel.getTaluka(
                                        //mBinding.dlCurrentAddressStateEt.contentDescription.toString(),
                                        llDetails.State.stCd.trim(),
                                        it
                                )

                            }
                        }

                        DL_RENEWAL_PERMANENT_ADDRESS -> {
                            val code = mPermDistList?.get(which)?.distCode
                            mBinding.dlPermanentAddressDistEt.setText(`val`)
                            mBinding.dlPermanentAddressDistEt.contentDescription = code
                            permanentAdd.district = code
                            clearPermanentTaluka()
                            code?.let {
                                pDialog.dismiss()
                                viewModel.getTaluka(
                                        //mBinding.dlPermanentAddressStateEt.contentDescription.toString(),
                                        llDetails.State.stCd.trim(),
                                        it
                                )
                            }
                        }
                    }
                }
            })

        } catch (e: Exception) {

        }

    }

    private fun openTalukaPicker(fromWhere: String) {

        try {
            isCurrentOrPermanentAddress = fromWhere

            var villageOrTown = ""

            val lists: ArrayList<String> = ArrayList()
            when (isCurrentOrPermanentAddress) {
                DL_RENEWAL_CURRENT_ADDRESS -> {
                    mCurrTalukaList?.forEach { lists.add(it?.subDistname.toString()) }
                    villageOrTown = if (mBinding.townRb.isChecked) MultiServiceConstants.U else MultiServiceConstants.R
                }

                else -> {
                    mPermTalukaList?.forEach { lists.add(it?.subDistname.toString()) }
                    villageOrTown = if (mBinding.dlPermanentTownRb.isChecked) MultiServiceConstants.U else MultiServiceConstants.R
                }
            }

            val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.Select_Taluka, lists)
            stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.TalukaPicker)

            stringPickerDialog.setOnSelectedListener(object :
                    StringPickerDialog.OnSelectedListener {
                override fun onSelect(`val`: String?, which: Int) {
                    when (isCurrentOrPermanentAddress) {
                        DL_RENEWAL_CURRENT_ADDRESS -> {
                            val code = mCurrTalukaList?.get(which)?.subDistcode
                            mBinding.dlCurrentAddressCityEt.setText(`val`)
                            mBinding.dlCurrentAddressCityEt.contentDescription = code
                            presentAdd.subDistrict = code
                            getCurrentVillageOrTownList(villageOrTown)

                            mBinding.dlSelectVillaTownLandmarkEt.setText(
                                    mBinding.dlCurrentAddressCityEt.text.toString() + ", " +
                                            mBinding.dlCurrentAddressDistEt.text.toString() + ", " +
                                            mBinding.dlCurrentAddressStateEt.text.toString()
                            )

                        }

                        else -> {
                            val code = mPermTalukaList?.get(which)?.subDistcode
                            mBinding.dlPermanentAddressCityEt.setText(`val`)
                            mBinding.dlPermanentAddressCityEt.contentDescription = code
                            permanentAdd.subDistrict = code
                            getPermanentVillageOrTownList(villageOrTown)

                            mBinding.dlParmanentVillaTownLandmarkEt.setText(
                                    mBinding.dlPermanentAddressCityEt.text.toString() + ", " +
                                            mBinding.dlPermanentAddressDistEt.text.toString() + ", " +
                                            mBinding.dlPermanentAddressStateEt.text.toString()
                            )
                        }
                    }
                }
            })

        } catch (e: Exception) {

        }

    }

    private fun clearCurrentDist() {
        mBinding.dlCurrentAddressDistEt.setText("")
        mBinding.dlCurrentAddressDistEt.hint = session.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                getString(R.string.select_district)
        )
        mCurrTalukaList = emptyList()
        clearCurrentTaluka()
    }

    private fun clearCurrentTaluka() {
        mBinding.dlCurrentAddressCityEt.setText("")
        mBinding.dlCurrentAddressCityEt.hint = session.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                getString(R.string.select_taluka)
        )
        mCurrTalukaList = emptyList()
        clearCurrentVillage()
        clearCurrentVillage()
    }

    private fun clearCurrentVillage() {
        mBinding.dlSelectVillaTownEt.setText("")
        mBinding.dlSelectVillaTownEt.hint = session.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                getString(R.string.sel_vt)
        )
        mCurrVillageOrTownList = emptyList()
    }

    private fun clearPermanentDist() {
        mBinding.dlPermanentAddressDistEt.setText("")
        mBinding.dlPermanentAddressDistEt.hint = session.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                getString(R.string.select_district)
        )
        mPermDistList = emptyList()
        clearPermanentTaluka()
    }

    private fun clearPermanentTaluka() {
        mBinding.dlPermanentAddressCityEt.setText("")
        mBinding.dlPermanentAddressCityEt.hint = session.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                getString(R.string.select_taluka)
        )
        mPermTalukaList = emptyList()
        clearPermanentVillage()

    }

    private fun clearPermanentVillage() {
        mBinding.dlPermanentSelectVillaTownEt.setText("")
        mBinding.dlPermanentSelectVillaTownEt.hint = session.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                getString(R.string.sel_vt)
        )
        mPermVillageOrTownList = emptyList()
    }

    private fun getCurrentVillageOrTownList(villaOrTown: String) {
        try {
            val code = mBinding.dlCurrentAddressCityEt.contentDescription.toString()
            clearCurrentVillage()
            code.let {
                pDialog.dismiss()
                viewModel.getVillageOrTown(
                        //mBinding.dlCurrentAddressStateEt.contentDescription.toString(),
                        llDetails.State.stCd.trim(),
                        mBinding.dlCurrentAddressDistEt.contentDescription.toString(), it, villaOrTown
                )
            }

        } catch (e: Exception) {

        }

    }

    private fun getPermanentVillageOrTownList(villaOrTown: String) {
        try {
            val code = mBinding.dlPermanentAddressCityEt.contentDescription.toString()

            clearPermanentVillage()
            code.let {
                viewModel.getVillageOrTown(
                        //mBinding.dlPermanentAddressStateEt.contentDescription.toString(),
                        llDetails.State.stCd.trim(),
                        mBinding.dlPermanentAddressDistEt.contentDescription.toString(), it, villaOrTown
                )
            }
        } catch (e: Exception) {
        }
    }

    private fun openVillageOrTownPicker(fromWhere: String) {
        try {
            isCurrentOrPermanentAddress = fromWhere

            val lists: ArrayList<String> = ArrayList()
            if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS) {
                mCurrVillageOrTownList?.forEach { lists.add(it?.villageName.toString()) }
            } else {
                mPermVillageOrTownList?.forEach { lists.add(it?.villageName.toString()) }
            }

            val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.select_Village_Town, lists)
            stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.VillageTownPicker)
            stringPickerDialog.setOnSelectedListener(object :
                    StringPickerDialog.OnSelectedListener {
                override fun onSelect(`val`: String?, which: Int) {
                    if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS) {
                        val code = mCurrVillageOrTownList?.get(which)?.villageCode
                        mBinding.dlSelectVillaTownEt.setText(`val`)
                        mBinding.dlSelectVillaTownEt.contentDescription = code
                        presentAdd.villageOrTown = code
                    } else {
                        val code = mPermVillageOrTownList?.get(which)?.villageCode
                        mBinding.dlPermanentSelectVillaTownEt.setText(`val`)
                        mBinding.dlPermanentSelectVillaTownEt.contentDescription = code
                        permanentAdd.villageOrTown = code
                    }
                }
            })

        } catch (e: Exception) {

        }
    }

    private fun sameAsCurrentAddress() {
        try {
            permanentAdd = presentAdd
            //perStateCd = currStateCd

            //mBinding.dlPermanentAddressStateEt.text = mBinding.dlCurrentAddressStateEt.text

            mBinding.dlPermanentAddressDistEt.text = mBinding.dlCurrentAddressDistEt.text
            mBinding.dlPermanentAddressCityEt.text = mBinding.dlCurrentAddressCityEt.text
            mBinding.dlPermanentSelectVillaTownEt.text = mBinding.dlSelectVillaTownEt.text

            mBinding.dlParmanentHouseNumberEt.text = mBinding.dlSelectHouseNumberEt.text
            mBinding.dlParmanentVillaTownStreetEt.text = mBinding.dlSelectVillaTownStreetEt.text
            mBinding.dlParmanentVillaTownLandmarkEt.text = mBinding.dlSelectVillaTownLandmarkEt.text

            mBinding.dlParmanentVillaTownPincodeEt.text = mBinding.dlSelectVillaTownPincodeEt.text

        } catch (e: Exception) {

        }
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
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

    private fun pop_up_confirm(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.confirmation_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val pop_up_msg = d.findViewById(R.id.pop_up_msg) as TextView
        val pop_up_proceed = d.findViewById(R.id.pop_up_proceed) as TextView
        val pop_up_cancel = d.findViewById(R.id.pop_up_cancel) as TextView
        pop_up_msg.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par)
        pop_up_proceed.text = session.getPrefsData(LanguageConstants.RADIO_DL_SERV_YES, MultiServiceConstants.Proceed)
        pop_up_cancel.text = session.getPrefsData(LanguageConstants.RADIO_DL_SERV_NO, MultiServiceConstants.Cancel)

        pop_up_cancel.setOnClickListener {
            d.dismiss()
        }

        pop_up_proceed.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {


            } else {
                Toast.makeText(
                        applicationContext, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
                ).show()
            }
        }
        d.show()
    }

    private fun isValidFormData(): Boolean {

        if (mBinding.dlCurrentAddressStateEt.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(
                    LanguageConstants.Select_STATE,
                    getString(R.string.select_state)
            ),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlCurrentAddressDistEt.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(
                    LanguageConstants.Select_DISTRCIT,
                    getString(R.string.select_district)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlCurrentAddressCityEt.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(
                    LanguageConstants.Select_TALUKA,
                    getString(R.string.select_taluka)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlSelectVillaTownLandmarkEt.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(
                    LanguageConstants.Select_MARK,
                    getString(R.string.sel_landmark)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlSelectVillaTownPincodeEt.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(
                    LanguageConstants.Select_PINCODE,
                    getString(R.string.enter_pincode)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlSelectVillaTownPincodeEt.text.length < 6) {
            Toast.makeText(
                    this, session.getPrefsData(
                    LanguageConstants.Select_PIN_CODE,
                    getString(R.string.enter_correct_pincode)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        }

        if (mBinding.dlPermanentAddressStateEt.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(
                    LanguageConstants.Select_PSTATE,
                    getString(R.string.sel_p_state)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlPermanentAddressDistEt.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(
                    LanguageConstants.Select_PDISTRCIT,
                    getString(R.string.sel_p_dis)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlPermanentAddressCityEt.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(
                    LanguageConstants.Select_PTALUKA,
                    getString(R.string.sel_p_tal)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlParmanentVillaTownLandmarkEt.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(
                    LanguageConstants.Select_PMARK,
                    getString(R.string.sel_p_lm)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlParmanentVillaTownPincodeEt.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(
                    LanguageConstants.Select_PIN_CODE,
                    getString(R.string.enter_correct_pincode)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlParmanentVillaTownPincodeEt.text.length < 6) {
            Toast.makeText(
                    this, session.getPrefsData(
                    LanguageConstants.Select_PPIN_CODE,
                    getString(R.string.sel_pc_pin)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        }

        return true
    }

    private fun generateData(): ChangeAddressLlReq {

        var requestValue = ArrayList<String>()
        requestValue.add("changeOfAddress")

        return ChangeAddressLlReq(
                MultiServiceConstants.UmangOD,
                MultiServiceConstants.OD_Dig,
                MultiServiceConstants.OD_IP,
                MultiServiceConstants.SarathiMobileService,
                llDetails.learningLicence.trim(),
                llDetails.DateOfBirth.trim(),
                llDetails.State.stCd, selectedRtoCd,
                "",
                llDetails.State.stCd,
                presentAdd.district!!,
                presentAdd.subDistrict!!,
                MultiServiceConstants.NA,
                presentAdd.villageOrTown!!,
                mBinding.dlSelectVillaTownLandmarkEt.text.toString(),
                mBinding.dlSelectHouseNumberEt.text.toString(),
                mBinding.dlSelectVillaTownStreetEt.text.toString(),
                mBinding.dlSelectVillaTownPincodeEt.text.toString(),
                MultiServiceConstants.NA,
                llDetails.State.stCd,
                permanentAdd.district!!,
                permanentAdd.subDistrict!!,
                "NA",
                permanentAdd.villageOrTown!!,
                mBinding.dlParmanentVillaTownLandmarkEt.text.toString(),
                mBinding.dlParmanentHouseNumberEt.text.toString(),
                mBinding.dlParmanentVillaTownStreetEt.text.toString(),
                mBinding.dlSelectVillaTownPincodeEt.text.toString(),
                llDetails.MobileNumber,
                MultiServiceConstants.changeOfAddress,

                requestValue
        )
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
                        mContext,
                        MultiServiceConstants.Point_A
                )
            } else if (bString == "") {
                pop_up_form_valid(
                        mContext,
                        MultiServiceConstants.Point_B
                )
            } else if (cString == "") {
                pop_up_form_valid(
                        mContext,
                        MultiServiceConstants.Point_C
                )
            } else if (dString == "") {
                pop_up_form_valid(
                        mContext,
                        MultiServiceConstants.Point_D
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
        requestValue.add(504)

        return FormOneRequest(
                MultiServiceConstants.mobSARATHI,
                MultiServiceConstants.CON_PWD,
                MultiServiceConstants.CON_IP,
                MultiServiceConstants.sarathiservice,
                selectedRtoCd,
                requestValue
        )
    }

    fun pop_up_finish(message: String?) {
        val d = Dialog(this@ChangeAddressLL)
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

    private fun generateFormData(): SubmitRequest {

        var requestValue = ArrayList<String>()

        for (c in llDetails.covobj.indices) {
            requestValue.add(llDetails.covobj[c].covAbbr.trim())
        }

        return SubmitRequest(
                "430975",
                "E18D85C6554A4E4E0B48ABA798FB75E5",
                "10.128.201.115",
                "DLTestTrackForAgency",
                llDetails.State.stCd,
                "G", "", llDetails.learningLicence.trim(),
                aString, bString, cString, dString, eString, fString, gString, "Y",
                requestValue
        )
    }

}