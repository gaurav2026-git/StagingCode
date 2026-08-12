package com.nic.mparivahan.VahanServices.Nominee

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.R
import androidx.lifecycle.Observer
import com.nic.mparivahan.Conts.LanguageChange.Companion.nominee_main_view_screen
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_main_view_screen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.PushNotification.NaxpToKenService.Companion.NapixToken

import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.OnItemClickListener
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanVirtualRcAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.OwnerConvertRcDetails
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.createStateList
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.displayServiceName
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.getPurposeCode
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.OwnerDetailPuccPermit
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanService.VahanServiceConnection
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanGenerateOTPScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanProcessWithAdhar
import com.nic.mparivahan.VahanServices.VahanViewModel.*
import com.nic.mparivahan.databinding.ActivityVahanMainViewScreenBinding
import com.nic.mparivahan.databinding.NominesLayoutBinding
import java.util.*
import kotlin.Exception
import kotlin.collections.ArrayList
import kotlin.collections.HashMap

class NomineeMainViewScreen : AppCompatActivity(), OnItemClickListener {
    lateinit var binding: NominesLayoutBinding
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
    lateinit var nrvDetails: NrvDetails
    //Changes regarding mobile & aadhar no
    lateinit var viewModelAddMob: VahanProViewModle
    lateinit var retrofitServiceAddMob : VahanProService
    var serviceSelectionHashMap: HashMap<String, String> = HashMap()
    var rc_number : String = ""
     var mobile_number: String = "NA"
    var off_code:String? = "0"
    var state_intent:String = "NA"
    lateinit var languageSession :LanguageKeySession
    var rcArrayList = ArrayList<String>()
    var registrationDateEtString:String = ""
    var registrationUptoEtString:String = ""
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.nomines_layout)
        binding = NominesLayoutBinding.inflate(layoutInflater)

        setContentView(binding.root)
        nominee_main_view_screen(this,binding)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        languageSession = LanguageKeySession(this)
        if(intent!=null)
        {
            state_intent = intent.getStringExtra("state_code").toString()
        }
        vahanService = VahanProService.getInstance(this)
        retrofitServiceAddMob = VahanProService.getInstance(this)
        retrofitService = VahanServiceConnection.getInstance(this@NomineeMainViewScreen)
        viewModelAddMob = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitServiceAddMob))).get(VahanProViewModle::class.java)
        viewModel = ViewModelProvider(this, VahanViewMFactory(VahanRepository(retrofitService))).get(VahanViewM::class.java)
        vahanViewModle = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(vahanService))).get(VahanProViewModle::class.java)
        var  languageKeySession = LanguageKeySession(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageKeySession.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        session = VahanSession(this)
        binding.topHolder.vahanServiceLable.text = displayServiceName(this,session)

        //validateRcNumberChassi
        databaseHelper = DatabaseHelper.getInstance(this)
        try {

            if (session.getCode().equals(VContant.COMPOUND_FEE_CODE, true))
            {
                serviceSelectionHashMap[VContant.COMPOUND_FEE] = VContant.COMPOUND_FEE_CODE
            }
            if (session.getCode().equals(VContant.Nominee_CODE, true))
            {
                serviceSelectionHashMap[VContant.Nominee_Addition] = VContant.Nominee_CODE
            }

        }
        catch (e: Exception)
        {
            e.printStackTrace()
        }
        binding.topHolder.mvvmBack.setOnClickListener {

            finish()
        }

        binding.idSubmit.setOnClickListener(View.OnClickListener {
            if(validateData())
            {
                rc_number = binding.regNoEt.text.toString()
                pDialog.show()
                vahanViewModle.doStateCode(this,binding.regNoEt.text.toString())
            }
        })

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        vahanViewModle.getStateCode.observe(this) {

            if (it != null)
            {
                try
                {
                    if(!DashUtils.is_Null(it.stateCd))
                    {
                        val vehicle_number = binding.regNoEt.text.toString()
                        rc_number = vehicle_number
                        if(vehicle_number.length>0)
                        {
                            var chassiNo:String = binding.chassisNoEt.text.toString()
                            vahanViewModle.getRcDetails(this,vehicle_number,it.stateCd,getPurposeCode(session),chassiNo.substring(chassiNo.length.minus(5),chassiNo.length))
                        }
                        else
                        {

                        }
                    }
                    else
                    {
                        pDialog.dismiss()
                        validate(this, languageSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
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
                validate(this, languageSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
            }
        }

        vahanViewModle.getStateCodeError.observe(this) {
            pDialog.dismiss()
            if(it.equals("Error",ignoreCase = true))
            {
                validate(this, languageSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
            }
            else
            {
                validate(this, it.toString())
            }
        }


        binding.registrationUptoEt.setOnClickListener {
            openRegUptoCalender()
        }

        binding.registrationDateEt.setOnClickListener {
            openRegDateCalender()
        }


        vahanViewModle.rclist1.observe(this) {
            try
            {
                if(!it.regn_no.isNullOrEmpty())
                {
                    var chassiNo:String = binding.chassisNoEt.text.toString()
                    var rc_chassi_val:String =   chassiNo.substring(chassiNo.length.minus(5),chassiNo.length)
                    var  ownerdetails: OwnerDetailPuccPermit = it
                    var ownerdetailsCopy = ownerdetails.copy(chasi_no = rc_chassi_val)

                    nrvDetails = OwnerConvertRcDetails(ownerdetailsCopy)
                    if(!it.state_name.isNullOrEmpty())
                    {
                        off_code = it.off_cd.toString()
                        mobile_number = it.mobile_no.toString()
                    }
                    else
                    {
                        off_code = it.off_cd.toString()
                    }
                    rcArrayList.add(nrvDetails.rc_regn_no.toString())
                    rcArrayList.add(nrvDetails.rc_chasi_no.toString())
                    rcArrayList.add(nrvDetails.rc_eng_no.toString())
                    rcArrayList.add(nrvDetails.rc_regn_dt.toString())
                    rcArrayList.add(nrvDetails.rc_fit_upto.toString())

                    if(!VUtility.validRcDetails(rcArrayList,binding.regNoEt.text.toString()))
                    {
                        pDialog.dismiss()
                        Toast.makeText(this,languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_VALID_REG,getString(R.string.please_enter_valid_reg))
                            ,Toast.LENGTH_LONG).show()
                    }
                   else if(!VUtility.validRcDetails(rcArrayList,binding.chassisNoEt.text.toString()))
                    {
                        pDialog.dismiss()
                        Toast.makeText(this,languageSession.getPrefsData(
                            LanguageConstants.PLEASE_ENTER_VALID_CHAISSIS_NO,
                            getString(R.string.please_enter_valid_chaissis_no))
                            ,Toast.LENGTH_LONG).show()

                    }
                    else if(!VUtility.validRcDetails(rcArrayList,binding.engineNoEt.text.toString()))
                    {
                        pDialog.dismiss()

                        Toast.makeText(this,languageSession.getPrefsData(
                            LanguageConstants.PLEASE_ENTER_VALID_ENGINE_NO,
                            getString(R.string.please_enter_valid_engine_no)),Toast.LENGTH_LONG).show()
                    }

                    else if(!VUtility.validRcDetails(rcArrayList,registrationDateEtString))
                    {
                        pDialog.dismiss()

                        Toast.makeText(this,languageSession.getPrefsData(
                            LanguageConstants.PLEASE_ENTER_VALID_REG_DATE,
                            getString(R.string.please_enter_valid_reg_date)),Toast.LENGTH_LONG).show()
                    }
                    else if(!VUtility.validRcDetails(rcArrayList,registrationUptoEtString))
                    {
                        pDialog.dismiss()

                        Toast.makeText(this,languageSession.getPrefsData(
                            LanguageConstants.PLEASE_ENTER_VALID_REG_UPTO_DATE,
                            getString(R.string.please_enter_valid_reg_upto_date)),Toast.LENGTH_LONG).show()
                    }
                    else
                    {
                        viewModelAddMob.checkAadorMobi(this,nrvDetails.state_cd.toString())
                    }
                }
                else
                {
                    pDialog.dismiss()

                    ValidationDiloge(this, languageSession.getPrefsData(
                        LanguageConstants.NO_DETAILS_FOUND,
                        getString(R.string.no_details_found)).toString()
                    )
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
            validate(this, languageSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
        }


        viewModel.errorMessage.observe(this) {

            pDialog.dismiss()
            validate(this, languageSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
        }
        //Response of checking online aadhar & mobile
        viewModelAddMob.vahanOnlineLiveData.observe(this, Observer {
            // pDialog.dismiss()
            try
            {
                pDialog.dismiss()
                split_checkstring(it.service_auth_mode.toString())
            }
            catch (e: Exception)
            {

                e.printStackTrace()
            }


        })
        viewModelAddMob.vahanOnlineLiveDataError.observe(this, Observer {

            pDialog.dismiss()

            //  binding.txtServiceSubmit.isEnabled=false
            validate(this, languageSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
        })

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

        }
    }

    fun chooseProcessDiloge(context: Context, rc_number: String)
    {
        val d = Dialog(context)
        d.setContentView(R.layout.vahan_process_diloge)
        d.setCanceledOnTouchOutside(true)
        d.setCancelable(true)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val process_with_Adhar = d.findViewById(R.id.process_with_Adhar) as TextView
        val process_with_mobile = d.findViewById(R.id.process_with_mobile) as TextView

        var languageKeySession = LanguageKeySession(this)
        process_with_Adhar.text =  languageKeySession.getPrefsData(LanguageConstants.proceed_with_adhar,"Proceed with Aadhaar/VID")
        process_with_mobile.text =  languageKeySession.getPrefsData(LanguageConstants.proceed_with_mobile,"Proceed with Mobile No.")

        process_with_Adhar.setOnClickListener {
            d.dismiss()
            val intent = Intent(context, VahanProcessWithAdhar::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("map", serviceSelectionHashMap)
            intent.putExtra("RcDetails",nrvDetails)
            intent.putExtra("off_code", off_code)
            context.startActivity(intent)
             finish()
        }

        process_with_mobile.setOnClickListener {
            d.dismiss()
            val intent = Intent(context, VahanGenerateOTPScreen::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("map", serviceSelectionHashMap)
            intent.putExtra("Mobile_no", mobile_number)
            intent.putExtra("RcDetails",nrvDetails)
            intent.putExtra("off_code", off_code)
            context.startActivity(intent)
             finish()
        }
        d.show()
    }


     fun ValidationDiloge(context: Context, title: String) {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.mvvm_number_dialog)
        val body = dialog.findViewById(R.id.txt_dialog) as TextView
        body.text = title
        val yesBtn = dialog.findViewById(R.id.ok) as TextView

        var langSession = LanguageKeySession(context)
        yesBtn.text = langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))

        yesBtn.setOnClickListener {
            dialog.dismiss()
        }
        dialog.show()

    }

    override fun onClick(rc_num: String?, position: Int,chassiNo:String?)
    {
        if (rc_num != null) {
            clickvalue = "rcnumber"
            rc_adapter_val = rc_num
            pDialog.show()
            // viewModel.getRcDetails(rc_num,rc_num.substring(0,2), getPurposeCode(session))
            vahanViewModle.doStateCode(this,rc_num)
        }
    }

    private fun openHomeActivity() {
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

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView
        txt_dialog.text = message

        var langSession = LanguageKeySession(context)
        tv_title.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))


        ok_button.setOnClickListener {
            d.dismiss()
            // finish()


        }
        d.show()
    }

    fun split_checkstring(check_string: String) {
        try {
            val step1 = check_string.replace('<', ' ').trim()
            val step2 = step1.replace('>', ' ').trim()
            val step3 = step2.split("&").map { it.trim() }
            if (step3.size > 1)
            {
                val step41 = step3[0].trim()
                val step42 = step3[1].trim()
                Log.e("Step1", step1.toString())
                Log.e("Step2", step2.toString())
                Log.e("step41", step41)
                Log.e("step42", step42)

                val stepA4 = step41.replace('(', ' ').replace("\\s".toRegex(), "").trim()
                val stepA5 = stepA4.replace(')', ' ').replace("\\s".toRegex(), "").trim()

                val stepM4 = step42.replace('(', ' ').replace("\\s".toRegex(), "").trim()
                val stepM5 = stepM4.replace(')', ' ').replace("\\s".toRegex(), "").trim()

                val aadhar = stepA5.split(",").map { it.trim() }
                val mobile = stepM5.split(",").map { it.trim() }

                Log.e("step43", stepA4)
                Log.e("step5", stepA5)
                Log.e("stepM4", stepM4)
                Log.e("stepM5", stepM5)

                if (aadhar.contains("0") && mobile.contains("0"))
                {
                    Log.e("condition--> ", "condition-->1")
                    chooseProcessDiloge(this, rc_number)
                }
                else if (aadhar.contains(conForPurCode(serviceSelectionHashMap).trim()) && mobile.contains(conForPurCode(serviceSelectionHashMap).trim()))
                {
                    Log.e("condition--> ", "condition-->2")

                    chooseProcessDiloge(this, rc_number)
                }
                else if (aadhar.contains("0") && mobile.contains(conForPurCode(serviceSelectionHashMap).trim()))
                {
                    Log.e("condition--> ", "condition-->3")

                    chooseProcessDiloge(this, rc_number)
                }
                else if (aadhar.contains(conForPurCode(serviceSelectionHashMap).trim()) && mobile.contains("0"))
                {
                    Log.e("condition--> ", "condition-->4")

                    chooseProcessDiloge(this, rc_number)
                }
                else if (aadhar.contains("0") && !mobile.contains(
                                conForPurCode(
                                        serviceSelectionHashMap
                                ).trim()
                        )
                ) {
                    Log.e("condition--> ", "condition-->5")


                    // only go to adhar
                    val intent = Intent(this, VahanProcessWithAdhar::class.java)
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("map", serviceSelectionHashMap);
                    intent.putExtra("RcDetails", nrvDetails)
                    intent.putExtra("off_code", off_code)
                    startActivity(intent)
                    //finish()
                }
                else if (!aadhar.contains(conForPurCode(serviceSelectionHashMap).trim()) && mobile.contains(
                                "0"))
                {
                    Log.e("condition--> ", "condition-->6")

                    //  only go to mobile
                    val intent = Intent(this, VahanGenerateOTPScreen::class.java)
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("map", serviceSelectionHashMap);
                    intent.putExtra("Mobile_no", mobile_number)
                    intent.putExtra("RcDetails", nrvDetails)
                    intent.putExtra("off_code", off_code)
                    startActivity(intent)
                    // finish()

                }
                else
                {
                    Log.e("condition--> ", "condition-->7")
                    validate(this,languageSession.getPrefsData(LanguageConstants.record_error_msg, getString(R.string.service_unavable_please_try))
                    )
                }
            }
            else
            {
                if(step2.toString().contains("A"))
                {
                    val intent = Intent(this, VahanProcessWithAdhar::class.java)
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("map", serviceSelectionHashMap);
                    intent.putExtra("RcDetails", nrvDetails)
                    intent.putExtra("off_code", off_code)
                    startActivity(intent)
                }
                else
                {
                    val intent = Intent(this, VahanGenerateOTPScreen::class.java)
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("map", serviceSelectionHashMap);
                    intent.putExtra("Mobile_no", mobile_number)
                    intent.putExtra("RcDetails", nrvDetails)
                    intent.putExtra("off_code", off_code)
                    startActivity(intent)

                }

            }

        }
        catch (e: Exception)
        {
            e.printStackTrace()
            Log.e("Error",e.printStackTrace().toString())
            val intent = Intent(this, VahanGenerateOTPScreen::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("map", serviceSelectionHashMap);
            intent.putExtra("Mobile_no", mobile_number)
            intent.putExtra("RcDetails", nrvDetails)
            intent.putExtra("off_code", off_code)
            startActivity(intent)
        }
    }

    @SuppressLint("SetTextI18n")
    fun conForPurCode(serviceSelection_HashMap: java.util.HashMap<String, String>): String {

        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_RC)) {

            return VContant.DUPLICATE_RC_PURPOSE_CODE
        }
        if (serviceSelection_HashMap.containsKey(VContant.TRANFER_OF_OWNERSHIP)) {

            return "500"
        }
        if (serviceSelection_HashMap.containsKey(VContant.CHANGE_OF_ADDRESS)) {
            return VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE
        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHICATION_TERMINATION)) {
            return VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE
        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_CONTINUATION)) {
            return VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE
        }

        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_ADDITION)) {
            return VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE

        }
        if (serviceSelection_HashMap.containsKey(VContant.RCPARTICULAR)) {
            return VContant.RCPARTICULAR_PURPOSE_CODE
        }
        if (serviceSelection_HashMap.containsKey(VContant.NOC))
        {
            return VContant.NOC_PURPOSE_CODE
        }
        if (serviceSelection_HashMap.containsKey(VContant.NOC))
        {
            return VContant.NOC_PURPOSE_CODE
        }
        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_FITNESS))
        {
            return VContant.DUPLICATE_FITNESS_PURPOSE_CODE
        }
        if (serviceSelection_HashMap.containsKey(VContant.RC_CANCALATION))
        {
            return VContant.RC_CACELLATION_PURPOSE_CODE
        }
        if (serviceSelection_HashMap.containsKey(VContant.RC_SURRENDER))
        {
            return VContant.RC_SURRENDER_PURPOSE_CODE
        }
        if (serviceSelection_HashMap.containsKey(VContant.TRANFER_OF_OWNERSHIP))
        {
            return VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE
        }
        if (serviceSelection_HashMap.containsKey(VContant.PERMIT_RENEWAL))
        {
            return VContant.RC_PERMIT_RENEWAL_PURPOSE_CODE
        }
        return "500";
    }


    private fun validateData(): Boolean {
        when {
            binding.regNoEt.text?.isEmpty() == true -> {
                binding.regNoEt.error = languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_REG,this.getString(R.string.please_enter_reg_no))
                binding.regNoEt.requestFocus()
                return false
            }

            binding.regNoEt.text.toString().length < 4 == true -> {
                binding.regNoEt.error =languageSession.getPrefsData(LanguageConstants.label_challan_rc_validation,"Please enter vehicle number.Minimum 4 & maximum 10 character with no special character")
                binding.regNoEt.requestFocus()
                return false
            }


            binding.chassisNoEt.text?.isEmpty() == true -> {
                binding.chassisNoEt.error = languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_CHASSI,this.getString(R.string.please_enter_chassis_no))
                binding.chassisNoEt.requestFocus()
                return false
            }
            binding.chassisNoEt.text.toString().length < 5 -> {
                binding.chassisNoEt.error = languageSession.getPrefsData(LanguageConstants.INVALID_CHASSI,this.getString(R.string.invalid_chassis_no))
                binding.chassisNoEt.requestFocus()
                return false
            }
            binding.engineNoEt.text?.isEmpty() == true -> {
                binding.engineNoEt.error = languageSession.getPrefsData(LanguageConstants.label_challan_enter_engine_no,this.getString(R.string.invalid_chassis_no))
                binding.engineNoEt.requestFocus()
                return false
            }
            binding.engineNoEt.text.toString().length < 5 -> {
                binding.engineNoEt.error = languageSession.getPrefsData(LanguageConstants.INVALID_ENGINE,this.getString(R.string.invalid_engine_no))
                binding.engineNoEt.requestFocus()
                return false
            }
            binding.registrationDateEt.text?.isEmpty() == true -> {
                binding.registrationDateEt.error = languageSession.getPrefsData(LanguageConstants.REG_DATE,this.getString(R.string.please_enter_reg_date))
                binding.registrationDateEt.requestFocus()
                return false
            }
            binding.registrationUptoEt.text?.isEmpty() == true -> {
                binding.registrationUptoEt.error = languageSession.getPrefsData(LanguageConstants.REG_UPTO,this.getString(R.string.please_enter_reg_upto))
                binding.registrationUptoEt.requestFocus()
                return false
            }
            else -> return true
        }
    }


    @SuppressLint("SetTextI18n")
    private fun openRegUptoCalender() {
        val mcurrentDate = Calendar.getInstance()
        val year = mcurrentDate[Calendar.YEAR]
        val month = mcurrentDate[Calendar.MONTH]
        val day = mcurrentDate[Calendar.DAY_OF_MONTH]
        lateinit var dayStartString: String
        lateinit var dayStartMonth: String
        val mDatePicker = DatePickerDialog(
            this,
            { _, selectedyear, selectedmonth, selectedday ->

                dayStartString = if (selectedday.toString().length < 2) {
                    "0$selectedday"
                } else {
                    selectedday.toString()
                }

                dayStartMonth = if ((selectedmonth + 1).toString().length < 2) {
                    "0" + (selectedmonth + 1).toString()
                } else {
                    (selectedmonth + 1).toString()
                }


                registrationUptoEtString = "$selectedyear-$dayStartMonth-$dayStartString"
                binding.registrationUptoEt.setText("$dayStartString-$dayStartMonth-$selectedyear"
                )
            },
            year,
            month,
            day
        )
        //mDatePicker.setTitle("Please select date")
        //mDatePicker.datePicker.maxDate = System.currentTimeMillis()
        mDatePicker.show()
        mDatePicker.getButton(DatePickerDialog.BUTTON_POSITIVE)
            .setTextColor(ContextCompat.getColor(this, R.color.black))
        mDatePicker.getButton(DatePickerDialog.BUTTON_NEGATIVE)
            .setTextColor(ContextCompat.getColor(this, R.color.red_new))

    }



    @SuppressLint("SetTextI18n")
    private fun openRegDateCalender() {
        val mcurrentDate = Calendar.getInstance()
        val year = mcurrentDate[Calendar.YEAR]
        val month = mcurrentDate[Calendar.MONTH]
        val day = mcurrentDate[Calendar.DAY_OF_MONTH]
        lateinit var dayStartString: String
        lateinit var dayStartMonth: String

        val mDatePicker = DatePickerDialog(
            this,
            { _, selectedyear, selectedmonth, selectedday ->

                dayStartString = if (selectedday.toString().length < 2) {
                    "0$selectedday"
                } else {
                    selectedday.toString()
                }

                dayStartMonth = if ((selectedmonth + 1).toString().length < 2) {
                    "0" + (selectedmonth + 1).toString()
                } else {
                    (selectedmonth + 1).toString()
                }
                registrationDateEtString = "$selectedyear-$dayStartMonth-$dayStartString"
                binding.registrationDateEt.setText("$dayStartString-$dayStartMonth-$selectedyear")
            },
            year,
            month,
            day
        )
        //mDatePicker.setTitle("Please select date")
        mDatePicker.datePicker.maxDate = System.currentTimeMillis()

        mDatePicker.show()
        mDatePicker.getButton(DatePickerDialog.BUTTON_POSITIVE)
            .setTextColor(ContextCompat.getColor(this, R.color.black))
        mDatePicker.getButton(DatePickerDialog.BUTTON_NEGATIVE)
            .setTextColor(ContextCompat.getColor(this, R.color.red_new))

    }


}