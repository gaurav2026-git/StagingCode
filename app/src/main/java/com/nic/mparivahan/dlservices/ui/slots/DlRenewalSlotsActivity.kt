package com.nic.mparivahan.dlservices.ui.slots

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
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.Window
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.widget.*
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.slotBooking
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.View.DlServiceDetailsActivity
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityDlRenewalSlotsBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.model.SlotDet
import com.nic.mparivahan.dlservices.ui.slots.adapter.SlotsAdapter
import com.nic.mparivahan.dlservices.ui.slots.calendar.CalendarCustomView
import com.nic.mparivahan.dlservices.ui.slots.calendar.SlotDetailsItem
import com.nic.mparivahan.dlservices.ui.slots.calendar.SlotsEvent
import com.nic.mparivahan.dlservices.ui.slots.vm.DlSlotsVM
import com.nic.mparivahan.dlservices.utilities.*
import org.json.JSONObject
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList

class DlRenewalSlotsActivity : BaseActivity(), SlotsAdapter.ApplSlotsItemListener {

    private lateinit var mBinding: ActivityDlRenewalSlotsBinding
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
    lateinit var dlDetails: DldetobjX

    lateinit var rtoCdNew: String

    var dlNo: String? = ""
    var dob: String? = ""
    var Mobile_no: String? = ""
    var lastEndorseRto: String = ""
    var lastEndorseState: String = ""
    var lastEndorseStateCode: String = ""

    lateinit var langSession: LanguageKeySession

    // Multi Service Changes
    lateinit var multiListName: java.util.ArrayList<String>
    lateinit var listHeaderSteps: java.util.ArrayList<String>
    lateinit var sarthiSession: SarthiSession
    var bioRecGenesis: String? = ""
    var allowAddrChangeAtDlservReqst: String? = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = DataBindingUtil.setContentView(this, R.layout.activity_dl_renewal_slots)

        slotBooking(this, mBinding)

        sarthiSession = SarthiSession(this)

        langSession = LanguageKeySession(this)

        setInit()

        // Multi Service Changes
        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        // Multi Service Changes
        if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
            try{
                listHeaderSteps = intent.getSerializableExtra(MultiServiceConstants.listHeaderSteps) as java.util.ArrayList<String>
                multiListName = intent.getSerializableExtra(MultiServiceConstants.multiList) as java.util.ArrayList<String>

                if(listHeaderSteps.size == 1){
                    mBinding.multiHead.serviceLabel.text = listHeaderSteps[0]
                }else{
                    mBinding.multiHead.serviceLabel.text = langSession.getPrefsData(
                        LanguageConstants.dl_services,
                        getString(R.string.dl_services)
                    )!!

                    mBinding.multiHead.serviceLabel.paintFlags = mBinding.multiHead.serviceLabel.paintFlags or
                            Paint.UNDERLINE_TEXT_FLAG
                }
            }catch (e : Exception){}
        } else {
            mBinding.multiHead.serviceLabel.text = sarthiSession.getName()
        }

        // Multi Service Changes
        mBinding.multiHead.serviceLabelDl.setOnClickListener {
            try {
                val intent = Intent(this, DlServiceDetailsActivity::class.java)
                intent.putExtra(MultiServiceConstants.DL, dlNo)
                intent.putExtra(MultiServiceConstants.dob, dob)
                intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
                intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
                intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
                intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndorseState)
                intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
                intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
                if(sarthiSession.getCode() == MultiServiceConstants.NFZ){
                    intent.putExtra(MultiServiceConstants.multiList, multiListName)
                }

                startActivity(intent)

            } catch (e: Exception) {
            }
        }

        // Multi Service Changes
        mBinding.multiHead.serviceLabel.setOnClickListener {

            if(sarthiSession.getCode() == MultiServiceConstants.NFZ){
                try{
                    if(listHeaderSteps.size > 1){

                        val d = Dialog(this)
                        d.setContentView(R.layout.layout_multi)
                        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

                        val service_label_cross = d.findViewById(R.id.service_label_cross) as ImageView
                        val pop_up_close = d.findViewById(R.id.pop_up_close) as TextView
                        val service_label_list = d.findViewById(R.id.service_label_list) as TextView
                        val service_label_list_serial = d.findViewById(R.id.service_label_list_serial) as TextView

                        service_label_cross.setOnClickListener {
                            d.dismiss()
                        }

                        var servicesName = ""
                        var servicesSerial = ""

                        for(item in listHeaderSteps.indices)
                        {
                            servicesName += listHeaderSteps[item] + "\n"
                            servicesSerial += (item+1).toString() + "." + "\n"
                        }

                        service_label_list.text = servicesName
                        service_label_list_serial.text = servicesSerial

                        pop_up_close.setOnClickListener {
                            d.dismiss()
                        }

                        val window: Window = d.window!!
                        window.setGravity(Gravity.TOP)

                        window.setLayout(
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        )
                        d.show()

                    }
                }catch (e : Exception){

                }
            }

        }

        // Multi Service Changes

        if (Contstant.Nexgendebug) {
            mBinding.multiHead.serviceLabel.text = sarthiSession.getName()
            mBinding.headerLayout.llLl.visibility = View.GONE
            mBinding.multiHead.mvvmHeaderInner.visibility = View.VISIBLE
            mBinding.multiHead.serviceLabelDl.text = dlNo.toString().trim()
            mBinding.multiHead.serviceLabelDl.paintFlags =  mBinding.multiHead.serviceLabelDl.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        } else {
            // mBinding.headerLayout.headerFile.visibility = View.VISIBLE
            mBinding.multiHead.mvvmHeaderInner.visibility = View.GONE
            mBinding.headerLayout.serviceLabel.visibility = View.VISIBLE
            mBinding.headerLayout.serviceLabel.text = sarthiSession.getName()
        }


//        if (Contstant.Nexgendebug) {
//          //  mBinding.headerLayout.headerFile.visibility = View.GONE
//            mBinding.multiHead.mvvmHeaderInner.visibility = View.VISIBLE
//            mBinding.dlNoTxt.visibility = View.GONE
//            mBinding.multiHead.serviceLabelDl.text = dlNo.toString().trim()
//            mBinding.multiHead.serviceLabelDl.paintFlags =  mBinding.multiHead.serviceLabelDl.paintFlags or Paint.UNDERLINE_TEXT_FLAG
//        } else {
//          //  mBinding.headerLayout.headerFile.visibility = View.VISIBLE
//            mBinding.multiHead.mvvmHeaderInner.visibility = View.GONE
//            mBinding.headerLayout.serviceLabel.text = sarthiSession.getName()
//        }
    }

    @SuppressLint("SimpleDateFormat")
    fun formatdate(fdate: String?): String? {
        //Log.e("slot-dob", fdate.toString())
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
        val d = SimpleDateFormat(MultiServiceConstants.dd_slash)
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
        mBinding.slotsListRv.layoutManager = LinearLayoutManager(this)

        viewModel = ViewModelProvider(this).get(DlSlotsVM::class.java)
        mBinding.lifecycleOwner = this

        if (intent != null) {


            try {
                if (intent != null) {

                    mApplNo = intent.getStringExtra(EXTRA_ST_SIGN_APPNO).toString()
                    mApplDob = formatdate(intent.getStringExtra(EXTRA_ST_SIGN_DOB).toString())
                    lastEndorseRTOCode = intent.extras?.get(MultiServiceConstants.lastEndorseRTOCode).toString()

                    dlDetails = intent.extras?.getSerializable(EXTRA_ST_DL_DETAILS) as DldetobjX

                    dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
                    dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
                    Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
                    dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX
                    lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String
                    lastEndorseState = intent.getStringExtra(MultiServiceConstants.lastEndorsedState) as String
                    lastEndorseStateCode = intent.getStringExtra(MultiServiceConstants.lastEndorseStateCode) as String

                    mBinding.dlNoTxt.text = MultiServiceConstants.DL_No + dlDetails.bioObj.bioDlno


                    if (dlDetails.bioImgObj?.biPhoto.isNullOrEmpty()) {
                        mBinding.headerLayout.roundCardView.visibility = View.INVISIBLE
                    } else {
                        mBinding.headerLayout.roundCardView.visibility = View.VISIBLE
                        mBinding.headerLayout.ivReportTrafficViolationIcon.setImageBitmap(Utility.decodeBase64Bitmap(dlDetails.bioImgObj?.biPhoto))
                    }


                    //mBinding.selectService.text = sarthiSession.getName()

//                    if (dlDetails.bioImgObj?.biPhoto == null) {
//                        mBinding.roundCardView.visibility = View.GONE
//                        mBinding.iconImage.visibility = View.VISIBLE
//                    } else {
//                        mBinding.roundCardView.visibility = View.VISIBLE
//                        mBinding.iconImage.visibility = View.GONE
//                        mBinding.ivReportTrafficViolationIcon.setImageBitmap(
//                            Utility.decodeBase64Bitmap(dlDetails.bioImgObj!!.biPhoto)
//                        )
//                    }
                }

                if (CheckConnection.checkForInternet(this)) {

                    checkAppDetails(this)

                    viewModel.getApplDtDet.observe(this) {

                        try{
                            pDialog.dismiss()

                            var obj = JSONObject(it.toString())

                            var status_code = obj.getString(MultiServiceConstants.status_code)

                            if (status_code == MultiServiceConstants.DZ) {

                                var aapDetails = obj.getJSONArray(MultiServiceConstants.Applcnt_Details)

                                for (i in 0 until aapDetails.length()) {

                                    val jObj = aapDetails.getJSONObject(i)

                                    if (jObj.getString(MultiServiceConstants.rtoCd).isNullOrEmpty()) {

                                    } else {
                                        rtoCdNew = jObj.getString(MultiServiceConstants.rtoCd)

                                        checkAppSlots(this, rtoCdNew)

                                        viewModel.getSlotDet.observe(this) {

                                            try {
                                                pDialog.dismiss()

                                                var slots = JSONObject(it.toString())

                                                var slot_status_code = slots.getString(MultiServiceConstants.status_code)

                                                if (slot_status_code.equals(MultiServiceConstants.DZ, true)) {

                                                    val ja_data = slots.getJSONArray(MultiServiceConstants.Slot_Details)

                                                    for (i in 0 until ja_data.length()) {

                                                        val jObj = ja_data.getJSONObject(i)

                                                        if (jObj.getInt(MultiServiceConstants.avalableSeats) > 0) {

                                                            val mp = SlotDet()

                                                            mp.quotadt = jObj.getString(MultiServiceConstants.quotadt)
                                                            mp.timeForDisp = jObj.getString(MultiServiceConstants.timeForDisp)
                                                            mp.avalableSeats = jObj.getInt(MultiServiceConstants.avalableSeats)
                                                            mp.qaflag = jObj.getBoolean(MultiServiceConstants.qaflag)
                                                            mp.qcflag = jObj.getBoolean(MultiServiceConstants.qcflag)
                                                            mp.slotNo = jObj.getInt(MultiServiceConstants.slotNo)
                                                            mp.hflag = jObj.getBoolean(MultiServiceConstants.hflag)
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

                                            }catch (e : Exception){
                                                pop_up_save(langSession.getPrefsData(
                                                    LanguageConstants.SERVICE_NOT_AVAIL,
                                                    getString(R.string.unable_to_get_details)))
                                                //pop_up_save("Something went wrong, Please try after some time.")
                                            }
                                        }
                                    }
                                }
                            }else{
                                try{
                                    var status_desc = obj.getString(MultiServiceConstants.status_desc)
                                    pop_up_save(status_desc)
                                }catch ( e : Exception){
                                    pop_up_save(langSession.getPrefsData(LanguageConstants.SERVICE_NOT_AVAIL,
                                        getString(R.string.unable_to_get_details)))
                                    //pop_up_save("Something went wrong, Please try after some time.")
                                }

                            }

                        }catch (e : Exception){
                            pop_up_save(langSession.getPrefsData(LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)))
                            //pop_up_save("Something went wrong, Please try after some time.")
                        }
                    }

                } else {
                    Toast.makeText(
                        applicationContext,
                        langSession.getPrefsData(LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                            getString(R.string.kindly_check_your_internet_connection)),
                        Toast.LENGTH_SHORT
                    ).show()

                    //Toast.makeText(applicationContext,"Please Check Your Internet connection",  Toast.LENGTH_LONG).show()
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
                            //showSnackBarQuick("You can't select previous date.", mBinding.root)
                            showSnackBarQuick(langSession.getPrefsData(LanguageConstants.previous_date,
                                getString(R.string.prev_date)), mBinding.root)
                        }/*else if (!isCurrentMonth){
                        Log.d("month", ""+ today[Calendar.MONTH] +"-"+ tapedDay[Calendar.MONTH])
                    }*/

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
            val inputFormat = MultiServiceConstants.dd_MM_yyyy
            val OutPutFormat = MultiServiceConstants.yyyy_slash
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
            } /*else {
                val slot = convertedDate?.let { it1 ->
                    SlotsEvent(
                        it1,
                        resources.getDrawable(R.drawable.dl_slots_gray)
                    )
                }
                slot?.let { it1 -> mEvents.add(it1) }
            }*/
        }

        Log.d("size", mEvents.size.toString())
        setCalenderView()
    }

    fun formatDate(dateToFormat: String, inputFormat: String?, outputFormat: String?): Date? {
        try {
            val format = SimpleDateFormat(MultiServiceConstants.yyyy_slash)

            //Log.d("DATE", "Input Date Date is $dateToFormat")
            val convertedDate = SimpleDateFormat(outputFormat).format(
                SimpleDateFormat(inputFormat).parse(dateToFormat)
            )

            //Log.d("DATE", "Output Date is $convertedDate")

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
        mBinding.slotsListRv.adapter = adapter

    }

    private fun getCustomizedList(tapedDay: Calendar): ArrayList<SlotDet> {
        val todayDate = SimpleDateFormat(MultiServiceConstants.yyyyMMdd).format(Calendar.getInstance().timeInMillis)

        val selectedDate = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy).format(tapedDay.timeInMillis)
        val forCustomDateView = SimpleDateFormat(MultiServiceConstants.EEE_d).format(tapedDay.timeInMillis)
        val forCustomDay = SimpleDateFormat(MultiServiceConstants.EEEE).format(tapedDay.timeInMillis)

        mBinding.dateAndMonthLabel.text = forCustomDateView
        if (todayDate.equals(selectedDate)) {
            mBinding.dayOfMonthTv.text = MultiServiceConstants.Today
        } else {
            mBinding.dayOfMonthTv.text = forCustomDay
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
                var sdString = langSession.getPrefsData(LanguageConstants.LABEL_SURE_TO_BOOK_SLOT + slot_nu + " on " + slot_nu,
                    MultiServiceConstants.sure_to_book_slot)

                pop_up_confirm(sdString!!, mDate, slot_nu, pos)
            } else if (items[pos].avalableSeats == 0) {
                showSnackBarQuick(langSession.getPrefsData(LanguageConstants.LABEL_SLOTS_NOT_AVL,""), mBinding.root)
            }
        } else {
            Toast.makeText(
                applicationContext,
                langSession.getPrefsData(LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                    getString(R.string.kindly_check_your_internet_connection)),
                Toast.LENGTH_SHORT
            ).show()

        }

    }

    private fun goToFinalPage(pos: Int): Intent {
        val intent = Intent(this, DlSlotsAcknowActivity::class.java)

        intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
        intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
        intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)

        /*
                dlNo = intent.getStringExtra("DL").toString()
                dob = intent.getStringExtra("dob").toString()
                Mobile_no = intent.getStringExtra("Mobile_no").toString()
                dlDetails = intent.getSerializableExtra("DLDetails") as DldetobjX
                lastEndorseRto = intent.getStringExtra("lastEndorsedRTO") as String
                lastEndorseState = intent.getStringExtra("lastEndorsedState") as String
                lastEndorseStateCode = intent.getStringExtra("lastEndorseStateCode") as String
        */

        intent.putExtra(MultiServiceConstants.slot_date, items[pos].quotadt)
        intent.putExtra(MultiServiceConstants.slot_time, items[pos].timeForDisp)
        return intent
    }

    fun makeDateRanges(): ArrayList<SlotsEvent> {
        if (lastDate?.after(initialDate) == true) {
            start = initialDate
            end = lastDate
        } else {
            start = lastDate
            end = initialDate
        }
        val eventObjectses: ArrayList<SlotsEvent> = ArrayList()
        val gcal = GregorianCalendar()
        gcal.time = start
        while (!gcal.time.after(end)) {
            val d = gcal.time
            gcal.add(Calendar.DATE, 1)
        }
        return eventObjectses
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
            pDialog.setMessage(langSession.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
            pDialog.show()
            pDialog.setCancelable(false)
            pDialog.setCanceledOnTouchOutside(false)

            viewModel.getSlotDet(rtoCd.trim(), MultiServiceConstants.ZERO, MultiServiceConstants.ZERO)

        } catch (e: java.lang.Exception) {
            e.printStackTrace()
            //Log.d("checkAppSlots", e.localizedMessage)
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
            pDialog.setMessage(langSession.getPrefsData(LanguageConstants.label_challan_please_wait,MultiServiceConstants.pls_wait))
            pDialog.show()
            pDialog.setCancelable(false)
            pDialog.setCanceledOnTouchOutside(false)

            viewModel.insSltDet(rtoCdNew!!.toString().trim(), app_number!!, mDate, ""
                    + slot_nu, MultiServiceConstants.ZERO, MultiServiceConstants.ZERO)

            viewModel.insSltDet.observe(this) {

                try {
                    pDialog.dismiss()

                    //Log.d("save_slot", it.toString())

                    var saveSlot = JSONObject(it.toString())
                    var status_code = saveSlot.getString(MultiServiceConstants.status_code)

                    if (status_code.equals(MultiServiceConstants.DZ, true)) {
                        popUpNextPage(langSession.getPrefsData(LanguageConstants.LABEL_DL_SERVICE_INSTERED,
                            getString(R.string.dl_ll)),
                            forNextMoth
                        )
                    } else {
                        pop_up_save(saveSlot.getString(MultiServiceConstants.status_desc))
                    }

                } catch (e: Exception) {
                    pop_up_save(langSession.getPrefsData(LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)))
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
            LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par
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
    }

    private fun pop_up_confirm(message: String, mDate: String, slot_nu: Int, forNextMoth: Int) {
        sarathiCustomDailog(langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, getString(R.string.app_name))!!, message, 0) {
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
        message?.let { sarathiCustomDailog(langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN,
            getString(R.string.app_name))!!, it, 1,
            langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!) {} }
    }

    private fun pop_up_save_dialog(context: Context?, message: String?) {
        message?.let {
            sarathiCustomDailog(langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN,
                getString(R.string.app_name))!!, it, 1,
                langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!) {
                finish()
            }
        }
    }

}

