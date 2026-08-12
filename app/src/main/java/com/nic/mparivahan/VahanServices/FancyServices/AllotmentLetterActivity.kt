package com.nic.mparivahan.VahanServices.FancyServices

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
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Environment
import android.os.StrictMode
import android.text.InputType
import android.text.method.DigitsKeyListener
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.allotment_letter_activity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.FancyServices.AllotmentLetterServices.AllotmentLetterModelFactory
import com.nic.mparivahan.VahanServices.FancyServices.AllotmentLetterServices.AllotmentLetterRepository
import com.nic.mparivahan.VahanServices.FancyServices.AllotmentLetterServices.AllotmentLetterRetrofitServices
import com.nic.mparivahan.VahanServices.FancyServices.AllotmentLetterViewModel.AllotmentLetterViewModel
import com.nic.mparivahan.databinding.ActivityAllotmentLetterBinding
import java.io.File
import java.lang.reflect.Method

class AllotmentLetterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAllotmentLetterBinding
    lateinit var pDialog: ProgressDialog
    lateinit var retrofitService : AllotmentLetterRetrofitServices
    lateinit var auctionViewModle: AllotmentLetterViewModel
    private val digit = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890"
    lateinit var back_image: ImageView
    lateinit var languageSession: LanguageKeySession
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_auction_status)
        binding = ActivityAllotmentLetterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        //LanguageChange.vahan_download_receipt_Activity(this, binding)
        languageSession = LanguageKeySession(this)
        back_image = findViewById(R.id.mvvm_back)
        allotment_letter_activity(this,binding)

        binding.applicationStatusHeader.vahanServiceLable.text=intent.getStringExtra("ServiceName")
        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageSession.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        retrofitService = AllotmentLetterRetrofitServices.getInstance(this)
        auctionViewModle = ViewModelProvider(this, AllotmentLetterModelFactory(
            AllotmentLetterRepository(retrofitService)
        )).get(AllotmentLetterViewModel::class.java)

        initUI()
        back_image.setOnClickListener(View.OnClickListener {

            finish()
        })
        auctionViewModle.auctionStatusView.observe(this) {
            try
            {
                pDialog.dismiss()
                if(!DashUtils.is_Null(it))
                {
                    callApplicationStatusAPI(it.toString().trim())
                }
                else
                {
                    //need to show the diloge message

                }
            }
            catch (error: Exception)
            {

            }

        }

        auctionViewModle.auctionStatusError.observe(this) {
            pDialog.dismiss()

            if(it.equals("Error",true))
            {
              //  showErrorMsg("Error")
            }
            else
            {
                showErrorMsg(it)

            }
        }



    }
    @SuppressLint("SetTextI18n")
    private fun initUI() {

        try
        {
            if(intent!=null)
            {
                //  binding.idLayoutTitle.text = intent.getStringExtra("service_name")
            }
            else
            {
                //  binding.idLayoutTitle.text = "Print Receipt"

            }


        }
        catch (e:Exception)
        {

        }

        binding.applicationStatusHeader.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.applicationStatusHeader.mvvmBack.setOnClickListener { finish() }
        binding.idSubmit.setOnClickListener {
            if (validateData())
            {
                pDialog.show()
                auctionViewModle.validateReceipt(binding.txtRcptnumber.text.toString())

            }
        }
        binding.idCancel.setOnClickListener { finish() }
        binding.txtRcptnumber.keyListener = DigitsKeyListener.getInstance(digit)
        binding.txtRcptnumber.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)


    }

    private fun validateData(): Boolean {

        pDialog.show()
        return when {
            binding.txtRcptnumber.text!!.isEmpty() -> {
                binding.txtRcptnumber.error = languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_APPLICATION,"Please enter valid Receipt Number")
                binding.txtRcptnumber.requestFocus()
                pDialog.dismiss()

                false
            }
            else -> {
                auctionViewModle.validateReceipt(
                    binding.txtRcptnumber.text!!.toString()
                )
                true
            }
        }
    }




    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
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

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        var languageSession = LanguageKeySession(context)

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        txt_dialog.text = message
        tv_title.text = languageSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        ok_button.text = languageSession.getPrefsData(LanguageConstants.BTN_OK,getString(R.string.ok_text))

        ok_button.setOnClickListener {
            d.dismiss()
            // finish()


        }
        d.show()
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

        }



    }}