package com.nic.mparivahan.VahanServices.PUCCCertificatesDownload

import android.app.Dialog
import android.app.ProgressDialog
import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Environment
import android.os.StrictMode
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.puccCertificateDownload
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.PDFViewInternalAcitvity
import com.nic.mparivahan.VahanServices.FancyServices.FancyFeesRepository.FancyFeesServices
import com.nic.mparivahan.VahanServices.FancyServices.FancyFeesViewModel.FancyFeesViewModel
import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCertificateRepository.PUCCertificateRepo
import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCertificateServices.PUCCertifiateServices
import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCertificateServices.PUCCertificateFactory
import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCertificateViewModel.PUCCertficateViewModel
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewFactory
import com.nic.mparivahan.databinding.ActivityFancyFeeReceiptBinding
import com.nic.mparivahan.databinding.ActivityPucccertificateDownloadBinding
import java.io.File
import java.lang.reflect.Method
import java.util.ArrayList

class PUCCCertificateDownload : AppCompatActivity() {
    lateinit var binding:ActivityPucccertificateDownloadBinding

    lateinit var pDialog: ProgressDialog
    lateinit var back_image: ImageView
    lateinit var pucViewModel: PUCCertficateViewModel
    lateinit var pucService : PUCCertifiateServices
    lateinit var langSession: LanguageKeySession


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
      //  setContentView(R.layout.activity_pucccertificate_download)
        binding = ActivityPucccertificateDownloadBinding.inflate(layoutInflater)
        setContentView(binding.root)
        puccCertificateDownload(this,binding)
        back_image = findViewById(R.id.mvvm_back)
        //     languageSession = LanguageKeySession(this)
        langSession = LanguageKeySession(this)


        binding.topHolder.vahanServiceLable.text=intent.getStringExtra("ServiceName")

        pDialog = ProgressDialog(this)
        pDialog.setMessage(langSession.getPrefsData(
            LanguageConstants.label_challan_please_wait, this.getString(
                R.string.loading_msg
            )
        ))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        pucService = PUCCertifiateServices.getInstance(this)

        pucViewModel =
            ViewModelProvider(this, PUCCertificateFactory(PUCCertificateRepo(pucService))).get(
                PUCCertficateViewModel::class.java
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

            if(binding.vehicleNo.text!!.length<2)
            {
                Toast.makeText(this,langSession.getPrefsData(
                    LanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_VEHICLE_NO, this.getString(
                        R.string.please_enter_vehicle_no
                    )),Toast.LENGTH_LONG).show()
            }
            else if(binding.chasisNo.text!!.length<2)

            {
                Toast.makeText(this,
                    langSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_CHASSI, this.getString(
                            R.string.please_enter_chassis_no
                        )),Toast.LENGTH_LONG).show()

            }
            else
            {
                pucViewModel.validateReceipt(
                    binding.vehicleNo.text.toString().trim(),
                    binding.chasisNo.text.toString().trim()
                ,this)
                pDialog.show()
            }
        }

        )
        pucViewModel.vahanPrinReceipt.observe(this) {
            try
            {
                pDialog.dismiss()
                if(!DashUtils.is_Null(it))
                {
                    callApplicationStatusAPI(it.trim())
                }
                else
                {

                }

            } catch (error: Exception)
            {

            }

        }

        pucViewModel.vahanPrinReceiptError.observe(this) {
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
        if(true)
        {
            var intent = Intent(this, PDFViewInternalAcitvity::class.java)
            intent.putExtra("HeaderName","Download Pollution Fitness Certificate")
            intent.putExtra("pdfname",binding.vehicleNo.text.toString()+System.currentTimeMillis())
            startActivity(intent)

            /* Log.e("pdftest","entered tp pdf")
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
                 Toast.makeText(this,"pdf not found",Toast.LENGTH_LONG).show()
             }
             // writeResponseBodyToDisk(receiptViewModle)
 */        }
        else{
            Toast.makeText(this,"soemthing went wrong",Toast.LENGTH_LONG).show()

        }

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



}