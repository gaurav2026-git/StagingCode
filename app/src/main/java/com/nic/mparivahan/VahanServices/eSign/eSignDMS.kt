package com.nic.mparivahan.VahanServices.eSign

import android.Manifest
import android.annotation.SuppressLint
import android.annotation.TargetApi
import android.app.Activity
import android.app.Dialog
import android.app.ProgressDialog
import android.content.ActivityNotFoundException
import android.content.ContentUris
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.DocumentsContract
import android.provider.MediaStore
import android.util.Base64
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.webkit.*
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.DMS.DInterface.DMSService
import com.nic.mparivahan.VahanServices.DMS.DMSRepository
import com.nic.mparivahan.VahanServices.DMS.DMSViewFactory
import com.nic.mparivahan.VahanServices.DMS.DmsAdapters.VDmsUploadedAdapter
import com.nic.mparivahan.VahanServices.DMS.DmsModle.DmsFileDetail
import com.nic.mparivahan.VahanServices.DMS.DmsModle.DmsUploadReq
import com.nic.mparivahan.VahanServices.DMS.DmsModle.NonUploaded
import com.nic.mparivahan.VahanServices.DMS.DmsModle.Uploaded
import com.nic.mparivahan.VahanServices.DMS.DmsViewModle
import com.nic.mparivahan.VahanServices.DRcModle.dulicateRcResponseModle
import com.nic.mparivahan.VahanServices.HPA.HPAResModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptTerResponse
import com.nic.mparivahan.VahanServices.SlotAppointmentBookingActivity
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanDmsAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanLog.DocUpdateLogs
import com.nic.mparivahan.VahanServices.VahanLog.VahanLogUpdateDoc.Companion.UpdatevahanLogDOC
import com.nic.mparivahan.VahanServices.VahanModel.ChaangeOfAddressStatus
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.VahanDmsActivityBinding
import com.nic.mparivahan.dlservices.utilities.*
import java.io.File
import java.io.FileOutputStream
import java.lang.Long
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanDms
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.getReasonCode
import com.nic.mparivahan.VahanServices.VahanPayment.ESign
import com.nic.mparivahan.VahanServices.VahanPayment.VahanPayment
import com.nic.mparivahan.VahanServices.VahanPayment.VahanPaymentStatusScreen
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequestfinal
import com.nic.mparivahan.VahanServices.VahanView.VahanDmsAPI
import com.nic.mparivahan.VahanServices.VahanView.VahanFaceLessConfirmation
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.EsignDmsBinding
import org.json.JSONObject


class eSignDMS : AppCompatActivity()
{
    private lateinit var printUrl: String
    private lateinit var webView: WebView
    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    private lateinit var mvvm_back: ImageView
    private lateinit var nexGenHolder: RelativeLayout
    lateinit var pDialog: ProgressDialog
    lateinit var slotService : VahanProService
    lateinit var slotViewModel: VahanProViewModle
    lateinit var state_code: String
    lateinit var appl_no: String
    lateinit var rc_no: String
    lateinit var purpose_code: String
    lateinit var offCd: String
    lateinit var confirm_details: ChaangeOfAddressStatus
    lateinit var hptObject: HptTerResponse
    lateinit var hpaObject: HPAResModle
    lateinit var duplicate_RC: dulicateRcResponseModle
    lateinit var dmsViewModle: DmsViewModle
    lateinit var  dmsService : DMSService
    lateinit var paymentRequest: BeforePaymentRequest
    lateinit var binding: EsignDmsBinding
    private lateinit var imgType: String
    lateinit var adapter: VahanDmsAdapter
    var position: Int = -1
    var uploaded_list: List<Uploaded>? = null
    var isFaceless: Boolean = false
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var vahlogReptDate:String = " "
    var vahlogFeeAmt:Double =  0.0
    var vahlogReptNo:String =  " "
    var paymentUrl = ""
    lateinit var languageKeySession: LanguageKeySession
    var mUploadMessage: ValueCallback<Uri>? = null
    var uploadMessage: ValueCallback<Array<Uri>>? = null


    private class MyJavaScriptInterface(private val ctx: eSignDMS)
    {
        @JavascriptInterface
        fun showHTML(html: String?)
        {
            try
            {
                val jsonObject = html?.let { JSONObject(it) }
                if (jsonObject != null) {
                    if (jsonObject.has("respCode"))
                    {
                        var string = jsonObject.getString("respCode")
                        if (!string.isNullOrEmpty())
                        {
                            if(string.equals("1",ignoreCase = true))
                            {
                                ctx.callingNext()
                            }
                        }
                    }
                }
            }
            catch (e: Exception)
            {
                e.printStackTrace()
            }

        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, intent: Intent?) {
        super.onActivityResult(requestCode, resultCode, intent)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            if (requestCode == REQUEST_SELECT_FILE) {
                if (uploadMessage == null) return
                uploadMessage!!.onReceiveValue(
                    WebChromeClient.FileChooserParams.parseResult(
                        resultCode,
                        intent
                    )
                )
                uploadMessage = null
            }
        } else if (requestCode == FILECHOOSER_RESULTCODE) {
            if (null == mUploadMessage) return
            // Use MainActivity.RESULT_OK if you're implementing WebView inside Fragment
            // Use RESULT_OK only if you're implementing WebView inside an Activity
            val result =
                if (intent == null || resultCode != RESULT_OK) null else intent.data
            mUploadMessage!!.onReceiveValue(result)
            mUploadMessage = null
        }
    }



    override fun onBackPressed()
    {
        super.onBackPressed()
        VUtility.exitAppPopUp(this,languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
    }
    companion object
    {
        private const val PERMISSION_CODE_READ_EXTERNAL_STORAGE = 5001
        private const val  REQUEST_SELECT_FILE = 100
        private const val FILECHOOSER_RESULTCODE = 1
    }



    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.esign_dms)
        binding = EsignDmsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        languageKeySession = LanguageKeySession(this)
        slotService = VahanProService.getInstance(this)
        dmsService = DMSService.getInstance(this)
        paymentUrl = intent.getStringExtra("URL").toString()
        state_code = intent.getStringExtra("state_code")!!
        appl_no = intent.getStringExtra("App_no")!!
        rc_no = intent.getStringExtra("rc_number")!!
        purpose_code = intent.getStringExtra("purpose_code")!!
        offCd = intent.getStringExtra("off_code")!!
        paymentRequest = intent.getSerializableExtra(VContant.FINAL_SUBMIT) as BeforePaymentRequest
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        vahlogReptDate = intent.getStringExtra("vahlogReptDate").toString()
        vahlogFeeAmt =   intent.getDoubleExtra("vahlogFeeAmt", 0.0)
        vahlogReptNo =   intent.getStringExtra("vahlogReptNo").toString()

       // createReadPermission()
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        intUI()

        binding.vehicleNumber.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        )+" "+rc_number

        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details")
        binding.vehicleView.setPaintFlags(binding.vehicleView.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)

        binding.vehicleView.setOnClickListener {

            var intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        }


        binding.headerLayout.mvvmBack.setOnClickListener {

            VUtility.exitAppPopUp(this,languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
        }

        slotViewModel =
                ViewModelProvider(this, VahanProViewFactory(VahanProRespository(slotService))).get(
                        VahanProViewModle::class.java
                )


        dmsViewModle = ViewModelProvider(
            this,
            DMSViewFactory(DMSRepository(dmsService))
        )[DmsViewModle::class.java]

        try
        {
            binding.headerLayout.serviceLabel.text = VContant.service_name(this,purpose_code)
            binding.vehicleView.text = languageKeySession.getPrefsData(
                    LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
            )
            binding.vehicleView.setPaintFlags(binding.vehicleView.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)
            binding.vehicleView.setOnClickListener {

                var intent = Intent(this, VahanVehicleDetailsService::class.java)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
                intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
                intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
                startActivity(intent)
            }

        }
        catch (e: Exception)
        {
            e.printStackTrace()
        }


        slotViewModel.FinalRequestSubmitResponseLivedata.observe(this, {
            try
            {
                if (it != null)
                {
                    if (it.application_status)
                    {
                        if (isFaceless)
                        {
                            var intent = Intent(this, VahanFaceLessConfirmation::class.java)
                            intent.putExtra("state_code", state_code)
                            intent.putExtra("rc_number", rc_no)
                            intent.putExtra(VContant.APP_NO, appl_no)
                            intent.putExtra("purpose_code", purpose_code)
                            startActivity(intent)
                            finish()
                        }
                        else
                        {
                            checkPaymentStatus()
                        }
                    }
                    else
                    {
                        if (pDialog.isShowing)
                        {
                            pDialog.dismiss()
                        }
                        pop_up_for_validation(this, languageKeySession.getPrefsData(LanguageConstants.Final_Submission,"Please Upload all the Required Documents then You will be able to do Final Submission of Application."))
                    }

                }
                else
                {
                    if (pDialog.isShowing)
                    {
                        pDialog.dismiss()
                    }
                    pop_up_for_validation(this, languageKeySession.getPrefsData(LanguageConstants.Final_Submission,"Please Upload all the Required Documents then You will be able to do Final Submission of Application."))
                }

            }
            catch (e: Exception)
            {
                if (pDialog.isShowing)
                {
                    pDialog.dismiss()
                    pop_up_for_validation(this, languageKeySession.getPrefsData(LanguageConstants.Final_Submission,"Please Upload all the Required Documents then You will be able to do Final Submission of Application."))
                }
            }
        })

        slotViewModel.FinalRequestSubmitResponseLivedataError.observe(this, {
            if (pDialog.isShowing)
            {
                pDialog.dismiss()
                pop_up_for_validation(this, languageKeySession.getPrefsData(LanguageConstants.Final_Submission,"Please Upload all the Required Documents then You will be able to do Final Submission of Application."))
            }
        })


        slotViewModel.slotUserDataResponseData.observe(this, {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()
                val intent = Intent(this, SlotAppointmentBookingActivity::class.java)
                intent.putExtra("appl_no", it.appl_no)
                intent.putExtra("stateCd", it.state_cd)
                intent.putExtra("purCd", purpose_code)
                intent.putExtra("offCd", it.off_cd)
                intent.putExtra("rcNo", it.regn_no)
                intent.putExtra("vehicleClass", it.owner_dobj.vh_class)
                intent.putExtra("vehicleCat", it.owner_dobj.vch_catg)
                intent.putExtra("ownerName", it.owner_dobj.owner_name)
                intent.putExtra("vehicleClassDes", it.owner_dobj.vh_class_desc)
                intent.putStringArrayListExtra("availableDates", it.availableDates)
                intent.putStringArrayListExtra("alreadyBookedDates", it.alreadyBookedDates)
                intent.putStringArrayListExtra("holidayDeclareDates", it.holidayDeclareDates)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
                intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
                intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
                startActivity(intent)
                finish()

            } catch (e: Exception) {
                e.printStackTrace()
            }
        })

        slotViewModel.slotUserDataErrorData.observe(this, {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

                if (it.equals("Internet Issue", true)) {
                    Toast.makeText(
                            this@eSignDMS,
                            getString(R.string.no_internet),
                            Toast.LENGTH_SHORT
                    ).show()
                } else {
                    if (it.isNullOrBlank()) {
                        popUpErrorSlotMsg(this,getString(R.string.service_unavable_please_try))

                    } else {
                        popUpErrorSlotMsg(this,it)

                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

        })
    }


    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.doc_uploading_diloge_ui)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        var languageKeySession = LanguageKeySession(context)
        ok_button.text = languageKeySession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))

        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }

    //
    fun pop_close_msg(context: Context?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.close_doc_upload)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView

        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }
    fun pop_up_for_validation(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.validate_pop_up_for_document)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            var intent = Intent(this, eSignDMS::class.java)
            intent.putExtra("state_code", state_code)
            intent.putExtra("App_no", appl_no)
            intent.putExtra("rc_number", rc_no)
            intent.putExtra("purpose_code", purpose_code)
            intent.putExtra("off_code", offCd)
            intent.putExtra(VContant.FINAL_SUBMIT, paymentRequest)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("vahlogReptDate",  vahlogReptDate)
            intent.putExtra("vahlogFeeAmt", vahlogFeeAmt)
            intent.putExtra("vahlogReptNo", vahlogReptNo)
            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
            startActivity(intent)
            finish()
        }

        d.show()
    }


    fun pop_of_dms_document(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.validate_pop_up_for_document)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        var langSession = LanguageKeySession(context)
        tv_title.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()

        }

        d.show()
    }

    private fun checkPaymentStatus() {
        try
        {
            slotViewModel.checkSlotEligility(this,appl_no)
        }
        catch (e: Exception)
        {
            e.printStackTrace()
        }
    }


    @SuppressLint("SetTextI18n")
    private fun popUpErrorSlotMsg(context: Context,it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        cancle.visibility = View.GONE

        var langSession = LanguageKeySession(context)
        tv_title.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))
        cancle.text = langSession.getPrefsData(LanguageConstants.VAHAN_BTN_CANCEL, context.getString(R.string.cancel))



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

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()


        }
        d.show()
    }


    @SuppressLint("SetJavaScriptEnabled", "NewApi", "JavascriptInterface", "AddJavascriptInterface")
    private fun intUI() {
        binding.headerLayout.mvvmBack.setOnClickListener {
            if (binding.paymentWv.canGoBack()) {
                binding.paymentWv.goBack()
            } else {
                showToastToExit()
            }
        }

        val newUA = "Mozilla/5.0 (X11; U; Linux i686; en-US; rv:1.9.0.4) Gecko/20100101 Firefox/4.0"
        binding.paymentWv.getSettings().setUserAgentString(newUA)
        binding.paymentWv.settings.allowFileAccess = true
        binding.paymentWv.settings.allowContentAccess = true
        binding.paymentWv.settings.javaScriptCanOpenWindowsAutomatically = true
        binding.paymentWv.settings.javaScriptEnabled = true
        binding.paymentWv.settings.domStorageEnabled = true
        binding.paymentWv.settings.useWideViewPort = true
        binding.paymentWv.settings.loadWithOverviewMode = true
        binding.paymentWv.settings.builtInZoomControls = true
        binding.paymentWv.settings.setSupportMultipleWindows(true)
        binding.paymentWv.clearCache(true)
        binding.paymentWv.reload()
        binding.paymentWv.requestFocus(View.FOCUS_DOWN)
        val newUrl: String = paymentUrl
        CookieManager.getInstance().setAcceptCookie(true)
        Log.e("URL",newUrl)
        binding.paymentWv.getSettings().setJavaScriptEnabled(true);
        binding.paymentWv.loadUrl(newUrl)

        if(intent.getStringExtra(VContant.NEXGEN_INTENT_CODE).equals(VContant.RCPARTICULAR_CODE.toString(), true)|| intent.getStringExtra(VContant.NEXGEN_INTENT_CODE).equals(VContant.HYPOTHECATION_CONTINUATION_CODE.toString(), true))
        {
            binding.paymentWv.addJavascriptInterface(eSignDMS.MyJavaScriptInterface(this), "HtmlViewer")
        }
        else
        {
            binding.paymentWv.addJavascriptInterface(eSignDMS.MyJavaScriptInterface(this), "HtmlViewer")
        }

        binding.paymentWv.webChromeClient = object : WebChromeClient() {
            //Other methods for your WebChromeClient here, if needed..
            override fun onJsAlert(
                view: WebView?,
                url: String?,
                message: String?,
                result: JsResult?
            ): Boolean {
                return super.onJsAlert(view, url, message, result)
            }
        }

        binding.paymentWv.webViewClient = object : WebViewClient() {
            @SuppressLint("NewApi")
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val url = request?.url.toString()
                view?.loadUrl(url)
                return true
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                progress?.show()
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                isLoaded = true
                setProgressDialogVisibility(false)
                binding.paymentWv.loadUrl("javascript:HtmlViewer.showHTML(document.getElementsByTagName('body')[0].innerHTML);")
                super.onPageFinished(view, url)
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                isLoaded = false
                setProgressDialogVisibility(false)
                super.onReceivedError(view, request, error)
            }
        }

        binding.paymentWv.setWebChromeClient(object : WebChromeClient() {
            protected fun openFileChooser(uploadMsg: ValueCallback<Uri>, acceptType: String?) {
                mUploadMessage = uploadMsg
                val i = Intent(Intent.ACTION_GET_CONTENT)
                i.addCategory(Intent.CATEGORY_OPENABLE)
                i.type = "image/*"
                startActivityForResult(
                    Intent.createChooser(i, "File Browser"),
                    eSignDMS.FILECHOOSER_RESULTCODE
                )
            }

            // For Lollipop 5.0+ Devices
            override fun onShowFileChooser(
                mWebView: WebView,
                filePathCallback: ValueCallback<Array<Uri>>,
                fileChooserParams: FileChooserParams
            ): Boolean {
                if (uploadMessage != null) {
                    uploadMessage!!.onReceiveValue(null)
                    uploadMessage = null
                }
                uploadMessage = filePathCallback
                var intent: Intent? = null
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    intent = fileChooserParams.createIntent()
                }
                try {
                    startActivityForResult(intent!!, eSignDMS.REQUEST_SELECT_FILE)
                } catch (e: ActivityNotFoundException) {
                    uploadMessage = null
                    return false
                }
                return true
            }

            //For Android 4.1 only
            protected fun openFileChooser(
                uploadMsg: ValueCallback<Uri>,
                acceptType: String?,
                capture: String?
            ) {
                mUploadMessage = uploadMsg
                val intent = Intent(Intent.ACTION_GET_CONTENT)
                intent.addCategory(Intent.CATEGORY_OPENABLE)
                intent.type = "image/*"
                startActivityForResult(
                    Intent.createChooser(intent, "File Browser"),
                    eSignDMS.FILECHOOSER_RESULTCODE
                )
            }

            protected fun openFileChooser(uploadMsg: ValueCallback<Uri>) {
                mUploadMessage = uploadMsg
                val i = Intent(Intent.ACTION_GET_CONTENT)
                i.addCategory(Intent.CATEGORY_OPENABLE)
                i.type = "image/*"
                startActivityForResult(
                    Intent.createChooser(i, "File Chooser"),
                    eSignDMS.FILECHOOSER_RESULTCODE
                )
            }
        })


    }

    private fun showToastToExit() {

        VUtility.exitAppPopUp(this,languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
    }


    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (!visible){
                progress?.dismiss()
            }
        } catch (e: WindowManager.BadTokenException) {
            Log.e("Error", e.printStackTrace().toString())
        }
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            if (keyCode == KeyEvent.KEYCODE_BACK) {
                if (binding.paymentWv.canGoBack()) {
                    onBackPressed()
                } else {
                    showToastToExit()
                }
                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }



    private fun createReadPermission()
    {
        val readImagePermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) Manifest.permission.READ_MEDIA_IMAGES else Manifest.permission.READ_EXTERNAL_STORAGE
        if (checkSelfPermission(readImagePermission) == PackageManager.PERMISSION_DENIED)
            {
                val permissions = arrayOf(readImagePermission)
                requestPermissions(permissions, PERMISSION_CODE_READ_EXTERNAL_STORAGE)
            }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_CODE_READ_EXTERNAL_STORAGE)
        {
            if (grantResults.isNotEmpty() && grantResults[0] != PackageManager.PERMISSION_GRANTED)
            {
                Toast.makeText(this, "Please grant permission to proceed", Toast.LENGTH_SHORT).show()
                createReadPermission()
            }
        }
    }

    fun callingNext()
    {
        try
        {
            val currentTimestamp:String = System.currentTimeMillis().toString()
            var doc_log:DocUpdateLogs =  DocUpdateLogs(vahlogReptDate, vahlogReptDate, vahlogReptNo, vahlogFeeAmt, appl_no, rc_number, Contstant.getCurrenTime(), Contstant.getCurrenTime())
            UpdatevahanLogDOC(this, doc_log)
        }
        catch (e: Exception)
        {
            e.toString()
        }

        pDialog.show()
        var final_sub:BeforePaymentRequestfinal = BeforePaymentRequestfinal(paymentRequest.aadharauth, appl_no,
            paymentRequest.channgeOfAdressDto,
            paymentRequest.comp_cd,
            paymentRequest.durcdto,
            paymentRequest.fir_dt,
            paymentRequest.fir_no,
            paymentRequest.hpaDto,
            paymentRequest.hptDto,
            paymentRequest.idv,
            paymentRequest.ins_from.toString(),
            paymentRequest.ins_type,
            paymentRequest.ins_upto.toString(),
            paymentRequest.msg.toString(),
            paymentRequest.nocDto,
            paymentRequest.off_cd.toString(),
            paymentRequest.op_dt.toString(),
            paymentRequest.police_station.toString(),
            paymentRequest.policy_no.toString(),
            paymentRequest.pur_cd.toString(),
            vahlogReptDate,
            vahlogReptNo,
            vahlogFeeAmt.toString(),
            paymentRequest.reason!!,
            paymentRequest.regn_no.toString(),
            paymentRequest.state_cd.toString(),
            paymentRequest.state_header.toString(),
            paymentRequest.status.toString(),
            paymentRequest.tax_mode.toString(),
            paymentRequest.vh_class)
        slotViewModel.submitFinalRequest(final_sub)
    }




}


