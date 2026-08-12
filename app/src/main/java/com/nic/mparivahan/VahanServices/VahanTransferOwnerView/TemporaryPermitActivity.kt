package com.nic.mparivahan.VahanServices.VahanTransferOwnerView

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.format.DateFormat
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_tempPermit_ativity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicateFitnessService
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.Doclist
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessReprositry.VahanDupFitnessRespository
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFactoryFitnessCertificate
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFitessViewModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.PermitAdapter.TemPermitPeriodAdapter
import com.nic.mparivahan.VahanServices.DuplicateFitness.PermitAdapter.TemPermitPeriodModeAdapter
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.PassangerResultActivity
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.SubmitForTempPermit
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.VaSplPassengerdto
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.TempPermit_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.getPeriodMode
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.TemporaryPermitActivityBinding
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList

class TemporaryPermitActivity : AppCompatActivity() {

    lateinit var binding: TemporaryPermitActivityBinding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var fitnessDraftViewModle: VahanFitessViewModle
    lateinit var fitnessService: DuplicateFitnessService
    lateinit var pDialog: ProgressDialog
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false

    var cal = Calendar.getInstance()
    lateinit var formated_date: String
    lateinit var languageKeySession: LanguageKeySession
    var list = ArrayList<Doclist>()
    lateinit var periodMode: String
    var passangeList: ArrayList<VaSplPassengerdto> = ArrayList()
    var isPassangerListAttach: Boolean = false

    override fun onBackPressed() {
        //super.onBackPressed()
        VUtility.exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.temporary_permit_activity)
        binding = TemporaryPermitActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        retrofitService = VahanProService.getInstance(this)
        fitnessService = DuplicateFitnessService.getInstance(this)
        languageKeySession = LanguageKeySession(this)
        vahan_tempPermit_ativity(this, binding)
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
        viewModel =
            ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService)))[VahanProViewModle::class.java]
        fitnessDraftViewModle = ViewModelProvider(
            this,
            VahanFactoryFitnessCertificate(VahanDupFitnessRespository(fitnessService))
        )[VahanFitessViewModle::class.java]

        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails

        languageKeySession = LanguageKeySession(this)
        val service_name = VContant.service_name(this, TempPermit_PURPOSE_CODE)
        binding.tempHeader.vahanServiceLable.text = service_name
        binding.vehicleNumberTv.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        ) + " " + rc_number

        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        binding.vehicleView.paintFlags = binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        binding.vehicleView.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
            startActivity(intent)
        }

        try {
            pDialog.show()
            fitnessDraftViewModle.getTempPermitDetails(
                this,
                rc_number,
                rcdetails.state_cd,
                rcdetails.rc_off_cd
            )
        } catch (e: Exception) {
            e.printStackTrace()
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
                binding.firDateTv.text = sdf.format(cal.time)

                pDialog.show()
                fitnessDraftViewModle.calValidDetails(
                    this,
                    rcdetails.state_cd.toString(),
                    formated_date,
                    binding.periodmodespin.selectedItem.toString(),
                    binding.period.selectedItem.toString()
                )
            }


        binding.periodmodespin.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                    // periodMode=

                    if (binding.periodmodespin.selectedItemPosition == 0) {

                    } else if (binding.periodmodespin.selectedItem.toString()
                            .equals("Days", true)
                    ) {
                        val daysList = VContant.getdays()
                        daysList.add(0, "Select Days")
                        val periodAdapter = TemPermitPeriodAdapter(applicationContext, daysList)
                        binding.period.adapter = periodAdapter
                        binding.firDateTv.text = ""
                        binding.validUpto.text = ""
                        binding.linearValidupto.visibility = View.GONE
                        binding.validUpto.visibility = View.GONE
                    } else if (binding.periodmodespin.selectedItem.toString()
                            .equals("Weeks", true)
                    ) {
                        val daysList = VContant.getweeks()
                        daysList.add(0, "Select Weeks")
                        val periodAdapter = TemPermitPeriodAdapter(applicationContext, daysList)
                        binding.period.adapter = periodAdapter
                        binding.firDateTv.text = ""
                        binding.validUpto.text = ""
                        binding.linearValidupto.visibility = View.GONE
                        binding.validUpto.visibility = View.GONE

                    } else if (binding.periodmodespin.selectedItem.toString()
                            .equals("Months", true)
                    ) {
                        val daysList = VContant.getmonths()
                        daysList.add(0, "Select Months")
                        val periodAdapter = TemPermitPeriodAdapter(applicationContext, daysList)
                        binding.period.adapter = periodAdapter
                        binding.firDateTv.text = ""
                        binding.validUpto.text = ""
                        binding.linearValidupto.visibility = View.GONE
                        binding.validUpto.visibility = View.GONE
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }

        binding.period.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                // periodMode=

                binding.firDateTv.text = ""
                binding.validUpto.text = ""
                binding.linearValidupto.visibility = View.GONE
                binding.validUpto.visibility = View.GONE
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }


        // for goods type -->
        binding.naturGoodSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)

                    if (binding.naturGoodSpinner.selectedItemPosition == 0) {

                    } else {
                        pDialog.show()
                        fitnessDraftViewModle.forGoodsType(
                            this@TemporaryPermitActivity,
                            binding.naturGoodSpinner.selectedItem.toString(),
                            rcdetails.state_cd.toString()
                        )
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }


        binding.firDateTv.setOnClickListener {

            try {
                if (binding.periodmodespin.selectedItemPosition == 0) {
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
                    val datePickerDialog = DatePickerDialog(
                        this,
                        dateSetListener,
                        // set DatePickerDialog to point to today's date when it loads up
                        cal.get(Calendar.YEAR),
                        cal.get(Calendar.MONTH),
                        cal.get(Calendar.DAY_OF_MONTH)
                    )

                    // datePickerDialog.datePicker.minDate = System.currentTimeMillis()
                    datePickerDialog.datePicker.minDate = System.currentTimeMillis()
                    datePickerDialog.show()
                    datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE)
                        .setTextColor(Color.BLACK)
                    datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE)
                        .setTextColor(Color.RED)

                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        fitnessDraftViewModle.tempDetailsLiveData.observe(this) {
            try {
                pDialog.dismiss()
                if (it.apiMessage?.statusCode == 200) {
                    binding.office.text = it.data?.allotmentOffice
                    val periodMode = it.data?.periodMode
                    periodMode?.add(0, "Select Period Mode")
                    val periodModeAdapter = TemPermitPeriodModeAdapter(this, periodMode)
                    binding.periodmodespin.adapter = periodModeAdapter

                    val natureOfGoods = it.data?.natureOfGoods
                    natureOfGoods?.add(0, "Select Nature of Goods")
                    val natureAdapter = TemPermitPeriodModeAdapter(this, natureOfGoods)
                    binding.naturGoodSpinner.adapter = natureAdapter

                    if (it.data?.goodsType == null) {
                        val Goods = ArrayList<String>()
                        Goods.add(0, "Select Goods")
                        val goodsAdapter = TemPermitPeriodModeAdapter(this, Goods)
                        binding.GoodSpinner.adapter = goodsAdapter
                    } else {
                        val Goods = it.data.goodsType as ArrayList<String>
                        Goods.add(0, "Select Goods")
                        val goodsAdapter = TemPermitPeriodModeAdapter(this, Goods)
                        binding.GoodSpinner.adapter = goodsAdapter
                    }

                    val journeyArray = it.data?.purposeOfJourny
                    journeyArray?.add(0, "Select Journey")
                    val journeyAdapter = TemPermitPeriodModeAdapter(this, journeyArray)
                    binding.journySpinner.adapter = journeyAdapter

                    val serviceType = it.data?.vmServiceType
                    serviceType?.add(0, "Select Service Type")
                    val serviceTypeAdapter = TemPermitPeriodModeAdapter(this, serviceType)
                    binding.serviceType.adapter = serviceTypeAdapter


                    if (it.data?.tmConfigurationTempPmt?.passengerListTemp.equals("true", true)) {
                        isPassangerListAttach = true
                        binding.addPasander.visibility = View.VISIBLE
                    } else {
                        isPassangerListAttach = false
                        binding.addPasander.visibility = View.GONE
                    }

                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


        fitnessDraftViewModle.tempDetailsLiveDataError.observe(this)
        {
            pDialog.dismiss()
            // Log.e("Duplicate Reason Errr", it.toString())
        }

        //for getting upto validity of temp permit --
        fitnessDraftViewModle.calValidityLiveData.observe(this) {
            pDialog.dismiss()
            if (it.apiMessage.statusCode == 200) {
                binding.linearValidupto.visibility = View.VISIBLE
                binding.validUpto.visibility = View.VISIBLE
                binding.validUpto.text = VContant.formatdate1(it.data.validUpto)
            }
        }

        fitnessDraftViewModle.goodsTypeLiveData.observe(this)
        {
            pDialog.dismiss()
            if (it.apiMessage.statusCode == 200) {
                val Goods = it.data.goodsType as ArrayList<String>
                Goods.add(0, "Select Goods")
                val goodsAdapter = TemPermitPeriodModeAdapter(this, Goods)
                binding.GoodSpinner.adapter = goodsAdapter

            }

        }

        fitnessDraftViewModle.goodsTypeLiveDataError.observe(this)
        {
            pDialog.dismiss()
        }

        // submit request for duplicate Rc -- >
        binding.btnSubmit.setOnClickListener {
            var languageSession = LanguageKeySession(this)
            try {
                if (binding.periodmodespin.selectedItemPosition == 0) {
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
                } else if (binding.firDateTv.text.length <= 0) {
                    Toast.makeText(
                        this, languageKeySession.getPrefsData(
                            LanguageConstants.PLS_ENTERTEMPVALIDFROMDATE, this.getString(
                                R.string.please_select_form_date
                            )
                        ), Toast.LENGTH_LONG
                    ).show()
                } else if (binding.travelFrom.text.length <= 3) {
                    Toast.makeText(
                        this, languageKeySession.getPrefsData(
                            LanguageConstants.PLS_ENTERTEMPTRAVELFROM, this.getString(
                                R.string.please_enter_travel_from
                            )
                        ), Toast.LENGTH_LONG
                    ).show()
                } else if (binding.travelUpto.text.length <= 3) {
                    Toast.makeText(
                        this, languageKeySession.getPrefsData(
                            LanguageConstants.PLS_ENTERTEMPTRAVELUPTO, this.getString(
                                R.string.please_enter_travel_upto
                            )
                        ), Toast.LENGTH_LONG
                    ).show()
                } else if (binding.naturGoodSpinner.selectedItemPosition == 0) {
                    Toast.makeText(
                        this, languageKeySession.getPrefsData(
                            LanguageConstants.PLS_SELECTTEMPNATUREOFGOODS, this.getString(
                                R.string.please_select_nature_good
                            )
                        ), Toast.LENGTH_LONG
                    ).show()
                } else if (binding.GoodSpinner.selectedItemPosition == 0) {
                    Toast.makeText(
                        this, languageKeySession.getPrefsData(
                            LanguageConstants.PLS_SELECTTEMPGOODS, this.getString(
                                R.string.please_select_goods
                            )
                        ), Toast.LENGTH_LONG
                    ).show()
                } else if (binding.GoodSpinner.selectedItem.toString().equals(
                        "other",
                        ignoreCase = true
                    ) && binding.goodsdetails.text.toString().length < 3
                ) {
                    Toast.makeText(
                        this, languageKeySession.getPrefsData(
                            LanguageConstants.PLS_ENTERTEMPGOODSDETAILS, this.getString(
                                R.string.please_enter_goods_details
                            )
                        ), Toast.LENGTH_LONG
                    ).show()
                } else if (binding.routedescription.length() < 4) {
                    Toast.makeText(
                        this, languageKeySession.getPrefsData(
                            LanguageConstants.PLS_ENTERTEMPROUTEDESC, this.getString(
                                R.string.please_enter_valid_route_desc
                            )
                        ), Toast.LENGTH_LONG
                    ).show()
                } else if (binding.journySpinner.selectedItemPosition == 0) {

                    Toast.makeText(
                        this, languageKeySession.getPrefsData(
                            LanguageConstants.PLS_SELECTTEMPPURPOSEJOUENER, this.getString(
                                R.string.please_select_purpose_of_journey
                            )
                        ), Toast.LENGTH_LONG
                    ).show()
                } else if (binding.routeLength.text.length < 1) {
                    Toast.makeText(
                        this, languageKeySession.getPrefsData(
                            LanguageConstants.PLS_ENTERTEMPROUTELENGTH, this.getString(
                                R.string.please_enter_route_length
                            )
                        ), Toast.LENGTH_LONG
                    ).show()
                } else if (binding.serviceType.selectedItemPosition == 0) {
                    Toast.makeText(
                        this, languageKeySession.getPrefsData(
                            LanguageConstants.PLS_SELECTTEMPSERVICETYPE, this.getString(
                                R.string.please_select_service_type
                            )
                        ), Toast.LENGTH_LONG
                    ).show()
                } else if (isPassangerListAttach == true && passangeList.size < 1) {
                    Toast.makeText(
                        this, languageKeySession.getPrefsData(
                            LanguageConstants.PLS_ADDTEMPPASSENGER, this.getString(
                                R.string.please_add_passanger
                            )
                        ), Toast.LENGTH_LONG
                    ).show()
                } else {
                    pDialog.show()
                    Log.e("Valid Date", VContant.formatdate(binding.validUpto.text.toString()).toString())
                    val submitTemPermit = SubmitForTempPermit(
                        binding.office.text.toString(),
                        "",
                        binding.goodsdetails.text.toString(),
                        binding.naturGoodSpinner.selectedItem.toString(),
                        binding.GoodSpinner.selectedItem.toString(),
                        "",
                        Contstant.getCurrenTime(),
                        rcdetails.rc_off_cd?.toInt(),
                        binding.goodsdetails.text.toString(),
                        binding.period.selectedItem.toString().toInt(),
                        getPeriodMode(binding.periodmodespin.selectedItem.toString()),
                        TempPermit_PURPOSE_CODE.toInt(),
                        binding.journySpinner.selectedItem.toString(),
                        rcdetails.rc_regn_no.toString(),
                        binding.routedescription.text.toString(),
                        rcdetails.state_cd.toString(),
                        binding.travelFrom.text.toString(),
                        binding.travelUpto.text.toString(),
                        passangeList,
                        VContant.formatdate(binding.firDateTv.text.toString()).toString(),
                        VContant.formatdate(binding.validUpto.text.toString()).toString()
                    )

                    val gson = Gson()
                    //     Log.e ("TempRequest",gson.toJson(submitTemPermit))
                    fitnessDraftViewModle.forSubmitTheTempSubmit(this, gson.toJson(submitTemPermit))

                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        binding.addPasander.setOnClickListener {
            val intent = Intent(this, PassangerResultActivity::class.java)
            intent.putExtra("PassagerList", passangeList)
            intent.putExtra("SeatingCap", rcdetails.seat_cap.toString())
            getResult.launch(intent)

        }

        fitnessDraftViewModle.tempLiveData.observe(this) {
            pDialog.dismiss()
            if (DashUtils.is_Null(it.data?.applNo)) {
                validate(this, it.apiMessage?.developerMessage)
            } else {
                try {
                    val gson = Gson()
                    val taxJsonConString = gson.toJson(it.data)
                    //  Log.e("taxJsonConString",taxJsonConString)
                    val temPermitDraft = gson.fromJson(
                        taxJsonConString.toString(),
                        com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.Data::class.java
                    )
                    val intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                    intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.TEMPERMIT_CODE)
                    intent.putExtra(VContant.TEMPERMIT_CODE, temPermitDraft)
                    intent.putExtra(VContant.APP_NO, it.data?.applNo)
                    intent.putExtra("state_code", rcdetails.state_cd)
                    intent.putExtra("rc_number", rc_number)
                    intent.putExtra(VContant.PURPOSE_CODE, TempPermit_PURPOSE_CODE)
                    intent.putExtra("off_code", off_code)
                    intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("RcDetails", rcdetails)
                    intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                    intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                    startActivity(intent)
                    finish()
                } catch (e: Exception) {
                    e.printStackTrace()
                }

            }
        }

        fitnessDraftViewModle.tempLiveDataError.observe(this) {
            pDialog.dismiss()
        }

        fitnessDraftViewModle.dupPermitLiveDataError.observe(this) {
            pDialog.dismiss()
        }
        binding.tempHeader.mvvmBack.setOnClickListener {
            VUtility.exitAppPopUp(
                this,
                languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )
        }
    }

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val tv_title: TextView = d.findViewById(R.id.tv_title)
        txt_dialog.text = message

        val langSession = LanguageKeySession(context)
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))


        ok_button.setOnClickListener {
            d.dismiss()
            // finish()
        }
        d.show()
    }

    @SuppressLint("SetTextI18n")
    private val getResult =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        )
        {
            Log.e("Calling result...", "Running..")
            if (it.resultCode == 78) {
                passangeList =
                    it.data?.getSerializableExtra("input") as ArrayList<VaSplPassengerdto>
                // Log.e("value",value.toString())

                if (passangeList.size > 0) {
                    binding.addPasander.text = "View & Edit Passenger List"
                }
            }
        }


}