package com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload;

import android.app.*
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Environment
import android.os.StrictMode
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.PdfViewer.PdfViewActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCRepository.DFCRepo
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCService.DFCFactory
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCService.DFCServices
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCViewModel.DFCViewModel
import com.nic.mparivahan.databinding.ActivityDuplicateFitnessCertificateDownloadBinding
import java.io.File
import java.lang.reflect.Method

class DuplicateFitnessCertificateDownload : AppCompatActivity() {
    lateinit var binding: ActivityDuplicateFitnessCertificateDownloadBinding
    lateinit var pDialog: ProgressDialog
    lateinit var back_image: ImageView
    lateinit var dfcViewModel: DFCViewModel
    lateinit var dfcServices: DFCServices
    lateinit var langSession: LanguageKeySession


    @RequiresApi(Build.VERSION_CODES.Q)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //  setContentView(R.layout.activity_pucccertificate_download)
        binding = ActivityDuplicateFitnessCertificateDownloadBinding.inflate(layoutInflater)
        setContentView(binding.root)
        back_image = findViewById(R.id.mvvm_back)
        //     languageSession = LanguageKeySession(this)
        langSession = LanguageKeySession(this)


        // registerActivityLifecycleCallbacks(AppLifecycleObserver())
        binding.topHolder.vahanServiceLable.text="Download Duplicate Fitness Certificate"

        pDialog = ProgressDialog(this)
        pDialog.setMessage(langSession.getPrefsData(
            LanguageConstants.label_challan_please_wait, this.getString(
                R.string.loading_msg
            )
        ))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        dfcServices = DFCServices.getInstance(this)

        dfcViewModel =
            ViewModelProvider(this, DFCFactory(DFCRepo(dfcServices))).get(
                DFCViewModel::class.java
            )
        initUI()
        back_image.setOnClickListener(View.OnClickListener {

            finish()
        })


    }
    private fun initUI() {

        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }
        binding.btnSubmit.setOnClickListener(View.OnClickListener {

            if(binding.appNo.text!!.length<2)
            {
                Toast.makeText(this,
                        "Please enter application No."
                    , Toast.LENGTH_LONG).show()
            }

            else
            {
                dfcViewModel.validateReceipt(
                    binding.appNo.text.toString().trim(),this
                )
                pDialog.show()


            }

        }

        )
        dfcViewModel.vahanPrinReceipt.observe(this) {
            try
            {
                pDialog.dismiss()
                callApplicationStatusAPI(it.trim())


            } catch (error: Exception)
            {

            }

        }

        dfcViewModel.vahanPrinReceiptError.observe(this) {
            pDialog.dismiss()

            if(it.equals("Error",true))
            {
                showErrorMsg("Error")
            }
            else
            {
                showErrorMsg(it)

            }
        }

    }
    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }


    private fun callApplicationStatusAPI(pfileName:String)
    {
        Log.e("callentered","entered tp call")
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                val m: Method = StrictMode::class.java.getMethod("disableDeathOnFileUriExposure")
                m.invoke(null)
            } catch (e: java.lang.Exception) {
                e.printStackTrace()
            }
        }
        var intent = Intent(this,PDFViewInternalAcitvity::class.java)
        intent.putExtra("HeaderName","Download Duplicate Fitness Certificate")
        intent.putExtra("pdfname",binding.appNo.text.toString()+System.currentTimeMillis())
        startActivity(intent)
      /*  if(true)
        {
            Log.e("pdftest","entered tp pdf")
            var fileName = pfileName+ ".pdf"
            val file: File = File(
                Environment
                    .getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                ,"/" + fileName
            )
            Log.e("tesfile2", Environment
                .getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                .toString() + "/" + fileName)
            try {
                    val intent = Intent(Intent.ACTION_VIEW)
                    // intent.setAction(ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
                    intent.setDataAndType(Uri.fromFile(file), "application/pdf")
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent)
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(this,"pdf not found", Toast.LENGTH_LONG).show()
            }
            // writeResponseBodyToDisk(receiptViewModle)
        }
        else{
            Toast.makeText(this,"soemthing went wrong", Toast.LENGTH_LONG).show()

        }*/

    }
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
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK, this.getString(
                R.string.ok_txt
            )
        )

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

    override fun onPause() {
        super.onPause()
                }
    override fun onResume() {
        super.onResume()



    }


   }
