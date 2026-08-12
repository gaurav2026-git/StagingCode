package com.nic.mparivahan.Echallan

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Base64
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.webkit.*
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.startActivity
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.Echallan.Model.SearchChallanResultModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ChallanPaymentWebviewBinding
import org.json.JSONObject

class VerifyPendingChallanWebView : AppCompatActivity() {


    private class MyJavaScriptInterface(private val ctx: Context, private val fromActivity: String) {
        @JavascriptInterface
        fun showHTML(html: String?) {
            Log.e("Result-->", html!!)
            try {
                val jsonObject = JSONObject(html)
                if (jsonObject.has(EchallanConstant.CHALLANNO)) {
                    if (fromActivity.equals("verifyPayment", true)){
                        ctx.startActivity(Intent(ctx, VerifyPaymentChallan::class.java))
                    }else {
                        ctx.startActivity(Intent(ctx, PaymentSearchChallan::class.java))
                    }
                }


            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
    }

    private var pgiUrl: String = ""
    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    private var fromActivity = ""
    private lateinit var binding: ChallanPaymentWebviewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.challan_payment_webview)
        binding = ChallanPaymentWebviewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (intent != null) {
            pgiUrl = intent.getStringExtra(EchallanConstant.PGI_URL)!!
            fromActivity = intent.getStringExtra(EchallanConstant.FROM_ACTIVITY)!!
        }

        intUI()
    }

    @SuppressLint("SetJavaScriptEnabled", "NewApi", "JavascriptInterface", "AddJavascriptInterface")
    private fun intUI() {
        binding.holder1.mvvmBack.setOnClickListener {
            if (binding.paymentWv.canGoBack()) {
                binding.paymentWv.goBack()
            } else {
                showToastToExit()
            }
        }

        binding.holder1.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }


        binding.paymentWv.settings.builtInZoomControls = true
        binding.paymentWv.settings.setSupportZoom(true)
        binding.paymentWv.isVerticalScrollBarEnabled = true
        binding.paymentWv.settings.javaScriptEnabled = true

        binding.paymentWv.loadUrl(pgiUrl)

        binding.paymentWv.addJavascriptInterface(MyJavaScriptInterface(this, fromActivity), "HtmlViewer")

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
                //val errorMessage = "Got Error! $error"
                //Toast.makeText(this@ChallanPaymentWebView, errorMessage, Toast.LENGTH_SHORT).show()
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