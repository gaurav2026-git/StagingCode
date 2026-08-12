package com.nic.mparivahan.Dl

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.text.format.DateFormat
import android.util.Base64
import android.util.Log
import android.view.Gravity
import android.view.KeyEvent
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageChange.Companion.dl_dashboard_new
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dl.DlInterface.DlService
import com.nic.mparivahan.Dl.DlInterface.RecentSearchInterface
import com.nic.mparivahan.Dl.DlUtils.DlUtilFields
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.Dl.Repository.DlRepository
import com.nic.mparivahan.Dl.ViewModel.DlViewModel
import com.nic.mparivahan.Dl.ViewModel.DlViewModelFactory
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.RecentSearch
import com.nic.mparivahan.RC.RCDashBoard
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.ViewModel.RcViewModel
import com.nic.mparivahan.RC.ViewModel.RcViewModelFactory
import com.nic.mparivahan.RC.ViewRcChallanActivity
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityDlDashboardNewBinding
import java.text.SimpleDateFormat
import java.util.*

class DLDashboardNew : AppCompatActivity(), RecentSearchInterface {

    lateinit var mDlViewModel: DlViewModel
    lateinit var mDlService : DlService
    lateinit var pDialog: ProgressDialog
    lateinit var mContext: Context
    lateinit var etSearchDL: EditText
    lateinit var llSearchDL: LinearLayout
    lateinit var llCreateDl: LinearLayout
    lateinit var txtDlHolderName: TextView
    lateinit var txtLicAuthCode: TextView
    lateinit var txtVehicleClass: TextView
    lateinit var txtLicValidityCode: TextView
    lateinit var txtLicAuthority: TextView
    lateinit var txtIssueDate: TextView
    lateinit var txt_dl_number: TextView
    lateinit var dl_layout: LinearLayout
    lateinit var owner_image: ImageView

    //lateinit var et_date_dl: TextView
    lateinit var date_img: ImageView
    lateinit var dobDateMain: EditText
    lateinit var dobMonthMain: EditText
    lateinit var dobYearMain: EditText
    lateinit var dateValeMain: String

    lateinit var dlRecentSearch: LinearLayout
    lateinit var clrText: TextView
    lateinit var recDlRecycler: RecyclerView
    lateinit var recentSearchList: ArrayList<RecentSearch>
    lateinit var databaseHelper: DatabaseHelper
    lateinit var ll_create_dl: LinearLayout
    lateinit var viewChallanLl: LinearLayout
    var cal = Calendar.getInstance()
    lateinit var userSessionManager: UserSessionManager
    lateinit var dl_number: String
    lateinit var d_number: String
    lateinit var dlobjx: DldetobjX
    lateinit var redirect_Rcdashboard: LinearLayout

    lateinit var dlNumber: TextView
    lateinit var dlOwnerName: TextView
    lateinit var dlOwnerAddress: TextView
    lateinit var dlIssuesDate: TextView
    lateinit var dlValidUpTo: TextView
    lateinit var llDashboardDl: LinearLayout
    lateinit var mDldetobj: DldetobjX
    lateinit var virtualDl: LinearLayout
    lateinit var nexgenarrow: LinearLayout


/*    new fields generated for design change at 01 feb 2022 */

    lateinit var ntValidUpTodate: TextView
    lateinit var trValidUpto: TextView
    lateinit var dlNo: TextView
    lateinit var owner_name: TextView
    lateinit var issue_date: TextView
    lateinit var address: TextView
    lateinit var dlHolder: LinearLayout
    lateinit var redirect_DashBoard: LinearLayout
    lateinit var createDl: TextView
    lateinit var option_menu: ImageView
    lateinit var dl_data: DldetobjX
    lateinit var mRcViewModel: RcViewModel
    lateinit var mRcService : RcService

    private lateinit var binding: ActivityDlDashboardNewBinding
    lateinit var session: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        binding = ActivityDlDashboardNewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        dl_dashboard_new(this,binding)
        mContext = this@DLDashboardNew

        mRcService = RcService.getInstance(this@DLDashboardNew)
        mDlService = DlService.getInstance(this@DLDashboardNew)

        userSessionManager = UserSessionManager(this)
        databaseHelper = DatabaseHelper.getInstance(mContext)
        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(session.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)



        mDlViewModel = ViewModelProvider(
            this, DlViewModelFactory(DlRepository(mDlService))
        ).get(DlViewModel::class.java)

        mRcViewModel = ViewModelProvider(
            this,
            RcViewModelFactory(RcRepository(mRcService))
        ).get(RcViewModel::class.java)

        getID()

/* Commented for design change at 01 feb 2022 */

/*
        try {

            if (databaseHelper.getRecentSearch("DL") != null) {
                dlRecentSearch.visibility = View.GONE
                dl_layout.visibility = View.GONE

                recentSearchList = databaseHelper.getRecentSearch("DL")

                if (recentSearchList != null) {
                    recDlRecycler.layoutManager = LinearLayoutManager(this)
                    val adapter = RecentDlAdapter(recentSearchList, this)
                    recDlRecycler.adapter = adapter
                }
            } else {
                dlRecentSearch.visibility = View.GONE
            }

        } catch (e: ParseException) {
            // TODO Auto-generated catch block
            e.printStackTrace()
        }
*/



        //dl details observer -- >
        mDlViewModel.dlService_Livedata.observe(this, Observer
        {
            pDialog.dismiss()
          //  Log.e("dl_resp", it.toString())

            try {
                if (it.dldetobj[0].errorcd == 0)
                {
                    etSearchDL.setText("")
                    dobDateMain.setText("")
                    dobMonthMain.setText("")
                    dobYearMain.setText("")

                    dlobjx = it.dldetobj[0]

                    dl_layout.visibility = View.VISIBLE
                    txt_dl_number.text = dlobjx.dlobj.dlLicno

                    dl_number = dlobjx.dlobj.dlLicno.toString()

                    if (it.dldetobj[0].bioImgObj?.biPhoto.isNullOrEmpty())
                    {
                        owner_image.setImageResource(R.drawable.ic_no_pic)
                    }
                    else
                    {
                        owner_image.setImageBitmap(decodeBase64Bitmap(it.dldetobj[0].bioImgObj?.biPhoto))

                    }

                    if (it.toString().contains("bioFullName"))
                    {
                        if (it.dldetobj[0].bioObj.bioFullName != null)
                        {
                            txtDlHolderName.text =
                                DlUtilFields.getMasking(it.dldetobj[0].bioObj.bioFullName.toString())
                        }
                        else
                        {
                            txtDlHolderName.text = "NA"
                        }
                    } else {
                        txtDlHolderName.text = "NA"
                    }

                    if (it.toString().contains("dlRtoCode")) {
                        if (it.dldetobj[0].dlobj.dlRtoCode != null) {
                            txtLicAuthCode.setText(it.dldetobj[0].dlobj.dlRtoCode)
                        } else {
                            txtLicAuthCode.text = "NA"
                        }
                    } else {
                        txtLicAuthCode.text = "NA"
                    }

                    if (it.toString().contains("dlIssuedt")) {
                        if (it.dldetobj[0].dlobj.dlIssuedt != null) {
                            txtIssueDate.text =
                                sutils.dateformatSarthi(it.dldetobj[0].dlobj.dlIssuedt)
                        } else {
                            txtIssueDate.text = "NA"
                        }
                    } else {
                        txtIssueDate.text = "NA"
                    }

                    if (it.toString().contains("dlNtValdtoDt")) {
                        if (it.dldetobj[0].dlobj.dlNtValdtoDt != null) {
                            txtLicValidityCode.text =
                                sutils.dateformatSarthi(it.dldetobj[0].dlobj.dlNtValdtoDt.toString())
                        } else {
                            txtLicValidityCode.text = "NA"
                        }
                    } else {
                        txtLicValidityCode.text = "NA"
                    }

                    if (it.toString().contains("omRtoShortname")) {
                        if (it.dldetobj[0].dlobj.omRtoShortname.isNullOrEmpty() && !it.dldetobj[0].dlobj.omRtoFullname.isNullOrEmpty()) {
                            txtLicAuthority.text = it.dldetobj[0].dlobj.omRtoFullname
                        } else {
                            txtLicAuthority.text = it.dldetobj[0].dlobj.omRtoShortname
                        }
                    } else {
                        txtLicAuthority.text = it.dldetobj[0].dlobj.olaName
                    }


                    if (databaseHelper.checkRecentSearchAvailableDetails(it.dldetobj[0].bioObj.bioDlno) == 0) {
                        if (it.dldetobj[0].bioImgObj?.biPhoto != null) {
                            databaseHelper.saveRecentSearch(
                                it.dldetobj[0].bioObj.bioDlno,
                                it.dldetobj[0].bioObj.bioFullName,
                                "DL",
                                SimpleDateFormat("yyyyMMddHHmmss").format(Date()),
                                it.dldetobj[0].bioImgObj?.biPhoto
                            )
                        } else {
                            databaseHelper.saveRecentSearch(
                                it.dldetobj[0].bioObj.bioDlno,
                                it.dldetobj[0].bioObj.bioFullName,
                                "DL",
                                SimpleDateFormat("yyyyMMddHHmmss").format(
                                    Date()
                                ),
                                ""
                            )
                        }
                    } else {
                        databaseHelper.recentSearchNumber(
                            it.dldetobj[0].bioObj.bioDlno,
                            SimpleDateFormat("yyyyMMddHHmmss").format(
                                Date()
                            ),
                            it.dldetobj[0].bioObj.bioFullName
                        )


                    }
                } else {
                    //  pop_up_msg(mContext, it.statusDesc)
                    dl_layout.visibility = View.GONE
                    pop_up_msg(mContext, session.getPrefsData(LanguageConstants.NO_DETAILS,
                        "No Details are available."))

                }
            } catch (error: Exception) {
                error.printStackTrace()
              //  Log.e("error1", it.toString())
                dl_layout.visibility = View.GONE
                pop_up_msg(mContext, session.getPrefsData(LanguageConstants.NO_DETAILS,
                    "No Details are available."))


            }
        })

        mDlViewModel.dlService_LivedataError.observe(this, Observer
        {
       //     Log.e("error", it.toString())
            pDialog.dismiss()
            dl_layout.visibility = View.GONE
            pop_up_msg(mContext, session.getPrefsData(LanguageConstants.NO_DETAILS,
                "No Details are available."))
        })


        //add virtual doc observer -- >
        mDlViewModel.getCreatVirtualsDLReponse.observe(this, Observer
        {
            pDialog.dismiss()

            if (it.statusCode.equals("VTLD005", true)) {
                pop_up_msg(mContext, it.statusDesc.toString())
            } else if ((it.statusCode.equals("VTLD014", true))) {
                // need to be remove --
                pop_up_msg(mContext, it.statusDesc.toString())
                //  confirmation(mContext, "Virtual DL Successfully Created!", dlobjx,it.citizenDocInfo.docId.toString())
            }
            else if (it.statusCode.equals("VTLD001", true))
            {
              //  Log.e("doc_id-->", it.citizenDocInfo.docId.toString())
                var docNumber: String = it.citizenDocInfo.docNumber.trim()

                confirmation(
                    mContext,
                    session.getPrefsData(LanguageConstants.dl_created,
                        "Virtual DL Successfully Created!"),
                    docNumber,
                    dlobjx,
                    it.citizenDocInfo.docId.toString()
                )
            } else {
                pop_up_msg(
                    mContext,
                    session.getPrefsData(LanguageConstants.unable_to_add_dl,
                        "Unable to create the Virtual DL, Please try after some time"))
            }
        })

        mDlViewModel.virtualDLError.observe(this, Observer
        {
            pDialog.dismiss()
            pop_up_msg(
                mContext,
                session.getPrefsData(LanguageConstants.unable_to_add_dl,
                    "Unable to create the Virtual DL, Please try after some time"))
        })


        mDlViewModel.dlServiceMYDL3_Livedata.observe(this, {
            try {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                try {
                    databaseHelper.saveDLDetailsForVirtualDoc(
                        it.dldetobj[0].dlobj.dlLicno.trim(),
                        it.dldetobj[0]
                    )
                    shareDiloge(this,
                        session.getPrefsData(LanguageConstants.dl_created,
                            "Virtual DL Successfully Created!"))
                } catch (error: Exception) {
                    error.printStackTrace()
                    shareDiloge(
                        this, session.getPrefsData(LanguageConstants.unable_update_dl,
                        "Unable to update the Virtual DL, Please try after some time.")
                    )

                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }

            }
        })

        mDlViewModel.dlServiceMYDL3_LivedataError.observe(this, {

            try {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                shareDiloge(this,
                    session.getPrefsData(LanguageConstants.unable_update_dl,
                        "Unable to update the Virtual DL, Please try after some time.")
                )
            } catch (e: Exception) {
                e.printStackTrace()
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
            }
        })

        mRcViewModel.getMyDLdeletResponse.observe(this, {
            try {
                pDialog.dismiss()
                when {
                    it.statusCode.equals("VTLD001", ignoreCase = true) -> {
                        try {

                            databaseHelper.deleteCreateDLDetailsTable()
                            shareDiloge(this,
                                session.getPrefsData(LanguageConstants.virtualdl_dltd,
                                    "Virtual DL Successfully deleted!"))

                            setDlDetails()

                        } catch (error: Exception) {
                            error.printStackTrace()
                            shareDiloge(
                                this, session.getPrefsData(LanguageConstants.unable_dlt_dl,
                                "Unable to delete the Virtual DL, Please try after some time."
                            ))
                        }

                    }

                    it.statusCode.equals("VTLD007", ignoreCase = true) -> {
                        shareDiloge(
                            this, session.getPrefsData(LanguageConstants.unable_dlt_dl,
                                "Unable to delete the Virtual DL, Please try after some time."
                            ))
                    }
                    else -> {
                        shareDiloge(
                            this, session.getPrefsData(LanguageConstants.unable_dlt_dl,
                                "Unable to delete the Virtual DL, Please try after some time."
                            ))
                    }
                }
            } catch (error: Exception) {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                error.printStackTrace()
                shareDiloge(this, "Unable to delete the Virtual DL, Please try after some time.")
            }
        })

        mDlViewModel.dlServiceMYDL_Livedata.observe(this, Observer
        {
            try {
                pDialog.dismiss()

                try
                {

                    owner_name.text = it.dldetobj[0].bioObj.bioFullName
                    address.text = it.dldetobj[0].bioObj.bioPermAdd1 + " " + it.dldetobj[0].bioObj.bioPermAdd2
                    issue_date.text = session.getPrefsData(LanguageConstants.issue_date,"Issue Date")+" - " + sutils.dateformatSarthi(it.dldetobj[0].dlobj.dlIssuedt)
                    ntValidUpTodate.text = session.getPrefsData(LanguageConstants.LABEL_DL_SERV_VALID_UPTO,"Valid Upto")+" - " + sutils.dateformatSarthi(it.dldetobj[0].dlobj.dlNtValdtoDt)
                    val long  =  databaseHelper.saveDLDetailsForVirtualDoc(it.dldetobj[0].dlobj.dlLicno.trim(), it.dldetobj[0])
                }
                catch (error: Exception)
                {
                    error.printStackTrace()
                }
            } catch (e: Exception)
            {
                e.printStackTrace()

            }
        })


        mDlViewModel.dlServiceMYDL_LivedataError.observe(this, Observer
        {

            try {
                pDialog.dismiss()

            //    Log.e("Track", "111")
                //  Log.e("Track", it.dldetobj[0].toString())
            } catch (e: Exception) {
                e.printStackTrace()

            }
        })


    }

    private fun getID() {

        txtDlHolderName = findViewById(R.id.txt_dl_holder_name)
        txtLicAuthCode = findViewById(R.id.txt_lic_auth)
        txtVehicleClass = findViewById(R.id.txt_vehicle_class)
        txtLicValidityCode = findViewById(R.id.txt_lic_validity)
        txtLicAuthority = findViewById(R.id.txt_lic_authority)
        llCreateDl = findViewById(R.id.ll_create_dl)
        etSearchDL = findViewById(R.id.et_search_dl)
        llSearchDL = findViewById(R.id.ll_search_dl)
        txt_dl_number = findViewById(R.id.txt_dl_number)
        txtIssueDate = findViewById(R.id.txt_issue_date)
        owner_image = findViewById(R.id.owner_image)
        //et_date_dl = findViewById(R.id.et_date_dl)
        date_img = findViewById(R.id.date_img)
        dl_layout = findViewById(R.id.dl_layout)
        dl_layout.visibility = View.GONE
        dobDateMain = findViewById(R.id.dobDateMain)
        dobMonthMain = findViewById(R.id.dobMonthMain)
        dobYearMain = findViewById(R.id.dobYearMain)
        dlRecentSearch = findViewById(R.id.dl_rec_search)
        clrText = findViewById(R.id.txt_clear_dl)
        recDlRecycler = findViewById(R.id.rec_dl_recycler)
        ll_create_dl = findViewById(R.id.ll_create_dl)
        viewChallanLl = findViewById(R.id.viewChallanLl)
        nexgenarrow = findViewById(R.id.nexgenarrow)
        redirect_DashBoard = findViewById(R.id.redirect_DashBoard)



        nexgenarrow.setOnClickListener(View.OnClickListener {

            finish()
        })

        redirect_DashBoard.setOnClickListener(View.OnClickListener {

            finish()
        })


        redirect_Rcdashboard = findViewById(R.id.redirect_Rcdashboard)

        redirect_Rcdashboard.setOnClickListener(View.OnClickListener {

            var intent = Intent(this, RCDashBoard::class.java)
            startActivity(intent)
            finish()
        })
        //for crating the virtual DL-->
        ll_create_dl.setOnClickListener(View.OnClickListener {

            pop_up_dob_for_verifyDL(this, "DL Verification", dl_number, 0)
        })

        //for creating view challan
        viewChallanLl.setOnClickListener {
            pop_up_dob_for_verifyDL(this, "Challan DL Verification", dl_number, 1)
        }


/*
        virtualDl.setOnClickListener(View.OnClickListener {
            var intent = Intent(this, DLVirtualRcScreen::class.java)
            startActivity(intent)
        })
*/

        dobDateMain.setOnEditorActionListener(TextView.OnEditorActionListener { v, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH || actionId == EditorInfo.IME_ACTION_DONE || event != null && event.action == KeyEvent.ACTION_DOWN && event.keyCode == KeyEvent.KEYCODE_ENTER) {


                //     Log.e("EditorInfo ", "toString()");
                true
                // the user is done typing.

                // consume.
            } else false
            // pass on to other listeners.
        })


        clrText.setOnClickListener(View.OnClickListener
        {

            pop_up_dlt(mContext)

        })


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

                        //    Toast.makeText(this, "Invalid Day", Toast.LENGTH_LONG).show()

                    }
                }
            }

            override fun afterTextChanged(s: Editable) {}
        })



        dobMonthMain.setOnKeyListener { v, keyCode, event -> //You can identify which key pressed buy checking keyCode value with KeyEvent.KEYCODE_
            if (keyCode == KeyEvent.KEYCODE_DEL) {
                if (dobMonthMain.text.length == 0) //this is for backspace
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
//                        Toast.makeText(this@Search_dl_dob_Activity,
//                                CommonMethods.getPrefsData(this@Search_dl_dob_Activity, Constants.EMERGENCY_ERROR_MONTH,
//                                        getString(R.string.error_month)), Toast.LENGTH_SHORT).show()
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
//                        Toast.makeText(this@Search_dl_dob_Activity,
//                                CommonMethods.getPrefsData(this@Search_dl_dob_Activity, Constants.EMERGENCY_ERROR_YEAR,
//                                        getString(R.string.error_year)), Toast.LENGTH_SHORT).show()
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

        date_img!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(view: View) {
                DatePickerDialog(
                    this@DLDashboardNew,
                    dateSetListener,
                    // set DatePickerDialog to point to today's date when it loads up
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
                ).show()
            }

        })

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
                } else if (etSearchDL.text.toString().length >= 10) {
                    if (allowOnlyoneHypen(etSearchDL.text.toString().trim { it <= ' ' })) {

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

                            if (dobYearMain.text.toString()
                                    .trim { it <= ' ' }.isNotEmpty() && dobMonthMain.text.toString()
                                    .trim { it <= ' ' }.isNotEmpty() && dobDateMain.text.toString()
                                    .trim { it <= ' ' }.isNotEmpty()
                            ) {
                                dateValeMain = dobYearMain.text.toString()
                                    .trim { it <= ' ' } + "-" + dobMonthMain.text.toString()
                                    .trim { it <= ' ' } + "-" + dobDateMain.text.toString()
                                    .trim { it <= ' ' }

                                pDialog.show()
                                mDlViewModel.getDlDetailsServiceV1(
                                    etSearchDL.text.toString(), dateValeMain.toString(),this
                                )
                            }
                        }
                    }
                }
            })


        /*    new id generated for design change at 01 feb 2022 */

        ntValidUpTodate = findViewById(R.id.ntValidUpTodate)
        trValidUpto = findViewById(R.id.trValidUpto)
        dlNo = findViewById(R.id.dlNo)
        owner_name = findViewById(R.id.owner_name)
        address = findViewById(R.id.address)
        issue_date = findViewById(R.id.issue_date)
        dlHolder = findViewById(R.id.dlHolder)
        createDl = findViewById(R.id.txt_create_dl)
        option_menu = findViewById(R.id.option_menu)


        createDl.setOnClickListener {
            finish()
        }
        
        try {
            setDlDetails()
        } catch (e: Exception) {
            e.printStackTrace()
        }

        option_menu.setOnClickListener {

            val popup = PopupMenu(this, option_menu)

            popup.inflate(R.menu.dl_menu)
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
                popup.gravity = Gravity.RIGHT
            }

            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.menu1 -> {
                        val intent =
                            Intent(this@DLDashboardNew, DLVirtualRcScreen::class.java)
                        startActivity(intent)
                    }
                    R.id.menu2 -> {

                        try
                        {
                            if (pDialog.isShowing)
                            {
                                pDialog.dismiss()
                            }
                            pDialog.show()
                            dl_data = databaseHelper.getDLDetailsList()[0].dldetails!!
                            mDlViewModel.getDlDetailsServiceV3(dl_data.dlobj.dlLicno.trim(), sutils.changedateformat1(dl_data.bioObj.bioDob.trim()
                                ),this
                            )
                        } catch (e: Exception) {
                            if (pDialog.isShowing) {
                                pDialog.dismiss()
                            }

                        }
                    }

                    R.id.menu3 -> {
                        pop_up_confirm(mContext, session.getPrefsData(LanguageConstants.sure_to_dlt,
                            "Are you sure, You want to delete ?"))
                    }
                }
                false
            }
            popup.show()

        }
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

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )

        //parivahan.text = session.getPrefsData( LanguageKey.label_log_mparivahan,"mParivahan")
        //ok_button.text = session.getPrefsData( LanguageKey.btn_ok,"OK")

        txt_dialog.text = message

        /*when (message) {
            "Please enter minimum 10 & maximum 18 digit.Only hyphen(-), forward slash(/) & space is allowed" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_min_max_eighte, "Please enter minimum 10 & maximum 18 digit.Only hyphen(-), forward slash(/) & space is allowed")
            }
            "No Details are available." -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_no_detail_avala, "No Details are available.")
            }
            "Unable to create the Virtual DL, Please try after some time!" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_unbl_crete_virt_dl, "Unable to create the Virtual DL, Please try after some time!")
            }

        }*/

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }

    fun decodeBase64Bitmap(encodedImage: String?): Bitmap? {
        try {
            val decodedString = Base64.decode(encodedImage, Base64.DEFAULT)
            return BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }
//    private fun updateDateInView() {
//      //  val myFormat = "MM/dd/yyyy" // mention the format you need
//        val myFormat = "yyyy-MM-dd" // mention the format you need
//        val sdf = SimpleDateFormat(myFormat, Locale.US)
//        et_date_dl!!.text = sdf.format(cal.getTime())
//    }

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

        try {
            dobDateMain.setText(day)
            dobMonthMain.setText(month)
            dobYearMain.setText(year)

        } catch (erro: Exception) {

        }
    }

    /* Commented for design change at 01 feb 2022 */
/*
    override fun onBackPressed() {
        try {

            if (dlRecentSearch.visibility == View.VISIBLE) {
                finish()
            } else {

                if (databaseHelper.getRecentSearch("DL") != null) {
                    recentSearchList = databaseHelper.getRecentSearch("DL")
                    dl_layout.visibility = View.GONE
                    dlRecentSearch.visibility = View.VISIBLE

                    if (recentSearchList != null) {
                        recDlRecycler.layoutManager = LinearLayoutManager(this)

                        val adapter = RecentDlAdapter(recentSearchList, this)
                        recDlRecycler.adapter = adapter
                    }
                }
            }
        } catch (e: java.lang.Exception) {
            finish()
        }
    }
*/


    fun pop_up_dlt(context: Context?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.dialog_history)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val cancel_delete = d.findViewById(R.id.cancle) as MyTextView
        val ok_button = d.findViewById(R.id.ok_dlt) as MyTextView
		
		val parivahan = d.findViewById(R.id.tv_title) as TextView
        val messge = d.findViewById(R.id.tv_msg) as TextView

        //parivahan.text = session.getPrefsData( LanguageKey.label_log_mparivahan,"mParivahan")
       // messge.text = session.getPrefsData( LanguageKey.label_dash_delt_hist,"Sure to delete search history ?")
        //ok_button.text = session.getPrefsData( LanguageKey.btn_ok,"OK")
       /// cancel_delete.text = session.getPrefsData( LanguageKey.button_cancel,"Cancel")

        cancel_delete.setOnClickListener { d.dismiss() }
        ok_button.setOnClickListener {
            d.dismiss()
            if (databaseHelper.getRecentSearch("DL") != null) {
                recentSearchList = databaseHelper.getRecentSearch("DL")
                if (recentSearchList != null || !recentSearchList.isEmpty()) {
                    for (i in recentSearchList.indices) {
                        try {
                            databaseHelper.detel_recent_rc(
                                recentSearchList[i].searchNumber,
                                "DL"
                            )
                        } catch (e: java.lang.Exception) {
                        }
                    }
                    recentSearchList.clear()
                }

                recDlRecycler.adapter = null
                dl_layout.visibility = View.GONE

            }

        }

        d.show()
    }

    override fun mRecentSearchInterface(searchNumber: String?) {
        if (searchNumber != null) {

            pop_up_dob(mContext, searchNumber)

        }
    }

    override fun OnDeletDLRecentSearch(searchNumber: String?) {

    }


    //diloge box for opening the date diloge for recent search -- >
    fun pop_up_dob(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.mvvm_dl_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val verify_card = d.findViewById(R.id.verify_card) as CardView
        val cancel = d.findViewById(R.id.cancel) as CardView

        val dobYear = d.findViewById(R.id.applicant_year) as EditText
        val dobMonth = d.findViewById(R.id.applicant_month) as EditText
        val dobDate = d.findViewById(R.id.applicant_date) as EditText

        val head = d.findViewById(R.id.head) as TextView
        val verify_text_view = d.findViewById(R.id.verify_text_view) as TextView
        val cancle_txt = d.findViewById(R.id.cancle_txt) as TextView

        head.text = session.getPrefsData(LanguageConstants.verify_your_dl,"Verify your DL")
        verify_text_view.text = session.getPrefsData(LanguageConstants.VAHAN_BTN_VERIFY,"Verify")
        cancle_txt.text = session.getPrefsData(LanguageConstants.BUTTON_CANCEL,"Cancel")

        val dob_title = d.findViewById(R.id.dob_badge) as TextView
        dob_title.text = session.getPrefsData(LanguageConstants.EDIT_DL_SERV_DOB,"Please Enter Date of Birth")

        cancel.setOnClickListener {
            d.dismiss()
        }

        verify_card.setOnClickListener {
            if (message != null) {

                pDialog = ProgressDialog(mContext)
                pDialog.setMessage(session.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))

                pDialog.setCancelable(false)
                pDialog.setCanceledOnTouchOutside(false)
                pDialog.show()


                if (dobYear.text.toString().trim { it <= ' ' }.length != 0 &&
                    dobMonth.text.toString().trim { it <= ' ' }.length != 0 &&
                    dobDate.text.toString().trim { it <= ' ' }.length != 0
                ) {
                    var date_value = dobYear.text.toString()
                        .trim { it <= ' ' } + "-" + dobMonth.text.toString()
                        .trim { it <= ' ' } + "-" + dobDate.text.toString()
                        .trim { it <= ' ' }

                    d.dismiss()
                    pDialog.show()
                    mDlViewModel.getDlDetailsServiceV1(message, date_value.toString(),this)

                } else {
                    Toast.makeText(this,
                        session.getPrefsData(LanguageConstants.please_enter_valid_dob,
                            "Please enter the valid dob"), Toast.LENGTH_SHORT).show()
                }
            }

        }
        d.show()
    }

    // POP UP diloge for virtual DL-->
    fun pop_up_dob_for_verifyDL(
        context: Context?,
        message: String?,
        dl_number: String,
        forChallan: Int
    ) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.mvvm_dl_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.window!!.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        val verify_card = d.findViewById(R.id.verify_card) as CardView
        val cancel = d.findViewById(R.id.cancel) as CardView
        val dobYear = d.findViewById(R.id.applicant_year) as EditText
        val dobMonth = d.findViewById(R.id.applicant_month) as EditText
        val dobDate = d.findViewById(R.id.applicant_date) as EditText

        val head = d.findViewById(R.id.head) as TextView
        val verify_text_view = d.findViewById(R.id.verify_text_view) as TextView
        val cancle_txt = d.findViewById(R.id.cancle_txt) as TextView

        head.text = session.getPrefsData(LanguageConstants.verify_your_dl,"Verify your DL")
        verify_text_view.text = session.getPrefsData(LanguageConstants.VAHAN_BTN_VERIFY,"Verify")
        cancle_txt.text = session.getPrefsData(LanguageConstants.BUTTON_CANCEL,"Cancel")

        val dob_title = d.findViewById(R.id.dob_badge) as TextView
        dob_title.text = session.getPrefsData(LanguageConstants.EDIT_DL_SERV_DOB,"Please Enter Date of Birth")
		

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


        val dob_cal = d.findViewById(R.id.dob_cal) as ImageView

        var calDialog = Calendar.getInstance()

        val dateSetListenerDialog = object : DatePickerDialog.OnDateSetListener {
            override fun onDateSet(
                view: DatePicker, year: Int, monthOfYear: Int,
                dayOfMonth: Int
            ) {
                calDialog.set(Calendar.YEAR, year)
                calDialog.set(Calendar.MONTH, monthOfYear)
                calDialog.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format("dd", calDialog.getTime()) as String
                val month = DateFormat.format("MM", calDialog.getTime()) as String
                val year = DateFormat.format("yyyy", calDialog.getTime()) as String

                try {
                    dobDate.setText(day)
                    dobMonth.setText(month)
                    dobYear.setText(year)

                } catch (erro: Exception) {

                }

            }
        }

        dob_cal.setOnClickListener(object : View.OnClickListener {
            override fun onClick(view: View) {
                DatePickerDialog(
                    mContext,
                    dateSetListenerDialog,
                    calDialog.get(Calendar.YEAR),
                    calDialog.get(Calendar.MONTH),
                    calDialog.get(Calendar.DAY_OF_MONTH)
                ).show()
            }

        })



        cancel.setOnClickListener { d.dismiss() }
        verify_card.setOnClickListener {

            if (message != null) {

                pDialog = ProgressDialog(mContext)
                pDialog.setMessage("Please wait...")

                pDialog.setCancelable(false)
                pDialog.setCanceledOnTouchOutside(false)

                if (!(!dobYear.text.toString()
                        .trim { it <= ' ' }.isNotEmpty() || !dobMonth.text.toString()
                        .trim { it <= ' ' }.isNotEmpty() || !dobDate.text.toString()
                        .trim { it <= ' ' }.isNotEmpty())
                ) {
                    if (forChallan == 1) {
                        d.dismiss()
                        val intent = Intent(this@DLDashboardNew, ViewRcChallanActivity::class.java)
                        intent.putExtra("rcNo", dl_number.trim())
                        intent.putExtra("type", "DL")
                        startActivity(intent)
                    } else {
                        var date_value =
                            dobYear.text.toString()
                                .trim { it <= ' ' } + "-" + dobMonth.text.toString()
                                .trim { it <= ' ' } + "-" + dobDate.text.toString()
                                .trim { it <= ' ' }


                        if (date_value == dateValeMain.trim()
                        ) {
                            d.dismiss()
                            pDialog.show()

                            var str: String = dl_number.trim()

//                            mDlViewModel.DCreateVirtualDL(
//                                userSessionManager.getID(),
//                                str,
//                                dateValeMain,this
//                            )
                        } else {
                            Toast.makeText(this,
                                session.getPrefsData(LanguageConstants.please_enter_valid_dob,
                                    "Please enter the valid dob"), Toast.LENGTH_SHORT).show()
                        }
                    }
                } else {
                    Toast.makeText(this,
                        session.getPrefsData(LanguageConstants.please_enter_valid_dob,
                            "Please enter the valid dob"), Toast.LENGTH_SHORT).show()
                }
            }
        }
        d.show()
    }

    fun confirmation(
        context: Context?,
        message: String?,
        doc_number: String?,
        dlobj: DldetobjX,
        doc_id: String?
    ) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )


        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()

            try {
                var str: String = doc_number.toString().trim()
                databaseHelper.saveDLDetails(
                    str,
                    dlobj,
                    doc_id,
                    sutils.dateformat_for_dl(dlobj.dlobj.dlLicno.toString().trim())
                )
                var intent = Intent(this, DLVirtualRcScreen::class.java)
                startActivity(intent)
                //overridePendingTransition(R.anim.activity_in, R.anim.activity_out)
            } catch (error: Exception) {
                error.printStackTrace()
            }
        }
        d.show()
    }


    @SuppressLint("SetTextI18n")
    fun setDlDetails() {

        try {
            if (databaseHelper.getDLDetailsList() != null)
            {
                Log.d("entered", "entered")
                dlHolder.visibility = View.VISIBLE
                dlRecentSearch.visibility = View.GONE

                val dlList = databaseHelper.getDLDetailsList()
                var mDldetobj = dlList[0].dldetails

                if (!dlList[0].docnumber.isNullOrEmpty()) {
                    Log.d("entered", "entered2")

                    dlNo.text = dlList[0].docnumber.toString()

                    if (dlList[0].dldetails == null) {

                        Log.d("entered", "entered3")
                        pDialog.show()
                        mDlViewModel.getDlDetailsServiceV2(dlList[0].docnumber.toString(), dlList[0].dob.toString().trim(),this)
                    } else {
                        owner_name.text = dlList[0].dldetails?.bioObj?.bioFullName
                        Log.d("entered", "entered4")

                        if (mDldetobj!!.bioObj.bioPermAdd2.isNullOrEmpty() || mDldetobj!!.bioObj.bioPermAdd2 == "null") {
                            address.text = mDldetobj?.bioObj!!.bioPermAdd1
                        } else {
                            address.text =
                                mDldetobj?.bioObj!!.bioPermAdd1 + " " + mDldetobj.bioObj.bioPermAdd2
                        }

                        issue_date.text =
                            session.getPrefsData(LanguageConstants.issue_date,"Issue Date")+" " + sutils.dateformatSarthi(mDldetobj!!.dlobj.dlIssuedt)

                        trValidUpto.visibility = View.GONE
                        if (mDldetobj?.dlobj?.dlNtValdtoDt.isNullOrEmpty()) {
                       //     Log.e("details", "call1")

                            ntValidUpTodate.text =
                                session.getPrefsData(LanguageConstants.LABEL_DL_SERV_VALID_UPTO,"Valid Upto") + sutils.dateformatSarthi(mDldetobj?.dlobj?.dlTrValdtoDt.toString())

                        } else {
                        //    Log.e("details", "call2")

                            ntValidUpTodate.text =
                                session.getPrefsData(LanguageConstants.LABEL_DL_SERV_VALID_UPTO,"Valid Upto") + sutils.dateformatSarthi(mDldetobj?.dlobj?.dlNtValdtoDt.toString())
                        }
                    }
                }
            } else {
               // Log.d("entered", "not entered")
                dlHolder.visibility = View.INVISIBLE
                dlRecentSearch.visibility = View.VISIBLE
            }

        } catch (e: Exception) {
          //  Log.d("entered", e.message.toString())
           // Log.d("entered", "error")
        }
    }

    fun shareDiloge(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )

        txt_dialog.text = message


        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }

    private fun pop_up_confirm(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.confirmation_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val pop_up_msg = d.findViewById(R.id.pop_up_msg) as TextView
        val pop_up_proceed = d.findViewById(R.id.pop_up_proceed) as TextView
        val pop_up_cancel = d.findViewById(R.id.pop_up_cancel) as TextView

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

        pop_up_msg.text = message

        pop_up_cancel.setOnClickListener {
            d.dismiss()
        }

        pop_up_proceed.setOnClickListener {
            d.dismiss()
            if (dlNo.text.toString().isNotEmpty()) {
                try {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }
                    pDialog.show()
                    var str: String = dlNo.text.toString().trim()

                    val doc_id = databaseHelper.getDocIdByDL(str)

                    if (!doc_id.isNullOrEmpty()) {
                        mRcViewModel.deletMYDL(doc_id,this)
                    }
                } catch (e: Exception) {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }
                    e.printStackTrace()
                }
            }

        }
        d.show()
    }

    private fun languageData() {
        session = LanguageKeySession(this)
        binding.tvVirtDlCert.text = session.getPrefsData(LanguageKey.title_dl_cert,"Virtual Driving Licence Certificate")
        binding.dashBoard.text = session.getPrefsData(LanguageKey.butt_dl_search,"Search")
        binding.logoRcDash.text = session.getPrefsData(LanguageKey.logo_rc_dashboard,"RC DashBoard")
        binding.logoDlDash.text = session.getPrefsData(LanguageKey.logo_dl_dashboard,"DL DashBoard")
        binding.tvNotVirtDl.text = session.getPrefsData(LanguageKey.butt_not_cret_virt_dl,"You have not created a Virtual DL")
        binding.txtCreateDl.text = session.getPrefsData(LanguageKey.butt_dl_create_virt_dl,"Create Virtual DL")
    }
}