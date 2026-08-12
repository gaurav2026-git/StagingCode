package com.nic.mparivahan.VahanServices.VahanView

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.webkit.JavascriptInterface
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.DRcModle.dulicateRcResponseModle
import com.nic.mparivahan.VahanServices.FeesDetailsScreen
import com.nic.mparivahan.VahanServices.HPA.HPAResModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptTerResponse
import com.nic.mparivahan.VahanServices.SlotAppointmentBookingActivity
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.ChaangeOfAddressStatus
import com.nic.mparivahan.VahanServices.VahanPayment.VahanPaymentStatusScreen
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanXmlRepository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanService.VahanXmlService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewXmlMFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanXmlViewModle
import org.json.JSONObject

class VahanDms : AppCompatActivity() {


    private class MyJavaScriptForDmsCallback(private val ctx: VahanDms) {
        @JavascriptInterface
        fun showHTML(html: String?) {
            //    Log.e("Result-->After Payment ", html!!)
            try {
                val jsonObject = JSONObject(html.toString())
                if (jsonObject.has("applNo")) {
                    val string = jsonObject.getString("applNo")
                    if (!string.isNullOrEmpty()) {
                        try {
                            ctx.runOnUiThread(Runnable
                            {
                                // ctx.checkPaymentStatus()
                                ctx.checkForDocUploadStatus()
                            })

                        } catch (e: Exception) {
                            e.printStackTrace()
                        }


                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }


    }

    private lateinit var printUrl: String
    private lateinit var webView: WebView
    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private lateinit var mvvm_back: AppCompatImageView
    private lateinit var nexGenHolder: RelativeLayout
    lateinit var viewModel: VahanXmlViewModle
    val retrofitService = VahanXmlService.getInstance()
    lateinit var pDialog: ProgressDialog

    lateinit var state_code: String
    lateinit var appl_no: String
    lateinit var rc_no: String
    lateinit var purpose_code: String
    lateinit var offCd: String
    lateinit var confirm_details: ChaangeOfAddressStatus
    lateinit var hptObject: HptTerResponse
    lateinit var hpaObject: HPAResModle
    lateinit var duplicate_RC: dulicateRcResponseModle
    lateinit var slotViewModel: VahanProViewModle
    lateinit var slotService: VahanProService


    lateinit var next_button: LinearLayout
    private lateinit var fileCallbackUri: ValueCallback<Array<Uri>>
    lateinit var paymentRequest: BeforePaymentRequest
    override fun onBackPressed() {
        //  super.onBackPressed()

        VUtility.exitAppPopUp(this, "Are you sure you want to leave?")

    }

    companion object {
        private const val PERMISSION_CODE_READ_EXTERNAL_STORAGE = 5001
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_informational_web_view)

        webView = findViewById(R.id.paymentWv)
        next_button = findViewById(R.id.next_button)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        slotService = VahanProService.getInstance(this)

        slotViewModel =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(slotService))
            )[VahanProViewModle::class.java]
        viewModel =
            ViewModelProvider(
                this,
                VahanViewXmlMFactory(VahanXmlRepository(retrofitService))
            )[VahanXmlViewModle::class.java]
        createReadPermission()
        try {
            state_code = intent.getStringExtra("state_code")!!
            appl_no = intent.getStringExtra("App_no")!!
            rc_no = intent.getStringExtra("rc_number")!!
            purpose_code = intent.getStringExtra("purpose_code")!!
            offCd = intent.getStringExtra("off_code")!!
            paymentRequest =
                intent.getSerializableExtra(VContant.FINAL_SUBMIT) as BeforePaymentRequest

            pDialog.show()
            viewModel.dms_url(state_code, appl_no, rc_no, purpose_code)

            viewModel.getdmsUrl.observe(this) {
                pDialog.dismiss()
                //    Log.e("Result -- > ", it.urlDocUpload.toString())
                printUrl = it.urlDocUpload.toString().trim()
                initUI()

            }

            viewModel.errorMessage.observe(this) {
                pDialog.dismiss()
                redirect_needto_be_close()

            }


            slotViewModel.slotUserDataResponseData.observe(this) {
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
                    startActivity(intent)
                    finish()

                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

            slotViewModel.slotUserDataErrorData.observe(this) {
                try {
                    if (pDialog.isShowing)
                        pDialog.dismiss()

                    if (it.equals("Internet Issue", true)) {
                        Toast.makeText(
                            this@VahanDms,
                            getString(R.string.no_internet),
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        popUpErrorSlotMsg(it)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }

            }


            slotViewModel.FinalRequestSubmitResponseLivedata.observe(this) {

                try {
                    if (it != null) {
                        if (it.application_status) {
                            checkPaymentStatus()
                        } else {
                            if (pDialog.isShowing) {
                                pDialog.dismiss()
                            }
                            pop_up_for_validation(
                                this,
                                "Please Upload all the Required Documents then You will be able to do Final Submission of Application."
                            )

                        }

                    } else {
                        if (pDialog.isShowing) {
                            pDialog.dismiss()

                        }
                        pop_up_for_validation(
                            this,
                            "Please Upload all the Required Documents then You will be able to do Final Submission of Application."
                        )


                    }

                } catch (e: Exception) {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                        pop_up_for_validation(
                            this,
                            "Please Upload all the Required Documents then You will be able to do Final Submission of Application."
                        )

                    }

                }


            }

            slotViewModel.FinalRequestSubmitResponseLivedataError.observe(this) {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                    pop_up_for_validation(
                        this,
                        "Please Upload all the Required Documents then You will be able to do Final Submission of Application."
                    )

                }
            }


        } catch (e: Exception) {
            e.printStackTrace()

        }

        mvvm_back = findViewById(R.id.mvvm_back)
        mvvm_back.setOnClickListener {
            VUtility.exitAppPopUp(this, "Are you sure you want to leave?")

        }

        nexGenHolder = findViewById(R.id.nexGenHolder)
        nexGenHolder.setOnClickListener { openHomeActivity() }


    }

    @SuppressLint("SetTextI18n")
    private fun popUpErrorSlotMsg(it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)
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

    @SuppressLint("SetJavaScriptEnabled", "NewApi")
    private fun initUI() {

        webView.settings.javaScriptEnabled = true
        webView.settings.loadWithOverviewMode = true
        webView.settings.useWideViewPort = true
        webView.settings.domStorageEnabled = true
        webView.settings.allowFileAccess = true
        webView.settings.allowContentAccess = true
        webView.settings.javaScriptCanOpenWindowsAutomatically = true
        webView.requestFocus(View.FOCUS_DOWN)

        webView.reload()

        webView.setInitialScale(1)

        if (!isOnline()) {
            return
        } else if (isOnline() && !isLoaded) loadWebView()
    }

    @SuppressLint("AddJavascriptInterface")
    private fun loadWebView() {
        webView.loadUrl(printUrl)
        webView.addJavascriptInterface(MyJavaScriptForDmsCallback(this@VahanDms), "HtmlViewer")

        webView.webViewClient = object : WebViewClient() {
            @SuppressLint("NewApi")
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val url = request?.url.toString()
                view?.loadUrl(url)
                return super.shouldOverrideUrlLoading(view, request)
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                setProgressDialogVisibility(true)
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                isLoaded = true
                setProgressDialogVisibility(false)

                webView.loadUrl("javascript:HtmlViewer.showHTML(document.getElementsByTagName('body')[0].innerHTML);")

                webView.loadUrl("javascript:HtmlViewer")

                super.onPageFinished(view, url)
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                isLoaded = false
                val errorMessage = "Got Error! $error"
                setProgressDialogVisibility(false)
                super.onReceivedError(view, request, error)
            }
        }

        webView.webChromeClient = object : WebChromeClient() {
            override fun onShowFileChooser(
                webView: WebView,
                filePathCallback: ValueCallback<Array<Uri>>,
                fileChooserParams: FileChooserParams
            ): Boolean {
                fileCallbackUri = filePathCallback
                val intent = fileChooserParams.createIntent()
                getFileLauncher.launch(intent)
                return true
            }

        }
    }

    var getFileLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data: Intent? = result.data
                val contentURI = data?.data

                if (contentURI != null) {
                    fileCallbackUri.onReceiveValue(arrayOf(contentURI))
                } else {
                    fileCallbackUri.onReceiveValue(null)
                }
            } else if (result.resultCode == Activity.RESULT_CANCELED) {
                fileCallbackUri.onReceiveValue(null)
            } else {
                fileCallbackUri.onReceiveValue(null)
            }
        }

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (visible) progress = Progress(this, R.string.please_wait, cancelable = true)
            progress?.apply { if (visible) show() else dismiss() }
        } catch (e: WindowManager.BadTokenException) {
            e.printStackTrace()
        }
    }


    private fun isOnline(): Boolean {
        val connectivityManager =
            getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager
        val capabilities =
            connectivityManager.getNetworkCapabilities(connectivityManager.activeNetwork)
        if (capabilities != null) {
            when {
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> {
                    Log.i("Internet", "NetworkCapabilities.TRANSPORT_CELLULAR")
                    return true
                }

                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> {
                    Log.i("Internet", "NetworkCapabilities.TRANSPORT_WIFI")
                    return true
                }

                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> {
                    Log.i("Internet", "NetworkCapabilities.TRANSPORT_ETHERNET")
                    return true
                }
            }
        }
        return false
    }


    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {

            d.dismiss()

        }
        d.show()
    }


    fun redirect_needto_be_close() {

        val intent_redirect = Intent(this, FeesDetailsScreen::class.java)
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.HYPOTHICATION_TERMINATION_CODE.toString(), true)
        ) {
            intent_redirect.putExtra(
                VContant.NEXGEN_INTENT_CODE,
                VContant.HYPOTHICATION_TERMINATION_CODE
            )
            intent_redirect.putExtra(VContant.HYPOTHICATION_TERMINATION_CODE, hptObject)

        }
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.HYPOTHECATION_ADDITION_CODE.toString(), true)
        ) {
            intent_redirect.putExtra(
                VContant.NEXGEN_INTENT_CODE,
                VContant.HYPOTHECATION_ADDITION_CODE
            )
            intent_redirect.putExtra(VContant.HYPOTHECATION_ADDITION_CODE, hpaObject)

        }

        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.DUPLICATE_RC_CODE.toString(), true)
        ) {
            intent_redirect.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.DUPLICATE_RC_CODE)
            intent_redirect.putExtra(VContant.DUPLICATE_RC_CODE, duplicate_RC)

        }
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.CHANGE_OF_ADDRESS_CODE.toString(), true)
        ) {
            intent_redirect.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.CHANGE_OF_ADDRESS_CODE)
            intent_redirect.putExtra("COV", confirm_details)

        }

        intent_redirect.putExtra(VContant.APP_NO, appl_no)
        intent_redirect.putExtra("state_code", state_code)
        intent_redirect.putExtra("rc_number", rc_no)
        intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
        startActivity(intent_redirect)
        finish()

    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    private fun createReadPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
                val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                requestPermissions(permissions, PERMISSION_CODE_READ_EXTERNAL_STORAGE)
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_CODE_READ_EXTERNAL_STORAGE) {
            if (grantResults.isNotEmpty() && grantResults[0] != PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Please grant permission to proceed", Toast.LENGTH_SHORT)
                    .show()
                createReadPermission()
            }
        }
    }


    private class MyJavaScriptInterface(private val ctx: Context) {
        @JavascriptInterface
        fun showHTML(html: String?) {
            //     Log.e("Result-->After Payment ", html!!)
            try {
                val jsonObject = JSONObject(html.toString())
                if (jsonObject.has("response")) {
                    val string = jsonObject.getString("response")
                    if (!string.isNullOrEmpty()) {
                        try {

                            val int_payment = Intent(ctx, VahanPaymentStatusScreen::class.java)
                            int_payment.putExtra("EncString", string)
                            ctx.startActivity(int_payment)
                            (ctx as Activity).finish()


                        } catch (e: Exception) {
                            e.printStackTrace()
                        }


                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
    }

    private fun checkPaymentStatus() {
        try {
            slotViewModel.checkSlotEligility(this, appl_no)
            // slotViewModel.checkSlotEligility("GJ220428V0525993")
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    //check for upload the doc --
    private fun checkForDocUploadStatus() {
        try {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            pDialog.show()


            //   slotViewModel.submitFinalRequest(paymentRequest)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun pop_up_for_validation(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.validate_pop_up_for_document)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()

            val intent = Intent(this, VahanDms::class.java)
            intent.putExtra("state_code", state_code)
            intent.putExtra("App_no", appl_no)
            intent.putExtra("rc_number", rc_no)
            intent.putExtra("purpose_code", purpose_code)
            intent.putExtra("off_code", offCd)
            intent.putExtra(VContant.FINAL_SUBMIT, paymentRequest)
            startActivity(intent)
            finish()

        }

        d.show()
    }


}