package com.nic.mparivahan.ClServices.View.NewCl

import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.format.DateFormat
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.ClServices.Pojo.NewClPojo.SpinnerPojo
import com.nic.mparivahan.ClServices.View.NewCl.ClAdapters.NewClAdapter
import com.nic.mparivahan.ClServices.View.NewCl.ClAdapters.RtoClAdapter
import com.nic.mparivahan.ClServices.View.NewCl.ClAdapters.StateClAdapter
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Model.GetCurrentRTO.RtosMaster
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.State.CurrentRTOAdapter
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityNewClOneBinding
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.sarathiStateApi.StateMaster
import java.text.SimpleDateFormat
import java.util.*
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants

class NewClOne : AppCompatActivity() {

    lateinit var mBinding: ActivityNewClOneBinding

    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var session: LanguageKeySession
    lateinit var sarathiSession: SarthiSession

    var cal = Calendar.getInstance()

    lateinit var state_list: ArrayList<StateMaster>
    lateinit var mRtosMaster: ArrayList<RtosMaster>

    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var retrofitService: DlServiceInt

    var state_code: String = MultiServiceConstants.ZERO
    lateinit var state_name: String
    var rto_code: String = MultiServiceConstants.ZERO
    lateinit var rto_name: String

    lateinit var religionCode: String
    lateinit var eduCode: String
    lateinit var relationCode: String
    lateinit var bloodGrp: String
    var appGender: String = MultiServiceConstants.ONE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_new_cl_one)

        mBinding = ActivityNewClOneBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        initFun()
        observerFun()
        spinner()
        LanguageChange.newClOne(this, mBinding )

        mBinding.maleRb.setOnClickListener {
            appGender = MultiServiceConstants.ONE
        }
        mBinding.femaleRb.setOnClickListener {
            appGender = MultiServiceConstants.TWO
        }
        mBinding.transgenderRb.setOnClickListener {
            appGender = "3"
        }

        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format(MultiServiceConstants.dd, cal.time) as String
                val month = DateFormat.format(MultiServiceConstants.MM, cal.time) as String
                val year = DateFormat.format(MultiServiceConstants.yyyy, cal.time) as String

                mBinding.dlDob.text = "$day-$month-$year"
            }

        mBinding.dlDob.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                this,
                dateSetListener,
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            )

            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)

        }

        mBinding.currentState.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                    state_code = state_list[i].state_code
                    state_name = state_list[i].state_name
                    dlServicesViewModel.getCurrentRTO(this@NewClOne, state_code)
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }

		mBinding.mHeader.mvvmBack.setOnClickListener {
    			finish()
		}

        mBinding.currentRto.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                    if (i == 0) {
                        rto_code = "0"
                    } else {
                        rto_name = mRtosMaster[i].rto_name
                        rto_code = mRtosMaster[i].rto_code
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }
    }

    private fun spinner() {
        var mReligionPojo = ArrayList<SpinnerPojo>()

        mReligionPojo.add(0, SpinnerPojo(MultiServiceConstants.ZERO, MultiServiceConstants.Select_Religion))
        mReligionPojo.add(1, SpinnerPojo(MultiServiceConstants.G, MultiServiceConstants.Hindu))
        mReligionPojo.add(2, SpinnerPojo(MultiServiceConstants.R, MultiServiceConstants.Muslim))
        mReligionPojo.add(3, SpinnerPojo(MultiServiceConstants.T, MultiServiceConstants.Sikh))
        mReligionPojo.add(4, SpinnerPojo(MultiServiceConstants.X, MultiServiceConstants.Christian))
        mReligionPojo.add(5, SpinnerPojo(MultiServiceConstants.F, MultiServiceConstants.Other))

        val relAdapter = NewClAdapter(this, mReligionPojo as ArrayList<SpinnerPojo?>?)
        mBinding.spnReligion.adapter = relAdapter

        var mEducationPojo = ArrayList<SpinnerPojo>()

        mEducationPojo.add(0, SpinnerPojo(MultiServiceConstants.TT, MultiServiceConstants.S_E_Q))
        mEducationPojo.add(1, SpinnerPojo(MultiServiceConstants.FIVE, MultiServiceConstants.EQ_10))
        mEducationPojo.add(2, SpinnerPojo(MultiServiceConstants.THREE, MultiServiceConstants.EQ_10_S))
        mEducationPojo.add(3, SpinnerPojo(MultiServiceConstants.SIX, MultiServiceConstants.D_i_D))
        mEducationPojo.add(4, SpinnerPojo(MultiServiceConstants.THIRTEEN, MultiServiceConstants.D_O_D))
        mEducationPojo.add(5, SpinnerPojo(MultiServiceConstants.EIGHT, MultiServiceConstants.G_I_MS))
        mEducationPojo.add(6, SpinnerPojo(MultiServiceConstants.SEVEN, MultiServiceConstants.G_A_MS))
        mEducationPojo.add(7, SpinnerPojo(MultiServiceConstants.FOUR, MultiServiceConstants.ITI))
        mEducationPojo.add(8, SpinnerPojo(MultiServiceConstants.TWELVE, MultiServiceConstants.M_PHIL))
        mEducationPojo.add(9, SpinnerPojo(MultiServiceConstants.TEN, MultiServiceConstants.P_O_D))
        mEducationPojo.add(10, SpinnerPojo(MultiServiceConstants.NINE, MultiServiceConstants.P_O_N_D))
        mEducationPojo.add(11, SpinnerPojo(MultiServiceConstants.ELEVEN, MultiServiceConstants.P_O_A_D))

        val eduAdapter = NewClAdapter(this, mEducationPojo as ArrayList<SpinnerPojo?>?)
        mBinding.spnEduQual.adapter = eduAdapter

        var mRelationPojo = ArrayList<SpinnerPojo>()

        mRelationPojo.add(0, SpinnerPojo(MultiServiceConstants.ZERO, MultiServiceConstants.SEL_REL))
        mRelationPojo.add(1, SpinnerPojo(MultiServiceConstants.F, MultiServiceConstants.Father_name))
        mRelationPojo.add(2, SpinnerPojo(MultiServiceConstants.M, MultiServiceConstants.Mother_name))
        mRelationPojo.add(3, SpinnerPojo(MultiServiceConstants.H, MultiServiceConstants.Husband_Name))
        mRelationPojo.add(3, SpinnerPojo(MultiServiceConstants.G, MultiServiceConstants.Guardian_Name))

        val relationAdapter = NewClAdapter(this, mRelationPojo as ArrayList<SpinnerPojo?>?)
        mBinding.spnRelation.adapter = relationAdapter


        var mBloodGrp = ArrayList<SpinnerPojo>()

        mBloodGrp.add(0,SpinnerPojo(MultiServiceConstants.S_B_G,MultiServiceConstants.S_B_G))
        mBloodGrp.add(1,SpinnerPojo(MultiServiceConstants.A_PLUS,MultiServiceConstants.A_PLUS))
        mBloodGrp.add(2,SpinnerPojo(MultiServiceConstants.A_MINUS,MultiServiceConstants.A_MINUS))
        mBloodGrp.add(3,SpinnerPojo(MultiServiceConstants.A_O_PLUS,MultiServiceConstants.A_O_PLUS))
        mBloodGrp.add(4,SpinnerPojo(MultiServiceConstants.A_B_PLUS,MultiServiceConstants.A_B_PLUS))
        mBloodGrp.add(5,SpinnerPojo(MultiServiceConstants.A_BB_PLUS,MultiServiceConstants.A_BB_PLUS))
        mBloodGrp.add(6,SpinnerPojo(MultiServiceConstants.AB_PLUS,MultiServiceConstants.AB_PLUS))
        mBloodGrp.add(7,SpinnerPojo(MultiServiceConstants.AB_MINUS,MultiServiceConstants.AB_MINUS))
        mBloodGrp.add(8,SpinnerPojo(MultiServiceConstants.B_PLUS,MultiServiceConstants.B_PLUS))
        mBloodGrp.add(9,SpinnerPojo(MultiServiceConstants.B_MINUS,MultiServiceConstants.B_MINUS))
        mBloodGrp.add(10,SpinnerPojo(MultiServiceConstants.O_PLUS,MultiServiceConstants.O_PLUS))
        mBloodGrp.add(11,SpinnerPojo(MultiServiceConstants.O_MIN,MultiServiceConstants.O_MIN))

        val bloodAdapter = NewClAdapter(this, mBloodGrp as ArrayList<SpinnerPojo?>?)
        mBinding.spnBloodGroup.adapter = bloodAdapter
/*
        val arrayAdapter: ArrayAdapter<String> =
            ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, mBloodGrp)
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        mBinding.spnBloodGroup.adapter = arrayAdapter
*/

        mBinding.spnRelation.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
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

        mBinding.spnReligion.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                adapterView: AdapterView<*>?,
                view: View,
                i: Int,
                l: Long
            ) {
                religionCode = mReligionPojo[i].code
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }

        mBinding.spnEduQual.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                adapterView: AdapterView<*>?,
                view: View,
                i: Int,
                l: Long
            ) {
                eduCode = mEducationPojo[i].code
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }

        mBinding.spnBloodGroup.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    bloodGrp = mBloodGrp[i].code
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }

    }


    private fun initFun() {

        mContext = this@NewClOne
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

        retrofitService = DlServiceInt.getDlInstance(mContext)
        dlServicesViewModel = ViewModelProvider(
            this,
            DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        ).get(DlServicesViewModel::class.java)

        pDialog.show()

        mBinding.mHeader.serviceLabel.text = sarathiSession.getName()

        dlServicesViewModel.getCurrentState(this@NewClOne)


        mBinding.btnNext.setOnClickListener {


            if (isValidFormData()) {

                var userDob: Date = SimpleDateFormat("dd-MM-yyyy").parse(mBinding.dlDob.text.toString())
                var today = Date()
                var diff = today.time - userDob.time
                var numOfDays = (diff / (1000 * 60 * 60 * 24)).toInt()

//            val hours = (diff / (1000 * 60 * 60)).toInt()
//            val minutes = (diff / (1000 * 60)).toInt()
//            val seconds = (diff / 1000).toInt()

                if (numOfDays < 6570) {
                    Toast.makeText(
                        this,
                        getString(R.string.age_should_be_18_years_or_older),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {

                    try{
                        val intent = Intent(this, NewClTwo::class.java)
                        intent.putExtra(MultiServiceConstants.state_code, state_code)
                        intent.putExtra(MultiServiceConstants.rto_code, rto_code)
                        intent.putExtra(MultiServiceConstants.rto_name, rto_name)

                        intent.putExtra(MultiServiceConstants.clFirstName, mBinding.etApplicantName.text.toString().trim())

                        if (mBinding.etApplicantmdlName.text.toString().isNullOrEmpty()) {
                            intent.putExtra(MultiServiceConstants.clMiddleName, "")
                        } else {
                            intent.putExtra(MultiServiceConstants.clMiddleName,
                                mBinding.etApplicantmdlName.text.toString().trim()
                            )
                        }

                        if(mBinding.etApplicantlastName.text.isNullOrEmpty()){
                            intent.putExtra(MultiServiceConstants.clLastName,  "")
                        }else{
                            intent.putExtra(MultiServiceConstants.clLastName,  mBinding.etApplicantlastName.text.toString().trim())
                        }

                        intent.putExtra(MultiServiceConstants.clRelation, relationCode)
                        intent.putExtra(MultiServiceConstants.relFirstName, mBinding.txtrelfnameval.text.toString().trim())

                        if (mBinding.txtrelmnameval.text.toString().trim().isNullOrEmpty()) {
                            intent.putExtra(MultiServiceConstants.relMiddleName, "")
                        } else {
                            intent.putExtra(
                                    MultiServiceConstants.relMiddleName,
                                mBinding.txtrelmnameval.text.toString().trim()
                            )
                        }

                        if(mBinding.txtrellnameval.text.isNullOrEmpty()){
                            intent.putExtra(MultiServiceConstants.relLastName, "")
                        }else{
                            intent.putExtra(MultiServiceConstants.relLastName, mBinding.txtrellnameval.text.toString().trim())
                        }

                        intent.putExtra(MultiServiceConstants.appGender, appGender)
                        intent.putExtra(MultiServiceConstants.appDob, mBinding.dlDob.text.toString().trim())
                        intent.putExtra(MultiServiceConstants.clEdu, eduCode)
                        intent.putExtra(MultiServiceConstants.clBlood, bloodGrp)
                        intent.putExtra(MultiServiceConstants.clPhone, mBinding.etPhoneNo.text.toString().trim())
                        intent.putExtra(MultiServiceConstants.clEmail, mBinding.etEmailId.text.toString().trim())
                        intent.putExtra(MultiServiceConstants.clMobile, mBinding.etMobileNo.text.toString().trim())
                        intent.putExtra(MultiServiceConstants.clAlterMobile, mBinding.etAltMobileNo.text.toString().trim())
                        if(mBinding.etIdentificationMark1.text.isNullOrEmpty()){
                            intent.putExtra(MultiServiceConstants.mark1, MultiServiceConstants.NA)
                        }else{
                            intent.putExtra(MultiServiceConstants.mark1, mBinding.etIdentificationMark1.text.toString().trim())
                        }

                        if(mBinding.etIdentificationMark2.text.isNullOrEmpty()){
                            intent.putExtra(MultiServiceConstants.mark2, mBinding.etIdentificationMark2.text.toString().trim())
                        }else{
                            intent.putExtra(MultiServiceConstants.mark2, mBinding.etIdentificationMark2.text.toString().trim())
                        }



                        startActivity(intent)

                    }catch (e : Exception){}

                }
            }
        }
    }

    private fun observerFun() {
        dlServicesViewModel.mCurrentStateSarathi.observe(this, androidx.lifecycle.Observer {
            try {
                if (it.status_code.equals(MultiServiceConstants.DZ, ignoreCase = true)) {
                    state_list = it.StateMaster as ArrayList<StateMaster>
                    state_list.add(0, StateMaster(MultiServiceConstants.Select_State, MultiServiceConstants.ZERO))

                    val adapter = StateClAdapter(this, state_list as ArrayList<StateMaster?>?)
                    mBinding.currentState.adapter = adapter

                } else {
                    state_list = ArrayList<StateMaster>()
                    state_list.add(0, StateMaster(MultiServiceConstants.Select_State, MultiServiceConstants.ZERO))
                    val adapter = StateClAdapter(this, state_list as ArrayList<StateMaster?>?)
                    mBinding.currentState.adapter = adapter
                }
            } catch (error: Exception) {
                pDialog.dismiss()

                Toast.makeText(
                    applicationContext,
                    session.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            }
        })

        dlServicesViewModel.mErrorCurrentStateSarathi.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()

            Toast.makeText(
                applicationContext,
                session.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                ),
                Toast.LENGTH_LONG
            ).show()
        })

        dlServicesViewModel.mCurrentRTO.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()

            try {
                if (it.status_code.equals(MultiServiceConstants.DZ, ignoreCase = true)) {

                    mRtosMaster = it.RtosMaster as ArrayList<RtosMaster>
                    mRtosMaster.add(
                        0,
                        RtosMaster( getString(R.string.please_select_rto), MultiServiceConstants.ZERO))

                    val adapter = RtoClAdapter(this, mRtosMaster as ArrayList<RtosMaster?>?)
                    mBinding.currentRto.adapter = adapter

                    mBinding.currentRto.isEnabled = true;
                    mBinding.currentRto.isClickable = true

                } else {
                    mRtosMaster = it.RtosMaster as ArrayList<RtosMaster>
                    mRtosMaster.add(
                        0, RtosMaster(
                            session.getPrefsData(
                                LanguageConstants.SELECT_RTO,
                                getString(R.string.please_select_rto)
                            )!!, "0"
                        )
                    )
                    val adapter = RtoClAdapter(this, mRtosMaster as ArrayList<RtosMaster?>?)
                    mBinding.currentRto.adapter = adapter
                }
            } catch (error: Exception) {
                pop_up_msg(
                    session.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        })

        dlServicesViewModel.mErrorCurrentRTO.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            pop_up_msg(
                session.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )
        })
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
        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par)
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, MultiServiceConstants.OK)

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun isValidFormData(): Boolean {

        if (state_code == "0") {
            Toast.makeText(
                this, session.getPrefsData(LanguageConstants.LABEL_LOG_SEL_STATE,
                    MultiServiceConstants.pls_sel_state), Toast.LENGTH_SHORT
            ).show()

            return false
        } else if (rto_code == MultiServiceConstants.ZERO) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.SELECT_RTO,
                    getString(R.string.please_select_rto)), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etApplicantName.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                    getString(R.string.enter_first_name)), Toast.LENGTH_SHORT
            ).show()

            return false
        } else if (mBinding.etApplicantName.text.length < 3) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.enter_valid_3_first_name,
                    getString(R.string.enter_valid_3_first_name)), Toast.LENGTH_SHORT
            ).show()

            return false
        }
//        else if (mBinding.etApplicantlastName.text.isEmpty()) {
//            Toast.makeText(
//                this, session.getPrefsData(
//                    LanguageConstants.PLEASE_ENTER_LAST_NAME,
//                    getString(R.string.enter_last_name)), Toast.LENGTH_SHORT
//            ).show()
//            return false
//        }
        else if (mBinding.etApplicantlastName.text.length < 3 && mBinding.etApplicantlastName.text.isNotEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.enter_valid_rel_3_last_name,
                    getString(R.string.enter_valid_rel_3_last_name)), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (relationCode == MultiServiceConstants.ZERO) {
            Toast.makeText(
                this, session.getPrefsData(LanguageConstants.PLEASE_SELECT_RELATION,
                    getString(R.string.select_relation)), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.txtrelfnameval.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(LanguageConstants.PLEASE_ENTER_REL_FIRST_NAME,
                    getString(R.string.rel_first_name)), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.txtrelfnameval.text.length < 3) {
            Toast.makeText(
                this, session.getPrefsData(LanguageConstants.enter_valid_rel_3_first_name,
                    getString(R.string.enter_valid_rel_3_first_name)), Toast.LENGTH_SHORT
            ).show()
            return false
        }
//        else if (mBinding.txtrellnameval.text.isEmpty()) {
//            Toast.makeText(
//                this, session.getPrefsData(LanguageConstants.PLEASE_ENTER_REL_LAST_NAME,
//                    getString(R.string.rel_last_name)), Toast.LENGTH_SHORT
//            ).show()
//            return false
//        }
        else if (mBinding.txtrellnameval.text.length < 3 && mBinding.txtrellnameval.text.isNotEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(LanguageConstants.enter_valid_rel_3_last_name,
                    getString(R.string.enter_valid_rel_3_last_name)), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlDob.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(LanguageConstants.KINDLY_ENTER_BD,
                    getString(R.string.please_enter_bd)), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etBirthPlace.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(LanguageConstants.EDIT_DL_SERV_ENTER_BIRTH_PLAC,
                    getString(R.string.enter_birth_place)), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etBirthPlace.text.length < 3) {
            Toast.makeText(
                this, session.getPrefsData(LanguageConstants.PLEASE_ENTER_VALID_PLACE,
                    getString(R.string.valid_place)), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (religionCode == MultiServiceConstants.ZERO) {
            Toast.makeText(
                this, session.getPrefsData(LanguageConstants.PLEASE_SELECT_REGION,
                    getString(R.string.select_religion)), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (eduCode == MultiServiceConstants.TT) {
            Toast.makeText(
                this, session.getPrefsData(LanguageConstants.PLEASE_SELECT_EDUCATION,
                    getString(R.string.select_education)), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (bloodGrp == MultiServiceConstants.S_B_G) {
            Toast.makeText(
                this, session.getPrefsData(LanguageConstants.PLEASE_SELECT_BG,
                    getString(R.string.select_bg)), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etMobileNo.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(LanguageConstants.LABEL_MB,
                    getString(R.string.enter_mobile_number)), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etMobileNo.text.length < 10) {
            Toast.makeText(
                this,
                session.getPrefsData(
                    LanguageConstants.lbl_enter_valid_number,
                    getString(R.string.enter_mobile_no)),
                Toast.LENGTH_LONG
            ).show()
            return false
        }
//        else if (mBinding.etIdentificationMark1.text.isEmpty()) {
//            Toast.makeText(
//                this,
//                session.getPrefsData(
//                    LanguageConstants.MARK_ONE,
//                    getString(R.string.enter_identification_mark_1)),
//                Toast.LENGTH_LONG
//            ).show()
//            return false
//        } else if (mBinding.etIdentificationMark2.text.isEmpty()) {
//            Toast.makeText(
//                this,
//                session.getPrefsData(
//                    LanguageConstants.MARK_TWO,
//                    getString(R.string.enter_identification_mark_2)),
//                Toast.LENGTH_LONG
//            ).show()
//            return false
//        }
//        else if (mBinding.etIdentificationMark1.text.length < 3) {
//            Toast.makeText(
//                this,
//                session.getPrefsData(
//                    LanguageConstants.VALID_MARK_ONE,
//                    getString(R.string.enter_identification_mark_1)),
//                Toast.LENGTH_LONG
//            ).show()
//            return false
//        } else if (mBinding.etIdentificationMark2.text.length < 3) {
//            Toast.makeText(
//                this,
//                session.getPrefsData(
//                    LanguageConstants.VALID_MARK_TWO,
//                    getString(R.string.enter_identification_mark_2)),
//                Toast.LENGTH_LONG
//            ).show()
//            return false
//        }
        return true
    }

}