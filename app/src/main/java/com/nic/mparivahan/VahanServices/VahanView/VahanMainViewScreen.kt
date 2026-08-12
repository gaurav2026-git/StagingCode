package com.nic.mparivahan.VahanServices.VahanView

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
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_main_view_screen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.PushNotification.NaxpToKenService.Companion.NapixToken
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.Tax.PayTaxActivity
import com.nic.mparivahan.VahanServices.DMS.DInterface.DMSService
import com.nic.mparivahan.VahanServices.DMS.DMSRepository
import com.nic.mparivahan.VahanServices.DMS.DMSViewFactory
import com.nic.mparivahan.VahanServices.DMS.DmsModle.NonUploaded
import com.nic.mparivahan.VahanServices.DMS.DmsViewModle
import com.nic.mparivahan.VahanServices.OnItemClickListener
import com.nic.mparivahan.VahanServices.SingletonInstance.InstanceObj
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanVirtualRcAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.AAHARAUTH
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.MAINSCREEN
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.MOBAUTH
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.OwnerConvertRcDetails
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.Tax_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.createStateList
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.displayServiceName
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.getPurposeCode
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.OwnerDetailPuccPermit
import com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox.MyCustomAlertDiaolg
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanService.VahanServiceConnection
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewM
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewMFactory
import com.nic.mparivahan.databinding.ActivityVahanMainViewScreenBinding


class VahanMainViewScreen : AppCompatActivity(), OnItemClickListener {
    lateinit var binding: ActivityVahanMainViewScreenBinding
    lateinit var databaseHelper: DatabaseHelper
    lateinit var arrayList: ArrayList<Document>
    lateinit var myRcAdapter: VahanVirtualRcAdapter
    lateinit var pDialog: ProgressDialog
    lateinit var viewModel: VahanViewM
    lateinit var retrofitService : VahanServiceConnection
    lateinit var chassi_number: String
    lateinit var clickvalue: String
    var rc_adapter_val: String = " "
    lateinit var session: VahanSession
    lateinit var vahanViewModle: VahanProViewModle
    lateinit var vahanService :VahanProService
    var nrvDetails: NrvDetails? = null

    //Changes regarding mobile & aadhar no
    lateinit var viewModelAddMob: VahanProViewModle
    lateinit var retrofitServiceAddMob : VahanProService
    var serviceSelectionHashMap: HashMap<String, String> = HashMap()
    var rc_number : String = ""
    var mobile_number: String = "NA"
    var off_code:String? = "0"
    var state_intent:String = "NA"
    lateinit var langSession :LanguageKeySession
    var multiServiceList:ArrayList<String>? = ArrayList<String>()
    lateinit var dmsViewModle: DmsViewModle
    lateinit var  dmsService : DMSService
    var rc_chassi_val: String = " "
    var mobileNo: String = " "
    var stateCode: String = " "
    private var launcher: ActivityResultLauncher<Intent>? = null
    private var launcherAadhaar: ActivityResultLauncher<Intent>? = null
    var authMode:String = ""
    var isFaceless: Boolean = false
    var aadhar_name: String = "NA"
    var aadhar_address: String = "NA"
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vahan_main_view_screen)
        binding = ActivityVahanMainViewScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        vahan_main_view_screen(this,binding)
        val vahanSession = VahanSession(this)
        vahanSession.saveAadhaarTraNo(" ")
        langSession = LanguageKeySession(this)
        if(intent!=null)
        {
            state_intent = intent.getStringExtra("state_code").toString()
        }
        vahanService = VahanProService.getInstance(this)
        retrofitServiceAddMob = VahanProService.getInstance(this)
        retrofitService = VahanServiceConnection.getInstance(this@VahanMainViewScreen)
        viewModelAddMob = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitServiceAddMob)))[VahanProViewModle::class.java]
        viewModel = ViewModelProvider(this, VahanViewMFactory(VahanRepository(retrofitService)))[VahanViewM::class.java]
        vahanViewModle = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(vahanService)))[VahanProViewModle::class.java]
        dmsService = DMSService.getInstance(this)
        dmsViewModle = ViewModelProvider(
            this,
            DMSViewFactory(DMSRepository(dmsService))
        )[DmsViewModle::class.java]

        val languageKeySession = LanguageKeySession(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageKeySession.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        session = VahanSession(this)
        binding.topHolder.vahanServiceLable.text = displayServiceName(this,session)
        intList()

        //validateRcNumberChassi
        databaseHelper = DatabaseHelper.getInstance(this)
        try
        {
            if (session.getCode().equals(VContant.DUPLICATE_RC_CODE, true))
            {
                serviceSelectionHashMap[VContant.DUPLICATE_RC] = VContant.DUPLICATE_RC_CODE
            }
            if (session.getCode().equals(VContant.HYPOTHECATION_ADDITION_CODE, true))
            {
                serviceSelectionHashMap[VContant.HYPOTHECATION_ADDITION] =
                    VContant.HYPOTHECATION_ADDITION_CODE
            }
            if (session.getCode().equals(VContant.HYPOTHECATION_CONTINUATION_CODE, true))
            {
                serviceSelectionHashMap[VContant.HYPOTHECATION_CONTINUATION] =
                    VContant.HYPOTHECATION_CONTINUATION_CODE
            }
            if (session.getCode().equals(VContant.HYPOTHICATION_TERMINATION_CODE, true))
            {
                serviceSelectionHashMap[VContant.HYPOTHICATION_TERMINATION] = VContant.HYPOTHICATION_TERMINATION_CODE
            }
            if (session.getCode().equals(VContant.CHANGE_OF_ADDRESS_CODE, true))
            {
                serviceSelectionHashMap[VContant.CHANGE_OF_ADDRESS] =
                    VContant.CHANGE_OF_ADDRESS_CODE
            }
            if (session.getCode().equals(VContant.TRANFER_OF_OWNERSHIP_CODE, true))
            {
                serviceSelectionHashMap[VContant.TRANFER_OF_OWNERSHIP] = VContant.TRANFER_OF_OWNERSHIP_CODE
            }
            if (session.getCode().equals(VContant.RCPARTICULAR_CODE, true))
            {
                serviceSelectionHashMap[VContant.RCPARTICULAR] = VContant.RCPARTICULAR_CODE
            }
            if (session.getCode().equals(VContant.NOC_CODE, true))
            {
                serviceSelectionHashMap[VContant.NOC] = VContant.NOC_CODE
            }
            if (session.getCode().equals(VContant.DUPLICATE_FITNESS_CODE, true))
            {
                serviceSelectionHashMap[VContant.DUPLICATE_FITNESS] = VContant.DUPLICATE_FITNESS_CODE
            }
            if (session.getCode().equals(VContant.RC_CANCELLATION_CODE, true))
            {
                serviceSelectionHashMap[VContant.RC_CANCALATION] = VContant.RC_CANCELLATION_CODE
            }
            if (session.getCode().equals(VContant.RC_SURRENDER_RC_CODE, true))
            {
                serviceSelectionHashMap[VContant.RC_SURRENDER] = VContant.RC_SURRENDER_RC_CODE
            }
            if (session.getCode().equals(VContant.DUPLICATE_PERMIT_CODE, true))
            {
                serviceSelectionHashMap[VContant.DUPLICATE_PERMIT] = VContant.DUPLICATE_PERMIT_CODE
            }
            if (session.getCode().equals(VContant.PAY_TAX_CODE, true))
            {
                serviceSelectionHashMap[VContant.PAY_TAX] = VContant.PAY_TAX_CODE
            }
            if (session.getCode().equals(VContant.RC_RELEASE_CODE, true))
            {
                serviceSelectionHashMap[VContant.RC_RELEASE] = VContant.RC_RELEASE_CODE
            }
            if (session.getCode().equals(VContant.PAY_TAX_ASS_CODE, true))
            {
                serviceSelectionHashMap[VContant.PAY_TAXASS] = VContant.PAY_TAX_ASS_CODE
            }
            if (session.getCode().equals(VContant.TEMPERMIT_CODE, true))
            {
                serviceSelectionHashMap[VContant.Temp_Permit] = VContant.TEMPERMIT_CODE
            }
            if (session.getCode().equals(VContant.NP_CODE, true))
            {
                serviceSelectionHashMap[VContant.NP_Permit] = VContant.NP_CODE
            }
            if (session.getCode().equals(VContant.PERMIT_RENEWAL_CODE, true))
            {
                serviceSelectionHashMap[VContant.PERMIT_RENEWAL] = VContant.PERMIT_RENEWAL_CODE
            }
            if (session.getCode().equals(VContant.COMPOUND_FEE_CODE, true))
            {
                serviceSelectionHashMap[VContant.COMPOUND_FEE] = VContant.COMPOUND_FEE_CODE
            }
            if (session.getCode().equals(VContant.MISELL_CODE, true))
            {
                serviceSelectionHashMap[VContant.MISELL_PAYMENT] = VContant.MISELL_CODE
            }
            if (session.getCode().equals(VContant.ALTERATION_CODE, true))
            {
                serviceSelectionHashMap[VContant.ALTERATION] = VContant.ALTERATION_CODE
            }
            if (session.getCode().equals(VContant.UPDATE_MOBILE_CODE, true))
            {
                serviceSelectionHashMap[VContant.UPDATE_MOBILE] = VContant.UPDATE_MOBILE_CODE
            }
            if (session.getCode().equals(VContant.MULTI_SELECT_SERVICE_CODE, true))
            {
                serviceSelectionHashMap[VContant.MULTI_SELECT_SERVICE] = VContant.MULTI_SELECT_SERVICE_CODE
            }
            if (session.getCode().equals(VContant.SPEICAL_PERMIT_CODE, true))
            {
                serviceSelectionHashMap[VContant.SPEICAL_PERMIT] = VContant.SPEICAL_PERMIT_CODE
            }
            if (session.getCode().equals(VContant.RETENTION_REGISTRATION_NUMBER_CODE, true))
            {
                serviceSelectionHashMap[VContant.RETENTION_REGISTRATION] = VContant.RETENTION_REGISTRATION_NUMBER_CODE
            }
            if (serviceSelectionHashMap.containsKey(VContant.MULTI_SELECT_SERVICE))
            {
                binding.topHolder.multiServiceLabel.visibility = View.GONE
                val ServicetitleUnderLine =  SpannableString(languageKeySession.getPrefsData(
                    LanguageConstants.rcServices,
                    getString(R.string.rc_service)))
                ServicetitleUnderLine.setSpan(UnderlineSpan(),0,ServicetitleUnderLine.length,0)
                binding.topHolder.vahanServiceLable.text = ServicetitleUnderLine
            }
            if (session.getCode().equals(VContant.TRANSFER_PERMIT_CODE, true)) {
                serviceSelectionHashMap[VContant.TRANSFER_OF_PERMIT] = VContant.TRANSFER_PERMIT_CODE
            }
            if (session.getCode().equals(VContant.TRANSFER_PERMIT_SURRENDER_CODE, true)) {
                serviceSelectionHashMap[VContant.TRANSFER_OF_PERMIT_SURRENDER] = VContant.TRANSFER_PERMIT_SURRENDER_CODE
            }
            if (session.getCode().equals(VContant.TRANSFER_PERMIT_DEATH_CODE, true)) {
                serviceSelectionHashMap[VContant.TRANSFER_OF_PERMIT_DEATH_CASE] = VContant.TRANSFER_PERMIT_DEATH_CODE
            }

            binding.topHolder.vahanServiceLable.setOnClickListener {
                try {
                    MyCustomAlertDiaolg.myCustomAlert(this, multiServiceList)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
        catch (e: Exception)
        {
            e.printStackTrace()
        }
        binding.vehicleServiceRecycler.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        show_virtual_Rc()

        binding.topHolder.mvvmBack.setOnClickListener {
            try
            {
                finish()
            }
            catch (e:Exception)
            {
                e.printStackTrace()
            }

        }

        binding.btnCancel.setOnClickListener {
            finish()
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.btnOtheVehicle.setOnClickListener {
            binding.btnMyVehicle.setBackgroundResource(R.drawable.other_new_shape_grey)
            binding.btnOtheVehicle.setBackgroundResource(R.drawable.button_style)
            binding.btnOtheVehicle.setTextColor(ContextCompat.getColor(this, R.color.white))
            binding.btnMyVehicle.setTextColor(ContextCompat.getColor(this, R.color.black))
            binding.vehicleServiceRecycler.visibility = View.GONE
            binding.otherNewVehicleLayout.visibility = View.VISIBLE
            binding.btnCancel.visibility = View.GONE
            binding.submitLayout.visibility = View.VISIBLE
        }

        binding.btnMyVehicle.setOnClickListener {
            binding.btnMyVehicle.setBackgroundResource(R.drawable.button_style)
            binding.btnOtheVehicle.setBackgroundResource(R.drawable.other_new_shape_grey)
            binding.btnMyVehicle.setTextColor(ContextCompat.getColor(this, R.color.white))
            binding.btnOtheVehicle.setTextColor(ContextCompat.getColor(this, R.color.black))
            binding.vehicleServiceRecycler.visibility = View.VISIBLE
            binding.otherNewVehicleLayout.visibility = View.GONE
            binding.btnCancel.visibility = View.VISIBLE
            binding.submitLayout.visibility = View.GONE
        }

        //submit for other vehicle
        binding.submitButton.setOnClickListener {
            clickvalue = "submit"
            val vehicle_number = binding.vehicleNumber.text.toString()
            chassi_number = binding.chassiNumber.text.toString()
            rc_chassi_val = chassi_number
            rc_number = vehicle_number
            when
            {
                vehicle_number.length < 4 ->
                {
                    Toast.makeText(this, langSession.getPrefsData(LanguageConstants.validRc, "Please enter valid RC number"), Toast.LENGTH_SHORT).show()
                }
                chassi_number.length < 5 ->
                {
                    Toast.makeText(this, langSession.getPrefsData(LanguageConstants.validchassi, "Please enter valid chassis number"), Toast.LENGTH_SHORT).show()
                }
                else ->
                {
                    pDialog.show()
                    vahanViewModle.doStateCode(this,vehicle_number)
                }
            }
        }

        //New methord for vahan changes --->
        vahanViewModle.getStateCode.observe(this) {
            if (it != null)
            {
                try
                {
                    if(!DashUtils.is_Null(it.stateCd))
                    {
                        stateCode = it.stateCd
                        off_code = it.offCd.toString()
                        if(state_intent.equals(it.stateCd,true) || state_intent.equals("OD",true))
                        {
                            val vehicle_number = binding.vehicleNumber.text.toString().trim()
                            val chassino = binding.chassiNumber.text.toString()
                            if(vehicle_number.length>0)
                            {
                                vahanViewModle.validateRcNumberChassi(this,
                                    vehicle_number,
                                    chassino,
                                    it.stateCd,
                                    getPurposeCode(session),off_code!!)
                            }
                            else
                            {
                                if(rc_adapter_val.length>0)
                                {
                                    rc_number = rc_adapter_val
                                    vahanViewModle.validateRcNumberChassi(this,
                                        rc_adapter_val,
                                        rc_chassi_val,
                                        it.stateCd,
                                        getPurposeCode(session), off_code!!)
                                }
                            }
                        }
                        else
                        {
                            pDialog.dismiss()
                            validate(this, langSession.getPrefsData(LanguageConstants.validstate, "Please enter valid RC number of ")+" "+createStateList(state_intent)+" "+langSession.getPrefsData(LanguageConstants.VAHAN_STATE, "State"))
                        }
                    }
                    else
                    {
                        pDialog.dismiss()
                        validate(this, langSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
                    }
                }
                catch (e: Exception)
                {
                    e.printStackTrace()
                    pDialog.dismiss()
                }
            }
            else
            {
                pDialog.dismiss()
                validate(this, langSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
            }
        }

        vahanViewModle.getStateCodeError.observe(this) {
            pDialog.dismiss()
            if(it.equals("Error",ignoreCase = true))
            {
                validate(this, langSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
            }
            else
            {
                validate(this, it.toString())
            }
        }

// New changes -- 006
        vahanViewModle.validateRcNumber.observe(this) {
            if (it != null)
            {
                try
                {
                    if (it.equals("200", true))
                    {
                        //006
                        if(getPurposeCode(session).equals(Tax_PURPOSE_CODE))
                        {
                            pDialog.dismiss()
                            val intent = Intent(this, VahanGenerateOTPScreenV1::class.java)
                            val genrateData =  InstanceObj.getGenDataObj(rc_number,serviceSelectionHashMap,off_code!!,stateCode,rc_chassi_val,MAINSCREEN,getPurposeCode(session))
                            intent.putExtra(MOBAUTH, genrateData)
                            launcher!!.launch(intent)
                        }
                        else
                        {
                            //006
                            viewModelAddMob.checkAadorMobiV1(this,stateCode,getPurposeCode(session),off_code!!)
                        }
                    }
                    else
                    {
                        pDialog.dismiss()
                        validate(this, langSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
                    }
                }
                catch (e: Exception)
                {
                    e.printStackTrace()
                    pDialog.dismiss()
                }
            }
            else
            {
                pDialog.dismiss()
                validate(this, langSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
            }
        }
        vahanViewModle.validateRcNumberError.observe(this) {
            pDialog.dismiss()
            validate(this, it.toString())
        }

        vahanViewModle.rclist1.observe(this) {
            try
            { //009
                if(!it.regn_no.isNullOrEmpty())
                {

                    mobileNo = it.ownerIdentification?.mobile_no.toString()
                    val ownerdetails:OwnerDetailPuccPermit = it
                    val ownerdetailsCopy = ownerdetails.copy(chasi_no = rc_chassi_val)
                    nrvDetails = OwnerConvertRcDetails(ownerdetailsCopy)
                    if(nrvDetails!=null && getPurposeCode(session).equals(Tax_PURPOSE_CODE,true))
                    {
                        pDialog.dismiss()
                        val intent = Intent(this, PayTaxActivity::class.java)
                        intent.putExtra("RC", nrvDetails!!.rc_regn_no)
                        intent.putExtra("RcDetails", nrvDetails)
                        intent.putExtra("Rcfulldetails", it)
                        intent.putExtra("map", serviceSelectionHashMap)
                        intent.putExtra("off_code", nrvDetails!!.rc_off_cd)
                        intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                        intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
                        intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
                        startActivity(intent)
                        finish()
                    }
                    else if(nrvDetails!=null)
                    {
                        dmsViewModle.dmsConfig("0",getPurposeCode(session),nrvDetails?.state_cd.toString(),it.vehTypeAsInt!!,0, nrvDetails!!)
                    }
                }
                else
                {

                    pDialog.dismiss()
                    ValidationDiloge(this, "No details found")
                }

            }
            catch (e: Exception)
            {
                pDialog.dismiss()
                e.printStackTrace()
            }

        }

        vahanViewModle.rcListError1.observe(this) {

            pDialog.dismiss()
            if(it.equals("error",true))
            {
                validate(this, langSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
            }
            else
            {
                validate(this, it)
            }
        }
        viewModel.errorMessage.observe(this) {

            pDialog.dismiss()
            validate(this, langSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
        }


//Changes regarding reset button click
        binding.resetButton.setOnClickListener {
            if (binding.chassiNumber.text.toString().isNotEmpty())
            {
                binding.chassiNumber.text!!.clear()
            }
            if (binding.vehicleNumber.text.toString().isNotEmpty())
            {
                binding.vehicleNumber.text!!.clear()
            }
        }

//Response of checking online aadhar & mobile
        viewModelAddMob.aadharMobCheck.observe(this) {
            // pDialog.dismiss()
            try {
                pDialog.dismiss()
                if (it.apiMessage.statusCode == 200) {
                    split_checkstring(
                        it.data.aadharAuth.toBoolean(),
                        it.data.mobileAuth.toBoolean(),
                        it.data.biometricAuth.toBoolean(),
                    )
                } else {
                    split_checkstring(false, true, false)
                }

            } catch (e: Exception) {
                e.printStackTrace()
                chooseProcessDiloge(this, rc_number)
            }
        }

        viewModelAddMob.aadharMobCheckDataError.observe(this) {
            Log.d("Error", it.toString())
            pDialog.dismiss()
            validate(
                this,
                langSession.getPrefsData(
                    LanguageConstants.record_error_msg,
                    getString(R.string.service_unavable_please_try)
                )
            )
        }

// for showing the document list ---
        dmsViewModle.dmsConfigLiveData.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("V001", true)) {
                    val non_uploaded_list =
                        it.uploadDataDto?.nonUploadedList as ArrayList<NonUploaded>
                    if (non_uploaded_list.size > 0) {
                        MyCustomAlertDiaolg.showDocumentList(
                            this,
                            non_uploaded_list,
                            nrvDetails!!,
                            serviceSelectionHashMap,
                            isFaceless,
                            aadhar_name,
                            aadhar_address,
                            displayServiceName(this, session)
                        )
                    } else {
                        viewModelAddMob.checkAadorMobiV1(
                            this,
                            stateCode,
                            getPurposeCode(session),
                            off_code!!
                        )
                    }
                } else {
                    MyCustomAlertDiaolg.redirect_services(
                        this,
                        serviceSelectionHashMap,
                        isFaceless,
                        nrvDetails!!,
                        aadhar_name,
                        aadhar_address
                    )

                }
            } catch (e: Exception) {
                e.printStackTrace()
                viewModelAddMob.checkAadorMobiV1(
                    this,
                    stateCode,
                    getPurposeCode(session),
                    off_code!!
                )
            }
        }

        dmsViewModle.dmsConfigLiveDataError.observe(this) {
            try {
                pDialog.dismiss()
                viewModelAddMob.checkAadorMobiV1(
                    this,
                    stateCode,
                    getPurposeCode(session),
                    off_code!!
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        //Get the result from the activity -
        launcher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult())
        {
                result: ActivityResult ->
            if (result.resultCode == RESULT_OK)
            {
                val data = result.data
                authMode = data!!.getStringExtra(VContant.AUTHMODE).toString()
                pDialog.show()
                vahanViewModle.getRcDetails(this,rc_number,stateCode,getPurposeCode(session),rc_chassi_val)
            }
        }

        //launcherAadhaar
        launcherAadhaar = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult())
        {
                result: ActivityResult ->
            if (result.resultCode == RESULT_OK)
            {
                pDialog.show()
                val data = result.data
                authMode = data!!.getStringExtra(VContant.AUTHMODE).toString()
                isFaceless = data.getBooleanExtra(VContant.NEXGEN_isFACELESS,true)
                aadhar_name = data.getStringExtra(VContant.NEXGEN_addahar_name).toString()
                aadhar_address = data.getStringExtra(VContant.NEXGEN_addahar_address).toString()
                vahanViewModle.getRcDetails(this,rc_number,stateCode,getPurposeCode(session),rc_chassi_val)
            }
        }
    }

    override fun onResume()
    {
        super.onResume()
        try
        {
            NapixToken(this)
        }
        catch (e:Exception)
        {
            e.printStackTrace()
        }
    }


    fun show_virtual_Rc()
    {
        arrayList = databaseHelper.getRcListForHomeAdapter() as ArrayList<Document>
        if (arrayList.size > 0)
        {
            try
            {
                myRcAdapter = this.let { VahanVirtualRcAdapter(arrayList, it, this) }
                binding.vehicleServiceRecycler.adapter = myRcAdapter
            }
            catch (error: Exception)
            {
                error.printStackTrace()
            }
        }
        else
        {
            binding.enterNewVehicleLinear.visibility = View.VISIBLE
            binding.vehicleServiceRecycler.visibility = View.GONE
            binding.vehicleLinear.visibility = View.GONE
            binding.otherNewVehicleLayout.visibility = View.VISIBLE
            binding.btnCancel.visibility = View.GONE
            binding.submitLayout.visibility = View.VISIBLE
        }
    }

    fun chooseProcessDiloge(context: Context, rc_number: String)
    {
        val d = Dialog(context)
        d.setContentView(R.layout.vahan_process_diloge)
        d.setCanceledOnTouchOutside(true)
        d.setCancelable(true)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val process_with_Adhar: TextView = d.findViewById(R.id.process_with_Adhar)
        val process_with_mobile: TextView = d.findViewById(R.id.process_with_mobile)

        val languageKeySession = LanguageKeySession(this)
        process_with_Adhar.text =  languageKeySession.getPrefsData(LanguageConstants.proceed_with_adhar,"Proceed with Aadhaar/VID")
        process_with_mobile.text =  languageKeySession.getPrefsData(LanguageConstants.proceed_with_mobile,"Proceed with Mobile No.")

        process_with_Adhar.setOnClickListener {
            d.dismiss()
            val intent = Intent(this, VahanProcessWithAdharV1::class.java)
            val genrateData =  InstanceObj.getGenDataObj(rc_number,serviceSelectionHashMap,off_code!!,stateCode,rc_chassi_val,MAINSCREEN,getPurposeCode(session))
            intent.putExtra(AAHARAUTH, genrateData)
            launcherAadhaar!!.launch(intent)

            // finish()
        }

        process_with_mobile.setOnClickListener {
            d.dismiss()
            val intent = Intent(this, VahanGenerateOTPScreenV1::class.java)
            val genrateData =  InstanceObj.getGenDataObj(rc_number,serviceSelectionHashMap,off_code!!,stateCode,rc_chassi_val,MAINSCREEN,getPurposeCode(session))
            intent.putExtra(MOBAUTH, genrateData)
            launcher!!.launch(intent)

            // finish()
        }
        d.show()
    }

    fun ValidationDiloge(context: Context, title: String)
    {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.mvvm_number_dialog)
        val body: TextView = dialog.findViewById(R.id.txt_dialog)
        body.text = title
        val yesBtn: TextView = dialog.findViewById(R.id.ok)

        val langSession = LanguageKeySession(context)
        yesBtn.text = langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))

        yesBtn.setOnClickListener {
            dialog.dismiss()
        }
        dialog.show()

    }

    override fun onClick(rc_num: String?, position: Int,chassiNo:String?)
    {
        if (rc_num != null)
        {
            clickvalue = "rcnumber"
            rc_adapter_val = rc_num
            rc_chassi_val = chassiNo.toString()
            pDialog.show()
            // viewModel.getRcDetails(rc_num,rc_num.substring(0,2), getPurposeCode(session))
            vahanViewModle.doStateCode(this,rc_num)
        }
    }

    private fun openHomeActivity()
    {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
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
        tv_title.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))

        ok_button.setOnClickListener {
            d.dismiss()
            // finish()
        }
        d.show()
    }

    fun split_checkstring(aa:Boolean,mob:Boolean, bioMetric: Boolean)
    {
        try
        {
            Log.d("Key Value", aa.toString() + " & " + mob.toString() + " & " + bioMetric.toString())
            if ((aa || bioMetric) && mob)
            {
                chooseProcessDiloge(this, rc_number)
            }
            else if ((!aa || !bioMetric) && mob)
            {
                val intent = Intent(this, VahanGenerateOTPScreenV1::class.java)
                val genrateData =  InstanceObj.getGenDataObj(rc_number,serviceSelectionHashMap,off_code!!,stateCode,rc_chassi_val,MAINSCREEN,getPurposeCode(session))
                intent.putExtra(MOBAUTH, genrateData)
                launcher!!.launch(intent)
            }
            else if ((aa || bioMetric) && !mob)
            {
                val intent = Intent(this, VahanProcessWithAdharV1::class.java)
                val genrateData =  InstanceObj.getGenDataObj(rc_number,serviceSelectionHashMap,off_code!!,stateCode,rc_chassi_val,MAINSCREEN,getPurposeCode(session))
                intent.putExtra(AAHARAUTH, genrateData)
                launcherAadhaar!!.launch(intent)
            }
            else
            {
                validate(this, getString(R.string.service_unavable_please_try))
            }

        }
        catch (e: Exception)
        {
            e.printStackTrace()
            val intent = Intent(this, VahanGenerateOTPScreenV1::class.java)
            val genrateData =  InstanceObj.getGenDataObj(rc_number,serviceSelectionHashMap,off_code!!,stateCode,rc_chassi_val,MAINSCREEN,getPurposeCode(session))
            intent.putExtra(MOBAUTH, genrateData)
            launcher!!.launch(intent)

        }
    }

    fun intList()
    {
        multiServiceList?.add(VContant.DUPLICATE_RC_PURPOSE_CODE)
        multiServiceList?.add(VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE)
        multiServiceList?.add(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE)
        multiServiceList?.add(VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE)
        multiServiceList?.add(VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE)
    }
}