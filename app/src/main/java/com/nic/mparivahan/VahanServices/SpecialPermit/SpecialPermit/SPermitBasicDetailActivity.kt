package com.nic.mparivahan.VahanServices.SpecialPermit

import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.format.DateFormat
import android.view.View
import android.widget.AdapterView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicateFitnessService
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessReprositry.VahanDupFitnessRespository
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFactoryFitnessCertificate
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFitessViewModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.PermitAdapter.TemPermitPeriodAdapter
import com.nic.mparivahan.VahanServices.DuplicateFitness.PermitAdapter.TemPermitPeriodModeAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.databinding.ActivitySpBasicDetailsBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class SPermitBasicDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySpBasicDetailsBinding
    lateinit var fitnessDraftViewModle: VahanFitessViewModle
    lateinit var fitnessService: DuplicateFitnessService
    private var cal = Calendar.getInstance()
    lateinit var formated_date: String
    lateinit var pDialog: ProgressDialog
    lateinit var languageKeySession: LanguageKeySession
    private var serviceTypeArrayList: ArrayList<String> = java.util.ArrayList()
    private var natureOfGoodsArrayList: ArrayList<String> = java.util.ArrayList()
    private var periodModeSelectedValue = ""
    private var periodCountValue = ""
    private var validUpto = ""
    private var addPassengerEnable = false

    lateinit var rc_number:String
    lateinit var officeCode:String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySpBasicDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        languageKeySession = LanguageKeySession(this)
        fitnessService = DuplicateFitnessService.getInstance(this)

        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            languageKeySession.getPrefsData(
                LanguageConstants.label_challan_please_wait, this.getString(
                    R.string.loading_msg
                )
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        initUI()

        fitnessDraftViewModle.specialPermitDetailsLiveData.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            if (it.apiMessage!!.statusCode == 200) {
                if (it.data.allotmentOffice!!.isNotEmpty())
                    binding.allotmentOfficeValue.text = it.data.allotmentOffice
                serviceTypeArrayList = it.data.vmServiceType
                natureOfGoodsArrayList = it.data.natureOfGoods
                addPassengerEnable = it.data.tmConfigSpecialPermitDetails.passengerListSpl
                val periodMode = it.data.periodMode
                periodMode.add(0, "Select Period Mode")
                val periodModeAdapter = TemPermitPeriodModeAdapter(this, periodMode)
                binding.periodModeSpin.adapter = periodModeAdapter
            }
        }

        fitnessDraftViewModle.specialPermitDetailsDataError.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
        }

        fitnessDraftViewModle.calValidityLiveData.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
            try {
                if (it.apiMessage.statusCode == 200) {
                    validUpto = it.data.validUpto.toString()
                    val intent =
                        Intent(this@SPermitBasicDetailActivity, SPermitRouteActivity::class.java)
                    intent.putStringArrayListExtra("serviceType", serviceTypeArrayList)
                    intent.putStringArrayListExtra("natureOfGoods", natureOfGoodsArrayList)
                    intent.putExtra("validDate", binding.validDateFromValue.text.toString())
                    intent.putExtra("periodMode", periodModeSelectedValue)
                    intent.putExtra("periodCount", periodCountValue)
                    intent.putExtra("validUpto", validUpto)
                    intent.putExtra("addPassangerEnable", addPassengerEnable)
                    intent.putExtra("allotmentOffice", binding.allotmentOfficeValue.text.toString())
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("RcDetails", rcdetails)
                    intent.putExtra("off_code", off_code)
                    intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                    intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                    startActivity(intent)
                } else if (it.apiMessage.statusCode == 400) {
                    if (it.apiMessage.developerMessage.isNotEmpty()){
                        msgPopUp(this@SPermitBasicDetailActivity, it.apiMessage.developerMessage)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        fitnessDraftViewModle.calValidityLiveDataError.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
        }
    }

    private fun initUI()
    {
        val service_name = VContant.service_name(this, VContant.SPEICAL_PERMIT_PURPOSE_CODE)
        binding.topHolder.vahanServiceLable.text = service_name
        fitnessDraftViewModle = ViewModelProvider(
            this, VahanFactoryFitnessCertificate(
                VahanDupFitnessRespository(fitnessService)
            )
        )[VahanFitessViewModle::class.java]

        try
        {
            pDialog.show()
            fitnessDraftViewModle.getSpecialPermitDetails(
                applicationContext,
                rc_number,
                rcdetails.state_cd,
                rcdetails.rc_off_cd)
        } catch (e: Exception) {
            e.printStackTrace()
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
        }

        binding.btnNext.setOnClickListener {
            if (binding.validDateFromValue.text.isEmpty()) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.PLS_ENTERTEMPVALIDFROMDATE, this.getString(
                            R.string.please_select_form_date
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.periodModeSpin.selectedItemPosition == 0) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.PLS_SELECTTEMPPERIODMODE, this.getString(
                            R.string.pls_select_temp_period_mode
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.period.selectedItemPosition == 0) {

                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.PLEASE_SELECT_THE_PERIOD, this.getString(
                            R.string.please_select_the_period
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else {
                try {
                    pDialog.show()
                    fitnessDraftViewModle.calValidUptoSpPermit(
                        applicationContext,
                        rcdetails.state_cd.toString(),
                        formated_date,
                        binding.periodModeSpin.selectedItem.toString(),
                        binding.period.selectedItem.toString()
                    )
                } catch (e: Exception) {
                    e.printStackTrace()
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }
                }
            }
        }

        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val myFormat = "dd-MM-yyyy"
                val sdf = SimpleDateFormat(myFormat, Locale.US)
                val day = DateFormat.format("dd", cal.time) as String
                val month = DateFormat.format("MM", cal.time) as String
                val year = DateFormat.format("yyyy", cal.time) as String
                //   Log.e("Date-", day.toString())
                formated_date = "$year-$month-$day"
                //   Log.e("Date-", formated_date.toString())
                binding.validDateFromValue.text = sdf.format(cal.time)
            }

        binding.validDateFromValue.setOnClickListener {

            try {
                val datePickerDialog = DatePickerDialog(
                    this,
                    dateSetListener,
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
                )

                datePickerDialog.datePicker.minDate = System.currentTimeMillis()
                datePickerDialog.show()
                datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE)
                    .setTextColor(Color.BLACK)
                datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


        binding.periodModeSpin.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                    periodModeSelectedValue = adapterView.getItemAtPosition(i) as String

                    if (binding.periodModeSpin.selectedItemPosition == 0) {

                    } else if (binding.periodModeSpin.selectedItem.toString()
                            .equals("Days", true)
                    ) {
                        val daysList = VContant.getdays()
                        daysList.add(0, "Select Days")
                        val periodAdapter = TemPermitPeriodAdapter(applicationContext, daysList)
                        binding.period.adapter = periodAdapter
                    } else if (binding.periodModeSpin.selectedItem.toString()
                            .equals("Weeks", true)
                    ) {
                        val daysList = VContant.getweeks()
                        daysList.add(0, "Select Weeks")
                        val periodAdapter = TemPermitPeriodAdapter(applicationContext, daysList)
                        binding.period.adapter = periodAdapter

                    } else if (binding.periodModeSpin.selectedItem.toString()
                            .equals("Months", true)
                    ) {
                        val daysList = VContant.getmonths()
                        daysList.add(0, "Select Months")
                        val periodAdapter = TemPermitPeriodAdapter(applicationContext, daysList)
                        binding.period.adapter = periodAdapter
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }

        binding.period.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                periodCountValue = adapterView.getItemAtPosition(i) as String
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }
    }

    fun msgPopUp(context: Context, message: String?) {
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
}