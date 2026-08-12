package com.nic.mparivahan.VahanServices.DownloadAppoinForms

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.StrictMode
import android.text.InputType
import android.text.method.DigitsKeyListener
import android.util.Log
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanAppoinStatus
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanFormsStatus
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.PdfViewer.PdfViewActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DownloadFormsActivity
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationOtpRepository
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationRepository
import com.nic.mparivahan.VahanServices.VahanService.ApplicationService
import com.nic.mparivahan.VahanServices.VahanService.ApplicationServiceOtp
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplOtpViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplOtpViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplViewFactory
import com.nic.mparivahan.databinding.DownloadFormsLieraBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import java.io.File
import java.lang.reflect.Method
import java.util.regex.Pattern

class DownloadAppoinmentScreen : AppCompatActivity() {

    private lateinit var binding: DownloadFormsLieraBinding
    private lateinit var viewModel: ApplViewModel
    private lateinit var otpViewModel: ApplOtpViewModel
    private lateinit var retrofitService: ApplicationService
    private lateinit var otpRetrofitService: ApplicationServiceOtp
    lateinit var pDialog: ProgressDialog

    private val digit = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890"
   // private var engineNo: String = ""
   // private var mobileNoValue: String = ""
    private var ownerName: String = ""
    //private var stateCd: String = ""
    private var stateCdFromApplNo: String = ""
    private var tabSelected = "ApplicationNo"
    lateinit var languageSession: LanguageKeySession

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.download_forms_liera)
        binding = DownloadFormsLieraBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahanAppoinStatus(this,binding)
        languageSession = LanguageKeySession(this)
        retrofitService = ApplicationService.getInstance(this)
        otpRetrofitService = ApplicationServiceOtp.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        initUI()
        otpViewModel.applStatusResponseSuccess.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            try
            {
                if (it.transList[0].currentlist.size > 0)
                    {
                        var currentl = it.transList[0].currentlist[0]
                        var registratioNo  = currentl.regno
                        var off_code =""
                        if(currentl.curr_off_cd.toString().contains("."))
                                {
                                    off_code =  currentl.curr_off_cd.toString().substring(0,2)
                                }
                                else
                                {
                                    off_code =  currentl.curr_off_cd.toString()
                                }
                        try
                        {
                            pDialog.show()
                            otpViewModel.downloadAppoinment(this,binding.txtApplicationNo.text.toString())
                        }

                        catch (e:Exception)
                        {
                            e.printStackTrace()
                        }
                }
                else
                {
                    showErrorMsg(this,languageSession.getPrefsData(LanguageConstants.no_application_status,"No application status found for this application no."))
                }
            }catch (e: Exception){
                e.printStackTrace()
                showErrorMsg(this,getString(R.string.service_unavable_please_try))
            }

        }

        otpViewModel.applStatusError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            showErrorMsg(this,languageSession.getPrefsData(LanguageConstants.no_application_status,"No application status found for this application no."))
        }

        otpViewModel.applResult.observe(this)
        {
            pDialog.dismiss()
            Log.e("TestUrl",it.toString())
            if(!DashUtils.is_Null(it))
            {
                openthepdfurl(it)
            }
        }
        otpViewModel.applResultError.observe(this)
        {
            pDialog.dismiss()
            if(it.toString().equals("Error",true))
            {
                //VContant.validate_close(this,"")
            }
            else
            {
                VContant.validate_close(this,it.toString())
            }
        }




    }

    private fun initUI()
    {

        viewModel = ViewModelProvider(
            this,
            VahanApplViewFactory(ApplicationRepository(retrofitService))
        ).get(ApplViewModel::class.java)

        otpViewModel = ViewModelProvider(
            this,
            VahanApplOtpViewFactory(ApplicationOtpRepository(otpRetrofitService))
        ).get(ApplOtpViewModel::class.java)

        binding.applicationStatusHeader.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.applicationStatusHeader.mvvmBack.setOnClickListener { finish() }
        binding.idSubmit.setOnClickListener {

            if (binding.txtApplicationNo.text!!.length<10)
            {

                    Toast.makeText(this, languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_APPLICATION,"Please enter the valid Application No"),Toast.LENGTH_SHORT).show()
            }
            else
            {
                callApplStatusApi(binding.txtApplicationNo.text.toString(), binding.txtApplicationNo.text.toString().substring(0,2))
            }

        }
        binding.idCancel.setOnClickListener { finish() }

        binding.txtRegNo.keyListener = DigitsKeyListener.getInstance(digit)
        binding.txtRegNo.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)

        binding.txtChassisNo.keyListener = DigitsKeyListener.getInstance(digit)
        binding.txtChassisNo.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)

        binding.txtApplicationNo.keyListener = DigitsKeyListener.getInstance(digit)
        binding.txtApplicationNo.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)


    }


    @SuppressLint("ObsoleteSdkInt")
    private fun validateData(): Boolean {

        var enterApplNo: String = binding.txtApplicationNo.text.toString()
        if (Utility.isNotNullEmpty(enterApplNo))
        {
            enterApplNo = enterApplNo.substring(0, 2)
        }
        stateCdFromApplNo = enterApplNo

        return when {
            binding.txtApplicationNo.isVisible && binding.txtApplicationNo.text!!.isEmpty() ->
            {
                binding.txtApplicationNo.error =  languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_APPLICATION,"Please enter the Application No")
                binding.txtApplicationNo.requestFocus()
                false
            }
            binding.txtApplicationNo.isVisible && binding.txtApplicationNo.text!!.isNotEmpty() -> {
                val checkChar: Boolean = when {
                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.N ->
                    {
                        enterApplNo.chars().allMatch(Character::isLetter)
                    }
                    Pattern.matches("[a-zA-Z]+", enterApplNo) -> {
                        true
                    }
                    else -> {
                        false
                    }
                }

                if (!checkChar)
                {
                    binding.txtApplicationNo.error = "Invalid Application No."
                    binding.txtApplicationNo.requestFocus()
                    false
                }
                else
                {
                    true
                }

            }
            binding.txtRegNo.isVisible && binding.txtRegNo.text!!.isEmpty() -> {
                binding.txtRegNo.error = languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_REG,this.getString(R.string.please_enter_reg_no))
                binding.txtRegNo.requestFocus()
                false
            }

            binding.txtRegNo.text.toString().length < 4 -> {
                binding.txtRegNo.error = languageSession.getPrefsData(LanguageConstants.label_challan_invalid_vehicle_no,this.getString(R.string.invalid_rc_no))
                binding.txtRegNo.requestFocus()
                false
            }


            binding.txtChassisNo.isVisible && binding.txtChassisNo.text!!.isEmpty() -> {
                binding.txtChassisNo.error = languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_CHASSI,this.getString(R.string.please_enter_chassis_no))
                binding.txtChassisNo.requestFocus()
                false
            }
            binding.txtChassisNo.text.toString().length < 5 -> {
                binding.txtChassisNo.error = languageSession.getPrefsData(LanguageConstants.INVALID_CHASSI,this.getString(R.string.invalid_chassis_no))
                binding.txtChassisNo.requestFocus()
                false
            }


            else -> true
        }
    }

    /* private fun sendMobileOtp(mobileNo: String) {
         try {
             if (pDialog.isShowing) {
                 pDialog.dismiss()
             }

             pDialog.show()
             val session = UserSessionManager(this)
             otpViewModel.getSendOtpResult(mobileNo, session.getID())

         } catch (e: Exception) {
             e.printStackTrace()
         }
     }

     private fun callApplicationStatusAPI() {
         try {
             if (pDialog.isShowing) {
                 pDialog.dismiss()
             }
             pDialog.show()
             viewModel.getAppDetails(
                 binding.txtRegNo.text.toString(),
                 binding.txtApplicationNo.text.toString(),
                 binding.txtChassisNo.text.toString()

             )
         } catch (e: Exception) {
             e.printStackTrace()
         }

     }*/

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    @SuppressLint("SetTextI18n")
    private fun showErrorMsg(context: Context, it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        var languageSession =LanguageKeySession(context)
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        cancle.visibility = View.GONE
        ok_button.text = languageSession.getPrefsData(LanguageConstants.BTN_OK,getString(R.string.ok_text))
        tv_title.text = languageSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")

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

    private fun callApplStatusApi(applNo: String, stateCd: String) {
        pDialog.show()
        otpViewModel.getApplicationStatus(this,applNo, stateCd)
    }

    private fun openthepdfurl(pfileName:String)
    {
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                val m: Method = StrictMode::class.java.getMethod("disableDeathOnFileUriExposure")
                m.invoke(null)
            } catch (e: java.lang.Exception) {
                e.printStackTrace()
            }
        }
        if(true)
        {
            var fileName = pfileName+ ".pdf"
            val file: File = File(
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                ,"/" + fileName
            )
            Log.e("tesfile2", Environment
                .getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                .toString() + "/" + fileName)
            try
            {
                val intent = Intent(Intent.ACTION_VIEW)
                intent.setDataAndType(Uri.fromFile(file), "application/pdf")
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                // intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                startActivity(intent)
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(this,"File not found",Toast.LENGTH_LONG).show()
            }
            // writeResponseBodyToDisk(receiptViewModle)
        }
        else{
            Toast.makeText(this,"some thing went wrong",Toast.LENGTH_LONG).show()

        }

    }

}


