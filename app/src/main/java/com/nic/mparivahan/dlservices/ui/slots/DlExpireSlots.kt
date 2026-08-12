package com.nic.mparivahan.dlservices.ui.slots

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.NewDlScreen.NewApi.DlSlotsAdapter
import com.nic.mparivahan.NewDlScreen.NewApi.NewDlSlots
import com.nic.mparivahan.NewDlScreen.NewApi.NewDlSlotsModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityDlExpireSlotsBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.ui.slots.calendar.CalendarCustomView
import com.nic.mparivahan.dlservices.ui.slots.calendar.SlotDetailsItem
import com.nic.mparivahan.dlservices.ui.slots.calendar.SlotsEvent
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_DL_DETAILS
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_APPNO
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_DOB
import org.json.JSONObject
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date

class DlExpireSlots : BaseActivity(), DlSlotsAdapter.DlSlotsItemListener {

    lateinit var mBinding: ActivityDlExpireSlotsBinding
    private lateinit var mViewModel: NewDlSlotsModel

    private lateinit var adapter: DlSlotsAdapter
    private lateinit var pDialog: ProgressDialog
    private var arraylistslot: java.util.ArrayList<NewDlSlots> = java.util.ArrayList<NewDlSlots>()

    var start: Date? = null
    var end: Date? = null
    var layoutCalender: LinearLayout? = null
    var custom_view: View? = null
    var initialDate: Date? = null
    var lastEndorseRTOCode: String? = null

    var lastDate: Date? = null
    var mSlotsEvents: ArrayList<SlotDetailsItem> = ArrayList()
    var mEvents: ArrayList<SlotsEvent> = ArrayList()
    var mApplNo: String? = null
    var mApplDob: String? = null

    lateinit var rtoCdNew: String

    var dlNo: String? = ""
    var dob: String? = ""
    var Mobile_no: String? = ""
    var lastEndorseRto: String = ""
    var covCdCommaSeparated = ""
    var lastEndorseState: String = ""
    var lastEndorseStateCode: String = ""
    lateinit var langSession: LanguageKeySession
    lateinit var dlDetails: DldetobjX
    lateinit var sarthiSession: SarthiSession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dl_slots)

        mBinding = ActivityDlExpireSlotsBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        langSession = LanguageKeySession(this)
        setInit()
        mBinding.headerLayout.serviceLabel.text = sarthiSession.getName()
    }

    @SuppressLint("SimpleDateFormat")
    fun formatdate(fdate: String?): String? {

        var datetime: String? = null
        var inputFormat: DateFormat = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
        var d = SimpleDateFormat(MultiServiceConstants.dd_slash)
        try {
            var convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }

    private fun setInit() {
        sarthiSession = SarthiSession(this)

        custom_view = findViewById<View>(R.id.custom_view)
        layoutCalender = findViewById<View>(R.id.layoutCalender) as LinearLayout
        mBinding.slotsListRv.layoutManager = LinearLayoutManager(this)

        mViewModel = ViewModelProvider(this)[NewDlSlotsModel::class.java]
        mBinding.lifecycleOwner = this


        if (intent != null) {

            mApplNo = intent.getStringExtra(EXTRA_ST_SIGN_APPNO).toString()
            mApplDob = formatdate(intent.getStringExtra(EXTRA_ST_SIGN_DOB).toString())
            lastEndorseRTOCode =  intent.extras?.get(MultiServiceConstants.lastEndorseRTOCode).toString()
            dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
            dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
            lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String

            mApplNo = intent.getStringExtra(EXTRA_ST_SIGN_APPNO).toString()
            mApplDob = formatdate(intent.getStringExtra(EXTRA_ST_SIGN_DOB).toString())
            lastEndorseRTOCode = intent.extras?.get(MultiServiceConstants.lastEndorseRTOCode).toString()
            lastEndorseState = intent.getStringExtra(MultiServiceConstants.lastEndorsedState) as String
            dlDetails = intent.extras?.getSerializable(EXTRA_ST_DL_DETAILS) as DldetobjX
            lastEndorseStateCode = intent.getStringExtra(MultiServiceConstants.lastEndorseStateCode) as String

            mBinding.dlNoTxt.text = MultiServiceConstants.DL_No + dlDetails.bioObj.bioDlno

        }

        if (CheckConnection.checkForInternet(this)) {

            checkAppDetails(this)

            mViewModel.getDlApplicantDet.observe(this) {

                pDialog.dismiss()
                try {

                    var obj = JSONObject(it.toString())

                    var statusCode: String =    obj.getJSONObject("statusDetails").getString("statusCode")
                    var statusDesc: String =    obj.getJSONObject("statusDetails").getString("statusDesc")

                    if (statusCode == "00") {
                        var aapDetails = obj.getJSONObject("application_Details")
                        rtoCdNew = aapDetails.getString("rtoCd")

                        //var mArray =    obj.getJSONObject("application_Details").getJSONArray("reqObjlst")
                        var mArray =    obj.getJSONObject("application_Details").getJSONArray("applRequestedTransactions")

                        var covCdList = mutableListOf<String>()

                        for (i in 0 until mArray.length()) {
                            //var covCd = mArray.getJSONObject(i).getString("allcovcds")
                            var covCd = mArray.getJSONObject(i).getString("covcds")
                            covCdList.add(covCd.toString())
                        }

                        covCdCommaSeparated = covCdList.joinToString(",")

                        checkAppSlots(this, rtoCdNew)

                        mViewModel.fetchNewDlSlots.observe(this) {

                            pDialog.dismiss()

                            try {

                                var slots = JSONObject(it.toString())

                                var statusCode: String =   slots.getJSONObject("statusDetails").getString("statusCode")
                                var statusDesc: String =   slots.getJSONObject("statusDetails").getString("statusDesc")

                                if (statusCode.equals("01", true)) {
                                    pop_up_save_dialog(this, statusDesc)
                                } else {
                                    var jsonData = slots.getJSONArray("slots_Details")

                                    for (i in 0 until jsonData.length()) {

                                        var jObj = jsonData.getJSONObject(i)

                                        if (jObj.getInt("availableSeats") > 0) {

                                            var mp = NewDlSlots()
                                            var str = jObj.getString("quotaDate")
                                            mp.quotadt = str!!
                                            mp.timeForDisp =  jObj.getString("slotTime")
                                            mp.avalableSeats =  jObj.getInt("availableSeats")
                                            mp.slotNo = jObj.getInt("slotNo")
                                            //mp.rtoCode = jObj.getString(MultiServiceConstants.rtoCode)
                                            arraylistslot.add(mp)
                                        }
                                    }
                                    prepareSlotsObjectForCalender(arraylistslot)
                                }
                            } catch (e: Exception) {
                                pop_up_save(
                                    langSession.getPrefsData(
                                        LanguageConstants.SERVICE_NOT_AVAIL,
                                        getString(R.string.unable_to_get_details)
                                    )
                                )
                            }
                        }
                    } else {
                        pop_up_save(statusDesc)
                    }

                } catch (e: Exception) {
                    pop_up_save(
                        langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            getString(R.string.unable_to_get_details)
                        )
                    )
                }
            }
        } else {
            Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                    getString(R.string.kindly_check_your_internet_connection)
                ),
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun getFutureDate(currentDate: Date?, days: Int): Date? {
        var cal = Calendar.getInstance()
        cal.time = currentDate
        cal.add(Calendar.DATE, days)
        return cal.time
    }

    fun setCalenderView() {

        var parent = custom_view?.parent as ViewGroup
        parent.removeView(custom_view)
        layoutCalender?.removeAllViews()
        layoutCalender?.orientation = LinearLayout.VERTICAL
        var calendarCustomView = CalendarCustomView(this, mEvents)
        var layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        calendarCustomView.layoutParams = layoutParams
        layoutCalender?.addView(calendarCustomView)

        calendarCustomView.calendarGridView?.onItemClickListener =
            AdapterView.OnItemClickListener { parent, view, position, id ->
                if (parent != null) {
                    if (parent.adapter.getView(id.toInt(), view, parent).alpha == 0.4f) {
                    } else {
                        var today = Calendar.getInstance()
                        today.time = Date()
                        var tapedDay = Calendar.getInstance()
                        tapedDay.time = parent.adapter.getItem(id.toInt()) as Date
                        var sameDay = today[Calendar.DAY_OF_YEAR] == tapedDay[Calendar.DAY_OF_YEAR]

                        if (today.after(tapedDay) && !sameDay) {
                            showSnackBarQuick(
                                langSession.getPrefsData(
                                    LanguageConstants.previous_date,
                                    getString(R.string.prev_date)
                                ), mBinding.root
                            )
                        }
                        try {
                            setUpAdapter(tapedDay)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }
            }
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private fun prepareSlotsObjectForCalender(mSlotsEvents: java.util.ArrayList<NewDlSlots>) {
        Log.d("size", mSlotsEvents.size.toString())
        mEvents.clear()
        mSlotsEvents.forEach {

            var inputFormat = MultiServiceConstants.dd_MM_yyyy
            var OutPutFormat = MultiServiceConstants.yyyy_slash
            var convertedDate = it.quotadt.let { it1 -> formatDate(it1, inputFormat, OutPutFormat) }

            if (it.avalableSeats > 0) {
                var slot = convertedDate?.let { it1 ->
                    SlotsEvent(
                        it1,
                        resources.getDrawable(R.drawable.dl_slots_green)
                    )
                }
                slot?.let { it1 -> mEvents.add(it1) }
            } else {
                var slot = convertedDate?.let { it1 ->
                    SlotsEvent(
                        it1,
                        resources.getDrawable(R.drawable.dl_slots_red)
                    )
                }
                slot?.let { it1 -> mEvents.add(it1) }
            }
        }

        Log.d("size", mEvents.size.toString())
        setCalenderView()
    }

    fun formatDate(dateToFormat: String, inputFormat: String?, outputFormat: String?): Date? {
        try {
            var format = SimpleDateFormat(MultiServiceConstants.yyyy_slash)

            Log.d("DATE", "Input Date Date is $dateToFormat")
            var convertedDate = SimpleDateFormat(outputFormat).format(
                SimpleDateFormat(inputFormat).parse(dateToFormat)
            )

            return format.parse(convertedDate);
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return null
    }

    var items: java.util.ArrayList<NewDlSlots> = java.util.ArrayList()

    private fun setUpAdapter(tapedDay: Calendar) {
        items.clear()
        items.addAll(getCustomizedList(tapedDay))

        adapter = DlSlotsAdapter(this, items, this)
        mBinding.slotsListRv.adapter = adapter

    }

    @SuppressLint("SimpleDateFormat", "SetTextI18n")
    private fun getCustomizedList(tapedDay: Calendar): java.util.ArrayList<NewDlSlots> {
        var todayDate =
            SimpleDateFormat(MultiServiceConstants.yyyyMMdd).format(Calendar.getInstance().timeInMillis)

        var selectedDate =
            SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy).format(tapedDay.timeInMillis)
        var forCustomDateView =
            SimpleDateFormat(MultiServiceConstants.EEE_d).format(tapedDay.timeInMillis)
        var forCustomDay =
            SimpleDateFormat(MultiServiceConstants.EEEE).format(tapedDay.timeInMillis)

        mBinding.dateAndMonthLabel.text = forCustomDateView
        if (todayDate.equals(selectedDate)) {
            mBinding.dayOfMonthTv.text = MultiServiceConstants.Today
        } else {
            mBinding.dayOfMonthTv.text = forCustomDay
        }

        var getSubList: java.util.ArrayList<NewDlSlots> = java.util.ArrayList()
        arraylistslot.forEach {
            if (it.quotadt.equals(selectedDate, true)) {
                getSubList.add(it)
            }
        }

        return getSubList
    }

    override fun onSelectedSlots(pos: Int, mDate: String, slot_nu: Int, timeForDisp: String) {
        if (CheckConnection.checkForInternet(this)) {
            if (items[pos].avalableSeats > 0) {
                var sdString = langSession.getPrefsData(
                    LanguageConstants.LABEL_SURE_TO_BOOK_SLOT + slot_nu + " on " + slot_nu,
                    MultiServiceConstants.sure_to_book_slot
                )
                pop_up_confirm(sdString!!, mDate, slot_nu, pos, timeForDisp)
            } else if (items[pos].avalableSeats == 0) {
                showSnackBarQuick(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_SLOTS_NOT_AVL,
                        ""
                    ), mBinding.root
                )
            }
        } else {
            Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                    getString(R.string.kindly_check_your_internet_connection)
                ),
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun goToFinalPage(pos: Int): Intent {
        var intent = Intent(this, DlSlotsAcknowActivity::class.java)
        try {
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(MultiServiceConstants.slot_date, items[pos].quotadt)
            intent.putExtra(MultiServiceConstants.slot_time, items[pos].timeForDisp)
        } catch (e: Exception) {
        }
        return intent
    }

    fun checkAppDetails(context: Context) {
        try {
            pDialog = ProgressDialog(context)
            pDialog.setMessage(context.resources.getString(R.string.loading_msg))
            pDialog.show()
            pDialog.setCancelable(false)

            mApplNo?.let { mApplDob?.let { it1 -> mViewModel.getDlSlotDet(it, it1) } }
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
            pop_up_save(
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )
        }
    }

    fun checkAppSlots(context: Context, rtoCd: String) {
        try {

            pDialog = ProgressDialog(context)
            pDialog.setMessage(
                langSession.getPrefsData(
                    LanguageConstants.label_challan_please_wait,
                    MultiServiceConstants.pls_wait
                )
            )
            pDialog.show()
            pDialog.setCancelable(false)
            // new slot API
            mViewModel.fetchNewDlSlots(
                mApplNo!!,
                dob!!,
                rtoCd,
                MultiServiceConstants.ZERO,
                MultiServiceConstants.ZERO,
                MultiServiceConstants.ZERO,
                covCdCommaSeparated,
                MultiServiceConstants.ZERO
            )
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
            pop_up_save(
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )
        }
    }

    fun saveAppSlots(
        rto_code: String?,
        mContext: Context,
        mDate: String,
        slot_nu: Int,
        app_number: String?,
        forNextMoth: Int,
        slotTime: String
    ) {
        try {
            var pDialog = ProgressDialog(mContext)
            pDialog.setMessage(
                langSession.getPrefsData(
                    LanguageConstants.label_challan_please_wait,
                    MultiServiceConstants.pls_wait
                )
            )
            pDialog.show()
            pDialog.setCancelable(false)

            mViewModel.saveDlSlot(
                mApplNo!!,
                dob!!,
                rtoCdNew,
                MultiServiceConstants.ZERO,
                MultiServiceConstants.ZERO,
                MultiServiceConstants.ZERO,
                mDate,
                "$slotTime@$covCdCommaSeparated",
                MultiServiceConstants.ZERO
            )

            mViewModel.saveDlSlot.observe(this) {

                pDialog.dismiss()
                var statusCode = ""
                var statusDesc = ""
                try {

                    Log.d("save_slot_insert", it.toString())

                    var jsonObject = JSONObject(it.toString())

                    if (jsonObject.has("statusDetails")) {
                        statusCode =     jsonObject.getJSONObject("statusDetails").getString("statusCode")
                        statusDesc =     jsonObject.getJSONObject("statusDetails").getString("statusDesc")

                    } else {
                        statusDesc = jsonObject.getString("statusDesc")
                    }


                    if (statusCode == "00") {
                        popUpNextPage(statusDesc, forNextMoth)
                    } else {
                        pop_up_save(statusDesc)
                    }

                } catch (e: Exception) {
                    pop_up_save("Failure")

                }
            }

        } catch (e: Exception) {
            pop_up_save("Exception occurred")
        }
    }

    private fun popUpNextPage(message: String?, pos: Int) {
        try {
            var d = Dialog(this)
            d.setContentView(R.layout.msg_dialog)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

            var txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
            var ok_button: TextView = d.findViewById(R.id.pop_up_close)
            ok_button.text = "Next"
            txt_dialog.text = message

            var tv_title = d.findViewById(R.id.tv_title) as TextView

            tv_title.text = langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN,
                MultiServiceConstants.NextGen_Par
            )
            ok_button.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_NEXT,
                MultiServiceConstants.Next
            )


            ok_button.setOnClickListener {
                startActivity(goToFinalPage(pos))
                d.dismiss()
                finish()
            }
            d.show()

        } catch (e: Exception) {
        }
    }

    private fun pop_up_confirm(
        message: String,
        mDate: String,
        slot_nu: Int,
        forNextMoth: Int,
        timeForDisp: String
    ) {
        sarathiCustomDailog(
            langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN,
                getString(R.string.app_name)
            )!!, message, 0
        ) {
            if (it.equals("yes", true)) {
                lastEndorseRTOCode?.let { it1 ->
                    saveAppSlots(
                        it1,
                        this,
                        mDate,
                        slot_nu,
                        mApplNo,
                        forNextMoth,
                        timeForDisp
                    )
                }
            }
        }
    }

    private fun pop_up_save(message: String?) {
        message?.let {
            sarathiCustomDailog(
                langSession.getPrefsData(
                    LanguageConstants.NEXTPARIVAHAN,
                    getString(R.string.app_name)
                )!!, it, 1,
                langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
            ) {}
        }
    }

    private fun pop_up_save_dialog(context: Context?, message: String?) {
        message?.let {
            sarathiCustomDailog(
                langSession.getPrefsData(
                    LanguageConstants.NEXTPARIVAHAN,
                    getString(R.string.app_name)
                )!!, it, 1,
                langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
            ) {
                finish()
            }
        }
    }


}
