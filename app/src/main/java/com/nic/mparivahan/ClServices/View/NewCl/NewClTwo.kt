package com.nic.mparivahan.ClServices.View.NewCl

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.ClServices.Factory.ClModeFactory
import com.nic.mparivahan.ClServices.Repository.ClDlRepo
import com.nic.mparivahan.ClServices.ViewModel.ClDlViewModel
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityNewClTwoBinding
import com.nic.mparivahan.dlservices.data.model.*
import com.nic.mparivahan.dlservices.ui.coa.ChangeOfAddressVM
import com.nic.mparivahan.dlservices.utilities.DL_RENEWAL_CURRENT_ADDRESS
import com.nic.mparivahan.dlservices.utilities.DL_RENEWAL_PERMANENT_ADDRESS
import com.nic.mparivahan.dlservices.widget.StringPickerDialog
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants

class NewClTwo : AppCompatActivity() {

    lateinit var mBinding: ActivityNewClTwoBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var session: LanguageKeySession
    lateinit var sarathiSession: SarthiSession
    lateinit var langSession: LanguageKeySession

    lateinit var clFirstName: String
    lateinit var clMiddleName: String
    lateinit var clLastName: String
    lateinit var clRelation: String
    lateinit var relFirstName: String
    lateinit var relMiddleName: String
    lateinit var relLastName: String
    lateinit var appGender: String
    lateinit var appDob: String
    lateinit var clEdu: String
    lateinit var clBlood: String
    lateinit var clPhone: String
    lateinit var clEmail: String
    lateinit var clMobile: String
    lateinit var clAlterMobile: String
    lateinit var mark1: String
    lateinit var mark2: String
    lateinit var state_code: String
    lateinit var rto_code: String
    lateinit var rto_name: String

    private lateinit var viewModel: ChangeOfAddressVM
    lateinit var mClDlViewModel: ClDlViewModel
    lateinit var mClInter: ClInter

    private var mStateList: List<StateMasterItem?>? = null
    private var mCurrDistList: List<DistrictsMasterItem?>? = null
    private var mPermDistList: List<DistrictsMasterItem?>? = null
    private var mCurrTalukaList: List<TalukaMasterItem?>? = null
    private var mPermTalukaList: List<TalukaMasterItem?>? = null
    private var mCurrVillageOrTownList: List<VillageOrTownMasterItem?>? = null
    private var mPermVillageOrTownList: List<VillageOrTownMasterItem?>? = null

    private var isCurrentOrPermanentAddress: String = ""

    var presentAdd = DlAddress("", "", "", "", "", "", "", "")
    var permanentAdd = DlAddress("", "", "", "", "", "", "", "")
    lateinit var currStateCd: String
    lateinit var perStateCd: String


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_new_cl_two)

        mBinding = ActivityNewClTwoBinding.inflate(layoutInflater)
        setContentView(mBinding.root)
        mContext = this@NewClTwo
        LanguageChange.newClTwo(this, mBinding)
        initFun()
        apiCallingFun()
        apiResponseFun()
        listener()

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

        mClInter = ClInter.getInstance(mContext)

        mClDlViewModel = ViewModelProvider(
            this,
            ClModeFactory(ClDlRepo(mClInter))
        ).get(ClDlViewModel::class.java)

        if (intent != null) {

            state_code = intent.getStringExtra(MultiServiceConstants.state_code).toString()
            rto_code = intent.getStringExtra(MultiServiceConstants.rto_code).toString()
            rto_name = intent.getStringExtra(MultiServiceConstants.rto_name).toString()

            clFirstName = intent.getStringExtra(MultiServiceConstants.clFirstName).toString()
            clMiddleName = intent.getStringExtra(MultiServiceConstants.clMiddleName).toString()
            clLastName = intent.getStringExtra(MultiServiceConstants.clLastName).toString()
            clRelation = intent.getStringExtra(MultiServiceConstants.clRelation).toString()
            relFirstName = intent.getStringExtra(MultiServiceConstants.relFirstName).toString()
            relMiddleName = intent.getStringExtra(MultiServiceConstants.relMiddleName).toString()
            relLastName = intent.getStringExtra(MultiServiceConstants.relLastName).toString()
            appDob = intent.getStringExtra(MultiServiceConstants.appDob).toString()
            clEdu = intent.getStringExtra(MultiServiceConstants.clEdu).toString()
            clBlood = intent.getStringExtra(MultiServiceConstants.clBlood).toString()
            clPhone = intent.getStringExtra(MultiServiceConstants.clPhone).toString()
            clEmail = intent.getStringExtra(MultiServiceConstants.clEmail).toString()
            clMobile = intent.getStringExtra(MultiServiceConstants.clMobile).toString()
            clAlterMobile = intent.getStringExtra(MultiServiceConstants.clAlterMobile).toString()
            mark1 = intent.getStringExtra(MultiServiceConstants.mark1).toString()
            mark2 = intent.getStringExtra(MultiServiceConstants.mark2).toString()
            appGender = intent.getStringExtra(MultiServiceConstants.appGender).toString()

        }

    }

    private fun apiCallingFun() {
        viewModel = ViewModelProvider(this).get(ChangeOfAddressVM::class.java)

        if (CheckConnection.checkForInternet(this)) {
            pDialog.show()
            viewModel.getState()
        } else {
            Toast.makeText(
                mContext, MultiServiceConstants.INTERNET,
                Toast.LENGTH_LONG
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
                    pop_up_msg(session.getPrefsData(LanguageConstants.NO_TALUKA_FOUND, ""))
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
                    pop_up_msg(session.getPrefsData(LanguageConstants.NO_VILL_FOUND, ""))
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


    }

    private fun listener() {
        mBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        mBinding.dlCurrentAddressStateEt.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {
                openStatePicker(
                    DL_RENEWAL_CURRENT_ADDRESS
                )
            } else {
                Toast.makeText(
                    mContext, MultiServiceConstants.INTERNET,
                    Toast.LENGTH_LONG
                ).show()
            }
        }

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

        mBinding.dlPermanentAddressStateEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openStatePicker(
                    DL_RENEWAL_PERMANENT_ADDRESS
                )

            } else {
                Toast.makeText(
                    mContext, MultiServiceConstants.INTERNET,
                    Toast.LENGTH_LONG
                ).show()
            }
        }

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
                } else {
                    permanentAdd = DlAddress("", "", "", "", "", "", "", "")

                    mBinding.dlPermanentAddressDistEt.setText("")
                    mBinding.dlPermanentAddressCityEt.setText("")
                    mBinding.dlPermanentSelectVillaTownEt.setText("")

                    mBinding.dlParmanentHouseNumberEt.setText("")
                    mBinding.dlParmanentVillaTownStreetEt.setText("")
                    mBinding.dlParmanentVillaTownStreetEt.setText("")
                    mBinding.dlParmanentVillaTownStreetEt.setText("")
                }

                mBinding.permanentAddress = permanentAdd
                mBinding.notifyChange()

            } catch (e: Exception) {

            }
        }


        mBinding.submitRequest.setOnClickListener {

            if(isValidFormData()){
                try{
                    val intent = Intent(this, NewClThree::class.java)

                    intent.putExtra(MultiServiceConstants.state_code, state_code)
                    intent.putExtra(MultiServiceConstants.rto_code, rto_code)
                    intent.putExtra(MultiServiceConstants.rto_name, rto_name)

                    intent.putExtra(MultiServiceConstants.clFirstName, clFirstName)

                    if(clMiddleName == ""){
                        intent.putExtra(MultiServiceConstants.clMiddleName, "")
                    }else{
                        intent.putExtra(MultiServiceConstants.clMiddleName, clMiddleName)
                    }

                    intent.putExtra(MultiServiceConstants.clLastName, clLastName)
                    intent.putExtra(MultiServiceConstants.clRelation, clRelation)
                    intent.putExtra(MultiServiceConstants.relFirstName, relFirstName)

                    if(relMiddleName == ""){
                        intent.putExtra(MultiServiceConstants.relMiddleName, "")
                    }else{
                        intent.putExtra(MultiServiceConstants.relMiddleName, relMiddleName)
                    }

                    intent.putExtra(MultiServiceConstants.relLastName, relLastName)

                    intent.putExtra(MultiServiceConstants.appGender, appGender)
                    intent.putExtra(MultiServiceConstants.appDob, appDob)
                    intent.putExtra(MultiServiceConstants.clEdu, clEdu)
                    intent.putExtra(MultiServiceConstants.clBlood, clBlood)
                    intent.putExtra(MultiServiceConstants.clPhone, clPhone)
                    intent.putExtra(MultiServiceConstants.clEmail, clEmail)
                    intent.putExtra(MultiServiceConstants.clMobile, clMobile)
                    intent.putExtra(MultiServiceConstants.clAlterMobile, clAlterMobile)
                    intent.putExtra(MultiServiceConstants.mark1, mark1)
                    intent.putExtra(MultiServiceConstants.mark2, mark2)

                    intent.putExtra(MultiServiceConstants.presHouseNo, mBinding.dlSelectHouseNumberEt.text.toString())
                    intent.putExtra(MultiServiceConstants.presStreet, mBinding.dlSelectVillaTownStreetEt.text.toString())
                    intent.putExtra(MultiServiceConstants.presLocation, mBinding.dlSelectVillaTownLandmarkEt.text.toString())
                    intent.putExtra(MultiServiceConstants.presVillageOrTown, presentAdd.villageOrTown)
                    intent.putExtra(MultiServiceConstants.presSubDistrict, presentAdd.subDistrict)
                    intent.putExtra(MultiServiceConstants.presDistrict, presentAdd.district)
                    intent.putExtra(MultiServiceConstants.presState, currStateCd)
                    intent.putExtra(MultiServiceConstants.presPincode, mBinding.dlSelectVillaTownPincodeEt.text.toString())

                    intent.putExtra(MultiServiceConstants.perHouseNo, mBinding.dlParmanentHouseNumberEt.text.toString())
                    intent.putExtra(MultiServiceConstants.perStreet, mBinding.dlParmanentVillaTownStreetEt.text.toString())
                    intent.putExtra(MultiServiceConstants.perLocation, mBinding.dlParmanentVillaTownLandmarkEt.text.toString())
                    intent.putExtra(MultiServiceConstants.permVillageOrTown, permanentAdd.villageOrTown)
                    intent.putExtra(MultiServiceConstants.perSubDistrict, permanentAdd.subDistrict)
                    intent.putExtra(MultiServiceConstants.perDistrict, permanentAdd.district)
                    intent.putExtra(MultiServiceConstants.perState, perStateCd)
                    intent.putExtra(MultiServiceConstants.perPinCode, mBinding.dlSelectVillaTownPincodeEt.text.toString())

                    intent.putExtra(MultiServiceConstants.permanentAdd, permanentAdd)


                    if(mBinding.dlSelectVillaTownEt.text.isNullOrEmpty()){
                        intent.putExtra(MultiServiceConstants.presVillageOrTownName, MultiServiceConstants.NA)
                    }else{
                        intent.putExtra(MultiServiceConstants.presVillageOrTownName, mBinding.dlSelectVillaTownEt.text.toString())
                    }

                    if(mBinding.dlPermanentSelectVillaTownEt.text.isNullOrEmpty()){
                        intent.putExtra(MultiServiceConstants.permVillageOrTownName, MultiServiceConstants.NA)
                    }else{
                        intent.putExtra(MultiServiceConstants.permVillageOrTownName, mBinding.dlPermanentSelectVillaTownEt.text.toString())
                    }

                    startActivity(intent)

                }catch ( e : Exception){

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
                                viewModel.getTaluka(mBinding.dlCurrentAddressStateEt.contentDescription.toString(),   it )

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
                                viewModel.getTaluka( mBinding.dlPermanentAddressStateEt.contentDescription.toString(),  it )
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
                    mBinding.dlCurrentAddressStateEt.contentDescription.toString(),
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
                    mBinding.dlPermanentAddressStateEt.contentDescription.toString(),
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
            perStateCd = currStateCd

            mBinding.dlPermanentAddressStateEt.text = mBinding.dlCurrentAddressStateEt.text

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

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView

        txt_dialog.text = message

        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par)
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
}