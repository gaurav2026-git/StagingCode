package com.nic.mparivahan.ProfileDetails.ProfileViews

import android.Manifest
import android.annotation.SuppressLint
import android.app.*
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.ImageDecoder
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.provider.Settings
import android.text.format.DateFormat
import android.util.Log
import android.view.View
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.android.volley.*
import com.google.gson.Gson
import com.nic.mparivahan.Account.Adapter.StateAdapter
import com.nic.mparivahan.Account.CreateAccountServices
import com.nic.mparivahan.Account.Model.State
import com.nic.mparivahan.Account.Model.StateMaster
import com.nic.mparivahan.Account.Repository.CreateAccountRepoistory
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Account.ViewModel.CreateAccountScreenModelFactory
import com.nic.mparivahan.Account.ViewModel.CreateAccountViewModel
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageChange.Companion.userprofile
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.ProfileDetails.JavaModek.BldGrp
import com.nic.mparivahan.ProfileDetails.ProfileAdapter.UserBloodAdapter
import com.nic.mparivahan.ProfileDetails.ProfileInterface.UserBloodDetails
import com.nic.mparivahan.ProfileDetails.ProfileService.SaveCitizenProfileService
import com.nic.mparivahan.ProfileDetails.ProfileUtils.ProfileUtilsFields
import com.nic.mparivahan.ProfileDetails.Repository.UserBloodRepository
import com.nic.mparivahan.ProfileDetails.ViewModel.UserBloodFactory
import com.nic.mparivahan.ProfileDetails.ViewModel.UserBloodViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.PaggingSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityUserDetailsBinding
import com.nic.mparivahan.dlservices.utilities.*
import com.nic.mparivahan.dlservices.widget.CircleImageView
import org.json.JSONObject
import java.io.IOException
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList


class UserDetails : AppCompatActivity()
{

    private lateinit var mContext: Context
    lateinit var mUserBloodViewModel: UserBloodViewModel
    lateinit var mUserService: UserBloodDetails
    lateinit var mUserName: EditText
    lateinit var mDob: TextView
    lateinit var mHeight: EditText
    lateinit var mWeight: EditText

    private lateinit var maleRadioButton: RadioButton
    private lateinit var femaleRadioButton: RadioButton
    private lateinit var otherRadioButton: RadioButton
    private lateinit var mSpinner: Spinner
    private lateinit var em_next: LinearLayout
    private lateinit var date: DatePickerDialog.OnDateSetListener
    private lateinit var myCalendar: Calendar

    lateinit var userGender: String
    lateinit var dateOfBirth: String
    lateinit var selectedItem: String
    private var cpRecordId: Int = 0
    private var bloodGroupValue: Int = 0

    lateinit var json: JSONObject

    lateinit var dobCalendar: ImageView
    lateinit var mvvm_back: ImageView
    lateinit var dobDate: TextView
    lateinit var dobMonth: TextView
    lateinit var dobYear: TextView
    lateinit var profile_txt: TextView
    lateinit var queue: RequestQueue
    lateinit var mSessionmanger: UserSessionManager

    lateinit var pDialog: ProgressDialog
    lateinit var bloodgroup: ArrayList<BldGrp>
    lateinit var uploadIv: CircleImageView
    var uploadedImgPath: String = ""
    var imgType: String = ""

    private lateinit var mBinding: ActivityUserDetailsBinding

    lateinit var viewModel: CreateAccountViewModel
    lateinit var stateCode: String
    lateinit var retrofitService: CreateAccountServices
    var state_list: ArrayList<State> = ArrayList()
    lateinit var userSessionManager: UserSessionManager
    lateinit var langSession: LanguageKeySession

    companion object {
        private const val PERMISSION_CODE_IMAGE = 10001
    }

    @SuppressLint("SetTextI18n", "SimpleDateFormat")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        mBinding = ActivityUserDetailsBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        mContext = this@UserDetails
        userprofile(mContext, mBinding)
        langSession = LanguageKeySession(this@UserDetails)
        mSessionmanger = UserSessionManager(this)
        userSessionManager = UserSessionManager(this)
        retrofitService = CreateAccountServices.getInstance(mContext)
        mUserService = UserBloodDetails.getInstance(mContext)
        getId()
        myCalendar = Calendar.getInstance()
        disableDisableLayout()

        date = DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
            myCalendar.set(Calendar.YEAR, year)
            myCalendar.set(Calendar.MONTH, monthOfYear)
            myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)
            updateLabel()
        }

        mUserBloodViewModel =
                ViewModelProvider(this, UserBloodFactory(UserBloodRepository(mUserService))).get(
                        UserBloodViewModel::class.java
                )


        if (CheckConnection.checkForInternet(this))
        {
            Log.e("ProfileCalling","test")
            pDialog = ProgressDialog(mContext)
            pDialog.setMessage("Please wait...")
            pDialog.setCancelable(false)
            pDialog.setCanceledOnTouchOutside(false)
            pDialog.show()

            mUserBloodViewModel.getUserBloodDetails()
        }
        else {
            Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                    "Please check your internet connection"
                ),

                Toast.LENGTH_LONG
            ).show()
        }


        //For edit the profile -- >
        mBinding.editProfile.setOnClickListener(View.OnClickListener {

            mBinding.editProfile.background = getResources().getDrawable(R.drawable.blue_button_style)
            mBinding.viewProfile.background = getResources().getDrawable(R.drawable.edit_button_brown)
            mBinding.editProfile.setTextColor(ContextCompat.getColor(this, R.color.white))
            mBinding.viewProfile.setTextColor(ContextCompat.getColor(this, R.color.black))
            mBinding.emNext.visibility = View.VISIBLE
            mBinding.profileTxt.text = langSession.getPrefsData(LanguageConstants.update_profile,"Update Profile")
            enableDisableLayout()

        })


        mBinding.viewProfile.setOnClickListener(View.OnClickListener {

            mBinding.editProfile.background = getResources().getDrawable(R.drawable.edit_button_brown)
            mBinding.viewProfile.background = getResources().getDrawable(R.drawable.blue_button_style)
            mBinding.viewProfile.setTextColor(ContextCompat.getColor(this, R.color.white))
            mBinding.editProfile.setTextColor(ContextCompat.getColor(this, R.color.black))
            mBinding.emNext.visibility = View.GONE
            disableDisableLayout()
        })

        mUserBloodViewModel.mBloodGroupModel.observe(this) {


            if(pDialog.isShowing)
            {
                pDialog.dismiss()
            }

            try
            {
                bloodgroup = it.bloodGroups as ArrayList<BldGrp>
                val blood = BldGrp()
                blood.setBldgrpName("Select Blood Group")
                bloodgroup.add(0, blood)
                val adapter = UserBloodAdapter(mContext, bloodgroup as ArrayList<BldGrp?>?)
                adapter.setDropDownViewResource(R.layout.custom_spinner)
                mSpinner.adapter = adapter

                if (CheckConnection.checkForInternet(this))
                {
                    mUserBloodViewModel.getCitizenProfile(mSessionmanger.getID().toLong(),this)
                }
                else
                {
                    Toast.makeText(
                        applicationContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                            "Please check your internet connection"
                        ), Toast.LENGTH_LONG
                    ).show()
                }

            }
            catch (e:Exception)
            {
                var bloodgroup =   ArrayList<BldGrp>()
                val blood = BldGrp()
                blood.setBldgrpName("Select Blood Group")
                bloodgroup.add(0, blood)
                val adapter = UserBloodAdapter(mContext, bloodgroup as ArrayList<BldGrp?>?)
                adapter.setDropDownViewResource(R.layout.custom_spinner)
                mSpinner.adapter = adapter

                if (CheckConnection.checkForInternet(this))
                {
                    mUserBloodViewModel.getCitizenProfile(mSessionmanger.getID().toLong(),this)
                }

            }
        }


        mUserBloodViewModel.mBloodError.observe(this) {

            if(pDialog.isShowing)
            {
                pDialog.dismiss()
            }
            var bloodgroup =   ArrayList<BldGrp>()
            val blood = BldGrp()
            blood.setBldgrpName("Select Blood Group")
            bloodgroup.add(0, blood)
            val adapter = UserBloodAdapter(mContext, bloodgroup as ArrayList<BldGrp?>?)
            adapter.setDropDownViewResource(R.layout.custom_spinner)
            mSpinner.adapter = adapter

            if (CheckConnection.checkForInternet(this))
            {
                mUserBloodViewModel.getCitizenProfile(mSessionmanger.getID().toLong(),this)
            }

        }

        mUserBloodViewModel.mgetCitizenProfile.observe(this) {
            if (it.statusDesc == "Success")
            {
                pDialog.dismiss()
                cpRecordId = it.mparCitizenProfile.cpRecordId
                try
                {
                    var bloodGroup = it.mparCitizenProfile.cpBloodGrp.trim()
                    var userSession =   UserSessionManager(this)
                    userSession.saveBloodGroup(bloodGroup)
                    for (counter in 0 until bloodgroup.size)
                    {
                        if (bloodGroup.replace("\\s".toRegex(),"").equals(bloodgroup[counter].bldgrpName.replace("\\s".toRegex(),"")))
                        {
                            mSpinner.setSelection(counter)
                            break
                        }
                    }

                }
                catch (e:Exception)
                {
                    e.printStackTrace()
                }

                try
                {
                    val dateParts: List<String> = sutils.changedateformat1(it.mparCitizenProfile.cpDob).split("-")
                    dobDate.text = dateParts[2]
                    dobMonth.text = dateParts[1]
                    dobYear.text = dateParts[0]

                }
                catch (e: Exception)
                {
                    // val dateParts: List<String> = sutils.changedateformat1(it.mparCitizenProfile.cpDob).split("-")
                    dobDate.text = " "
                    dobMonth.text = " "
                    dobYear.text = " "

                }


                if (it.mparCitizenProfile.cpWeight == 0) {
                    mWeight.setText("")
                } else {
                    mWeight.setText(java.lang.String.valueOf(it.mparCitizenProfile.cpWeight))
                }

                if (it.mparCitizenProfile.cpHeight == 0) {
                    mHeight.setText("")
                } else {
                    mHeight.setText(java.lang.String.valueOf(it.mparCitizenProfile.cpHeight))
                }

                profile_txt.text = "Update Profile"
                ///mBinding.profileTxt.text = session.getPrefsData( LanguageKey.btn_updat_prof,"Update Profile")


                when (it.mparCitizenProfile.cpGender) {
                    "M" -> {
                        maleRadioButton.isChecked = true
                        femaleRadioButton.isChecked = false
                        otherRadioButton.isChecked = false
                    }
                    "F" -> {
                        maleRadioButton.isChecked = false
                        femaleRadioButton.isChecked = true
                        otherRadioButton.isChecked = false
                    }
                    else -> {
                        maleRadioButton.isChecked = false
                        femaleRadioButton.isChecked = false
                        otherRadioButton.isChecked = true
                    }
                }
            }
            else if (it.statusCode.equals("CTZN002", true))
            {
                pDialog.dismiss()
                profile_txt.text = "Submit"
                ///mBinding.profileTxt.text = session.getPrefsData( LanguageKey.button_submit,"Submit")

            } else if (it.statusDesc == "No Record(s) Found.")
            {
                pDialog.dismiss()
                profile_txt.text = langSession.getPrefsData(LanguageConstants.VAHAN_BTN_SUBMIT,"Submit")
                ///mBinding.profileTxt.text = session.getPrefsData( LanguageKey.button_submit,"Submit")

            }
            else
            {
                // pop_up_msg(mContext, "")
            }
        }

        getCheckedValue()
        mSpinner.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(
                            adapterView: AdapterView<*>?,
                            view: View,
                            i: Int,
                            l: Long
                    ) {
                        selectedItem = mSpinner.selectedItem.toString()
                        bloodGroupValue = i
                    }

                    override fun onNothingSelected(adapterView: AdapterView<*>?) {}
                }

        mBinding.selectSpinner.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(
                            adapterView: AdapterView<*>?,
                            view: View,
                            i: Int,
                            l: Long
                    ) {
                        if (state_list.size>0) {
                            stateCode = state_list[i].stateCode
                        }
                    }

                    override fun onNothingSelected(adapterView: AdapterView<*>?) {}
                }

        em_next.setOnClickListener {
            if (CheckConnection.checkForInternet(this))
            {
                try {
                    if (mUserName.text.length < 3)
                    {
                        pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.valid_name,
                            "Please enter valid name"))
                    }
                    else if (mBinding.emailIdEt.visibility == View.VISIBLE && mBinding.emailIdEt.text.isEmpty())
                    {
                        pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.enter_email,
                            "Please enter email Id"))
                    }
                    else if (!UtilityUserAccout.isValidString(mBinding.emailIdEt.text.toString()))
                    {
                        pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.LABLE_LOG_ENTR_VALID_EMAIL,
                            "Please enter the valid email Id"))
                    }
                    else if (mBinding.emailIdEt.visibility == View.VISIBLE && !UtilityUserAccout.isValidString(mBinding.emailIdEt.text.toString()))
                    {
                        pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.LABLE_LOG_ENTR_VALID_EMAIL,
                            "Please enter the valid email Id"))

                    }
                    else if(mBinding.selectSpinner.selectedItemPosition==0)
                    {
                        pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.LABEL_LOG_SEL_STATE,
                            "Please select state"))

                    }

                    else
                    {
                        if (profile_txt.text == langSession.getPrefsData(LanguageConstants.VAHAN_BTN_SUBMIT,
                                "Submit"))
                        {
                            var email:String = mBinding.emailIdEt.text.toString()
                            if(!DashUtils.is_Null(email))
                            {
                                mSessionmanger.saveEmail(email)
                            }

                            try
                            {
                                var state_code = mBinding.selectSpinner.selectedItem as State
                                mSessionmanger.saveState(state_code.stateCode)
                                mSessionmanger.saveName(mBinding.emName.text.toString())
                                val mId = Settings.Secure.getString(this.contentResolver, Settings.Secure.ANDROID_ID)
                                var citizenDetailsReq:String =  ProfileUtilsFields.saveState(mSessionmanger.getID().toLong(), mSessionmanger.getMobileNo(), mUserName.text.toString(), email, state_code.stateCode,mSessionmanger.getCitizMpinStatus(),mId,mSessionmanger.getMobileNo(),mSessionmanger.getCitizenToken(),mSessionmanger.getMpin()).toString()
                                SaveCitizenProfileService.doSaveCitizenDetails(this, citizenDetailsReq)
                            }
                            catch (e:Exception)
                            {

                            }
                            pop_up_update(mContext, langSession.getPrefsData(LanguageConstants.profile_updated,
                                "Your profile has been updated successfully"))

                        }
                        else
                        {
                            pop_up_confirm(mContext, langSession.getPrefsData(LanguageConstants.LABEL_WANT_TO_PROCEED,
                                "Are you sure, You want to proceed ?"))
                        }

                    }


                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
            else
            {
                Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        "Please check your internet connection"
                    ), Toast.LENGTH_LONG
                ).show()

            }
        }



        mUserBloodViewModel.mSaveProfileModel.observe(this
        ) {
            if (it.statusDesc == "Success")
            {
                mSessionmanger.saveBloodGroup(bloodGroupValue.toString())
                var height:String = mBinding.emHeight.text.toString()
                var weight:String = mBinding.emWeight.text.toString()
                var email:String = mBinding.emailIdEt.text.toString()



                if(!DashUtils.is_Null(height))
                {
                    mSessionmanger.saveHeight(height)

                }
                if(!DashUtils.is_Null(weight))
                {
                    mSessionmanger.saveWeight(weight)

                }
                if(!DashUtils.is_Null(email))
                {
                    mSessionmanger.saveEmail(email)
                }


                pDialog.dismiss()
                pop_up_save(mContext, langSession.getPrefsData(LanguageConstants.profile_updated,
                    "Your profile has been updated successfully"))


            }
            else
            {
                profile_txt.text = "Submit"
                pDialog.dismiss()
                pop_up_msg(mContext, it.statusDesc)
            }
        }

        mUserBloodViewModel.updateCitizenProfile.observe(this
        ) {
            // Log.e("update_pro_resp", it.toString())
            pDialog.dismiss()
            if (it.statusDesc == "Success")
            {
                mSessionmanger.saveBloodGroup(bloodGroupValue.toString())
                mSessionmanger.saveBloodGroup(bloodGroupValue.toString())
                var height:String = mBinding.emHeight.text.toString()
                var weight:String = mBinding.emWeight.text.toString()
                var email:String = mBinding.emailIdEt.text.toString()



                if(!DashUtils.is_Null(height))
                {
                    mSessionmanger.saveHeight(height)

                }
                if(!DashUtils.is_Null(weight))
                {
                    mSessionmanger.saveWeight(weight)

                }
                if(!DashUtils.is_Null(email))
                {
                    mSessionmanger.saveEmail(email)
                }
                pop_up_update(mContext, langSession.getPrefsData(LanguageConstants.profile_updated,
                    "Your profile has been updated successfully"))


            }
            else {
                pDialog.dismiss()
                pop_up_msg(mContext, it.statusDesc)
            }
        }

        mUserBloodViewModel.updateStateVM.observe(this
        ) {

            if(pDialog.isShowing)
            {
                pDialog.dismiss()
            }
            if (it.statusDesc == "Success")
            {
                mSessionmanger.createUserSession(
                        it.mparCitizenUser.ctzRecordId.toString(),
                        it.mparCitizenUser.ctzMobile,
                        it.mparCitizenUser.ctzDispName,
                        it.mparCitizenUser.ctzEmail,
                        userSessionManager.getMpin().toString(),
                        stateCode,
                        true,it.mparCitizenUser.ctzMpinStatus
                )

                pop_up_update(mContext, langSession.getPrefsData(LanguageConstants.profile_updated,
                    "Your profile has been updated successfully"))
            }
            else
            {
                pDialog.dismiss()
                pop_up_msg(mContext, it.statusDesc)
            }
        }

// update citizen error -->
        mUserBloodViewModel.updateProfileError.observe(this
        ) {

            if(pDialog.isShowing)
            {
                pDialog.dismiss()
            }

            pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.SERVICE_NOT_AVAIL,
            "Something went wrong, Try after some time"))
        }


        mUserBloodViewModel.fetchProfileImgResponse.observe(this) {
            try {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                if (it.statusCode.equals("CTZN001", true)) {
                    uploadedImgPath = it.ctzImage
                    val imageBt = bitmap(it.ctzImage)
                    if (imageBt != null) {
                        uploadIv.setImageBitmap(imageBt)
                    }

                    mSessionmanger.saveProfileImg(it.ctzImage)

                    setProfileImage()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        mUserBloodViewModel.uploadProfileImgResponse.observe(this) {
            try {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                if (it.statusCode.equals("CTZN001", true)) {
                    // fetchProfileImgFromServer()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        mUserBloodViewModel.errorUploadProfileImgResponse.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            Toast.makeText(this,
                langSession.getPrefsData(LanguageConstants.lbl_try_after_some_time,
                    "There is some error in uploading"),
                Toast.LENGTH_SHORT).show()
            ///Toast.makeText(this, session.getPrefsData( LanguageKey.label_usr_err_for_upld,"There is some error in uploading"), Toast.LENGTH_SHORT).show()

            uploadedImgPath = ""
            setProfileImage()
        }

        mUserBloodViewModel.errorFetchProfileImgResponse.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            uploadedImgPath = ""
            setProfileImage()
        }

        viewModel = ViewModelProvider(
                this,
                CreateAccountScreenModelFactory(CreateAccountRepoistory(retrofitService))
        ).get(CreateAccountViewModel::class.java)

        if (CheckConnection.checkForInternet(this))
        {

            var stateMas = PaggingSession(this)
            var state = stateMas.getStateMaster()

            if(state.equals("0"))
            {
                pDialog.show()
                viewModel.getStateMaster()
            }
            else
            {

                try
                {
                    val gson = Gson()
                    val mStateMaster: StateMaster = gson.fromJson(state.toString(), com.nic.mparivahan.Account.Model.StateMaster::class.java)
                    setState(mStateMaster)
                }
                catch (e:Exception)
                {

                }
            }


            //  viewModel.getStateMaster()
        }
        else
        {
            Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                    "Please check your internet connection"
                ), Toast.LENGTH_LONG
            ).show()


        }

        viewModel.StateMaster.observe(this, androidx.lifecycle.Observer {
            try {

                if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                    pDialog.dismiss()
                    state_list = it.states as ArrayList<State>
                    state_list.add(0, State("Select State", "0",false,false,1))

                    /////session.getPrefsData( LanguageKey.select_traff_state,"Select State")
                    val adapter = StateAdapter(this, state_list as ArrayList<State?>?)
                    mBinding.selectSpinner.adapter = adapter

                    for (i in 0 until state_list.size) {
                        if (state_list[i].stateCode == mSessionmanger.getStateCode()) {
                            mBinding.selectSpinner.setSelection(i)
                            break
                        }
                    }
                } else {
                    pDialog.dismiss()

                    var state_list = ArrayList<State>()
                    state_list.add(0, State("Select State", "0",false,false,1))
                    val adapter = StateAdapter(this, state_list as ArrayList<State?>?)
                    mBinding.selectSpinner.adapter = adapter
                }

            } catch (error: Exception) {
                pDialog.dismiss()

                error.printStackTrace()
                var state_list = ArrayList<State>()
                state_list.add(0, State("Select State", "0",false,false,1))
                val adapter = StateAdapter(this, state_list as ArrayList<State?>?)
                mBinding.selectSpinner.adapter = adapter
            }
        })



        viewModel.StateMaster_Error.observe(this, androidx.lifecycle.Observer
        {
            pDialog.dismiss()
            var state_list = ArrayList<State>()
            state_list.add(0, State("Select State", "0",false,false,1))
            val adapter = StateAdapter(this, state_list as ArrayList<State?>?)
            mBinding.selectSpinner.adapter = adapter
        })


    }

    private fun getCheckedValue() {
        userGender = if (maleRadioButton.isChecked)
        {
            "M"
        } else if (femaleRadioButton.isChecked)
        {
            "F"
        }
        else
        {
            "T"
        }
    }


    private fun setCheckedVal(userchecked:String) {


        if (userchecked.equals("M"))
        {
            maleRadioButton.isChecked = true
        }
        else if (userchecked.equals("F"))
        {
            femaleRadioButton .isChecked = true
        }
        else if (userchecked.equals("T"))
        {
            otherRadioButton.isChecked = true
        }


    }


    private fun getCheckedValueString():String{
        if (maleRadioButton.isChecked)
        {
            return  "M"
        } else if (femaleRadioButton.isChecked)
        {
            return "F"
        }
        else
        {
            return "T"
        }
    }


    private fun getId()
    {
        mUserName = findViewById(R.id.em_name)
        mDob = findViewById(R.id.em_dob)
        mHeight = findViewById(R.id.em_height)
        mWeight = findViewById(R.id.em_weight)
        mSpinner = findViewById(R.id.em_spn)
        em_next = findViewById(R.id.em_next)
        profile_txt = findViewById(R.id.profile_txt)
        uploadIv = findViewById(R.id.uploadIv)
        mvvm_back = findViewById(R.id.mvvm_Back)
        mvvm_back.setOnClickListener {
            finish()
        }

        mBinding.mobileNoTv.text = mSessionmanger.getMobileNo()
        if (!DashUtils.is_Null(mSessionmanger.getEmail()))
        {
            mBinding.titleEmail.visibility = View.VISIBLE
            mBinding.emailIdEt.visibility = View.VISIBLE
            mBinding.emailIdEt.setText(mSessionmanger.getEmail())
        }
        else
        {
            mBinding.titleEmail.visibility = View.VISIBLE
            mBinding.emailIdEt.visibility = View.VISIBLE
        }

        if(!DashUtils.is_Null(mSessionmanger.getHeight()))
        {
            mBinding.emHeight.setText(mSessionmanger.getHeight())
        }

        if(!DashUtils.is_Null(mSessionmanger.getWeight()))
        {
            mBinding.emWeight.setText(mSessionmanger.getHeight())

        }



        uploadIv.setOnClickListener {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && Build.VERSION.SDK_INT<Build.VERSION_CODES.S)            {
                if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED)
                {
                    val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                    requestPermissions(permissions, PERMISSION_CODE_IMAGE)
                }
                else
                {
                    choosePhotoFromGallery()
//                    showUploadImagePopup()
                }
            }
            else
            {
                choosePhotoFromGallery()
//                showUploadImagePopup()
            }
        }

        maleRadioButton = findViewById(R.id.em_male)
        femaleRadioButton = findViewById(R.id.em_female)
        otherRadioButton = findViewById(R.id.em_other)

        maleRadioButton.setOnClickListener {
            otherRadioButton.isChecked = false
            femaleRadioButton.isChecked = false
        }

        femaleRadioButton.setOnClickListener {
            otherRadioButton.isChecked = false
            maleRadioButton.isChecked = false
        }

        otherRadioButton.setOnClickListener {
            maleRadioButton.isChecked = false
            femaleRadioButton.isChecked = false
        }

        dobCalendar = findViewById(R.id.dob_cal)
        dobDate = findViewById(R.id.applicant_date)
        dobMonth = findViewById(R.id.applicant_month)
        dobYear = findViewById(R.id.applicant_year)

        dobCalendar.setOnClickListener {
            openDatePicker()
        }
        dobDate.setOnClickListener {
            //  openDatePicker()
        }
        dobMonth.setOnClickListener {
            //  openDatePicker()
        }
        dobYear.setOnClickListener {
            //  openDatePicker()
        }

        if (mSessionmanger.getName() != null)
        {
            mUserName.setText(mSessionmanger.getName())
        }


        if(!DashUtils.is_Null(mSessionmanger.getDOB()))
        {
            try
            {
                val dateParts: List<String> = mSessionmanger.getDOB().split("-")
                dobDate.setText(dateParts[2])
                dobMonth.setText( dateParts[1])
                dobYear.setText(dateParts[0])
            }
            catch (e:Exception)
            {

            }
        }
        setCheckedVal(mSessionmanger.getGender())
        setProfileImage()
    }

    private fun setProfileImage()
    {
        if (mSessionmanger.getProfileImg().isNotEmpty() && mSessionmanger.getProfileImg() != "0") {
            val imageBt = bitmap(mSessionmanger.getProfileImg())
            if (imageBt != null) {
                uploadIv.setImageBitmap(imageBt)
            }
            uploadedImgPath = mSessionmanger.getProfileImg()
        } else {
            uploadIv.setImageResource(R.drawable.add_profile)
        }
    }

    private fun showUploadImagePopup() {
        try {
            val pictureDialog = AlertDialog.Builder(this)
            pictureDialog.setTitle("mParivahan")
            val pictureDialogItems: Array<String> = if (uploadedImgPath.isNotEmpty()) {
                arrayOf("Select photo from gallery", "Capture photo from camera")
            } else {
                arrayOf("Select photo from gallery", "Capture photo from camera")
            }
            pictureDialog.setItems(
                    pictureDialogItems
            ) { _, which ->
                when (which) {
                    0 -> choosePhotoFromGallery()
                    1 -> takePhotoFromCamera()
                    2 -> clearSelectedImg()
                }
            }

        } catch (e: Exception) {
            Toast.makeText(applicationContext, e.message, Toast.LENGTH_SHORT).show()
        }
    }

    private fun clearSelectedImg() {
        uploadedImgPath = ""
        uploadIv.setImageResource(R.drawable.add_profile)
    }

    private fun takePhotoFromCamera() {
        imgType = "camera"
        if (checkCameraPermission(this)) {
            intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            getImageLauncher.launch(intent)
        }
    }

    private fun choosePhotoFromGallery() {
        imgType = "gallery"
        val galleryIntent = Intent(
                Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI
        )
        getImageLauncher.launch(galleryIntent)
    }

    private var getImageLauncher =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
                if (result.resultCode == Activity.RESULT_OK) {
                    val data: Intent? = result.data

                    when (imgType) {
                        "camera" -> data?.let { setupPhoto(it) }
                        "gallery" -> data?.let { handleGallery(it) }
                    }
                }
            }

    private fun openDatePicker() {
        val c = Calendar.getInstance()
        c.set(2008, 1, 1)

        val c1 = Calendar.getInstance()
        c1.set(1911, 12, 31)

        val datePickerDialog = DatePickerDialog(
                mContext,
                date,
                myCalendar.get(Calendar.YEAR),
                myCalendar.get(Calendar.MONTH),
                myCalendar.get(Calendar.DAY_OF_MONTH)
        )
        datePickerDialog.datePicker.maxDate = c.timeInMillis
        datePickerDialog.datePicker.minDate = c1.timeInMillis


        datePickerDialog.show()
    }

    private fun pop_up_confirm(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.confirmation_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val pop_up_msg = d.findViewById(R.id.pop_up_msg) as TextView
        val pop_up_proceed = d.findViewById(R.id.pop_up_proceed) as TextView
        val pop_up_cancel = d.findViewById(R.id.pop_up_cancel) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView

        parivahan.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        pop_up_proceed.text = langSession.getPrefsData(LanguageConstants.RADIO_DL_SERV_YES,"Yes")
        pop_up_cancel.text = langSession.getPrefsData(LanguageConstants.RADIO_DL_SERV_NO,"No")

        pop_up_msg.text = message


        pop_up_cancel.setOnClickListener {
            d.dismiss()
        }

        pop_up_proceed.setOnClickListener {
            d.dismiss()

            if (CheckConnection.checkForInternet(this))
            {

                var email:String = mBinding.emailIdEt.text.toString()

                if(!DashUtils.is_Null(email)) {
                    mSessionmanger.saveEmail(email)

                }

                try
                {
                    var state_code = mBinding.selectSpinner.selectedItem as State
                    mSessionmanger.saveState(state_code.stateCode)
                    mSessionmanger.saveName(mBinding.emName.text.toString())
                    val mId = Settings.Secure.getString(this.contentResolver, Settings.Secure.ANDROID_ID)
                    var citizenDetailsReq:String =  ProfileUtilsFields.saveState(mSessionmanger.getID().toLong(), mSessionmanger.getMobileNo(), mUserName.text.toString(), email, state_code.stateCode,mSessionmanger.getCitizMpinStatus(),mId,mSessionmanger.getMobileNo(),mSessionmanger.getCitizenToken(),mSessionmanger.getMpin()).toString()
                    SaveCitizenProfileService.doSaveCitizenDetails(this, citizenDetailsReq)
                }
                catch (e:Exception)
                {


                }
                pop_up_save(mContext,  langSession.getPrefsData(LanguageConstants.profile_updated,
                    "Your profile has been updated successfully"))

            }
            else
            {
                Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        "Please check your internet connection"
                    ), Toast.LENGTH_LONG
                ).show()
            }
        }
        d.show()
    }


    private fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView

        txt_dialog.text = message

        parivahan.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK,"OK")

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun pop_up_save(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView
        parivahan.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK,"OK")

        txt_dialog.text = message

        /* when (message) {
             "User details saved successfully" -> {
                 txt_dialog.text = session.getPrefsData(LanguageKey.label_usr_detail_save_succ, "User details saved successfully")
             }
         }*/

        ok_button.setOnClickListener {
            d.dismiss()
            //   var intent = Intent(this, UserDetails::class.java)
            //  startActivity(intent)
            // finish()

            mBinding.editProfile.background = getResources().getDrawable(R.drawable.edit_button_brown)
            mBinding.viewProfile.background = getResources().getDrawable(R.drawable.blue_button_style)
            mBinding.viewProfile.setTextColor(ContextCompat.getColor(this, R.color.white))
            mBinding.editProfile.setTextColor(ContextCompat.getColor(this, R.color.black))
            mBinding.emNext.visibility = View.GONE
            disableDisableLayout()

        }
        d.show()
    }

    private fun pop_up_update(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView
        parivahan.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK,"OK")

        txt_dialog.text = message

        /* when (message) {
             "User details updated successfully" -> {
                 txt_dialog.text = session.getPrefsData(LanguageKey.label_usr_detail_updt_succ, "User details updated successfully")
             }
         }*/

        ok_button.setOnClickListener {
            d.dismiss()
            //  val intent = Intent(this, UserDetails::class.java)
            //  startActivity(intent)
            // finish()

            mBinding.editProfile.background = getResources().getDrawable(R.drawable.edit_button_brown)
            mBinding.viewProfile.background = getResources().getDrawable(R.drawable.blue_button_style)
            mBinding.viewProfile.setTextColor(ContextCompat.getColor(this, R.color.white))
            mBinding.editProfile.setTextColor(ContextCompat.getColor(this, R.color.black))
            mBinding.emNext.visibility = View.GONE
            disableDisableLayout()

        }
        d.show()
    }


    open fun updateLabel() {
        val myFormat = "dd-MM-yyyy"
        val sdf = SimpleDateFormat(myFormat, Locale.US)
        dobDate.text = DateFormat.format(
                "dd",
                myCalendar.time
        ) as String
        dobMonth.text = DateFormat.format(
                "MM",
                myCalendar.time
        ) as String
        dobYear.text = DateFormat.format(
                "yyyy",
                myCalendar.time
        ) as String
        dateOfBirth =
                DateFormat.format("dd", myCalendar.time) as String + "-" + DateFormat.format(
                        "MM",
                        myCalendar.time
                ) as String + "-" + DateFormat.format("yyyy", myCalendar.time) as String
    }


    fun isDateValid(dateToValidate: String?, dateFromat: String?): Boolean {
        if (dateToValidate == null) {
            return false
        }
        val sdf = SimpleDateFormat(dateFromat)
        sdf.isLenient = false
        try { //if not valid, it will throw ParseException
            val date = sdf.parse(dateToValidate)
            println(date)
        } catch (e: ParseException) {
            e.printStackTrace()
            return false
        }
        return true
    }

    fun yearDateBetween(startDate: Date?): Int {
        val start = Calendar.getInstance()
        start.time = startDate
        val end = Calendar.getInstance()
        val todayDate = Date()
        end.time = todayDate
        var diff = end[Calendar.YEAR] - start[Calendar.YEAR]
        if (start[Calendar.MONTH] > end[Calendar.MONTH] || start[Calendar.MONTH] == end[Calendar.MONTH] && start[Calendar.DATE] > end[Calendar.DATE]) {
            diff--
        }
        return diff
    }


    private fun handleGallery(it: Intent) {
        val contentURI = it.data
        val image: Bitmap
        try {
            image = if (Build.VERSION.SDK_INT > 27) {
                // on newer versions of Android, use the new decodeBitmap method
                val source: ImageDecoder.Source =
                        ImageDecoder.createSource(this.contentResolver, contentURI!!)
                ImageDecoder.decodeBitmap(source)
            } else {
                // support older versions of Android by using getBitmap
                MediaStore.Images.Media.getBitmap(this.contentResolver, contentURI)
            }
            //val path = base64(image)
            uploadIv.setImageBitmap(image)
            uploadedImgPath = comp(image)
            if (uploadedImgPath.isNotEmpty())
            {
                var userSession1:UserSessionManager = UserSessionManager(this)
                userSession1.saveProfileImg(uploadedImgPath)
            }

            // uploadImageToServer()
        } catch (e: IOException) {
            e.printStackTrace()
            Toast.makeText(this, "Failed!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupPhoto(it: Intent) {
        val bundle = it.extras
        val bitmap = bundle?.get("data") as Bitmap?
        uploadedImgPath = comp(bitmap!!)
        uploadIv.setImageBitmap(bitmap)

        if (uploadedImgPath.isNotEmpty())
        {
            var userSession:UserSessionManager = UserSessionManager(this)
            userSession.saveProfileImg(uploadedImgPath)
        }
        //  uploadImageToServer()
    }

    private fun uploadImageToServer() {
        try {
            pDialog.setMessage("Uploading Image...")
            pDialog.show()
            if (CheckConnection.checkForInternet(this))
            {
                mUserBloodViewModel.uploadProfileImg(mSessionmanger.getID().toLong(), uploadedImgPath,mSessionmanger.getCitizMpinStatus())

            }
            else
            {
                Toast.makeText(applicationContext, "Please Check Your Internet connection", Toast.LENGTH_LONG).show()
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun fetchProfileImgFromServer() {
        try {
            pDialog.setMessage("Please wait ...")
            pDialog.show()

            mUserBloodViewModel.fetchProfileImg(mSessionmanger.getID().toLong(),mSessionmanger.getCitizMpinStatus())
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onRequestPermissionsResult(
            requestCode: Int,
            permissions: Array<String?>,
            grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_CODE_IMAGE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                choosePhotoFromGallery()
//                showUploadImagePopup()
            } else {
                Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show()
            }
        } else if (requestCode == CheckPermission.RC_CAMERA_PERMISSION) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                takePhotoFromCamera()
            } else {
                Toast.makeText(this, getString(R.string.enable_manual_setting), Toast.LENGTH_SHORT)
                        .show()
            }
        }
    }



    fun setState( it: StateMaster)
    {

        try {

            if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                pDialog.dismiss()
                state_list = it.states as ArrayList<State>
                Collections.sort(state_list)
                state_list.add(0, State("Select State", "0",false,false,1))

                /////session.getPrefsData( LanguageKey.select_traff_state,"Select State")
                val adapter = StateAdapter(this, state_list as ArrayList<State?>?)
                mBinding.selectSpinner.adapter = adapter

                for (i in 0 until state_list.size) {
                    if (state_list[i].stateCode == mSessionmanger.getStateCode()) {
                        mBinding.selectSpinner.setSelection(i)
                        break
                    }
                }
            } else {
                pDialog.dismiss()

                var state_list = ArrayList<State>()
                state_list.add(0, State("Select State", "0",false,false,1))
                val adapter = StateAdapter(this, state_list as ArrayList<State?>?)
                mBinding.selectSpinner.adapter = adapter
            }
        }
        catch (error: Exception)
        {
            pDialog.dismiss()
            error.printStackTrace()
            var state_list = ArrayList<State>()
            state_list.add(0, State("Select State", "0",false,false,1))
            val adapter = StateAdapter(this, state_list as ArrayList<State?>?)
            mBinding.selectSpinner.adapter = adapter
        }

    }



/*
    @Throws(JSONException::class)
    private fun makeJsonObjReq() {
        try {
            val mObj = JSONObject()
            val mObj1 = JSONObject()
            mObj.put("cpCtzId", 70)

            mObj1.put("mparCitizenProfile", mObj)

            Log.d("mparCitizenProfile----",mObj1.toString())

            val jsonObjReq: JsonObjectRequest = object : JsonObjectRequest(
                Method.GET,
                "http://164.100.78.54/citizen/apis/getCitizenProfile/v1.0",
                JSONObject(mObj.toString()),
                Response.Listener { response ->
                    Log.d("respGaurav", response.toString())
                },
                Response.ErrorListener { error ->
                    VolleyLog.d("respGaurav-+",
                        "Error: " + error.message
                    )
                }) {
                */
    /**
     * Passing some request headers
     *//*

//                @Throws(AuthFailureError::class)
//                override fun getHeaders(): Map<String, String> {
//                    val headers = HashMap<String, String>()
//                    headers["Content-Type"] = "application/json; charset=utf-8"
//                    return headers
//                }
            }
            jsonObjReq.tag = "TAG"
            queue.add(jsonObjReq)
        } catch (e: java.lang.Exception) {
        }
    }
*/


    fun disableDisableLayout()
    {
        mBinding.emName.isClickable = false
        mBinding.emName.isCursorVisible = false
        mBinding.emName.isFocusableInTouchMode = false
        //  mBinding.emName.isEnabled = false

        mBinding.emailIdEt.isClickable = false
        mBinding.emailIdEt.isCursorVisible = false
        //   mBinding.emailIdEt.isEnabled = false

        mBinding.emailIdEt.isFocusableInTouchMode = false
        mBinding.dobCal.isEnabled = false
        mBinding.emMale.isEnabled = false
        mBinding.emFemale.isEnabled = false
        mBinding.emOther.isEnabled = false
        mBinding.selectSpinner.isEnabled  = false
        mBinding.emSpn.isEnabled = false

        //   mBinding.emHeight.isEnabled = false
        // mBinding.emWeight.isEnabled = false

        mBinding.emHeight.isCursorVisible = false
        mBinding.emWeight.isCursorVisible = false
        mBinding.emHeight.isFocusableInTouchMode = false
        mBinding.emWeight.isFocusableInTouchMode = false



        mBinding.emHeight.isClickable = false
        mBinding.emWeight.isClickable = false


        mBinding.applicantDate.isClickable = false
        mBinding.applicantMonth.isClickable = false
        mBinding.applicantYear.isClickable = false

        dobCalendar.isClickable = false
        dobDate.isClickable = false
        dobMonth.isClickable = false
        dobYear.isClickable = false



    }


    fun enableDisableLayout()
    {
        mBinding.emName.isClickable = true
        mBinding.emName.isCursorVisible = true
        mBinding.emName.isEnabled = true
        mBinding.emName.isFocusableInTouchMode = true

        mBinding.emailIdEt.isClickable = true
        mBinding.emailIdEt.isCursorVisible = true
        mBinding.emailIdEt.isEnabled = true
        mBinding.emailIdEt.isFocusableInTouchMode = true

        mBinding.dobCal.isEnabled = true
        mBinding.emMale.isEnabled = true
        mBinding.emFemale.isEnabled =true
        mBinding.emOther.isEnabled =true
        mBinding.selectSpinner.isEnabled  = true
        mBinding.emSpn.isEnabled = true
        //  mBinding.emHeight.isEnabled = true
        //  mBinding.emWeight.isEnabled = true

        mBinding.emHeight.isCursorVisible = true
        mBinding.emWeight.isCursorVisible = true

        mBinding.emHeight.isClickable = true
        mBinding.emWeight.isClickable = true

        mBinding.applicantDate.isClickable = true
        mBinding.applicantMonth.isClickable = true
        mBinding.applicantYear.isClickable = true


        dobCalendar.isClickable = true
        dobDate.isClickable = true
        dobMonth.isClickable = true
        dobYear.isClickable = true
        mBinding.emHeight.isFocusableInTouchMode = true
        mBinding.emWeight.isFocusableInTouchMode = true




    }






}