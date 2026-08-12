package com.nic.mparivahan.VahanServices.FitnessCertificateRescheduleAppointment

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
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
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.CalenderSlotEvent
import com.nic.mparivahan.VahanServices.SlotAdapter
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.SlotAppointmentModel
import com.nic.mparivahan.VahanServices.VahanViewModel.SlotAppointmentRequest
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.vahanCustomCalender.VahanCalendarCustomView
import com.nic.mparivahan.databinding.FitnessAppointmentSlotActivityBinding
import org.json.JSONArray
import org.json.JSONObject
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.util.Calendar
import java.util.Date

class AppointmentSlotActivity : AppCompatActivity(), FitnessAppointmentSlotAdapter.OnDateSelected {

    private lateinit var binding: FitnessAppointmentSlotActivityBinding
    private lateinit var pDialog: ProgressDialog
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService

    /*
        For new calender adapter according to list
     */
    private var selectedDate: LocalDate? = null
    private var unselectedDate: LocalDate? = null
    private var availableDate: ArrayList<String> = ArrayList()
    private var alreadyBookedDate: ArrayList<String> = ArrayList()
    private var holidayDate: ArrayList<String> = ArrayList()
    private var mEvents: ArrayList<CalenderSlotEvent> = ArrayList()
    private lateinit var languageKeySession: LanguageKeySession
    lateinit var slotManager: RecyclerView.LayoutManager
    var slotList: MutableList<SlotAppointmentModel>? = ArrayList()
    lateinit var appointmentSlotAdapter : FitnessAppointmentSlotAdapter
    private lateinit var successModalClass: FitnessRescheduleAppointmentSuccessModal

    var counterId: String? = null
    var paymentStatus: String = ""

    @SuppressLint("NotifyDataSetChanged")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = FitnessAppointmentSlotActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        languageKeySession = LanguageKeySession(this)
        if (intent.hasExtra("modalClass"))
            successModalClass =
                intent.getSerializableExtra("modalClass") as FitnessRescheduleAppointmentSuccessModal
        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            languageKeySession.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_WAIT,
                "Please wait..."
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        initUI()
        prepareCalenderData()
        slotManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        viewModel.slotAppointmentByDate.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            slotList = it
            if (slotList != null) {
                binding.slotList.visibility = View.VISIBLE
                binding.noSlotFoundTv.visibility = View.GONE
                appointmentSlotAdapter = slotList?.let { FitnessAppointmentSlotAdapter(it, this, languageKeySession) }!!
                binding.slotList.adapter = appointmentSlotAdapter
                binding.slotList.layoutManager = slotManager

                appointmentSlotAdapter.notifyDataSetChanged()

                if (slotList!!.isEmpty()) {
                    binding.clDayInfo.visibility = View.GONE
                } else {
                    binding.clDayInfo.visibility = View.VISIBLE
                }

                selectedDate?.let { it1 -> binding.calendarView.notifyDateChanged(it1) }
            }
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
    }

    @SuppressLint("SimpleDateFormat")
    private fun initUI() {
        retrofitService = VahanProService.getInstance(this)
        viewModel =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(retrofitService))
            )[VahanProViewModle::class.java]

        getCounterId()
        getPaymentStatus()

        val calender = Calendar.getInstance()
        calender.add(Calendar.DAY_OF_MONTH, 0)
        val date = calender.time
        Calendar.getInstance().add(Calendar.DAY_OF_MONTH, 0)
        val formatter = SimpleDateFormat("dd-MM-yyyy") //or use getDateInstance()
        val formatedDate = formatter.format(date)

        binding.tvCurrentDate.text = formatedDate

        getSlotDetailsByDate(formatedDate)

    }

    private fun getCounterId() {
        if (pDialog.isShowing) {
            pDialog.dismiss()
        }
        pDialog.show()
        viewModel.getCounterIdForSlotAppointment(this,
            successModalClass.state_cd.toString(), successModalClass.off_cd.toString(), "2")
    }

    private fun getPaymentStatus() {
        try {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            pDialog.dismiss()
            viewModel.checkPaymentStatusForSlot(this, successModalClass.appl_no, "2")
        } catch (e: Exception) {
            e.printStackTrace()
        }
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
                                languageKeySession.getPrefsData(
                                    LanguageConstants.LABEL_SELECT_PREVIOUS_SLOT_DATE,
                                    "You can't select the previous date."
                                ),
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        try {
                            matchDateWithAvailableDate(tapedDay)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }

                    }
                }
            }
    }


    @SuppressLint("SimpleDateFormat")
    private fun matchDateWithAvailableDate(tapedDay: Calendar) {
        val todayDate =
            SimpleDateFormat(MultiServiceConstants.yyyyMMdd).format(Calendar.getInstance().timeInMillis)

        val selectedDate =
            SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy).format(tapedDay.timeInMillis)
        val forCustomDateView =
            SimpleDateFormat(MultiServiceConstants.EEE_d).format(tapedDay.timeInMillis)
        val forCustomDay =
            SimpleDateFormat(MultiServiceConstants.EEEE).format(tapedDay.timeInMillis)

        binding.tvCurrentDate.text = forCustomDateView
        if (todayDate.equals(selectedDate)) {
            binding.textView5.text = MultiServiceConstants.Today
        } else {
            binding.textView5.text = forCustomDay
        }

        getSlotDetailsByDate(selectedDate)
    }

    @SuppressLint("SimpleDateFormat")
    fun formatDate(dateToFormat: String, inputFormat: String?, outputFormat: String?): Date? {
        try {
            val format = SimpleDateFormat("yyyy/MM/dd")
            val convertedDate = SimpleDateFormat(inputFormat).parse(dateToFormat)?.let {
                SimpleDateFormat(outputFormat).format(
                    it
                )
            }
            return convertedDate?.let { format.parse(it) };
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return null
    }

    fun getSlotDetailsByDate(selectedDate: String) {
        pDialog.show()
        /*val services: ArrayList<String> = ArrayList()
        services.add("2")*/

        val slotAppointmentRequest = SlotAppointmentRequest(
            successModalClass.owner_dobj.regn_no,
            successModalClass.appl_no,
            successModalClass.owner_dobj.state_cd,
            successModalClass.off_cd.toString(),
            selectedDate,
            successModalClass.sel_services
        )
        viewModel.getSlotListForAppointmentDetails(this, slotAppointmentRequest)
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
        txt_dialog.text = languageKeySession.getPrefsData(
            LanguageConstants.LABEL_PROCEED_SLOT_BOOKING,
            "Are you sure of proceeding future to book slot?"
        )

        ok_button.setOnClickListener {
            d.dismiss()
        }

        cancle.setOnClickListener {
            d.dismiss()
            saveSlotAppointment(position)
        }
        d.show()
    }

    private fun saveSlotAppointment(position: Int) {
        try {
            if (slotList!!.size > 0) {

                val jsonObj = JSONObject()
                jsonObj.put("state_cd", successModalClass.state_cd)
                jsonObj.put("off_cd", successModalClass.off_cd)
                jsonObj.put("appt_id", "")
                jsonObj.put("day_of_week", slotList!![position].day_ofWeek)
                jsonObj.put("slot_id", slotList!![position].slot_id.toString())
                jsonObj.put("service_id", slotList!![position].slot__service_Id)
                jsonObj.put("counter_id", counterId)
                jsonObj.put("appl_no", successModalClass.appl_no)
                jsonObj.put("regn_no", successModalClass.owner_dobj.regn_no)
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
                jsonObj.put("vh_class", successModalClass.owner_dobj.vh_class)
                jsonObj.put("vch_catg", successModalClass.owner_dobj.vch_catg)
                jsonObj.put("owner_name", successModalClass.owner_dobj.owner_name)
                jsonObj.put("vh_class_desc", successModalClass.owner_dobj.vh_class_desc)
                jsonObj.put("old_appointment_dt", "")
                jsonObj.put("shift_day_of_week", "")
                jsonObj.put("shift_slot_id", "")
                val array = JSONArray()
                array.put(jsonObj)

                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }

                pDialog.show()
                viewModel.saveRescheduleFitnessSlotBooking(this,array)
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}