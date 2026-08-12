package com.nic.mparivahan.ClServices.View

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
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.ClServices.Factory.ClModeFactory
import com.nic.mparivahan.ClServices.Repository.ClDlRepo
import com.nic.mparivahan.ClServices.ViewModel.ClDlViewModel
import com.nic.mparivahan.ClServicesMainScreens.ClDetailsTop
import com.nic.mparivahan.ClServicesMainScreens.ClSubmitScreen
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityChangeOfAddressClBinding
import com.nic.mparivahan.dlservices.data.model.*
import com.nic.mparivahan.dlservices.ui.coa.ChangeOfAddressVM
import com.nic.mparivahan.dlservices.utilities.DL_RENEWAL_CURRENT_ADDRESS
import com.nic.mparivahan.dlservices.utilities.DL_RENEWAL_PERMANENT_ADDRESS
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.StringPickerDialog

class ChangeOfAddressCl : AppCompatActivity() {

    lateinit var mBinding: ActivityChangeOfAddressClBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var session: LanguageKeySession

    lateinit var dlValue: String
    lateinit var dobValue: String
    lateinit var fatherName: String
    lateinit var clName: String
    lateinit var clPhoto: String

    lateinit var rtoCode: String
    lateinit var stateCode: String
    lateinit var stateName: String
    lateinit var Mobile_no: String
    lateinit var rtoName: String

    private var isCurrentOrPermanentAddress: String = ""
    lateinit var currStateCd: String
    lateinit var perStateCd: String

    private var mStateList: List<StateMasterItem?>? = null
    private var mCurrDistList: List<DistrictsMasterItem?>? = null
    private var mPermDistList: List<DistrictsMasterItem?>? = null
    private var mCurrTalukaList: List<TalukaMasterItem?>? = null
    private var mPermTalukaList: List<TalukaMasterItem?>? = null
    private var mCurrVillageOrTownList: List<VillageOrTownMasterItem?>? = null
    private var mPermVillageOrTownList: List<VillageOrTownMasterItem?>? = null

    var presentAdd = DlAddress("", "", "", "", "", "", "", "")
    var permanentAdd = DlAddress("", "", "", "", "", "", "", "")

    private lateinit var viewModel: ChangeOfAddressVM

    lateinit var mClDlViewModel: ClDlViewModel
    lateinit var mClInter: ClInter
    lateinit var sarathiSession: SarthiSession

    var address: String = ""
    var issuing_authority: String = ""
    var validity: String = ""
    var cl_Status: String = ""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_change_of_address_cl)
        initFun()
        apiCallingFun()
        apiResponseFun()
        listener()
        multiService()
        LanguageChange.addressChangeCl(this, mBinding)


        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }
    }

    private fun multiService() {
        mBinding.multiHead.serviceLabel.text = sarathiSession.getName()
        mBinding.multiHead.serviceLabelDl.paintFlags = mBinding.multiHead.serviceLabelDl.paintFlags or
                Paint.UNDERLINE_TEXT_FLAG
        mBinding.multiHead.serviceLabelDl.text = dlValue.toString().trim()

        mBinding.multiHead.serviceLabelDl.setOnClickListener {

            try{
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

            }catch (e : Exception){

            }
        }

    }


    private fun initFun() {
        mBinding = ActivityChangeOfAddressClBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        mContext = this@ChangeOfAddressCl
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

        try {
            dobValue = intent.getStringExtra(MultiServiceConstants.dobValue).toString()
            dlValue = intent.getStringExtra(MultiServiceConstants.dlValue).toString()
            fatherName = intent.getStringExtra(MultiServiceConstants.fatherName).toString()
            clName = intent.getStringExtra(MultiServiceConstants.clName).toString()
            clPhoto = intent.getStringExtra(MultiServiceConstants.clPhoto).toString()

            rtoCode = intent.getStringExtra(MultiServiceConstants.rtoCode).toString()
            rtoName = intent.getStringExtra(MultiServiceConstants.rtoName).toString()
            stateCode = intent.getStringExtra(MultiServiceConstants.stateCode).toString()
            stateName = intent.getStringExtra(MultiServiceConstants.stateName).toString()
            Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()

            mBinding.dlCurrentAddressStateEt.setText(stateName)
            mBinding.dlPermanentAddressStateEt.setText(stateName)

            mBinding.tvClDetails.text =  session.getPrefsData(LanguageConstants.CL_NO, MultiServiceConstants.CL_No) + " " + dlValue
            mBinding.mHeader.serviceLabel.text = sarathiSession.getName()

            address = intent.getStringExtra(MultiServiceConstants.address).toString()
            issuing_authority = intent.getStringExtra(MultiServiceConstants.issuing_authority).toString()
            validity = intent.getStringExtra(MultiServiceConstants.validity).toString()
            cl_Status = intent.getStringExtra(MultiServiceConstants.cl_Status).toString()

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


        } catch (e: Exception) {

        }



        mClInter = ClInter.getInstance(mContext)

        mClDlViewModel = ViewModelProvider(
            this,
            ClModeFactory(ClDlRepo(mClInter))
        ).get(ClDlViewModel::class.java)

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
            viewModel.getDistrict(stateCode)
        } else {
            Toast.makeText(
                applicationContext, session.getPrefsData(
                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                    getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
            ).show()
            /*Toast.makeText(
                    applicationContext,
                    "Please Check Your Internet connection",
                    Toast.LENGTH_LONG
            ).show()*/
        }


    }

    private fun apiResponseFun() {
        /*
                viewModel.dlStateResponse.observe(this, {
                    try {
                        pDialog.dismiss()
                        if (it.statusCode == "00") {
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
                })
        */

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
                } else if (it?.statusCode == MultiServiceConstants.ZERO_ONE) {
                    pop_up_msg(MultiServiceConstants.NO_TALUKA_FOUND)
                } else {
                    pop_up_msg(MultiServiceConstants.NO_VILL_FOUND)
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
            Log.d("addResponse", it.toString())
            try {
                when {
                    it.status_code.equals(MultiServiceConstants.DZ, true) -> {

                        if (it.ClServiceAckknowledgement[0].applicationNo.isNullOrEmpty()) {
                            pop_up_msg(
                                    session.getPrefsData(
                                            LanguageConstants.SERVICE_NOT_AVAIL, MultiServiceConstants.went_wrong
                                    )
                            )
                        } else {
                            try {
                                val intent = Intent(this, ClSubmitScreen::class.java)
                                intent.putExtra(MultiServiceConstants.appNumber, it.ClServiceAckknowledgement[0].applicationNo)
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
                                intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
                                intent.putExtra(MultiServiceConstants.validity, validity).toString()
                                intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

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
                                        LanguageConstants.SERVICE_NOT_AVAIL, MultiServiceConstants.went_wrong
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

    private fun listener() {

        mBinding.tvViewDetails.setOnClickListener {
            try {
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
            catch (e : Exception){}

        }

        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        mBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        mBinding.submitRequest.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {
                if (isValidFormData()) {
                    pop_up_confirm(
                        mContext, session.getPrefsData(
                            LanguageConstants.LABEL_WANT_TO_PROCEED, MultiServiceConstants.sure_to_proceed
                        )
                    )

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

        mBinding.dlCurrentAddressStateEt.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {
                /*openStatePicker(
                    DL_RENEWAL_CURRENT_ADDRESS
                )*/
            } else {
                Toast.makeText(
                    mContext,
                    MultiServiceConstants.INTERNET,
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
                /*openStatePicker(
                    DL_RENEWAL_PERMANENT_ADDRESS
                )*/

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
                    R.id.dl_permanent_village_rb -> getPermanentVillageOrTownList("R")
                    R.id.dl_permanent_town_rb -> getPermanentVillageOrTownList("U")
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
                                //viewModel.getTaluka(mBinding.dlCurrentAddressStateEt.contentDescription.toString(),   it )
                                viewModel.getTaluka(stateCode, it)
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
                                //viewModel.getTaluka( mBinding.dlPermanentAddressStateEt.contentDescription.toString(),  it )
                                viewModel.getTaluka(stateCode, it)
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
                    villageOrTown = if (mBinding.townRb.isChecked) "U" else "R"
                }
                else -> {
                    mPermTalukaList?.forEach { lists.add(it?.subDistname.toString()) }
                    villageOrTown = if (mBinding.dlPermanentTownRb.isChecked) "U" else "R"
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
                    stateCode,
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
                    stateCode,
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
            /*
                        permanentAdd = presentAdd
                        perStateCd = currStateCd
            */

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

                mClDlViewModel.changeAddressCl(this@ChangeOfAddressCl,
                    stateCode,
                    rtoCode,
                    mBinding.dlParmanentHouseNumberEt.text.toString(),
                    mBinding.dlSelectVillaTownStreetEt.text.toString(),
                    mBinding.dlParmanentVillaTownLandmarkEt.text.toString(),
                    mBinding.dlSelectVillaTownPincodeEt.text.toString(),
                    mBinding.dlParmanentHouseNumberEt.text.toString(),
                    mBinding.dlParmanentVillaTownStreetEt.text.toString(),
                    mBinding.dlSelectVillaTownLandmarkEt.text.toString(),
                    mBinding.dlSelectVillaTownPincodeEt.text.toString(),
                    permanentAdd.district!!,
                    permanentAdd.villageOrTown!!,
                    presentAdd.district!!,
                    presentAdd.villageOrTown!!,
                    permanentAdd.subDistrict!!,
                    presentAdd.subDistrict!!,
                    MultiServiceConstants.FFTH,
                    dlValue,
                    dobValue

                )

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