package com.nic.mparivahan.LLMainScreen

import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.format.DateFormat
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails.FetchLlDetails
import com.nic.mparivahan.LLServices.LlInterface
import com.nic.mparivahan.LLServices.LlModelFactory
import com.nic.mparivahan.LLServices.LlRepo
import com.nic.mparivahan.LLServices.LlViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityLlBinding
import java.util.*
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants

class LLMain : AppCompatActivity() {

   private lateinit var llServiceBinding: ActivityLlBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession: SarthiSession

    lateinit var mLlViewModel: LlViewModel
    lateinit var mLlInterface: LlInterface

    var cal = Calendar.getInstance()

    //lateinit var llDetails: LLDetail
    lateinit var llDetails: FetchLlDetails
    lateinit var state_Code: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        mContext = this@LLMain
        llServiceBinding = DataBindingUtil.setContentView(this, R.layout.activity_ll)

        initView()
        listener()
        ObserverValues()

        llServiceBinding.mvvmBack.setOnClickListener { 
            finish()
        }
        LanguageChange.llSearch(this, llServiceBinding)

    }

    private fun ObserverValues() {

        mLlViewModel.mGetllData.observe(this) {
            pDialog.dismiss()
            try {
                if(it.LLDetails[0].UC95_E06 == null){
                    if (it.LLDetails[0].status_code.equals(MultiServiceConstants.DZ, true)) {
                        llDetails = it
                        if (state_Code.equals(llDetails.State.stCd, true)) {
                            var intent = Intent(mContext, LlRto::class.java)
                            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                            startActivity(intent)
                        } else {
                            pop_up_msg(MultiServiceConstants.valid_ll_no + llDetails.State.StateName + MultiServiceConstants.space_State)
                        }
                    } else {
                        pop_up_msg(
                            langSession.getPrefsData(
                                LanguageConstants.NO_DETAIL_AVAILBALE,
                                getString(R.string.no_detals_avaliable)
                            )!!
                        )
                    }
                }else {
                    pop_up_msg(it.LLDetails[0].UC95_E06)
                }
            } catch (e: Exception) {
                Log.d("ll_response_err", e.toString())
                pop_up_msg(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_WENT_WRONG,
                        getString(R.string.something_please_try_after_some_time)
                    )!!
                )

            }
        }

        mLlViewModel.errorM.observe(this) {
            pDialog.dismiss()

            pop_up_msg(
                langSession.getPrefsData(
                    LanguageConstants.NO_DETAIL_AVAILBALE,
                    getString(R.string.no_detals_avaliable)
                )!!
            )


        }
    }

    private fun initView() {
        langSession = LanguageKeySession(mContext)
        sarthiSession = SarthiSession(mContext)

        llServiceBinding.serviceLabel.text = sarthiSession.getName()

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )

        pDialog.setCancelable(true)
        pDialog.setCanceledOnTouchOutside(true)

        state_Code = intent.getStringExtra(MultiServiceConstants.state_code).toString().trim()

        llServiceBinding.serviceLabel.text = sarthiSession.getName()

        mLlInterface = LlInterface.getInstance(mContext)

        mLlViewModel = ViewModelProvider(
            this,
            LlModelFactory(LlRepo(mLlInterface))
        ).get(LlViewModel::class.java)

    }


    private fun listener() {

        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format(MultiServiceConstants.dd, cal.getTime()) as String
                val month = DateFormat.format(MultiServiceConstants.MM, cal.getTime()) as String
                val year = DateFormat.format(MultiServiceConstants.yyyy, cal.getTime()) as String

                llServiceBinding.dlDob.text = "$day-$month-$year"
                //clServiceBinding.dlDob.text = "$year-$month-$day"
            }


        llServiceBinding.dlDob.setOnClickListener {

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

        llServiceBinding.btnReset.setOnClickListener {
            llServiceBinding.clNumber.setText("")
            llServiceBinding.dlDob.text = ""
        }

        llServiceBinding.btnSubmit.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {

                if (llServiceBinding.clNumber.text.isEmpty()) {
                    pop_up_msg(mContext.getString(R.string.pls_enter_learner_driving_license_number))
                } else if (llServiceBinding.clNumber.text.length < 10) {
                    pop_up_msg(mContext.getString(R.string.validate_message_dl))
                } else if (llServiceBinding.dlDob.text.isEmpty()) {
                    pop_up_msg(mContext.getString(R.string.please_enter_bd))
                } else {

                    pDialog.show()

                    mLlViewModel.getLlDetails(this@LLMain,
                        llServiceBinding.clNumber.text.toString(),
                        llServiceBinding.dlDob.text.toString(),
                        MultiServiceConstants.mob_SAR,
                        MultiServiceConstants.CON_PWD,
                        MultiServiceConstants.CON_IP,
                        MultiServiceConstants.sarathiservice
                    )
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