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
import android.view.WindowManager
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanFormsStatus
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanNOCStatus
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.PDFViewInternalAcitvity
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationOtpRepository
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationRepository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.ApplicationService
import com.nic.mparivahan.VahanServices.VahanService.ApplicationServiceOtp
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.*
import com.nic.mparivahan.databinding.DownloadFormsLieraBinding
import java.io.File
import java.lang.reflect.Method


class DownloadNocHomeScreen : AppCompatActivity() {

    private lateinit var binding: DownloadFormsLieraBinding
    private lateinit var viewModel: ApplViewModel
    private lateinit var otpViewModel: ApplOtpViewModel
    private lateinit var retrofitService: ApplicationService
    private lateinit var otpRetrofitService: ApplicationServiceOtp
    lateinit var pDialog: ProgressDialog
    lateinit var vahanProViewModle: VahanProViewModle
    lateinit var vahanProService : VahanProService
    private val digit = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890"
    lateinit var languageSession: LanguageKeySession

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.download_forms_liera)
        binding = DownloadFormsLieraBinding.inflate(layoutInflater)
        setContentView(binding.root)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        vahanNOCStatus(this,binding)
        languageSession = LanguageKeySession(this)
        retrofitService = ApplicationService.getInstance(this)
        otpRetrofitService = ApplicationServiceOtp.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        vahanProService = VahanProService.getInstance(this)
        vahanProViewModle = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(vahanProService))).get(VahanProViewModle::class.java)

        initUI()
        vahanProViewModle.NocDownloadLiveData.observe(this)
        {
            pDialog.dismiss()
            if(!DashUtils.is_Null(it))
            {
                openthepdfurl(it)
            }
        }
        vahanProViewModle.NocDownloadLiveDataError.observe(this)
        {
            pDialog.dismiss()
            if(it.toString().equals("Error",true))
            {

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
                pDialog.show()
                vahanProViewModle.downloadNocCertificate(this,binding.txtApplicationNo.text.toString(),this)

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
              /*  val intent = Intent(Intent.ACTION_VIEW)
                intent.setDataAndType(Uri.fromFile(file), "application/pdf")
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
               // intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                startActivity(intent)
*/
                var intent = Intent(this, PDFViewInternalAcitvity::class.java)
                intent.putExtra("HeaderName","Download NOC Certificate")
                intent.putExtra("pdfname",binding.txtApplicationNo.text.toString())
                startActivity(intent)

            }
            catch (e: ActivityNotFoundException)
            {
                Toast.makeText(this,"File not found",Toast.LENGTH_LONG).show()
            }
            // writeResponseBodyToDisk(receiptViewModle)
        }
        else
        {
            Toast.makeText(this,"some thing went wrong",Toast.LENGTH_LONG).show()
        }

    }


    //open the file

    fun openPdf(context: Context, path: String?) {
        val file = File(path)
        if (file.exists()) {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.setDataAndType(Uri.fromFile(file), "application/pdf")
            val pm = context.packageManager
            val sendIntent = Intent(Intent.ACTION_VIEW)
            sendIntent.type = "application/pdf"
            val openInChooser = Intent.createChooser(intent, "Choose")
            val resInfo = pm.queryIntentActivities(sendIntent, 0)
            if (resInfo.size > 0) {
                try {
                    context.startActivity(openInChooser)
                } catch (throwable: Throwable) {
                    Toast.makeText(context, "PDF apps are not installed", Toast.LENGTH_SHORT).show()
                    // PDF apps are not installed
                }
            } else {
                Toast.makeText(context, "PDF apps are not installed", Toast.LENGTH_SHORT).show()
            }
        }
    }

}


