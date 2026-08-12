package com.nic.mparivahan.VahanServices

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageChange.Companion.slot_appointment_booking_activity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.VahanModel.*
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.databinding.VahanSlotBookingBinding
import java.time.LocalDate

import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.service_name
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.*
import com.nic.mparivahan.VahanServices.vahanCustomCalender.VahanCalendarCustomView
import org.json.JSONArray
import org.json.JSONObject
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList


class SlotAppointmentBookingActivity : AppCompatActivity(),
    SlotAdapter.OnDateSelected {
    lateinit var binding: VahanSlotBookingBinding

    private var selectedDate: LocalDate? = null
    private var unselectedDate: LocalDate? = null
    private var today = LocalDate.now()
    lateinit var slotAdapter: SlotAdapter
    lateinit var slotManager: RecyclerView.LayoutManager
    var slotList: MutableList<SlotAppointmentModel>? = ArrayList()

    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    var applNo: String = ""
    var stateCd: String = ""
    var offCd: String = ""
    var purCd: String = ""
    var rcNo: String = ""
    var paymentStatus: String = ""
    var vehicleClass: Int = 0
    var vehicleCat: String = ""
    var ownerName: String = ""
    var vehicleClassDes: String = ""
    var counterId: String? = null
    lateinit var pDialog: ProgressDialog

    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String

    /*
        For new calender adapter according to list
     */

    var availableDate: ArrayList<String> = ArrayList()
    var alreadyBookedDate: ArrayList<String> = ArrayList()
    var holidayDate: ArrayList<String> = ArrayList()
    var mEvents: ArrayList<CalenderSlotEvent> = ArrayList()

    lateinit var languageKeySession:LanguageKeySession

    @SuppressLint("RestrictedApi", "SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vahan_slot_booking)
        binding = VahanSlotBookingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        slot_appointment_booking_activity(this,binding)
        languageKeySession = LanguageKeySession(this)

        retrofitService = VahanProService.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageKeySession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_WAIT, "Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        //Log.e("Comming","slot")


        if (intent != null) {
            if (intent.hasExtra("appl_no")) {
                applNo = intent.getStringExtra("appl_no")!!
            }

            if (intent.hasExtra("stateCd")) {
                stateCd = intent.getStringExtra("stateCd")!!
            }
            if (intent.hasExtra("offCd")) {
                offCd = intent.getStringExtra("offCd")!!
            }

            if (intent.hasExtra("purCd")) {
                purCd = intent.getStringExtra("purCd")!!
            }

            if (intent.hasExtra("rcNo")) {
                rcNo = intent.getStringExtra("rcNo")!!
            }

            if (intent.hasExtra("vehicleClass")) {
                vehicleClass = intent.getIntExtra("vehicleClass", 0)
            }

            if (intent.hasExtra("vehicleCat"))
                vehicleCat = intent.getStringExtra("vehicleCat")!!

            if (intent.hasExtra("ownerName"))
                ownerName = intent.getStringExtra("ownerName")!!

            if (intent.hasExtra("vehicleClassDes"))
                vehicleClassDes = intent.getStringExtra("vehicleClassDes")!!

            if (intent.hasExtra("availableDates"))
                availableDate = intent.getStringArrayListExtra("availableDates")!!

            if (intent.hasExtra("alreadyBookedDates"))
                alreadyBookedDate = intent.getStringArrayListExtra("alreadyBookedDates")!!

            if (intent.hasExtra("holidayDeclareDates"))
                holidayDate = intent.getStringArrayListExtra("holidayDeclareDates")!!


            aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
            aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
            rc_number = intent.getStringExtra("RC").toString()
            if (intent.hasExtra("RcDetails")) {
                rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
            }


            binding.vehicleView.text = languageKeySession.getPrefsData(LanguageConstants.VIEW_VEHICLE_DETAILS, "View Vehicle Details")
            binding.vehicleNumber.text = languageKeySession.getPrefsData(LanguageConstants.VEHICLE_NUMBER,"Vehicle No. ") + ":" +  rc_number
            binding.serviceName.text = service_name(this,purCd)
            binding.vehicleView.paintFlags =
                binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG
            binding.vehicleView.setOnClickListener {

                val intent = Intent(this, VahanVehicleDetailsService::class.java)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_isFACELESS, false)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
            }


            prepareCalenderData()

        }
        initUI()


    }

    override fun onBackPressed()
    {
        VUtility.exitAppPopUp(this, languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
    }

    @SuppressLint("NewApi", "NotifyDataSetChanged", "SimpleDateFormat")
    private fun initUI() {

        viewModel =
            ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService))).get(
                VahanProViewModle::class.java
            )

        getCounterId()
        getPaymentStatus()

        val calender = Calendar.getInstance()
        calender.add(Calendar.DAY_OF_MONTH, 0)
        val date = calender.time
        Calendar.getInstance().add(Calendar.DAY_OF_MONTH, 0)
        val formatter = SimpleDateFormat("dd-MM-yyyy") //or use getDateInstance()
        val formatedDate = formatter.format(date)

        binding.tvCurrentDate.text = formatedDate
        binding.topHolder.mvvmBack.setOnClickListener {

            VUtility.exitAppPopUp(this, languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
        }
        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }

        slotManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        viewModel.slotAppointmentByDate.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            slotList = it
            if (slotList != null) {
                binding.slotList.visibility = View.VISIBLE
                binding.noSlotFoundTv.visibility = View.GONE
                slotAdapter = slotList?.let { SlotAdapter(it, this, languageKeySession) }!!
                binding.slotList.adapter = slotAdapter
                binding.slotList.layoutManager = slotManager

                slotAdapter.notifyDataSetChanged()

                if (slotList!!.isEmpty()) {
                    binding.clDayInfo.visibility = View.GONE
                } else {
                    binding.clDayInfo.visibility = View.VISIBLE
                }

                selectedDate?.let { it1 -> binding.calendarView.notifyDateChanged(it1) }
            }
        }

        getSlotDetailsByDate(formatedDate)

        viewModel.slotCounterIdData.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            counterId = it.value
        }

        viewModel.slotCounterIdError.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
        }


        viewModel.slotAppointmentByDateError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            if (!it.equals("Network Issue", true)) {
                binding.slotList.visibility = View.GONE
                binding.noSlotFoundTv.visibility = View.VISIBLE
                binding.noSlotFoundTv.text = it
            }
            unselectedDate = selectedDate
            selectedDate = null
            unselectedDate?.let { it1 -> binding.calendarView.notifyDateChanged(it1) }
        }

        viewModel.slotBookingSuccessResponse.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            if(!DashUtils.is_Null(it.value))
            {
                val intent = Intent(
                    this@SlotAppointmentBookingActivity,
                    SlotSuccessfulBookedActivity::class.java
                )
                intent.putExtra("appNo", applNo)
                intent.putExtra("apptId", it.value)
                intent.putExtra("stateCd", stateCd)
                intent.putExtra("offCd", offCd)
                startActivity(intent)
                finish()
            }
            else
            {

                if(DashUtils.is_Null(it.value))
                {
                    showSlotBookPopUp("Unable to book the appointment, Please try after some time  ")
                }
                else
                {
                    showSlotBookPopUp(it.value)
                }

            }
        }




        viewModel.slotBookingErrorResponse.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            if (it.equals("Error", true)) {
                Toast.makeText(this, getString(R.string.no_internet), Toast.LENGTH_SHORT).show()
            } else {
                showSlotBookPopUp(it)
            }
        }

        viewModel.checkSlotPaymentStatus.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            paymentStatus = it.value
        }

        viewModel.errorSlotPaymentStatus.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
        }

    }

    @SuppressLint("SetTextI18n")
    private fun showSlotBookPopUp(it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView
        val title = d.findViewById(R.id.tv_title) as TextView
        cancle.visibility = View.GONE
        ok_button.text = languageKeySession.getPrefsData(LanguageConstants.BTN_OK, "Ok")
        title.text = languageKeySession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.background = ContextCompat.getDrawable(this, R.drawable.shape_red)
        ok_button.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = it

        ok_button.setOnClickListener {
            d.dismiss()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun getPaymentStatus() {
        try {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            pDialog.dismiss()
            viewModel.checkPaymentStatusForSlot(this,applNo, purCd)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    override fun onDateSelected(position: Int, clickAble: Boolean) {
        showConfirmPopup(position)
    }

    @SuppressLint("SetTextI18n")
    private fun showConfirmPopup(position: Int) {
        val d = Dialog(this)
        d.setContentView(R.layout.new_slot_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView

        ok_button.text = languageKeySession.getPrefsData(LanguageConstants.BUTTON_CANCEL, "Cancel")
        cancle.text = languageKeySession.getPrefsData(LanguageConstants.BUTTON_PROCEED, "Proceed")

        ok_button.background = ContextCompat.getDrawable(this, R.drawable.shape_red)
        cancle.background = ContextCompat.getDrawable(this, R.drawable.green_shape_appoin)
        cancle.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = languageKeySession.getPrefsData(LanguageConstants.LABEL_PROCEED_SLOT_BOOKING, "Are you sure of proceeding future to book slot?")

        ok_button.setOnClickListener {
            d.dismiss()
        }

        cancle.setOnClickListener {
            d.dismiss()
            saveSlotAppointment(position)
        }
        d.show()
    }


    fun getSlotDetailsByDate(selectedDate: String) {
        pDialog.show()
        val services: ArrayList<String> = ArrayList()
        services.add(purCd)

        val slotAppointmentRequest = SlotAppointmentRequest(
            rcNo,
            applNo,
            stateCd,
            offCd,
            selectedDate,
            services
        )
        viewModel.getSlotAppointmentDetailsByDate(this,slotAppointmentRequest)
    }

    private fun getCounterId() {
        if (pDialog.isShowing)
        {
            pDialog.dismiss()
        }
        pDialog.show()
        viewModel.getCounterIdForSlotAppointment(this,stateCd, offCd,purCd)
    }


    private fun saveSlotAppointment(position: Int) {
        try {
            if (slotList!!.size > 0) {

                val jsonObj = JSONObject()
                jsonObj.put("state_cd", stateCd)
                jsonObj.put("off_cd", offCd)
                jsonObj.put("appt_id", "")
                jsonObj.put("day_of_week", slotList!![position].day_ofWeek)
                jsonObj.put("slot_id", slotList!![position].slot_id.toString())
                jsonObj.put("service_id", slotList!![position].slot__service_Id)
                jsonObj.put("counter_id", counterId)
                jsonObj.put("appl_no", applNo)
                jsonObj.put("regn_no", rcNo)
                jsonObj.put("appointment_dt", slotList!![position].selectApptDate)
                jsonObj.put("op_date", slotList!![position].selectApptDate)
                jsonObj.put("count_reschedule", "1")
                jsonObj.put("book_status", "N")
                jsonObj.put("service_descr", "")
                jsonObj.put("fit_officer", "")
                jsonObj.put("mobile_no", "0")
                jsonObj.put("paymemt_status", paymentStatus)
                jsonObj.put("op_dateas_date", "")
                jsonObj.put("op_date_release", "")
                jsonObj.put("new_appl_no", "")
                jsonObj.put("new_appointment_dt", "")
                jsonObj.put("vh_class", vehicleClass.toString())
                jsonObj.put("vch_catg", vehicleCat)
                jsonObj.put("owner_name", ownerName)
                jsonObj.put("vh_class_desc", vehicleClassDes)
                jsonObj.put("old_appointment_dt", "")
                jsonObj.put("shift_day_of_week", "")
                jsonObj.put("shift_slot_id", "")
                val array = JSONArray()
                array.put(jsonObj)

                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }

                pDialog.show()
                viewModel.saveSlotBooking(this,array)
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


    /* private fun checkSelectedDateBeforeAfter(d1: String?): Boolean {
         try {
             val today = Date()
             @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("dd-MM-yyyy")
             val date1 = d1?.let { sdf.parse(it) }
             if (today.before(date1)) {
                 return true
             }

             return false

         } catch (ex: ParseException) {
             ex.printStackTrace()
             return false

         } catch (ex: java.lang.Exception) {
             ex.printStackTrace()
             return false

         }
     }
 */

    /*private fun handleSelectedDate(dayText: String?, date: LocalDate) {
        if (!dayText.equals("")) {
            val message: String
            val key: String
            if (dayText?.toInt()!! <= 9) {
                message = "0" + dayText + " " + selectedDate?.let { monthYearFromDate(it) }
                *//*key = selectedDate?.year.toString() + "-" + selectedDate?.monthValue.toString() +
                        "-0" + (dayText).toString()*//*
                key = "0" + (dayText).toString() + "-" + selectedDate?.monthValue.toString() + "-" +
                        selectedDate?.year.toString()

            } else {
                message = dayText + " " + selectedDate?.let { monthYearFromDate(it) }
                *//*key = selectedDate?.year.toString() + "-" + selectedDate?.monthValue.toString() +
                        "-" + (dayText).toString()*//*

                key = (dayText).toString() + "-" + selectedDate?.monthValue.toString() +
                        "-" + selectedDate?.year.toString()
            }

            if (checkSelectedDateBeforeAfter(key)) {
                unselectedDate = date
                binding.tvCurrentDate.text = message
                getSlotDetailsByDate(key)
            } else {
                Toast.makeText(
                    this@SlotAppointmentBookingActivity,
                    "Please select future date to proceed",
                    Toast.LENGTH_SHORT
                ).show()
            }

        }

    }
*/
    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    /*
        Preparing data for custom calender according to dates
     */

    fun prepareCalenderData() {
        try {
            mEvents.clear()

            if (availableDate.size > 0) {
                for (i in 0 until availableDate.size) {
                    val inputFormat = "dd-MM-yyyy"
                    val outPutFormat = "yyyy/MM/dd"

                    val convertedDate = formatDate(availableDate[i], inputFormat, outPutFormat)

                    val slot = convertedDate?.let { it1 ->
                        CalenderSlotEvent(
                            it1,
                            resources.getDrawable(R.drawable.dl_slots_green)
                        )
                    }
                    slot?.let { it1 -> mEvents.add(it1) }
                }
            }

            if (alreadyBookedDate.size > 0) {
                for (j in 0 until alreadyBookedDate.size) {
                    val inputFormat = "dd-MM-yyyy"
                    val outPutFormat = "yyyy/MM/dd"

                    val convertedDate = formatDate(alreadyBookedDate[j], inputFormat, outPutFormat)

                    val slot = convertedDate?.let { it1 ->
                        CalenderSlotEvent(
                            it1,
                            resources.getDrawable(R.drawable.dl_slots_red)
                        )
                    }
                    slot?.let { it1 -> mEvents.add(it1) }
                }
            }

            if (holidayDate.size > 0) {
                for (k in 0 until holidayDate.size) {
                    val inputFormat = "dd-MM-yyyy"
                    val outPutFormat = "yyyy/MM/dd"

                    val convertedDate = formatDate(holidayDate[k], inputFormat, outPutFormat)

                    val slot = convertedDate?.let { it1 ->
                        CalenderSlotEvent(
                            it1,
                            resources.getDrawable(R.drawable.dl_slots_blue)
                        )
                    }
                    slot?.let { it1 -> mEvents.add(it1) }
                }
            }

            setCalenderView()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    @SuppressLint("SimpleDateFormat")
    private fun setCalenderView() {
        val parent = binding.customView.parent as ViewGroup
        parent.removeView(binding.customView)
        binding.layoutCalender.removeAllViews()
        binding.layoutCalender.orientation = LinearLayout.VERTICAL
        val customCalenderView = VahanCalendarCustomView(this, mEvents)
        val layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        customCalenderView.layoutParams = layoutParams
        binding.layoutCalender.addView(customCalenderView)

        customCalenderView.calendarGridView?.onItemClickListener =
            AdapterView.OnItemClickListener { parent, view, position, id ->
                if (parent != null) {
                    if (parent.adapter.getView(id.toInt(), view, parent).alpha == 0.4f) {
                    } else {
                        val today = Calendar.getInstance()
                        today.time = Date()
                        val tapedDay = Calendar.getInstance()
                        tapedDay.time = parent.adapter.getItem(id.toInt()) as Date
                        val sameDay = today[Calendar.DAY_OF_YEAR] == tapedDay[Calendar.DAY_OF_YEAR]

                        if (today.after(tapedDay) && !sameDay) {
                            Toast.makeText(
                                this,
                                languageKeySession.getPrefsData(LanguageConstants.LABEL_SELECT_PREVIOUS_SLOT_DATE, "You can't select the previous date."),
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        try {
                            val selectedDate = SimpleDateFormat("dd-MM-yyyy").format(tapedDay.timeInMillis)
                           // Log.v("Selected Date", selectedDate)

                            matchDateWithAvailableDate(selectedDate)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }

                    }
                }
            }
    }

    private fun matchDateWithAvailableDate(selectedDate: String) {
        var dateMatched = false
        if (availableDate.size>0){
            for (i in 0 until availableDate.size) {
                //Log.v("Date Available", availableDate[i])
                if (selectedDate == availableDate[i]){
                    dateMatched = true
                    break
                }
            }

            if (dateMatched){
                binding.tvCurrentDate.text = selectedDate
                getSlotDetailsByDate(selectedDate)
            }else {
                Toast.makeText(
                    this,
                    languageKeySession.getPrefsData(LanguageConstants.LABEL_SLOT_BOOKING_NOT_AVAILABLE, "Booking not available on this date"),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }else {
            Toast.makeText(
                this,
                languageKeySession.getPrefsData(LanguageConstants.LABEL_SLOT_BOOKING_NOT_AVAILABLE, "Booking not available on this date"),
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    /*val items: ArrayList<SlotDet> = ArrayList()
    private fun setUpAdapter(tapedDay: Calendar) {
        items.clear()
        items.addAll(getCustomizedList(tapedDay))

        adapter = SlotsAdapter(this, items, this)
        mBinding.slotsListRv.adapter = adapter

    }*/


    @SuppressLint("SimpleDateFormat")
    fun formatDate(dateToFormat: String, inputFormat: String?, outputFormat: String?): Date? {
        try {
            val format = SimpleDateFormat("yyyy/MM/dd")

         //   Log.d("DATE", "Input Date Date is $dateToFormat")
            val convertedDate = SimpleDateFormat(inputFormat).parse(dateToFormat)?.let {
                SimpleDateFormat(outputFormat).format(
                    it
                )
            }

        //    Log.d("DATE", "Output Date is $convertedDate")

            return convertedDate?.let { format.parse(it) };
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return null
    }


}