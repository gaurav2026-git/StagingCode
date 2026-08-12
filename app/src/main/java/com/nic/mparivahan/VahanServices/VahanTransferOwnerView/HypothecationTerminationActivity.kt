package com.nic.mparivahan.VahanServices.VahanTransferOwnerView

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.text.format.DateFormat
import android.view.View
import android.view.Window
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.Contstant.Companion.getCurrenTime
import com.nic.mparivahan.Conts.LanguageChange.Companion.hypothentication_termination_activity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils.Companion.dateformatrequest
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HPTRequestParamModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptDetailsModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptTerResponse
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanMandalAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.TalukaDtoResponseModal
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.VahanHypothecationTerminationBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class HypothecationTerminationActivity : AppCompatActivity() {
    lateinit var pDialog: ProgressDialog
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var binding: VahanHypothecationTerminationBinding
    lateinit var rc_number: String
    lateinit var off_code: String
    lateinit var rcdetails: NrvDetails
    var cal = Calendar.getInstance()
    lateinit var formated_date: String
    lateinit var htpmodle: HptDetailsModle
    var isFaceless: Boolean = false
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    lateinit var languageKeySession: LanguageKeySession
    lateinit var finalOffCodeValue: String


    override fun onBackPressed() {
        val languageSession = LanguageKeySession(this)
        VUtility.exitAppPopUp(
            this,
            languageSession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )

    }


    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vahan_hypothecation_termination)
        binding = VahanHypothecationTerminationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        hypothentication_termination_activity(this, binding)
        val languageSession = LanguageKeySession(this)

        retrofitService = VahanProService.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitService))
        )[VahanProViewModle::class.java]
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()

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
            binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        binding.vehicleView.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
            startActivity(intent)
        }

        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)

        if (isFaceless) {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        VContant.setVisbility(isFaceless, binding.rcInd.appMent)
        try {
            pDialog.show()
            viewModel.getHptDetails(this, rc_number)
            viewModel.getTalukaForAp(
                this,
                VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE,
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
                //    Log.e("Date-", day.toString())
                formated_date = "$year-$month-$day"

                //   Log.e("Date-", formated_date.toString())

                binding.financeUptoDate.text = sdf.format(cal.time)
            }

        binding.financeUptoDate.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                this,
                dateSetListener,
                // set DatePickerDialog to point to today's date when it loads up
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)

            )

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

        viewModel.newHtpDetailsForLiveData.observe(this) {
            pDialog.dismiss()
            try {
                if (it.apiMessage.statusCode == 200) {
                    htpmodle = it.data.hptdetails

                    val fncr_name = it.data.hptdetails.fncr_name.toString()
                    val fncr_add1 = it.data.hptdetails.fncr_add1.toString()
                    val fncr_add2 = it.data.hptdetails.fncr_add2.toString()
                    val fncr_add3 = it.data.hptdetails.fncr_add3.toString()
                    val fnr_date = it.data.hptdetails.from_dt.toString()
                    val hpt_type = it.data.hptdetails.hp_type.toString()

                    if (DashUtils.is_Null(hpt_type) || DashUtils.is_Null(fncr_name)) {
                        validation_pop_up(
                            this,
                            languageSession.getPrefsData(
                                LanguageConstants.UNABLE_TO_PROCESS_YOUR_REQUEST,
                                this.getString(R.string.unable_to_process_your_request)
                            )!!
                        )
                    } else {
                        if (!fncr_name.isNullOrEmpty()) {
                            binding.financerNameTv.text = fncr_name
                        } else {
                            binding.financerNameTv.text = "--"
                        }
                        if (!fncr_add1.isNullOrEmpty()) {
                            binding.financerAddTv.text = fncr_add1 + fncr_add2 + fncr_add3
                        }
                        if (!fnr_date.isNullOrEmpty()) {
                            binding.financeFromDateTv.text = sutils.dateformatSarthi(fnr_date)
                        }
                        if (!hpt_type.isNullOrEmpty()) {
                            binding.typeTv.text = hpt_type.toString()
                        }
                    }
                } else {
                    if (it.apiMessage.statusCode == 400) {
                        validation_pop_up(
                            this, it.apiMessage.developerMessage!!
                        )
                    } else {
                        try {
                            validation_pop_up(
                                this,
                                languageSession.getPrefsData(
                                    LanguageConstants.UNABLE_TO_PROCESS_YOUR_REQUEST,
                                    this.getString(R.string.unable_to_process_your_request)
                                )!!
                            )
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        viewModel.htpDetailsForLiveData.observe(this) {
            pDialog.dismiss()
            try {
                htpmodle = it

                val fncr_name = it.fncr_name.toString()
                val fncr_add1 = it.fncr_add1.toString()
                val fncr_add2 = it.fncr_add2.toString()
                val fncr_add3 = it.fncr_add3.toString()
                val fnr_date = it.from_dt.toString()
                val hpt_type = it.hp_type.toString()

                if (DashUtils.is_Null(hpt_type) || DashUtils.is_Null(fncr_name)) {
                    validation_pop_up(
                        this,
                        languageSession.getPrefsData(
                            LanguageConstants.UNABLE_TO_PROCESS_YOUR_REQUEST,
                            this.getString(R.string.unable_to_process_your_request)
                        )!!
                    )
                } else {
                    if (!fncr_name.isNullOrEmpty()) {
                        binding.financerNameTv.text = fncr_name
                    } else {
                        binding.financerNameTv.text = "--"
                    }
                    if (!fncr_add1.isNullOrEmpty()) {
                        binding.financerAddTv.text = fncr_add1 + fncr_add2 + fncr_add3
                    }
                    if (!fnr_date.isNullOrEmpty()) {
                        binding.financeFromDateTv.text = sutils.dateformatSarthi(fnr_date)
                    }
                    if (!hpt_type.isNullOrEmpty()) {
                        binding.typeTv.text = hpt_type.toString()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


        viewModel.htpDetailsForLiveDataError.observe(this) {
            pDialog.dismiss()
            try {
                validation_pop_up(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.UNABLE_TO_PROCESS_YOUR_REQUEST,
                        this.getString(R.string.unable_to_process_your_request)
                    )!!
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        binding.btnSubmit.setOnClickListener {
            if (binding.financeUptoDate.text.length < 2) {
                Toast.makeText(
                    this,
                    languageKeySession.getPrefsData(
                        LanguageConstants.PLEASE_SELECT_DATE,
                        this.getString(R.string.please_select_date)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.mandalLl.visibility == View.VISIBLE && binding.mandalSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    "Please select the mandal name",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                try {
                    finalOffCodeValue = off_code
                    if (binding.mandalLl.visibility == View.VISIBLE && binding.mandalSpinner.selectedItemPosition > 0) {
                        val mandalOffCd =
                            binding.mandalSpinner.selectedItem as TalukaDtoResponseModal
                        finalOffCodeValue = mandalOffCd.offCd.toString()
                    }
                    val hpt_request = HPTRequestParamModle(
                        " ",
                        htpmodle.fncr_add1,
                        htpmodle.fncr_add2,
                        htpmodle.fncr_add3,
                        htpmodle.fncr_district,
                        htpmodle.fncr_district,
                        htpmodle.fncr_name,
                        htpmodle.fncr_pincode,
                        htpmodle.fncr_state,
                        htpmodle.fncr_state,
                        "0",
                        "0",
                        "0",
                        "0",
                        htpmodle.from_dt,
                        " ",
                        htpmodle.hp_type,
                        " ",
                        finalOffCodeValue,
                        getCurrenTime(),
                        VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE,
                        rc_number,
                        "1",
                        rcdetails.state_cd,
                        dateformatrequest(binding.financeUptoDate.text.toString()),
                        "",
                        dateformatrequest(binding.financeUptoDate.text.toString()),
                        ""
                    )
                    viewModel.sendRequestForhtp(this, hpt_request)
                } catch (e: Exception) {
                    e.printStackTrace()
                }

            }
        }

        viewModel.htpResLiveData.observe(this) {
            pDialog.dismiss()

            try {
                if (it.appl_no.isNullOrEmpty()) {

                } else {

                    val vahanSession = VahanSession(this)
                    val hptDto: HptTerResponse = it
                    var dto: HptTerResponse? = null
                    if (isFaceless) {
                        dto = hptDto.copy(aadhaartxno = vahanSession.getAadharTran())

                    } else {
                        dto = hptDto.copy(aadhaartxno = " ")
                    }
                    val intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                    intent.putExtra(
                        VContant.NEXGEN_INTENT_CODE,
                        VContant.HYPOTHICATION_TERMINATION_CODE
                    )
                    intent.putExtra(VContant.HYPOTHICATION_TERMINATION_CODE, dto)
                    intent.putExtra(VContant.APP_NO, it.appl_no)
                    intent.putExtra("state_code", rcdetails.state_cd)
                    intent.putExtra("rc_number", rc_number)
                    intent.putExtra(PURPOSE_CODE, VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE)
                    intent.putExtra("off_code", finalOffCodeValue)
                    intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("RcDetails", rcdetails)
                    intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                    intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                    startActivity(intent)
                    finish()
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


        viewModel.htpResLiveDataError.observe(this) {
            pDialog.dismiss()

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


    fun validation_pop_up(context: Context, title: String) {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.mvvm_number_dialog)
        val body: TextView = dialog.findViewById(R.id.txt_dialog)
        body.text = title
        val yesBtn: TextView = dialog.findViewById(R.id.ok)
        yesBtn.setOnClickListener {
            dialog.dismiss()
            finish()
        }
        dialog.show()
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

}