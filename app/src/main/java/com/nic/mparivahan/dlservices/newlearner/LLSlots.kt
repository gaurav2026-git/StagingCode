package com.nic.mparivahan.dlservices.newlearner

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
import android.widget.*
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityDlSlotsBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.model.LlSlotDet
import com.nic.mparivahan.dlservices.ui.slots.adapter.LlSlotsAdapter
import com.nic.mparivahan.dlservices.ui.slots.calendar.CalendarCustomView
import com.nic.mparivahan.dlservices.ui.slots.calendar.SlotsEvent
import com.nic.mparivahan.dlservices.ui.slots.vm.DlSlotsVM
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_APPNO
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_DOB
import org.json.JSONObject
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class LLSlots : BaseActivity(), LlSlotsAdapter.ApplSlotsItemListener {

    lateinit var cBinding: ActivityDlSlotsBinding

    private lateinit var viewModel: DlSlotsVM
    private lateinit var adapter: LlSlotsAdapter
    private lateinit var pDialog: ProgressDialog

    var start: Date? = null
    var end: Date? = null
    var layoutCalender: LinearLayout? = null
    var custom_view: View? = null
    var lastEndorseRTOCode: String = ""
    private var mEvents: ArrayList<SlotsEvent> = ArrayList()
    private val arraylistslot: java.util.ArrayList<LlSlotDet> = java.util.ArrayList<LlSlotDet>()
    var mApplNo: String? = null
    var mApplDob: String? = null

    lateinit var rtoCdNew: String
    var dob: String? = ""
    var Mobile_no: String? = ""
    var lastEndorseRto: String = ""
    private var aadharPhoto : String = ""

    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession: SarthiSession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dl_slots)

        cBinding = ActivityDlSlotsBinding.inflate(layoutInflater)
        setContentView(cBinding.root)

        langSession = LanguageKeySession(this)
        sarthiSession = SarthiSession(this@LLSlots)

        cBinding.headerLayout.serviceLabel.text = sarthiSession.getName()
        setInit()

        cBinding.headerLayout.mvvmBack.setOnClickListener {
            finish()
        }
    }

    @SuppressLint("SimpleDateFormat")
    fun formatdate(fdate: String?): String? {

        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
        val d = SimpleDateFormat(MultiServiceConstants.dd_slash)
        try {
            val convertedDate: Date = inputFormat.parse(fdate!!)!!
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return datetime
    }

    private fun setInit() {
        custom_view = findViewById(R.id.custom_view)
        layoutCalender = findViewById<View>(R.id.layoutCalender) as LinearLayout
        cBinding.slotsListRv.layoutManager = LinearLayoutManager(this)

        viewModel = ViewModelProvider(this).get(DlSlotsVM::class.java)
        cBinding.lifecycleOwner = this

        if (intent != null) {
            var sarthiSession = SarthiSession(this)

            try {
                if (intent != null) {

                    mApplNo = intent.getStringExtra(EXTRA_ST_SIGN_APPNO).toString()
                    mApplDob = formatdate(intent.getStringExtra(EXTRA_ST_SIGN_DOB).toString())
                    lastEndorseRTOCode = intent.getStringExtra(MultiServiceConstants.lastEndorseRTOCode).toString()
                    dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
                    Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
                    lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String

                    aadharPhoto = intent.getStringExtra(MultiServiceConstants.aadharPhoto)!!
                }

                if (CheckConnection.checkForInternet(this)) {

                    checkAppDetails(this)

                    viewModel.getLlApplDtDet.observe(this) {

                        try {
                            pDialog.dismiss()

                            val obj = JSONObject(it.toString())

                            val status_code = obj.getString(MultiServiceConstants.status_code)

                            if (status_code == "00") {

                                val aapDetails = obj.getJSONArray(MultiServiceConstants.Applcnt_Details)

                                for (i in 0 until aapDetails.length()) {

                                    val jObj = aapDetails.getJSONObject(i)

                                    if (jObj.getString(MultiServiceConstants.rtoCd).isNullOrEmpty()) {

                                    } else {
                                        rtoCdNew = jObj.getString(MultiServiceConstants.rtoCd)

                                        checkAppSlots(this, rtoCdNew)

                                        viewModel.getLlSlotDet.observe(this) {

                                            try {
                                                pDialog.dismiss()

                                                val slots = JSONObject(it.toString())

                                                val slot_status_code =
                                                    slots.getString(MultiServiceConstants.status_code)

                                                if (slot_status_code.equals(MultiServiceConstants.DZ, true)) {

                                                    val ja_data = slots.getJSONArray(MultiServiceConstants.Slot_Details)

                                                    for (i in 0 until ja_data.length()) {

                                                        val jObj = ja_data.getJSONObject(i)

                                                        if (jObj.getInt(MultiServiceConstants.avalableSeats) > 0) {

                                                            val mp = LlSlotDet()
                                                            var str = jObj.getString(MultiServiceConstants.quotadt).replace("IST","")
                                                            mp.quotadt = dateLl(str)!!
                                                            mp.timeForDisp =  jObj.getString(MultiServiceConstants.timeForDisp)
                                                            mp.avalableSeats = jObj.getInt(MultiServiceConstants.avalableSeats)
                                                            mp.slotNo = jObj.getInt(MultiServiceConstants.slotNo)
                                                            mp.rtoCode = jObj.getString(MultiServiceConstants.rtoCode)

                                                            arraylistslot.add(mp)
                                                        }
                                                    }
                                                    prepareSlotsObjectForCalender(arraylistslot)
                                                } else {
                                                    pop_up_save_dialog(
                                                        this,
                                                        slots.getString(MultiServiceConstants.status_desc)
                                                    )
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
                                    }
                                }
                            } else {
                                try {
                                    val status_desc = obj.getString(MultiServiceConstants.status_desc)
                                    pop_up_save(status_desc)
                                } catch (e: Exception) {
                                    pop_up_save(
                                        langSession.getPrefsData(
                                            LanguageConstants.SERVICE_NOT_AVAIL,
                                            getString(R.string.unable_to_get_details)
                                        )
                                    )
                                }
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

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    /*fun getFutureDate(currentDate: Date?, days: Int): Date? {
        val cal = Calendar.getInstance()
        cal.time = currentDate
        cal.add(Calendar.DATE, days)
        return cal.time
    }*/

    fun setCalenderView() {

        val parent = custom_view?.parent as ViewGroup
        parent.removeView(custom_view)
        layoutCalender?.removeAllViews()
        layoutCalender?.orientation = LinearLayout.VERTICAL
        val calendarCustomView = CalendarCustomView(this, mEvents)
        val layoutParams = LinearLayout.LayoutParams(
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
                        val today = Calendar.getInstance()
                        today.time = Date()
                        val tapedDay = Calendar.getInstance()
                        tapedDay.time = parent.adapter.getItem(id.toInt()) as Date
                        val sameDay = today[Calendar.DAY_OF_YEAR] == tapedDay[Calendar.DAY_OF_YEAR]
                        // val isCurrentMonth = today[Calendar.MONTH] == tapedDay[Calendar.MONTH]

                        if (today.after(tapedDay) && !sameDay) {
                            showSnackBarQuick(
                                langSession.getPrefsData(
                                    LanguageConstants.previous_date,
                                    getString(R.string.prev_date)
                                ), cBinding.root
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
    private fun prepareSlotsObjectForCalender(mSlotsEvents: ArrayList<LlSlotDet>) {
        Log.d("size", mSlotsEvents.size.toString())
        mEvents.clear()
        mSlotsEvents.forEach {
            //val inputFormat = "yyyy-MM-dd"
            val inputFormat = MultiServiceConstants.dd_MM_yyyy
            val OutPutFormat = MultiServiceConstants.yyyy_slash
            val convertedDate =
                it.quotadt.let { it1 -> formatDate(it1, inputFormat, OutPutFormat) }

            if (it.avalableSeats > 0) {
                val slot = convertedDate?.let { it1 ->
                    SlotsEvent(
                        it1,
                        resources.getDrawable(R.drawable.dl_slots_green)
                    )
                }
                slot?.let { it1 -> mEvents.add(it1) }
            } else  {
                val slot = convertedDate?.let { it1 ->
                    SlotsEvent(
                        it1,
                        resources.getDrawable(R.drawable.dl_slots_red)
                    )
                }
                slot?.let { it1 -> mEvents.add(it1) }
            }

//            if (it.hflag) {
//                val slot = convertedDate?.let { it1 ->
//                    SlotsEvent(
//                        it1,
//                        resources.getDrawable(R.drawable.dl_slots_blue)
//                    )
//                }
//                slot?.let { it1 -> mEvents.add(it1) }
//            }
        }

        Log.d("size", mEvents.size.toString())
        setCalenderView()
    }

    @SuppressLint("SimpleDateFormat")
    fun formatDate(dateToFormat: String, inputFormat: String?, outputFormat: String?): Date? {
        try {
            val format = SimpleDateFormat(MultiServiceConstants.yyyy_slash)

            //Log.d("DATE", "Input Date Date is $dateToFormat")
            val convertedDate = SimpleDateFormat(outputFormat).format(
                SimpleDateFormat(inputFormat).parse(dateToFormat)!!
            )

            //Log.d("DATE", "Output Date is $convertedDate")

            return format.parse(convertedDate);
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return null
    }

    val items: ArrayList<LlSlotDet> = ArrayList()

    private fun setUpAdapter(tapedDay: Calendar) {
        items.clear()
        items.addAll(getCustomizedList(tapedDay))

        adapter = LlSlotsAdapter(this, items, this)
        cBinding.slotsListRv.adapter = adapter

    }

    @SuppressLint("SimpleDateFormat", "SetTextI18n")
    private fun getCustomizedList(tapedDay: Calendar): ArrayList<LlSlotDet> {
        val todayDate = SimpleDateFormat(MultiServiceConstants.yyyyMMdd).format(Calendar.getInstance().timeInMillis)

        val selectedDate = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy).format(tapedDay.timeInMillis)
        val forCustomDateView = SimpleDateFormat(MultiServiceConstants.EEE_d).format(tapedDay.timeInMillis)
        val forCustomDay = SimpleDateFormat(MultiServiceConstants.EEEE).format(tapedDay.timeInMillis)

        cBinding.dateAndMonthLabel.text = forCustomDateView
        if (todayDate.equals(selectedDate)) {
            cBinding.dayOfMonthTv.text = MultiServiceConstants.Today
        } else {
            cBinding.dayOfMonthTv.text = forCustomDay
        }

        val getSubList: ArrayList<LlSlotDet> = ArrayList()
        arraylistslot.forEach {
            //if (it.quotadt.equals(selectedDate, true) && it.qaflag) {
            if (it.quotadt.equals(selectedDate, true)) {
                getSubList.add(it)
            }
        }

        return getSubList
    }

    override fun onSelectedSlots(pos: Int, mDate: String, slot_nu: Int) {
        if (CheckConnection.checkForInternet(this)) {
            if (items[pos].avalableSeats > 0) {
                val sdString = langSession.getPrefsData(
                    LanguageConstants.LABEL_SURE_TO_BOOK_SLOT + slot_nu + " on " + slot_nu,
                    MultiServiceConstants.sure_to_book_slot
                )

                pop_up_confirm(sdString!!, mDate, slot_nu, pos)
            } else if (items[pos].avalableSeats == 0) {
                showSnackBarQuick(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_SLOTS_NOT_AVL,
                        ""
                    ), cBinding.root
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
        val intent = Intent(this, LLSlotsAcknowActivity::class.java)

        intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
        intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
        intent.putExtra(MultiServiceConstants.slot_date, items[pos].quotadt)
        intent.putExtra(MultiServiceConstants.slot_time, items[pos].timeForDisp)

        intent.putExtra(MultiServiceConstants.dob, dob)
        intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
        intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
        intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
        intent.putExtra(MultiServiceConstants.aadharPhoto, aadharPhoto)

        return intent
    }

    fun checkAppDetails(context: Context) {
        try {
            pDialog = ProgressDialog(context)
            pDialog.setMessage(context.resources.getString(R.string.loading_msg))
            pDialog.show()
            pDialog.setCancelable(false)
            pDialog.setCanceledOnTouchOutside(false)

            mApplNo?.let { mApplDob?.let { it1 -> viewModel.getLlApplDtDet(it, it1) } }

        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }
    }

    fun checkAppSlots(context: Context, rtoCd: String) {
        try {

            pDialog = ProgressDialog(context)
            pDialog.setMessage(
                langSession.getPrefsData(
                    LanguageConstants.label_challan_please_wait,
                    "Please wait..."
                )
            )
            pDialog.show()
            pDialog.setCancelable(false)
            pDialog.setCanceledOnTouchOutside(false)

            //viewModel.getLlSlotDet(rtoCd.trim(), MultiServiceConstants.ZERO, MultiServiceConstants.ZERO)
            viewModel.getLlSlotDet(rtoCd.trim(), MultiServiceConstants.campid, MultiServiceConstants.campcd)
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
            Log.d("checkAppSlots", e.localizedMessage)
        }
    }

    fun saveAppSlots(
        rto_code: String?,
        mContext: Context,
        mDate: String,
        slot_nu: Int,
        app_number: String?,
        forNextMoth: Int
    ) {
        try {
            val pDialog = ProgressDialog(mContext)
            pDialog.setMessage(
                langSession.getPrefsData(
                    LanguageConstants.label_challan_please_wait,
                    MultiServiceConstants.pls_wait
                )
            )
            pDialog.show()
            pDialog.setCancelable(false)
            pDialog.setCanceledOnTouchOutside(false)

            viewModel.insLlSltDet(
                rtoCdNew.toString().trim(), app_number!!, mDate, ""
                        + slot_nu, MultiServiceConstants.ZERO, MultiServiceConstants.ZERO
            )

            viewModel.insLlSltDet.observe(this) {

                try {
                    pDialog.dismiss()

                    Log.d("save_slot", it.toString())

                    val saveSlot = JSONObject(it.toString())
                    val status_code = saveSlot.getString(MultiServiceConstants.status_code)

                    if (status_code.equals(MultiServiceConstants.DZ, true)) {
                        popUpNextPage(
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_DL_SERVICE_INSTERED,
                                getString(R.string.dl_ll)
                            ),
                            forNextMoth
                        )
                    } else {
                        pop_up_save(saveSlot.getString(MultiServiceConstants.status_desc))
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

        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun popUpNextPage(message: String?, pos: Int) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text = "Next"
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_DL_SERV_NEXT,
            MultiServiceConstants.Next
        )


        ok_button.setOnClickListener {
            try{
                startActivity(goToFinalPage(pos))
                d.dismiss()
                finish()
            }catch (e : Exception){}
        }
        d.show()
    }

    private fun pop_up_confirm(message: String, mDate: String, slot_nu: Int, forNextMoth: Int) {
        sarathiCustomDailog(
            langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN,
                getString(R.string.app_name)
            )!!, message, 0
        ) {
            if (it.equals(MultiServiceConstants.yes, true)) {
                lastEndorseRTOCode?.let { it1 ->
                    saveAppSlots(
                        it1,
                        this,
                        mDate,
                        slot_nu,
                        mApplNo,
                        forNextMoth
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

    private fun dateLl(fdate: String?): String? {
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat("E MMM dd HH:mm:ss  yyyy")
        val d = SimpleDateFormat("dd-MM-yyyy")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }
}