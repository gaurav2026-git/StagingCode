package com.nic.mparivahan.VahanServices.VahanApplicationStatus

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.ApplicationStatusModel.AppliByRcModle
import com.nic.mparivahan.VahanServices.VahanAdapter.ApplicationNoAdapter
import com.nic.mparivahan.VahanServices.VahanAppStatusInter
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationOtpRepository
import com.nic.mparivahan.VahanServices.VahanService.ApplicationServiceOtp
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplOtpViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplOtpViewFactory
import com.nic.mparivahan.databinding.ActivityApplStatusApplicationListBinding

class ApplStatusApplicationList : AppCompatActivity(), VahanAppStatusInter {

   lateinit var binding:ActivityApplStatusApplicationListBinding
    lateinit var applicationList:AppliByRcModle
    private lateinit var otpViewModel: ApplOtpViewModel
    private lateinit var otpRetrofitService: ApplicationServiceOtp

    lateinit var pDialog: ProgressDialog
    lateinit var application_no:String
    lateinit var rc_no:String
    lateinit var state_code:String


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_appl_status_application_list)
        binding =  ActivityApplStatusApplicationListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        var languageSession = LanguageKeySession(this)
        binding.applicationStatusHeader.vahanServiceLable.text =  languageSession.getPrefsData(
            LanguageConstants.LABEL_APPLICATION_STATUS,
            "Application Status"
        )

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        otpRetrofitService = ApplicationServiceOtp.getInstance(this)

        try
        {

            otpViewModel = ViewModelProvider(
                    this,
                    VahanApplOtpViewFactory(ApplicationOtpRepository(otpRetrofitService))
            ).get(ApplOtpViewModel::class.java)

            binding.listItem.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
            applicationList = intent.getSerializableExtra("current") as AppliByRcModle

            var list =   applicationList.`1`.currentlist
          //  Log.e("CurrentSize",list.size.toString())
            if(list.size>0)
            {
                var Adapter = ApplicationNoAdapter(list,this,this)
                binding.listItem.adapter = Adapter

            }

        }
        catch (e:Exception)
        {
            e.printStackTrace()

        }



        otpViewModel.applStatusResponseSuccess.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            try {
                if (it.transList.size > 0) {

                    val intent = Intent(this, VahanApplicationTransactionStatus::class.java)
                    intent.putExtra("transList", Gson().toJson(it.transList))
                    intent.putExtra("applicationNo", application_no)
                    intent.putExtra("ownerName", "--")
                    intent.putExtra("stateCd", state_code)
                    intent.putExtra("regNo", rc_no)
                    startActivity(intent)

                } else {
                    showErrorMsg("No application status found for this application no.")
                }
            }catch (e: Exception){
                e.printStackTrace()
                showErrorMsg(getString(R.string.service_unavable_please_try))
            }

        }

        otpViewModel.applStatusError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            showErrorMsg("No application status found for this application no.")
        }

        binding.applicationStatusHeader.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.applicationStatusHeader.nexGenHolder.setOnClickListener {
            finish()
        }



    }

    override fun onUpateListner(application_no: String?, position: Int,rcno:String)
    {
        rc_no = rcno

        callApplStatusApi(application_no.toString(),application_no.toString().substring(0, 2))

    }


    private fun callApplStatusApi(applNo: String, stateCd: String) {
        pDialog.show()
        application_no = applNo
        state_code = stateCd
        otpViewModel.getApplicationStatus(this,applNo, stateCd)
    }

    @SuppressLint("SetTextI18n")
    private fun showErrorMsg(it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView
        cancle.visibility = View.GONE
        ok_button.text = "Ok"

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


}