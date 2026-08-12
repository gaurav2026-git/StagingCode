package com.nic.mparivahan.VahanServices.VahanApplicationStatus

import android.annotation.SuppressLint
import android.app.Activity
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.webkit.CookieManager
import android.webkit.JavascriptInterface
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanPayment.VahanPaymentStatusScreen
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityInformationalWebViewBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import org.apache.http.util.EncodingUtils
import org.json.JSONObject

class VahanPendingTransactionPayment : AppCompatActivity() {
    private class MyJavaScriptInterface(private val ctx: VahanPendingTransactionPayment) {
        @JavascriptInterface
        fun showHTML(html: String?) {
            try {
                val jsonObject = JSONObject(html.toString())
                if (jsonObject.has("response")) {
                    val string = jsonObject.getString("response")
                    if (!string.isNullOrEmpty()) {
                        try {
                            val int_payment = Intent(ctx, VahanPaymentStatusScreen::class.java)
                            int_payment.putExtra("EncString", string)
                            int_payment.putExtra(VContant.FINAL_SUBMIT, ctx.paymentRequest)
                            int_payment.putExtra(VContant.NEXGEN_isFACELESS, ctx.isFaceless)
                            int_payment.putExtra("RC", ctx.rc_number)
                            int_payment.putExtra("RcDetails", ctx.rcdetails)
                            int_payment.putExtra(VContant.NEXGEN_addahar_name, ctx.aadhar_name);
                            int_payment.putExtra(
                                VContant.NEXGEN_addahar_address,
                                ctx.aadhar_address
                            );
                            int_payment.putExtra("isPaymentPending", true)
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

    lateinit var binding: ActivityInformationalWebViewBinding
    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    lateinit var paymentUrl: String

    lateinit var state_code: String
    var appl_no: String = " "
    lateinit var rc_no: String
    lateinit var purpose_code: String
    lateinit var paymentRequest: BeforePaymentRequest
    var isFaceless: Boolean = false

    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    lateinit var pDialog: ProgressDialog


    private lateinit var viewModelBeforePayment: VahanProViewModle
    private lateinit var retrofitServiceBeforePayment: VahanProService
    private var paymentType: String = ""
    private var encData: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_informational_web_view)
        binding = ActivityInformationalWebViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        try {
            intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
            paymentUrl = intent.getStringExtra("URL").toString()
            state_code = intent.getStringExtra("state_code")!!
            rc_no = intent.getStringExtra("rc_number")!!
            purpose_code = intent.getStringExtra("purpose_code")!!
            paymentRequest =
                intent.getSerializableExtra(VContant.FINAL_SUBMIT) as BeforePaymentRequest
            isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
            aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
            aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
            rc_number = intent.getStringExtra("RC").toString()
            rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
            if (intent.hasExtra("PaymentType")) {
                paymentType = intent.getStringExtra("PaymentType")!!
            }
            if (intent.hasExtra("EncData")) {
                encData = intent.getStringExtra("EncData")!!
            }
            appl_no = if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                    .equals(VContant.RCPARTICULAR_CODE.toString(), true) || intent.getStringExtra(
                    VContant.NEXGEN_INTENT_CODE
                ).equals(VContant.HYPOTHECATION_CONTINUATION_CODE.toString(), true)
            ) {
                " "
            } else {
                intent.getStringExtra("App_no")!!
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }
        retrofitServiceBeforePayment = VahanProService.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        intUI()
        viewModelBeforePayment.getBeforeLiveData.observe(this) {
            pDialog.dismiss()
            try {
                if (it != null) {
                    Log.v("Before Payment", it.response_code)
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
            }
        }

        viewModelBeforePayment.getBeforeLiveDataError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
        }
    }

    @SuppressLint("SetJavaScriptEnabled", "NewApi", "JavascriptInterface", "AddJavascriptInterface")
    private fun intUI() {
        viewModelBeforePayment = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitServiceBeforePayment))
        ).get(VahanProViewModle::class.java)
        binding.holder1.mvvmBack.setOnClickListener {
            if (binding.paymentWv.canGoBack()) {
                binding.paymentWv.goBack()
            } else {
                showToastToExit()
            }
        }

        binding.holder1.nexGenHolder.setOnClickListener { openHomeActivity() }

        binding.paymentWv.settings.javaScriptEnabled = true
        binding.paymentWv.settings.domStorageEnabled = true
        binding.paymentWv.settings.useWideViewPort = true
        binding.paymentWv.settings.loadWithOverviewMode = true
        binding.paymentWv.settings.builtInZoomControls = true
        binding.paymentWv.clearCache(true)
        binding.paymentWv.reload()
        binding.paymentWv.requestFocus(View.FOCUS_DOWN)

        val newUrl: String = paymentUrl
        CookieManager.getInstance().setAcceptCookie(true)
        val headers = mapOf("X-Referer" to "NextGen_mParivahan")
        if (Utility.isNotNullEmpty(paymentType) && paymentType.equals("eTransePGI", true)) {
            val post: String = EchallanConstant.ENCDATA + "=" + encData

            Log.d("Etrans Pgi Transaction", post)
            binding.paymentWv.postUrl(newUrl, EncodingUtils.getBytes(post, EchallanConstant.BASE64))

        } else {
            val finalPgiUrl = newUrl + encData
            Log.d("Final Url Transaction", finalPgiUrl)
            binding.paymentWv.loadUrl(finalPgiUrl, headers)
        }
        //binding.paymentWv.loadUrl(newUrl)

        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.RCPARTICULAR_CODE.toString(), true) || intent.getStringExtra(
                VContant.NEXGEN_INTENT_CODE
            ).equals(VContant.HYPOTHECATION_CONTINUATION_CODE.toString(), true)
        ) {
            binding.paymentWv.addJavascriptInterface(MyJavaScriptInterface(this), "HtmlViewer")
        } else {
            binding.paymentWv.addJavascriptInterface(MyJavaScriptInterface(this), "HtmlViewer")
        }

        binding.paymentWv.webViewClient = object : WebViewClient() {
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
                binding.paymentWv.loadUrl("javascript:HtmlViewer.showHTML(document.getElementsByTagName('body')[0].innerHTML);")
                binding.paymentWv.loadUrl("javascript:HtmlViewer")
                super.onPageFinished(view, url)
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                isLoaded = false
                val errorMessage = "Got Error! $error"
                Toast.makeText(
                    this@VahanPendingTransactionPayment,
                    errorMessage,
                    Toast.LENGTH_SHORT
                ).show()
                setProgressDialogVisibility(false)
                super.onReceivedError(view, request, error)
            }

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

    private fun showToastToExit() {
        when {
            doubleBackToExitPressedOnce -> {
                onBackPressed()
            }

            else -> {
                doubleBackToExitPressedOnce = true
                Toast.makeText(this, getString(R.string.double_click_to_exit), Toast.LENGTH_SHORT)
                    .show()
                Handler(Looper.myLooper()!!).postDelayed(
                    { doubleBackToExitPressedOnce = false },
                    2000
                )
            }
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

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

}