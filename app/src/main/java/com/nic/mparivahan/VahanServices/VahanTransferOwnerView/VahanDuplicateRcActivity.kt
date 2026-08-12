package com.nic.mparivahan.VahanServices.VahanTransferOwnerView

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.text.format.DateFormat
import android.view.View
import android.widget.AdapterView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_duplicate_rc_activity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.DRcModle.DReasonResponseItem
import com.nic.mparivahan.VahanServices.DRcModle.DuprcDto
import com.nic.mparivahan.VahanServices.DRcModle.dulicateRcResponseModle
import com.nic.mparivahan.VahanServices.DRcModle.duprcDtoRequestModle
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanMandalAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanResonAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.TalukaDtoResponseModal
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.VahanDuplicateRcBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class VahanDuplicateRcActivity : AppCompatActivity() {

    lateinit var binding: VahanDuplicateRcBinding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var pDialog: ProgressDialog
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var cal = Calendar.getInstance()
    lateinit var formated_date: String
    var isFaceless: Boolean = false
    lateinit var languageKeySession: LanguageKeySession
    lateinit var finalOffCodeValue: String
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
        setContentView(R.layout.vahan_duplicate_rc)
        binding = VahanDuplicateRcBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_duplicate_rc_activity(this, binding)
        retrofitService = VahanProService.getInstance(this)
        languageKeySession = LanguageKeySession(this)

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitService))
        )[VahanProViewModle::class.java]
        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails

        if (isFaceless) {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        VContant.setVisbility(isFaceless, binding.rcInd.appMent)

        languageKeySession = LanguageKeySession(this)
        binding.vehicleNumberTv.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        ) + " " + rc_number


        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        binding.vehicleView.paintFlags =
            binding.vehicleView.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG
        binding.vehicleView.setOnClickListener {

            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        }

        try {
            pDialog.show()
            viewModel.getResonForDuplicate(this, VContant.DUPLICATE_RC_PURPOSE_CODE)
            viewModel.getTalukaForAp(
                this,
                VContant.DUPLICATE_RC_PURPOSE_CODE,
                rc_number,
                rcdetails.state_cd!!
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
            }

        binding.firDateTv.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                this,
                dateSetListener,
                // set DatePickerDialog to point to today's date when it loads up
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            )

            // datePickerDialog.datePicker.minDate = System.currentTimeMillis()
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()

            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)

        }

        viewModel.talukaResponseSucess.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            try {
                if (it.apiMessage.statusCode == 200) {
                    if (it.data.talukaEnabel) {
                        binding.mandalLl.visibility = View.VISIBLE
                        if (it.data.tmTalukDto.size > 0) {
                            val list = it.data.tmTalukDto
                            val selectItem =
                                TalukaDtoResponseModal(0, 0, "", "Select Mandal Name", 0, 0)
                            list.add(0, selectItem)
                            val adapter = VahanMandalAdapter(this, list)
                            binding.mandalSpinner.adapter = adapter
                        }
                    } else {
                        binding.mandalLl.visibility = View.GONE
                    }
                } else {
                    binding.mandalLl.visibility = View.GONE
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModel.talukaResponseFail.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            binding.mandalLl.visibility = View.GONE
        }

        viewModel.duplicateRcLiveData.observe(this) {

            //    Log.e("Duplicate Reason Rc", it.toString())
            pDialog.dismiss()
            try {
                if (it.size > 0) {
                    val list = it
                    val reson_item = DReasonResponseItem("Select Reason", null);
                    list.add(0, reson_item)

                    val reasonAdapter = VahanResonAdapter(this, list)
                    binding.reasonSpinner.adapter = reasonAdapter
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModel.duplicateRcLiveDataError.observe(this) {
            pDialog.dismiss()
        }

// reason spinner -- >
        binding.reasonSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    val value = binding.reasonSpinner.selectedItem as DReasonResponseItem
                    if (value.reason_desc.equals("OTHER", true) || value.reason_desc.equals(
                            "TORN",
                            true
                        )
                    ) {
                        binding.policeFirLayout.visibility = View.GONE
                    } else {
                        binding.policeFirLayout.visibility = View.VISIBLE
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }


// submit request for duplicate Rc -- >
        binding.btnSubmit.setOnClickListener {
            val languageSession = LanguageKeySession(this)
            try {
                val remark_txt = binding.remarkTv.text.toString()
                val firnumber = binding.firNoTv.text.toString()
                val fir_date = binding.firDateTv.text.toString()
                val police_station = binding.policeStationTv.text.toString()
                val reson_code = binding.reasonSpinner.selectedItem as DReasonResponseItem

                if (binding.reasonSpinner.selectedItemPosition == 0) {
                    Toast.makeText(
                        this,
                        languageSession.getPrefsData(
                            LanguageConstants.PLEASE_SELECT_THE_REASON,
                            this.getString(R.string.please_Select_the_reason)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()

                } else if (remark_txt.length < 3) {
                    Toast.makeText(
                        this,
                        languageSession.getPrefsData(
                            LanguageConstants.PLEASE_ENTER_THE_REMARK,
                            this.getString(R.string.please_enter_the_remark)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (firnumber.length < 3 && (reson_code.reason_desc.toString()
                        .equals("Lost", true) || reson_code.reason_desc.toString()
                        .equals("THEFT", true))
                ) {
                    Toast.makeText(
                        this,
                        languageSession.getPrefsData(
                            LanguageConstants.PLEASE_ENTER_THE_VALID_FIR_NO,
                            this.getString(R.string.please_enter_the_valid_fir_no)
                        ),
                        Toast.LENGTH_SHORT
                    )
                        .show()

                } else if (fir_date.length < 3 && (reson_code.reason_desc.toString()
                        .equals("Lost", true) || reson_code.reason_desc.toString()
                        .equals("THEFT", true))
                ) {
                    Toast.makeText(
                        this,
                        languageSession.getPrefsData(
                            LanguageConstants.PLEASE_ENTER_FIR_DATE,
                            this.getString(R.string.please_enter_fir_date)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()

                } else if (police_station.length < 3 && (reson_code.reason_desc.toString()
                        .equals("Lost", true) || reson_code.reason_desc.toString()
                        .equals("THEFT", true))
                ) {
                    Toast.makeText(
                        this,
                        languageSession.getPrefsData(
                            LanguageConstants.PLEASE_ENTER_POLICE_STATION,
                            this.getString(R.string.please_enter_police_station)
                        ),
                        Toast.LENGTH_SHORT
                    )
                        .show()

                } else if (binding.mandalLl.visibility == View.VISIBLE && binding.mandalSpinner.selectedItemPosition == 0) {
                    Toast.makeText(
                        this,
                        "Please select the mandal name",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    finalOffCodeValue = off_code
                    if (binding.mandalLl.visibility == View.VISIBLE && binding.mandalSpinner.selectedItemPosition > 0) {
                        val mandalOffCd =
                            binding.mandalSpinner.selectedItem as TalukaDtoResponseModal
                        finalOffCodeValue = mandalOffCd.offCd.toString()
                    }
                    pDialog.show()
                    val duprcDto = DuprcDto(
                        "",
                        0,
                        sutils.dateformatrequest(fir_date.toString()),
                        firnumber,
                        0,
                        " ",
                        0,
                        " ",
                        "",
                        finalOffCodeValue,
                        Contstant.getCurrenTime(),
                        police_station,
                        firnumber,
                        VContant.DUPLICATE_RC_PURPOSE_CODE.toInt(),
                        sutils.dateformatrequest(fir_date.toString()),
                        " ",
                        0,
                        reson_code.reason_desc.toString(),
                        rc_number,
                        rcdetails.state_cd.toString(),
                        "",
                        "",
                        "", rcdetails.rc_vh_class_cd!!.toInt()
                    )
                    val duplicateRcRequestModle = duprcDtoRequestModle(
                        "",
                        22,
                        duprcDto,
                        sutils.dateformatrequest(fir_date.toString()),
                        firnumber,
                        0,
                        "",
                        1,
                        "",
                        "",
                        finalOffCodeValue,
                        Contstant.getCurrenTime(),
                        police_station,
                        "",
                        VContant.DUPLICATE_RC_PURPOSE_CODE.toInt(),
                        "",
                        "",
                        0,
                        reson_code.reason_desc.toString(),
                        rc_number,
                        rcdetails.state_cd.toString(),
                        "",
                        "",
                        "",
                        rcdetails.rc_vh_class_cd!!.toInt()
                    )
                    viewModel.sendRequestForIssueOfDuplicateRc(this, duplicateRcRequestModle)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }



        viewModel.duplicateRcSubmitLiveData.observe(this) {

            pDialog.dismiss()
            if (it.appl_no.isNullOrEmpty()) {

            } else {
                val vahanSession = VahanSession(this)
                val dulicateRcResponseModle: dulicateRcResponseModle = it
                var dto: dulicateRcResponseModle? = null
                if (isFaceless) {
                    dto = dulicateRcResponseModle.copy(aadhaartxno = vahanSession.getAadharTran())
                } else {
                    dto = dulicateRcResponseModle.copy(aadhaartxno = "")
                }

                val intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.DUPLICATE_RC_CODE)
                intent.putExtra(VContant.DUPLICATE_RC_CODE, dto)
                intent.putExtra(VContant.APP_NO, it.appl_no)
                intent.putExtra("state_code", rcdetails.state_cd)
                intent.putExtra("rc_number", rc_number)
                intent.putExtra(VContant.PURPOSE_CODE, "3")
                intent.putExtra("off_code", finalOffCodeValue)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finish()
            }
        }


        viewModel.duplicateRcSubmitLiveDataError.observe(this) {

            pDialog.dismiss()
            //    Log.e("Duplicate Rc Error", it.toString())

        }

        binding.topHolder.mvvmBack.setOnClickListener {

            VUtility.exitAppPopUp(
                this,
                languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }


    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }
}