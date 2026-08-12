package com.nic.mparivahan.ClServicesMainScreens

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.format.DateFormat
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.ClServices.Factory.ClModeFactory
import com.nic.mparivahan.ClServices.Repository.ClDlRepo
import com.nic.mparivahan.ClServices.ViewModel.ClDlViewModel
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityClServicesMsBinding
import java.text.SimpleDateFormat
import java.util.*

class ClServicesMainScreen : AppCompatActivity() {

    private lateinit var clServiceBinding: ActivityClServicesMsBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession: SarthiSession

    lateinit var mClDlViewModel: ClDlViewModel
    lateinit var mClInter: ClInter

    var cal = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        mContext = this@ClServicesMainScreen
        clServiceBinding = DataBindingUtil.setContentView(this, R.layout.activity_cl_services_ms)

        initView()
        listener()
        ObserverValues()
        LanguageChange.clSearch(this, clServiceBinding)

        clServiceBinding.mvvmBack.setOnClickListener {
            finish()
        }

    }

    private fun initView() {

        langSession = LanguageKeySession(mContext)
        sarthiSession = SarthiSession(mContext)

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        clServiceBinding.serviceLabel.text = sarthiSession.getName()

        mClInter = ClInter.getInstance(mContext)

        mClDlViewModel = ViewModelProvider(
            this,
            ClModeFactory(ClDlRepo(mClInter))
        ).get(ClDlViewModel::class.java)

    }

    private fun listener() {

        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format(MultiServiceConstants.dd, cal.time) as String
                val month = DateFormat.format(MultiServiceConstants.MM, cal.time) as String
                val year = DateFormat.format(MultiServiceConstants.yyyy, cal.time) as String

                clServiceBinding.dlDob.text = "$day-$month-$year"
                //clServiceBinding.dlDob.text = "$year-$month-$day"
            }


        clServiceBinding.dlDob.setOnClickListener {

            val datePickerDialog = DatePickerDialog(
                this,
                dateSetListener,
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            )

            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)

        }

        clServiceBinding.btnReset.setOnClickListener {
            clServiceBinding.clNumber.setText("")
            clServiceBinding.dlDob.text = ""
        }
        clServiceBinding.btnSubmit.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {

                when {
                    clServiceBinding.clNumber.text.isEmpty() -> {

                        pop_up_msg(
                            langSession.getPrefsData(
                                LanguageConstants.pls_enter_con_lic_number,
                                getString(R.string.pls_enter_conductor_driving_license_number)
                            )
                        )
                    }
                    clServiceBinding.clNumber.text.length < 10 -> {
                        pop_up_msg(
                            langSession.getPrefsData(
                                LanguageConstants.DL_VALID_MSG,
                                getString(R.string.validate_message_dl)
                            )
                        )
                    }
                    clServiceBinding.dlDob.text.isEmpty() -> {
                        pop_up_msg(
                            langSession.getPrefsData(
                                LanguageConstants.KINDLY_ENTER_BD,
                                getString(R.string.please_enter_bd)
                            )
                        )
                    }
                    else -> {
                        val intent = Intent(this, ClDetails::class.java)
                        intent.putExtra(MultiServiceConstants.dlValue, clServiceBinding.clNumber.text.toString().trim())
                        intent.putExtra(
                                MultiServiceConstants.dobValue,
                            changeDlDateFun(clServiceBinding.dlDob.text.toString())
                        )
                        startActivity(intent)
                    }
                }
            } else {
                Toast.makeText(
                    mContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun ObserverValues() {


    }

    @SuppressLint("SimpleDateFormat")
    fun changeDlDateFun(date: String): String {
        return try {
            val inputFormat = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
            val outFormat = SimpleDateFormat(MultiServiceConstants.yyyyMMdd)
            outFormat.format(inputFormat.parse(date))
        } catch (e: Exception) {
            e.printStackTrace()
            changeDlDateFun(date)
        }
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par)
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, MultiServiceConstants.OK)

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

}