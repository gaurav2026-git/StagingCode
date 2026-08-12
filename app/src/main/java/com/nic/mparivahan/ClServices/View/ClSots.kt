package com.nic.mparivahan.ClServices.View

import android.annotation.SuppressLint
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
import android.view.ViewGroup
import android.widget.*
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.ClServicesMainScreens.ClDetailsTop
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityClSotsBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.model.SlotDet
import com.nic.mparivahan.dlservices.ui.slots.adapter.SlotsAdapter
import com.nic.mparivahan.dlservices.ui.slots.calendar.CalendarCustomView
import com.nic.mparivahan.dlservices.ui.slots.calendar.SlotDetailsItem
import com.nic.mparivahan.dlservices.ui.slots.calendar.SlotsEvent
import com.nic.mparivahan.dlservices.ui.slots.vm.DlSlotsVM
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_APPNO
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_DOB
import org.json.JSONObject
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants

class ClSots : BaseActivity(), SlotsAdapter.ApplSlotsItemListener {

    lateinit var cBinding: ActivityClSotsBinding

    private lateinit var viewModel: DlSlotsVM
    private lateinit var adapter: SlotsAdapter
    private lateinit var pDialog: ProgressDialog

    var start: Date? = null
    var end: Date? = null
    var layoutCalender: LinearLayout? = null
    var custom_view: View? = null
    var initialDate: Date? = null
    var lastEndorseRTOCode: String? = null

    var lastDate: Date? = null
    var mSlotsEvents: ArrayList<SlotDetailsItem> = ArrayList()

    var mEvents: ArrayList<SlotsEvent> = ArrayList()
    val arraylistslot: java.util.ArrayList<SlotDet> = java.util.ArrayList<SlotDet>()

    var mApplNo: String? = null
    var mApplDob: String? = null

    lateinit var rtoCdNew: String

    var dlNo: String? = ""
    var dob: String? = ""
    var Mobile_no: String? = ""
    var lastEndorseRto: String = ""
    var clName: String = ""
    var fatherName: String = ""
    var address: String = ""
    var cl_Status: String = ""
    var clPhoto: String = ""
    var issuing_authority: String = ""
    var validity: String = ""


    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession: SarthiSession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_cl_sots)

        cBinding = ActivityClSotsBinding.inflate(layoutInflater)
        setContentView(cBinding.root)

        langSession = LanguageKeySession(this)
        sarthiSession = SarthiSession(this)

        setInit()
        multiService()
        LanguageChange.clSlotBooking(this, cBinding)

        cBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        cBinding.headerLayout.mvvmBack.setOnClickListener {
            finish()
        }


    }

    private fun multiService() {
        cBinding.multiHead.serviceLabel.text = sarthiSession.getName()
        cBinding.multiHead.serviceLabelDl.paintFlags =
            cBinding.multiHead.serviceLabelDl.paintFlags or
                    Paint.UNDERLINE_TEXT_FLAG
        cBinding.multiHead.serviceLabelDl.text = dlNo!!.trim()

        cBinding.multiHead.serviceLabelDl.setOnClickListener {

            try {
                val intent = Intent(this, ClDetailsTop::class.java)
                intent.putExtra("dlValue", dlNo.toString().trim())
                intent.putExtra("dobValue", dob)
                intent.putExtra("fatherName", fatherName)
                intent.putExtra("clName", clName)
                intent.putExtra("clPhoto", clPhoto)
                intent.putExtra("address", address).toString()
                intent.putExtra("issuing_authority", issuing_authority).toString()
                intent.putExtra("validity", validity).toString()
                intent.putExtra("cl_Status", cl_Status).toString()


                startActivity(intent)

            } catch (e: Exception) {

            }
        }

    }

    @SuppressLint("SimpleDateFormat")
    fun formatdate(fdate: String?): String? {

        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat("dd-MM-yyyy")
        val d = SimpleDateFormat("dd/MM/yyyy")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }

    private fun setInit() {

        custom_view = findViewById<View>(R.id.custom_view)
        layoutCalender = findViewById<View>(R.id.layoutCalender) as LinearLayout
        cBinding.slotsListRv.layoutManager = LinearLayoutManager(this)

        viewModel = ViewModelProvider(this).get(DlSlotsVM::class.java)
        cBinding.lifecycleOwner = this

        if (intent != null) {


            try {
                if (intent != null) {

                    try {
                        mApplNo = intent.getStringExtra(EXTRA_ST_SIGN_APPNO).toString()
                        mApplDob = formatdate(intent.getStringExtra(EXTRA_ST_SIGN_DOB).toString())
                        lastEndorseRTOCode = intent.extras?.get("lastEndorseRTOCode").toString()
                        dlNo = intent.getStringExtra("DL").toString()
                        dob = intent.getStringExtra("dob").toString()
                        Mobile_no = intent.getStringExtra("Mobile_no").toString()
                        lastEndorseRto = intent.getStringExtra("lastEndorsedRTO") as String

                        clName = intent.getStringExtra("clName") as String
                        fatherName = intent.getStringExtra("fatherName") as String
                        address = intent.getStringExtra("address").toString()
                        issuing_authority = intent.getStringExtra("issuing_authority").toString()
                        validity = intent.getStringExtra("validity").toString()
                        cl_Status = intent.getStringExtra("cl_Status").toString()
                        clPhoto = intent.getStringExtra("clPhoto") as String
                    } catch (e: Exception) {
                    }

                }

                if (CheckConnection.checkForInternet(this)) {

                    checkAppDetails(this)

                    viewModel.getApplDtDet.observe(this) {

                        try {
                            pDialog.dismiss()

                            var obj = JSONObject(it.toString())

                            var status_code = obj.getString("status_code")

                            if (status_code == "00") {

                                var aapDetails = obj.getJSONArray("Applcnt_Details")

                                for (i in 0 until aapDetails.length()) {

                                    val jObj = aapDetails.getJSONObject(i)

                                    if (jObj.getString("rtoCd").isNullOrEmpty()) {

                                    } else {
                                        rtoCdNew = jObj.getString("rtoCd")

                                        checkAppSlots(this, rtoCdNew)

                                        viewModel.getSlotDet.observe(this) {

                                            try {
                                                pDialog.dismiss()

                                                var slots = JSONObject(it.toString())

                                                var slot_status_code =
                                                    slots.getString("status_code")

                                                if (slot_status_code.equals("00", true)) {

                                                    val ja_data = slots.getJSONArray("Slot_Details")

                                                    for (i in 0 until ja_data.length()) {

                                                        val jObj = ja_data.getJSONObject(i)

                                                        if (jObj.getInt("avalableSeats") > 0) {

                                                            val mp = SlotDet()

                                                            mp.quotadt = jObj.getString("quotadt")
                                                            mp.timeForDisp =
                                                                jObj.getString("timeForDisp")
                                                            mp.avalableSeats =
                                                                jObj.getInt("avalableSeats")
                                                            mp.qaflag = jObj.getBoolean("qaflag")
                                                            mp.qcflag = jObj.getBoolean("qcflag")
                                                            mp.slotNo = jObj.getInt("slotNo")
                                                            mp.hflag = jObj.getBoolean("hflag")
                                                            mp.rtoCode = jObj.getString("rtoCode")

                                                            arraylistslot.add(mp)
                                                        }
                                                    }
                                                    prepareSlotsObjectForCalender(arraylistslot)
                                                } else {
                                                    pop_up_save_dialog(
                                                        this,
                                                        slots.getString("status_desc")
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
                                    var status_desc = obj.getString("status_desc")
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

    fun getFutureDate(currentDate: Date?, days: Int): Date? {
        val cal = Calendar.getInstance()
        cal.time = currentDate
        cal.add(Calendar.DATE, days)
        return cal.time
    }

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

    private fun prepareSlotsObjectForCalender(mSlotsEvents: ArrayList<SlotDet>) {
        Log.d("size", mSlotsEvents.size.toString())
        mEvents.clear()
        mSlotsEvents.forEach {
            //val inputFormat = "yyyy-MM-dd"
            val inputFormat = "dd-MM-yyyy"
            val OutPutFormat = "yyyy/MM/dd"
            val convertedDate =
                it.quotadt.let { it1 -> formatDate(it1, inputFormat, OutPutFormat) }

            if (it.qaflag && it.avalableSeats > 0) {
                val slot = convertedDate?.let { it1 ->
                    SlotsEvent(
                        it1,
                        resources.getDrawable(R.drawable.dl_slots_green)
                    )
                }
                slot?.let { it1 -> mEvents.add(it1) }
            } else if (it.qcflag) {
                val slot = convertedDate?.let { it1 ->
                    SlotsEvent(
                        it1,
                        resources.getDrawable(R.drawable.dl_slots_red)
                    )
                }
                slot?.let { it1 -> mEvents.add(it1) }
            }

            if (it.hflag) {
                val slot = convertedDate?.let { it1 ->
                    SlotsEvent(
                        it1,
                        resources.getDrawable(R.drawable.dl_slots_blue)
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
            val format = SimpleDateFormat("yyyy/MM/dd")

            Log.d("DATE", "Input Date Date is $dateToFormat")
            val convertedDate = SimpleDateFormat(outputFormat).format(
                SimpleDateFormat(inputFormat).parse(dateToFormat)
            )

            Log.d("DATE", "Output Date is $convertedDate")

            return format.parse(convertedDate);
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return null
    }

    val items: ArrayList<SlotDet> = ArrayList()

    private fun setUpAdapter(tapedDay: Calendar) {
        items.clear()
        items.addAll(getCustomizedList(tapedDay))

        adapter = SlotsAdapter(this, items, this)
        cBinding.slotsListRv.adapter = adapter

    }

    private fun getCustomizedList(tapedDay: Calendar): ArrayList<SlotDet> {
        val todayDate = SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().timeInMillis)

        val selectedDate = SimpleDateFormat("dd-MM-yyyy").format(tapedDay.timeInMillis)
        val forCustomDateView = SimpleDateFormat("EEE, MMM d").format(tapedDay.timeInMillis)
        val forCustomDay = SimpleDateFormat("EEEE").format(tapedDay.timeInMillis)

        cBinding.dateAndMonthLabel.text = forCustomDateView
        if (todayDate.equals(selectedDate)) {
            cBinding.dayOfMonthTv.text = "Today"
        } else {
            cBinding.dayOfMonthTv.text = forCustomDay
        }

        val getSubList: ArrayList<SlotDet> = ArrayList()
        arraylistslot.forEach {
            if (it.quotadt.equals(selectedDate, true) && it.qaflag) {
                getSubList.add(it)
            }
        }

        return getSubList
    }

    override fun onSelectedSlots(pos: Int, mDate: String, slot_nu: Int) {
        if (CheckConnection.checkForInternet(this)) {
            if (items[pos].qaflag && items[pos].avalableSeats > 0) {
                var sdString = langSession.getPrefsData(
                    LanguageConstants.LABEL_SURE_TO_BOOK_SLOT + slot_nu + " on " + slot_nu,
                    "Are you sure to book Slot"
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
        val intent = Intent(this, ClSlotsAcknow::class.java)

        intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
        intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
        intent.putExtra("slot-date", items[pos].quotadt)
        intent.putExtra("slot-time", items[pos].timeForDisp)
        return intent
    }

    fun checkAppDetails(context: Context) {
        try {
            pDialog = ProgressDialog(context)
            pDialog.setMessage(context.resources.getString(R.string.loading_msg))
            pDialog.show()
            pDialog.setCancelable(false)
            pDialog.setCanceledOnTouchOutside(false)

            mApplNo?.let { mApplDob?.let { it1 -> viewModel.getApplDtDet(it, it1) } }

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

            viewModel.getSlotDet(rtoCd.trim(), "0", "0")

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
                    "Please wait..."
                )
            )
            pDialog.show()
            pDialog.setCancelable(false)
            pDialog.setCanceledOnTouchOutside(false)

            viewModel.insSltDet(
                rtoCdNew!!.toString().trim(), app_number!!, mDate, ""
                        + slot_nu, "0", "0"
            )

            viewModel.insSltDet.observe(this) {

                try {
                    pDialog.dismiss()

                    Log.d("save_slot", it.toString())

                    var saveSlot = JSONObject(it.toString())
                    var status_code = saveSlot.getString("status_code")

                    if (status_code.equals("00", true)) {
                        popUpNextPage(
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_DL_SERVICE_INSTERED,
                                getString(R.string.dl_ll)
                            ),
                            forNextMoth
                        )
                    } else {
                        pop_up_save(saveSlot.getString("status_desc"))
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
            "NextGen mParivahan"
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_DL_SERV_NEXT,
            "Next"
        )


        ok_button.setOnClickListener {
            try {
                startActivity(goToFinalPage(pos))
            } catch (e: Exception) {
            }
            d.dismiss()
            finish()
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
            if (it.equals("yes", true)) {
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


}