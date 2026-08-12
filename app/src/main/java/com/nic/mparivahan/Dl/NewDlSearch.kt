package com.nic.mparivahan.Dl

import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.text.format.DateFormat
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.View.CreateNewMPIN
import com.nic.mparivahan.Account.ViewModel.SignInModleFactory
import com.nic.mparivahan.Account.ViewModel.SignInViewModel
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.new_dl_search
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.RCDownloadService.SaveVirtualRCService
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.Adapter.DlExpiryAdapter
import com.nic.mparivahan.Dl.Adapter.DlExpiryAdapterAlert
import com.nic.mparivahan.Dl.Adapter.DlExpiryAdapterIner
import com.nic.mparivahan.Dl.DlInterface.DlService
import com.nic.mparivahan.Dl.Model.DLDocument
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.Dl.Repository.DlRepository
import com.nic.mparivahan.Dl.ViewModel.DlViewModel
import com.nic.mparivahan.Dl.ViewModel.DlViewModelFactory
import com.nic.mparivahan.Echallan.SearchChallanOnlineActivity
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.PushNotification.LoginServiceToken
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.MparCitizenDocInfo
import com.nic.mparivahan.RC.RConstant.RContants
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.ViewModel.RcViewModel
import com.nic.mparivahan.RC.ViewModel.RcViewModelFactory
import com.nic.mparivahan.Session.ApiCallingTimer
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityNewDlSearchBinding
import java.text.SimpleDateFormat
import java.util.*


class NewDlSearch : AppCompatActivity() {

    lateinit var mDlViewModel: DlViewModel
    lateinit var mDlService: DlService
    lateinit var pDialog: ProgressDialog

    lateinit var mContext: Context
    lateinit var etSearchDL: EditText
    lateinit var llSearchDL: LinearLayout
    lateinit var llCreateDl: LinearLayout

    lateinit var et_date_dl: TextView
    lateinit var dobDateMain: EditText
    lateinit var dobMonthMain: EditText
    lateinit var dobYearMain: EditText
     var dateValeMain: String? = null
    var diloge:Dialog? = null

    var cal = Calendar.getInstance()
    lateinit var userSessionManager: UserSessionManager
    lateinit var d_number: String
    lateinit var dlobj: DldetobjX

    lateinit var databaseHelper: DatabaseHelper
    lateinit var nexgenarrow: LinearLayout

    lateinit var recyclerList: RecyclerView
    lateinit var date_img: ImageView
    lateinit var refresh: ImageView


    lateinit var session: LanguageKeySession
    private lateinit var binding: ActivityNewDlSearchBinding
    lateinit var mRcViewModel: RcViewModel
    lateinit var mRcService : RcService
    lateinit var viewModel: SignInViewModel
    private lateinit var retrofitService: SignService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNewDlSearchBinding.inflate(layoutInflater)
        setContentView(binding.root)
        new_dl_search(this,binding)
        session = LanguageKeySession(this@NewDlSearch)
        mContext = this@NewDlSearch
        mDlService = DlService.getInstance(this@NewDlSearch)
        userSessionManager = UserSessionManager(this)
        databaseHelper = DatabaseHelper.getInstance(mContext)
        pDialog = ProgressDialog(mContext)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(true)
        pDialog.setCanceledOnTouchOutside(true)
        mRcService = RcService.getInstance(this)
        retrofitService = SignService.getInstance(this)

        mRcViewModel = ViewModelProvider(this, RcViewModelFactory(RcRepository(mRcService))).get(RcViewModel::class.java)
        viewModel = ViewModelProvider(this, SignInModleFactory(SignInRepository(retrofitService))).get(SignInViewModel::class.java)

        mDlViewModel = ViewModelProvider(
            this,
            DlViewModelFactory(DlRepository(mDlService))
        ).get(DlViewModel::class.java)
        getID()
        mDlViewModel.getCreatVirtualsDLReponse.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            if (it.statusCode.equals("VTLD005", true))
            {
                pop_up_msg(mContext, it.statusDesc.toString())
            }
            else if (it.statusCode.equals("VTLD001", true))
            {

                confirmation(
                    mContext,
                    session.getPrefsData(LanguageConstants.dl_created,
                        "Virtual DL Successfully Created!"),
                    it.citizenDocInfo.docNumber.toString(),
                    it.citizenDocInfo.docId.toString(),
                    dlobj
                )
            }
            else if ((it.statusCode.equals("VTLD014", true)))
            {
                if(databaseHelper.getDLDetailsList() == null)
                {
                    try
                    {
                        pDialog.show()
                        mRcViewModel.getVirtualRcDetails(userSessionManager.getID(),this)
                    }
                    catch (e:Exception)
                    {

                    }

                }
                else
                {
                    pop_up_msg(mContext, it.statusDesc.toString())
                }
            }
            else if(!DashUtils.is_Null(it.statusDesc))
            {
                pop_up_msg(mContext, it.statusDesc.toString())
            }

            else
            {
                pop_up_msg(
                    mContext, session.getPrefsData(LanguageConstants.unable_to_add_dl,
                    "Unable to Create the Virtual DL, Please try after some time."
                ))
            }
        })

        mDlViewModel.virtualDLError.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            pop_up_msg(
                mContext, session.getPrefsData(LanguageConstants.unable_to_add_dl,
                    "Unable to Create the Virtual DL, Please try after some time."
                ))

        })


        mDlViewModel.dlServiceMYDL_Livedata.observe(this, Observer
        {

            try
            {
                if(!DashUtils.is_Null(it.statusCode))
                {
                    pDialog.dismiss()
                    if(it.statusCode.equals("NR090"))
                {
                    pDialog.dismiss()
                    Contstant.logout_msg(mContext, it.statusDesc, 1)
                }
                else if (it.statusCode.equals("NR091"))
                {
                    pDialog.dismiss()
                    Contstant.logout_msg(mContext, it.statusDesc, 2)
                }
                }
                else
                {
                    if (it.dldetobj[0].errorcd == 0)
                    {
                        dlobj = it.dldetobj[0]
                        dlobj.dlobj.dlLicno
                        var str: String = dlobj.dlobj.dlLicno
                        dateValeMain = sutils.changedateformat1(dateValeMain!!.trim())

                        //0023
                    //  mDlViewModel.CreateVirtualDL(userSessionManager.getID(), str, dateValeMain!!,this)
                        viewModel.sendOtpForRCVerify(this,userSessionManager.getMobileNo(),2)
                    }
                    else
                    {
                        pDialog.dismiss()
                        if (it.dldetobj[0].errorcd == -2)
                        {
                            pop_up_msg(mContext,
                                session.getPrefsData(LanguageConstants.KINDLY_ENTER_CORRECT_DETAILS,
                                "Kindly enter correct details"))
                        }
                        else
                        {
                            pop_up_msg(mContext,
                                session.getPrefsData(LanguageConstants.NO_DETAILS,
                                    "No Details are available."))

                        }
                    }
                }
            }
            catch (e: Exception)
            {
                e.printStackTrace()
                pDialog.dismiss()

            }
        })



        mDlViewModel.dlServiceMYDL_LivedataError.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
         //   Log.e("Track", it.toString())
            pop_up_msg(mContext,
                session.getPrefsData(LanguageConstants.NO_DETAILS,
                    "No Details are available."))
        })



        mDlViewModel.dlServiceMYDL5_Livedata.observe(this, Observer
        {

            try {
                if (it.dldetobj[0].errorcd == 0)
                {
                    dlobj = it.dldetobj[0]
                    dlobj.dlobj.dlLicno
                    var str: String = dlobj.dlobj.dlLicno
                    var doc_id = databaseHelper.getDocIdByDL(str)
                    if(doc_id.equals("0"))
                    {
                        doc_id = databaseHelper.getDocIdByDL(str.replace("\\s".toRegex(),""))
                    }
                    if (!doc_id.isNullOrEmpty())
                    {
                        //008
                        mRcViewModel.deletMYDL(doc_id,this)
                    }


                }
                else
                {
                    pDialog.dismiss()
                    if (it.dldetobj[0].errorcd == -2)
                    {
                       // pop_up_msg(mContext, "Kindly enter correct details")
                    }
                    else
                    {
                      //  pop_up_msg(mContext, "No Details are available.")
                    }
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        })


        mDlViewModel.dlServiceMYDL5_LivedataError.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
         //   Log.e("Track", it.toString())


        })


        //for getting the virtual dl -- >

        mRcViewModel.getVirtualDocResult.observe(this) {
            if (it.statusCode.equals("VTLD005", true))
            {
                pDialog.dismiss()
            }
            else if (it.statusCode.equals("VTLD001", true))
            {
                var doc_id:String? = null
                var mparCitizenDocInfo: ArrayList<MparCitizenDocInfo> = it.mparCitizenDocInfo
                for (i in  mparCitizenDocInfo.indices)
                {
                    if (it.mparCitizenDocInfo[i].docType.trim().equals("DL", true))
                    {
                         doc_id = it.mparCitizenDocInfo[i].docId.toString()
                    }
                }

                if(doc_id != null)
                {
                    mRcViewModel.deletMYDL(doc_id.toString(),this)

                }
            }
            else
            {
                pDialog.dismiss()


            }
        }




        mRcViewModel.getVirtualDocResultError.observe(this) {

            pDialog.dismiss()
        }
        mRcViewModel.getMyDLdeletResponse.observe(this) {

            if (it.statusCode.equals("VTLD001", ignoreCase = true))
                {
                    if(!DashUtils.is_Null(it.statusDesc))
                    {
                        pop_up_msg(this,it.statusDesc)
                    }
                    var str: String = dlobj.dlobj.dlLicno
                    databaseHelper.deleteCreateDLDetailsTable()
                    dateValeMain = sutils.changedateformat1(dateValeMain!!.trim())
                  //  mDlViewModel.CreateVirtualDL(userSessionManager.getID(), str, dateValeMain!!,this)
                    viewModel.sendOtpForRCVerify(this,userSessionManager.getMobileNo(),2)
            }
             else if(!DashUtils.is_Null(it.statusDesc))
            {
                pop_up_msg(this,it.statusDesc)
            }
            else
                {
                    pDialog.dismiss()

                }
        }
        mRcViewModel.getMyDLdeletResponseError.observe(this) {

            pDialog.dismiss()

        }

        //redirect the changes -- >
        binding.viewdetails.setOnClickListener(View.OnClickListener {
            try
            {
                var intent = Intent(this, DLVirtualRcScreen::class.java)
                startActivity(intent)

            }
            catch (e:Exception)
            {
           e.printStackTrace()
            }


        })
    }
    private fun getID()
    {
        etSearchDL = findViewById(R.id.et_search_dl)
        llSearchDL = findViewById(R.id.ll_search_dl)
        dobDateMain = findViewById(R.id.dobDateMain)
        dobMonthMain = findViewById(R.id.dobMonthMain)
        dobYearMain = findViewById(R.id.dobYearMain)
        recyclerList = findViewById(R.id.rc_new_design)
        date_img = findViewById(R.id.date_img)
        refresh = findViewById(R.id.refresh)
        databaseHelper = DatabaseHelper.getInstance(this)
        nexgenarrow = findViewById(R.id.nexgenarrow)
        nexgenarrow.setOnClickListener {
            finish()
        }

        dobDateMain.setOnEditorActionListener { v, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH || actionId == EditorInfo.IME_ACTION_DONE ||
                event != null && event.action == KeyEvent.ACTION_DOWN &&
                event.keyCode == KeyEvent.KEYCODE_ENTER
            ) {
                true
            } else false
        }


        dobDateMain.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (s.length >= 2) {
                    dobMonthMain.isFocusableInTouchMode = true
                }
            }

            override fun afterTextChanged(s: Editable) {
            }
        })


        dobMonthMain.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (s.length >= 2) {
                    dobYearMain.isFocusableInTouchMode = true
                }
            }

            override fun afterTextChanged(s: Editable) {}
        })

        dobDateMain.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
                dobDateMain.requestFocus()
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (start == 1 && before == 0) {
                    dobMonthMain.requestFocus()
                }
                if (s.toString().trim { it <= ' ' }.length == 2) {
                    val value = s.toString().trim { it <= ' ' }.toInt()
                    if (value == 0 || value > 31) {
                        dobDateMain.setText("")
                    }
                }
            }

            override fun afterTextChanged(s: Editable) {}
        })

        dobMonthMain.setOnKeyListener { v, keyCode, event ->
            if (keyCode == KeyEvent.KEYCODE_DEL) {
                if (dobMonthMain.text.isEmpty())
                    dobDateMain.requestFocus()
            }
            false
        }

        dobMonthMain.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
                dobMonthMain.requestFocus()
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (start == 1 && before == 0) {
                    dobYearMain.requestFocus()
                }
                if (s.toString().trim { it <= ' ' }.length == 2) {
                    val value = s.toString().trim { it <= ' ' }.toInt()
                    if (value == 0 || value > 12) {
                        dobMonthMain.setText("")
                    }
                }
            }

            override fun afterTextChanged(s: Editable) {}
        })

        dobYearMain.setOnKeyListener { v, keyCode, event -> //You can identify which key pressed buy checking keyCode value with KeyEvent.KEYCODE_
            if (keyCode == KeyEvent.KEYCODE_DEL) {
                if (dobYearMain.text.length == 0) //this is for backspace
                    dobMonthMain.requestFocus()
            }
            false
        }
        dobYearMain.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (s.toString().trim { it <= ' ' }.length == 4) {
                    val value = s.toString().trim { it <= ' ' }.toInt()
                    if (value == 0 || value < 1900) {
                        dobYearMain.setText("")
                    }
                }
            }

            override fun afterTextChanged(s: Editable) {}
        })


        val dateSetListener = object : DatePickerDialog.OnDateSetListener {
            override fun onDateSet(
                view: DatePicker, year: Int, monthOfYear: Int,
                dayOfMonth: Int
            ) {
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                updateDateInView()
            }
        }


        llSearchDL.setOnClickListener(
            View.OnClickListener
            {

                val dl_number_upper_case: String = etSearchDL.text.toString().trim { it <= ' ' }
                val DL_number = dl_number_upper_case.toUpperCase()

                if (etSearchDL.text.toString().length < 10) {
                    pop_up_msg(
                        mContext,session.getPrefsData(LanguageConstants.DL_VALID_MSG,
                            "Please enter minimum 10 & maximum 18 characters.Only hyphen(-), forward slash(/) & space is allowed"
                    ))
                }
                else if (etSearchDL.text.toString().length >= 10) {
                    if (allowOnlyoneHypen(etSearchDL.text.toString().trim { it <= ' ' }))
                    {
                        if (!getOccuringChar(
                                etSearchDL.text.toString().trim { it <= ' ' },
                                etSearchDL,
                                it
                            )
                        ) {
                            if (DL_number.substring(2, 3).contains("-") || DL_number.substring(2, 3)
                                    .contains(" ")
                            ) {
                                val d_number1 = DL_number.replaceFirst("-".toRegex(), "")
                                d_number = d_number1.replaceFirst(" ".toRegex(), "")
                            } else {
                                d_number = DL_number
                            }

                            if (DashUtils.is_Null(dateValeMain))
                            {
                                pop_up_msg(mContext,
                                    session.getPrefsData(LanguageConstants.EDIT_DL_SERV_DOB,
                                        "Please enter the dob"))
                            }
                            else
                            {
                                pDialog.show()
                                mDlViewModel.getDlDetailsServiceV2(etSearchDL.text.toString(), dateValeMain.toString(),this)
                            }

                        }
                    }
                }
            })

        if (databaseHelper.getDLDetailsListDoc() != null)
        {
            try
            {
                binding.tvAlertList.visibility = View.GONE
                recyclerList.visibility = View.GONE
                var dlList: ArrayList<DLDocument> = databaseHelper.getDLDetailsListDoc()
                recyclerList.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
                val adapter = DlExpiryAdapterAlert(this, dlList)
                recyclerList.adapter = adapter

                var dldetsils : ArrayList<DLDocument> = databaseHelper.getDLDetailsListDoc()
                binding.rcNumber.text = dldetsils[0].docnumber.toString().trim()


                if(dldetsils[0].dldetails != null)
                {
                    binding.virtualDlView.visibility = View.VISIBLE
                    binding.rcNumber.text = dldetsils[0].dldetails?.dlobj?.dlLicno
                }
                else
                {
                    binding.virtualDlView.visibility = View.VISIBLE
                    binding.downloadDl.visibility = View.VISIBLE
                    binding.deletIcon.visibility = View.GONE
                    binding.viewdetails.visibility = View.GONE
                    binding.innerParent.alpha = .2f
                }
            }
            catch (error: Exception)
            {
                error.printStackTrace()
            }
        }
        else
        {
            binding.tvAlertList.visibility = View.GONE
            binding.virtualDlView.visibility = View.GONE
        }

        val dateSetListenerDialog = object : DatePickerDialog.OnDateSetListener {
            override fun onDateSet(
                view: DatePicker, year: Int, monthOfYear: Int,
                dayOfMonth: Int
            ) {
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format("dd", cal.getTime()) as String
                val month = DateFormat.format("MM", cal.getTime()) as String
                val year = DateFormat.format("yyyy", cal.getTime()) as String

                try
                {

                    binding.dateTextview.text = day+"-"+month+"-"+year
                    dateValeMain = year+"-"+month+"-"+day
                }
                catch (erro: Exception)
                {


                }

            }
        }

        date_img.setOnClickListener(object : View.OnClickListener {
            override fun onClick(view: View) {
                val mDatePicker = DatePickerDialog(
                    mContext,
                    dateSetListenerDialog,
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
                )
                mDatePicker.datePicker.maxDate = System.currentTimeMillis()
                mDatePicker.show()
            }
        })

        binding.dateTextview.setOnClickListener(View.OnClickListener {
            val mDatePicker = DatePickerDialog(
                    mContext,
                    dateSetListenerDialog,
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
            )
            mDatePicker.datePicker.maxDate = System.currentTimeMillis()
            mDatePicker.show()

        })


        //action remove -->
        binding.deletIcon.setOnClickListener(View.OnClickListener {

            if(CheckConnection.checkForInternet(this))
            {

                pop_up_confirm(this,
                    session.getPrefsData(
                        LanguageConstants.sure_to_dlt,
                        "Are you sure, You want to delete ?"
                    ))
           }
            else
            {

                Toast.makeText(this,
                    session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_SHORT).show()

            }


        })


        refresh.setOnClickListener(View.OnClickListener {
            try
            {
                pDialog.show()
                var dldetsils : ArrayList<DLDocument> = databaseHelper.getDLDetailsListDoc()
                val dl_number= dldetsils[0].docnumber.toString().trim()
                mDlViewModel.getDlDetailsServiceV3(dl_number, sutils.changedateformat1(dldetsils[0].dldetails?.bioObj?.bioDob.toString().trim()),this)
            }
            catch (e:Exception)
            {
               e.printStackTrace()
            }
        })

        mDlViewModel.dlServiceMYDL3_Livedata.observe(this) {
                try
                {
                    pDialog.dismiss()

                    databaseHelper.saveDLDetailsForVirtualDoc(it.dldetobj[0].dlobj.dlLicno.trim(), it.dldetobj[0])
                    pop_up_msg(this, session.getPrefsData(LanguageConstants.dl_updated,
                        "Virtual DL successfully updated!"))

                  //  showingVirtualDl()

                }
                catch (error: Exception)
                {
                    error.printStackTrace()
                    pDialog.dismiss()


                }

            }
        mDlViewModel.dlServiceMYDL3_LivedataError.observe(this) {
            try
            {
                pDialog.dismiss()
            }
            catch (error: Exception)
            {
                error.printStackTrace()


            }

        }
        mRcViewModel.getMyDLdeletAlertResponse.observe(this) {

            pDialog.dismiss()
            if (it.statusCode.equals("VTLD001", ignoreCase = true))
            {
                if(!DashUtils.is_Null(it.statusDesc))
                 {
                     pop_up_msg(this,session.getPrefsData(LanguageConstants.virtualdl_dltd,
                         "Virtual DL successfully deleted!"))
                }

                databaseHelper.deleteCreateDLDetailsTable()
                if (databaseHelper.getDLDetailsList() != null)
                {
                    try
                    {
                        binding.tvAlertList.visibility = View.GONE
                        recyclerList.visibility = View.GONE
                        var dlList: ArrayList<DLDocument> = databaseHelper.getDLDetailsList()
                        recyclerList.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
                        val adapter = DlExpiryAdapterAlert(this, dlList)
                        recyclerList.adapter = adapter

                        var dldetsils : ArrayList<DLDocument> = databaseHelper.getDLDetailsList()
                        if(dldetsils[0].dldetails != null)
                        {
                            binding.virtualDlView.visibility = View.VISIBLE
                            binding.rcNumber.text = dldetsils[0].dldetails?.dlobj?.dlLicno
                        }
                    }
                    catch (error: Exception)
                    {
                        error.printStackTrace()
                    }
                }
                else
                {
                    binding.tvAlertList.visibility = View.GONE
                    binding.virtualDlView.visibility = View.GONE
                }


            }
            else if (it.statusCode.equals("VTLD099", ignoreCase = true))
            {
                pDialog.dismiss()
                pop_up_msg(this,it.statusDesc)
            }
            else if(!DashUtils.is_Null(it.statusDesc))
            {
                pDialog.dismiss()
                pop_up_msg(this,it.statusDesc)
            }
            else
            {
                pDialog.dismiss()

            }
        }


        mRcViewModel.getMyDLdeletAlertResponseError.observe(this) {


            pDialog.dismiss()

            pop_up_msg(this,session.getPrefsData(LanguageConstants.unable_dlt_dl,
                "Unable to delete the virtual DL, Please try after some time"))
                }


        //Download the doc -->
        binding.downloadDl.setOnClickListener(View.OnClickListener {

            binding.downloadDl.visibility = View.GONE
            popDobForDL(this,binding.rcNumber.text.toString().trim())
        })

        mDlViewModel.dlServiceMYDL12_Livedata.observe(this, Observer
        {

            try
            {
                binding.progressBar.visibility = View.GONE

                if (it.dldetobj[0].errorcd == 0)
                {
                     binding.downloadDl.visibility = View.GONE
                     binding.deletIcon.visibility = View.VISIBLE
                     binding.viewdetails.visibility = View.VISIBLE
                     binding.innerParent.alpha = 1f
                     val long = databaseHelper.saveDLDetailsForVirtualDoc(it.dldetobj[0].dlobj.dlLicno.trim(), it.dldetobj[0])
                }
                else
                {
                    if (it.dldetobj[0].errorcd == -2)
                    {
                        binding.downloadDl.visibility = View.VISIBLE

                    }
                    else
                    {
                        binding.downloadDl.visibility = View.VISIBLE

                    }

                }

            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                binding.downloadDl.visibility = View.VISIBLE

                e.printStackTrace()
            }
        })



        mDlViewModel.dlServiceMYDL12_LivedataError.observe(this, androidx.lifecycle.Observer {
            binding.progressBar.visibility = View.GONE
            binding.downloadDl.visibility = View.VISIBLE

        })


        viewModel.getSendOTPRes.observe(this, Observer {
            try
            {
                pDialog.dismiss()
                if (it.statusCode.equals("AL001", ignoreCase = true))
                {
                    var sessionManager = UserSessionManager(this)
                    diloge = RContants.validateOtpRc(this,
                        this,
                        sessionManager.getMobileNo(),
                        viewModel,
                        it.recordId.toString(),dlobj.dlobj.dlLicno.toString().trim(),"DL",
                        dlobj.bioObj.bioDob.toString(),pDialog
                    )
                }
                else if(!DashUtils.is_Null(it.statusDesc))
                {
                    pop_up_msg(this, it.statusDesc)
                }
            }
            catch (error: Exception)
            {
                pDialog.dismiss()
            }

        })

        viewModel.getOTPSendResERROE.observe(this, Observer {

      //      Log.e("Test",it)
            pDialog.dismiss()
            pop_up_msg(this,session.getPrefsData(LanguageConstants.unable_to_add_dl,
                "Unable to create the virtual DL, Please try after some time"))
        })


        viewModel.otpDocverifyResult.observe(this, Observer {
            try
            {

                if(it.statusCode.equals("AL001"))
                {
                    if(diloge!=null)
                    {
                        diloge!!.dismiss()
                        pDialog.dismiss()
                    }

                    if (DashUtils.is_Null(it.param))
                    {
                        confirmation(
                            mContext,
                            session.getPrefsData(LanguageConstants.dl_created,
                            "Virtual DL successfully created."),
                            it.citizenDocInfo?.docNumber.toString(),
                            it.citizenDocInfo?.docId.toString(),
                            dlobj
                        )


                    }
                    else
                    {
                        if (pDialog.isShowing)
                        {
                            pDialog.dismiss()
                        }

                        if (!DashUtils.is_Null(it.param))
                        {
                            if(diloge!=null) {
                                diloge!!.dismiss()
                            }

                            pop_up_msg(this, it.param)
                        }
                        else
                        {
                            if(diloge!=null) {
                                diloge!!.dismiss()
                            }

                            pop_up_msg(mContext,session.getPrefsData(LanguageConstants.unable_to_add_dl,
                                "Unable to add Virtual DL, Try after some time"))
                        }
                    }

                }
                else
                {
                    pDialog.dismiss()
                    Toast.makeText(this,it.statusDesc,Toast.LENGTH_LONG).show()
                }

            }
            catch (error: Exception)
            {
                if (pDialog.isShowing)
                {
                    pDialog.dismiss()
                }
                if(diloge!=null) {
                    diloge!!.dismiss()
                }

                pop_up_msg(mContext,session.getPrefsData(LanguageConstants.unable_to_add_dl,
                    "Unable to add Virtual DL, Try after some time"))

            }
        })
        viewModel.errDocMessResult.observe(this, Observer {

            Log.e("Test",it.toString())
            pDialog.dismiss()
            if(diloge!=null) {
                diloge!!.dismiss()
            }
            pop_up_msg(mContext,session.getPrefsData(LanguageConstants.unable_to_add_dl,
                "Unable to add Virtual DL, Try after some time"))
        })

        viewModel.resendotpResponse.observe(this) {

            pDialog.dismiss()
            try
            {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {

                    Toast.makeText(this,
                        session.getPrefsData(LanguageConstants.LABEL_LOG_RESEND_OTP,
                            "We have resent the OTP Verification to your mobile number"),
                    Toast.LENGTH_LONG).show()
                }
                else if (!DashUtils.is_Null(it.statusDesc))
                {
                    Toast.makeText(this,it.statusDesc,Toast.LENGTH_LONG).show()

                } else {
                    pDialog.dismiss()
                    pop_up_msg(
                        this,
                        session.getPrefsData(LanguageConstants.LABEL_LOG_INVALID_OTP,
                            "The OTP you entered is invalid, Please enter the correct OTP"))

                }


            } catch (error: Exception) {
                pDialog.dismiss()
                pop_up_msg(
                    this,
                    session.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_RESEND_OTP,
                        "Unable to resend the OTP, Please try after sometime.")
                )
            }

        }


        viewModel.resendotpError.observe(this) {
            pDialog.dismiss()
            pop_up_msg(
                this,
                session.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_RESEND_OTP,
                    "Unable to resend the OTP, Please try after sometime.")
            )

        }


    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView

        parivahan.text = session.getPrefsData( LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        ok_button.text = session.getPrefsData( LanguageConstants.BTN_OK,"OK")

        txt_dialog.text = message
        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }

    private fun updateDateInView() {
        val myFormat = "dd-MM-yyyy"
        val sdf = SimpleDateFormat(myFormat, Locale.US)
        val dateOfBirth =
            DateFormat.format("dd", cal.getTime()) as String + "-" + DateFormat.format(
                "MM",
                cal.getTime()
            ) as String + "-" + DateFormat.format("yyyy", cal.getTime()) as String
        //   Log.e("date_diloge_calling...", "calling-------$dateOfBirth")
        // formated_date = DateFormat.format("dd", myCalendar.getTime()) as String + "/" + DateFormat.format("MM", myCalendar.getTime()) as String + "/" + DateFormat.format("yyyy", myCalendar.getTime()) as String
        val day = DateFormat.format("dd", cal.getTime()) as String
        val month = DateFormat.format("MM", cal.getTime()) as String
        val year = DateFormat.format("yyyy", cal.getTime()) as String

        try
        {
            dobDateMain.setText(day)
            dobMonthMain.setText(month)
            dobYearMain.setText(year)

        }
        catch (erro: Exception)
        {

        }
    }

    fun confirmation(
        context: Context?,
        message: String?,
        docnumber: String?,
        doc_id: String?,
        dlobj: DldetobjX
    ) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )


        ok_button.setOnClickListener {
            d.dismiss()

            try {
                binding.etSearchDl.setText("")
                binding.dateTextview.setText("")
                binding.dateTextview.setHint("DD - MM - YYYY")

                databaseHelper.saveDLDetails(
                    dlobj.dlobj.dlLicno,
                    dlobj,
                    doc_id,
                    dlobj.bioObj.bioDob.toString()
                )


                showingVirtualDl()
            } catch (error: Exception) {
                Log.d("new_design", error.message.toString())
            }
        }
        d.show()
    }

    private fun allowOnlyoneHypen(str: String): Boolean {
        var nDashes = 0
        for (i in 0 until str.length) {
            if (str.get(i) == '-') nDashes++
        }
        return nDashes <= 4
    }

    fun getOccuringChar(str: String, editText: EditText, mView: View): Boolean {
        val count = IntArray(256)
        val len = str.length
        for (i in 0 until len) count[str[i].toInt()]++
        val ch = CharArray(str.length)
        for (i in 0 until len) {
            ch[i] = str[i]
            var find = 0
            for (j in 0..i) {

                if (str[i] == ch[j]) find++
            }
            if (find > 12) {
                editText.requestFocus()
                pop_up_msg(
                    mContext,session.getPrefsData(LanguageConstants.DL_VALID_MSG,
                        "Please enter minimum 10 & maximum 18 characters.Only hyphen(-), forward slash(/) & space is allowed"
                    ))
                return true
            }
        }
        return false
    }


    fun showingVirtualDl()
    {
        if (databaseHelper.getDLDetailsList() != null)
        {
            try
            {
                binding.tvAlertList.visibility = View.GONE
                recyclerList.visibility = View.GONE
                var dlList: ArrayList<DLDocument> = databaseHelper.getDLDetailsList()
                recyclerList.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
                val adapter = DlExpiryAdapterAlert(this, dlList)
                recyclerList.adapter = adapter

                var dldetsils : ArrayList<DLDocument> = databaseHelper.getDLDetailsList()
                if(dldetsils[0].dldetails != null)
                {
                    binding.virtualDlView.visibility = View.VISIBLE
                    binding.rcNumber.text = dldetsils[0].dldetails?.dlobj?.dlLicno
                }
            }
            catch (error: Exception)
            {
                error.printStackTrace()
            }
        }
        else
        {
            binding.tvAlertList.visibility = View.GONE
            binding.virtualDlView.visibility = View.GONE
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

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )

        pop_up_proceed.text = session.getPrefsData(
            LanguageConstants.BUTTON_PROCEED,
            "Proceed"
        )
        pop_up_cancel.text = session.getPrefsData(
            LanguageConstants.BUTTON_CANCEL,
            "Cancel"
        )

        pop_up_cancel.setOnClickListener {
            d.dismiss()
        }

        pop_up_proceed.setOnClickListener {

            d.dismiss()
            if (!binding.rcNumber.text.toString().isNullOrEmpty())
            {
                try
                {
                    pDialog.show()
                    val str: String = binding.rcNumber.text.toString().trim()
                    Log.e("Catch - ",str)
                    var doc_id = databaseHelper.getDocIdByDL(str)

                    if(doc_id.equals("0"))
                    {
                        doc_id = databaseHelper.getDocIdByDL(binding.rcNumber.text.toString().replace("\\s".toRegex(),""))
                    }
                    if (!doc_id.isNullOrEmpty())
                    {
                        mRcViewModel.deletMYDLAlert(doc_id,this)
                    }
                }
                catch (e: Exception)
                {
                    pDialog.dismiss()
                    e.printStackTrace()
                }
            }



        }
        d.show()
    }




    fun popDobForDL(context: Context?, dl_number: String) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.mvvm_dl_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.window!!.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        val verify_card = d.findViewById(R.id.verify_card) as CardView
        val cancel = d.findViewById(R.id.cancel) as CardView
        val dobYear = d.findViewById(R.id.applicant_year) as EditText
        val dobMonth = d.findViewById(R.id.applicant_month) as EditText
        val dobDate = d.findViewById(R.id.applicant_date) as EditText
        val dob_cal = d.findViewById(R.id.dob_cal) as ImageView
        var cal = Calendar.getInstance()

        val head = d.findViewById(R.id.head) as TextView
        val verify_text_view = d.findViewById(R.id.verify_text_view) as TextView
        val cancle_txt = d.findViewById(R.id.cancle_txt) as TextView

        head.text = session.getPrefsData(LanguageConstants.verify_your_dl,"Verify your DL")
        verify_text_view.text = session.getPrefsData(LanguageConstants.VAHAN_BTN_VERIFY,"Verify")
        cancle_txt.text = session.getPrefsData(LanguageConstants.BUTTON_CANCEL,"Cancel")

        val dob_title = d.findViewById(R.id.dob_badge) as TextView
        dob_title.text = session.getPrefsData(LanguageConstants.EDIT_DL_SERV_DOB,"Please Enter Date of Birth")

        val dateSetListenerDialog = object : DatePickerDialog.OnDateSetListener {
            override fun onDateSet(
                    view: DatePicker, year: Int, monthOfYear: Int,
                    dayOfMonth: Int
            ) {
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format("dd", cal.getTime()) as String
                val month = DateFormat.format("MM", cal.getTime()) as String
                val year = DateFormat.format("yyyy", cal.getTime()) as String

                try
                {
                    dobDate.setText(day)
                    dobMonth.setText(month)
                    dobYear.setText(year)
                    dobDate.clearFocus()
                    dobMonth.clearFocus()
                    dobYear.clearFocus()

                } catch (erro: Exception)
                {

                }

            }
        }

        dob_cal.setOnClickListener(object : View.OnClickListener {
            override fun onClick(view: View) {
                val mDatePicker = DatePickerDialog(
                        context,
                        dateSetListenerDialog,
                        cal.get(Calendar.YEAR),
                        cal.get(Calendar.MONTH),
                        cal.get(Calendar.DAY_OF_MONTH)
                )
                mDatePicker.datePicker.maxDate = System.currentTimeMillis()
                mDatePicker.show()
            }
        })

        dobDate.setOnEditorActionListener(TextView.OnEditorActionListener { v, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH ||
                    actionId == EditorInfo.IME_ACTION_DONE || event != null &&
                    event.action == KeyEvent.ACTION_DOWN &&
                    event.keyCode == KeyEvent.KEYCODE_ENTER
            ) {
                true
            } else false
        })

        dobDate.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (s.length >= 2) {
                    dobMonth.isFocusableInTouchMode = true
                }
            }

            override fun afterTextChanged(s: Editable) {
            }
        })

        dobDate.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
                dobDate.requestFocus()
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (start == 1 && before == 0) {
                    dobMonth.requestFocus()
                }
                if (s.toString().trim { it <= ' ' }.length == 2) {
                    val value = s.toString().trim { it <= ' ' }.toInt()
                    if (value == 0 || value > 31) {
                        dobDate.setText("")
                    }
                }
            }

            override fun afterTextChanged(s: Editable) {}
        })


        dobMonth.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (s.length >= 2) {
                    dobYear.isFocusableInTouchMode = true
                }
            }

            override fun afterTextChanged(s: Editable) {}
        })

        dobMonth.setOnKeyListener { v, keyCode, event -> //You can identify which key pressed buy checking keyCode value with KeyEvent.KEYCODE_
            if (keyCode == KeyEvent.KEYCODE_DEL) {
                if (dobMonth.text.length == 0) //this is for backspace
                    dobDate.requestFocus()
            }
            false
        }
        dobMonth.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
                dobMonth.requestFocus()
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (start == 1 && before == 0) {
                    dobYear.requestFocus()
                }
                if (s.toString().trim { it <= ' ' }.length == 2) {
                    val value = s.toString().trim { it <= ' ' }.toInt()
                    if (value == 0 || value > 12) {
                        dobMonth.setText("")
                    }
                }
            }

            override fun afterTextChanged(s: Editable) {}
        })

        cancel.setOnClickListener {
            binding.downloadDl.visibility = View.VISIBLE
            d.dismiss()
            // finish()
        }
        verify_card.setOnClickListener {

            if (!(!dobYear.text.toString().trim { it <= ' ' }.isNotEmpty() || !dobMonth.text.toString().trim { it <= ' ' }.isNotEmpty() || !dobDate.text.toString().trim { it <= ' ' }.isNotEmpty()))
            {
                var date_value = dobYear.text.toString().trim { it <= ' ' } + "-" + dobMonth.text.toString().trim { it <= ' ' } + "-" + dobDate.text.toString().trim { it <= ' ' }
                d.dismiss()
                //   pDialog.show()
                binding.downloadDl.visibility = View.GONE
                binding.progressBar.visibility = View.VISIBLE
                mDlViewModel.getDlDetailsServiceV12(dl_number, date_value,this)

            }
            else
            {
                Toast.makeText(this,
                    session.getPrefsData(LanguageConstants.EDIT_DL_SERV_DOB,
                    "Please enter the valid dob"), Toast.LENGTH_SHORT).show()
            }

        }
        d.show()
    }




}