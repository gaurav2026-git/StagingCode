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
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.R
import androidx.lifecycle.Observer
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant.Companion.getCurrenTime
import com.nic.mparivahan.Conts.LanguageChange.Companion.nominee_activity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.PushNotification.NaxpToKenService.Companion.NapixToken

import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.CompoundingFee.ComModle.ComFactory
import com.nic.mparivahan.VahanServices.CompoundingFee.ComModle.ComRespository
import com.nic.mparivahan.VahanServices.CompoundingFee.ComModle.ComViewModle
import com.nic.mparivahan.VahanServices.CompoundingFee.CompoundFeeServices
import com.nic.mparivahan.VahanServices.Nominee.Adapter.NomineeRelationAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanVirtualRcAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.displayServiceName
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanService.VahanServiceConnection
import com.nic.mparivahan.VahanServices.VahanViewModel.*
import com.nic.mparivahan.databinding.NomineeLayoutBinding
import com.nic.mparivahan.VahanServices.Nominee.NModel.Data
import com.nic.mparivahan.VahanServices.Nominee.NModel.NomineeRequest
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.NOMINEE_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanView.VahanFaceLessConfirmation
import java.util.*
import kotlin.Exception
import kotlin.collections.ArrayList
import kotlin.collections.HashMap

class NomineeActivity : AppCompatActivity()
{
    lateinit var binding: NomineeLayoutBinding
    lateinit var databaseHelper: DatabaseHelper
    lateinit var arrayList: ArrayList<Document>
    lateinit var myRcAdapter: VahanVirtualRcAdapter
    lateinit var pDialog: ProgressDialog
    lateinit var viewModel: VahanViewM
    lateinit var retrofitService : VahanServiceConnection
    lateinit var chassi_number: String
    lateinit var session: VahanSession
    lateinit var vahanViewModle: VahanProViewModle
    lateinit var vahanService :VahanProService
    lateinit var nrvDetails: NrvDetails
    //Changes regarding mobile & aadhar no
    lateinit var viewModelAddMob: VahanProViewModle
    lateinit var retrofitServiceAddMob : VahanProService
    var serviceSelectionHashMap: HashMap<String, String> = HashMap()
     var mobile_number: String = "NA"
    var off_code:String? = "0"
    var state_intent:String = "NA"
    lateinit var languageSession :LanguageKeySession
    var rcArrayList = ArrayList<String>()
    var registrationDateEtString:String = ""
    lateinit var compoundViewModel: ComViewModle
    lateinit var feeService: CompoundFeeServices

    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.nominee_layout)
        binding = NomineeLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        languageSession = LanguageKeySession(this)
        nominee_activity(this,binding)
        if(intent!=null)
        {
          //  state_intent = intent.getStringExtra("state_code").toString()
            off_code         =     intent.getStringExtra("off_code").toString()
            isFaceless       =     intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
            aadhar_name      =     intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
            aadhar_address   =     intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
            rc_number        =     intent.getStringExtra("RC").toString()
            rcdetails        =     intent.getSerializableExtra("RcDetails") as NrvDetails
        }
        vahanService = VahanProService.getInstance(this)
        feeService =  CompoundFeeServices.getInstance(this)
        retrofitServiceAddMob = VahanProService.getInstance(this)
        compoundViewModel = ViewModelProvider(this, ComFactory(ComRespository(feeService))).get(ComViewModle::class.java)

        retrofitService = VahanServiceConnection.getInstance(this@NomineeActivity)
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
        try
        {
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

        pDialog.show()
        compoundViewModel.relationSheepNominee()

        compoundViewModel.nominRelatinLiveData.observe(this, Observer {
            pDialog.dismiss()
            if(it.apiMessage.statusCode==200)
            {
                var reltionObj = com.nic.mparivahan.VahanServices.Nominee.NModel.Data(0,"Select Relation")
                var listdata = kotlin.collections.ArrayList<Data>()
                listdata = it.data
                listdata.add(0,reltionObj)
                var adapter: NomineeRelationAdapter = NomineeRelationAdapter(this,listdata)
                binding.periodmodespin.adapter = adapter
            }
            else
            {
            }
        })

        compoundViewModel.nominRelatinLiveDataError.observe(this, Observer {
            pDialog.dismiss()
        })

        binding.idSubmit.setOnClickListener(View.OnClickListener {

                if(binding.regNoEt.text!!.length<3)
                {

                    Toast.makeText(this,languageSession.getPrefsData(
                        LanguageConstants.LABEL_ENTER_VALID_NAME, this.getString(
                            R.string.please_enter_valid_name
                        )
                    ),Toast.LENGTH_LONG).show()
                }
                else if(binding.periodmodespin.selectedItemPosition==0)
                {

                    Toast.makeText(this,languageSession.getPrefsData(
                        LanguageConstants.LABEL_PLEASE_SELECT_RELATION, this.getString(
                            R.string.please_enter_valid_name
                        )
                    ),Toast.LENGTH_LONG).show()
                }
                else if(binding.nominationdateSelection.text.length==0)
                {

                    Toast.makeText(this,languageSession.getPrefsData(
                        LanguageConstants.PLEASE_SELECT_NOMINATION_DATE, this.getString(
                            R.string.please_select_nomination_date
                        )
                    ),Toast.LENGTH_LONG).show()
                }
                else
                {
                    pDialog.show()
                    var relation_code = binding.periodmodespin.selectedItem as Data
                    var nomineeReq  = NomineeRequest(" ",registrationDateEtString,binding.regNoEt.text.toString(),
                        off_code?.toInt()!!,getCurrenTime(),NOMINEE_PURPOSE_CODE.toInt(),rcdetails.rc_regn_no.toString(),relation_code.code,rcdetails.state_cd.toString())
                    var gson = Gson()
                    compoundViewModel.addnomineedraftCall(gson.toJson(nomineeReq))
                    //Log.e("Request",gson.toJson(nomineeReq))
                }
        })

        compoundViewModel.getResultLiveData.observe(this, Observer {
            pDialog.dismiss()
            if(it.apiMessage?.statusCode==200)
            {
                if(!DashUtils.is_Null(it.data?.applNo))
                {
                    var intent = Intent(this, VahanFaceLessConfirmation::class.java)
                    intent.putExtra("state_code", rcdetails.state_cd.toString())
                    intent.putExtra("rc_number", rcdetails.rc_regn_no)
                    intent.putExtra(VContant.APP_NO, it.data?.applNo)
                    intent.putExtra("purpose_code", NOMINEE_PURPOSE_CODE)
                    startActivity(intent)
                    finish()
                }
            }
            else
            {
                validate(this,it.apiMessage?.developerMessage)
            }
        })

        compoundViewModel.getResultLiveDataError.observe(this, Observer {
            pDialog.dismiss()
        })

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.nominationdateSelection.setOnClickListener {
            openRegDateCalender()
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

        }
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
                binding.nominationdateSelection.setText("$dayStartString-$dayStartMonth-$selectedyear")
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