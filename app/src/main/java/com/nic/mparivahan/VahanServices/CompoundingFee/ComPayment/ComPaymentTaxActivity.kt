package com.nic.mparivahan.VahanServices.CompoundingFee.ComPayment

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.webkit.CookieManager
import android.webkit.JavascriptInterface
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.MislinessfeepaymentBinding
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusVM
import org.json.JSONObject

class ComPaymentTaxActivity : AppCompatActivity() {

    var beforepaymenturl: String = ""
    private lateinit var mBinding: MislinessfeepaymentBinding
    private lateinit var viewModel: DlApplStatusVM
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    lateinit var languageKeySession: LanguageKeySession

    var Servicename: String = " "

    private class MyJavaScriptInterface(
        val context: Context
    ) {
        @JavascriptInterface
        fun showHTML(mResponse: String?) {
            try {
                val jsonObject = JSONObject(mResponse)
                if (jsonObject.has("response")) {
                    val receipt_no = jsonObject.getString("response")
                    val int_payment = Intent(context, CompPaymentStatusScreen::class.java)
                    int_payment.putExtra("EncString", receipt_no)
                    int_payment.putExtra("ServiceName", "Payment Status")
                    context.startActivity(int_payment)
                    (context as Activity).finish()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = DataBindingUtil.setContentView(this, R.layout.mislinessfeepayment)
        viewModel = ViewModelProvider(this)[DlApplStatusVM::class.java]
        languageKeySession = LanguageKeySession(this)

        mBinding.headerLayout.serviceLabel.text = languageKeySession.getPrefsData(
            LanguageConstants.comp_FeePayment,
            getString(R.string.compoundFee)
        )
        intUI()
        webviewSetting()
    }


    @SuppressLint("SetJavaScriptEnabled", "NewApi", "JavascriptInterface", "AddJavascriptInterface")
    private fun intUI() {

        mBinding.headerLayout.mvvmBack.setOnClickListener {
            goBackPopup("Are you sure want to go back?")
        }

        if (intent != null) {
            try {
                beforepaymenturl = intent.extras?.get("url").toString()
                Servicename = intent.extras?.get("ServiceName").toString()
                mBinding.headerLayout.serviceLabel.text = Servicename.toString()

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    @SuppressLint("SetTextI18n")
    fun goBackPopup(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.confirmation_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        txt_dialog.text = message

        val okButton: TextView = d.findViewById(R.id.pop_up_proceed)
        okButton.text = "OK"

        okButton.setOnClickListener { onBackPressed() }
        val cancelButton: TextView = d.findViewById(R.id.pop_up_cancel)
        cancelButton.setOnClickListener { d.dismiss() }

        d.show()

    }


    private fun webviewSetting() {

        val newUA = "Mozilla/5.0 (X11; U; Linux i686; en-US; rv:1.9.0.4) Gecko/20100101 Firefox/4.0"
        mBinding.paymentWv.settings.userAgentString = newUA
        mBinding.paymentWv.settings.allowFileAccess = true
        mBinding.paymentWv.settings.allowContentAccess = true
        mBinding.paymentWv.settings.javaScriptCanOpenWindowsAutomatically = true
        mBinding.paymentWv.settings.setSupportMultipleWindows(true)

        mBinding.paymentWv.settings.javaScriptEnabled = true
        mBinding.paymentWv.settings.domStorageEnabled = true
        mBinding.paymentWv.settings.useWideViewPort = true
        mBinding.paymentWv.settings.loadWithOverviewMode = true
        mBinding.paymentWv.settings.builtInZoomControls = true
        mBinding.paymentWv.clearCache(true)
        mBinding.paymentWv.reload()
        mBinding.paymentWv.requestFocus(View.FOCUS_DOWN)
        Log.d("url_new", beforepaymenturl.toString())

        CookieManager.getInstance().setAcceptCookie(true)

        mBinding.paymentWv.loadUrl(beforepaymenturl)
        mBinding.paymentWv.addJavascriptInterface(MyJavaScriptInterface(this), "HtmlViewer")

        mBinding.paymentWv.webViewClient = object : WebViewClient() {

            @SuppressLint("NewApi")
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val url = request?.url.toString()
                view?.loadUrl(url)
                Log.e("dl-url_finish", url)
                return true
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?)
            {
                //mBinding.shimmerViewContainer.startShimmer()
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                isLoaded = true
                //mBinding.shimmerViewContainer.stopShimmer()
                mBinding.shimmerViewContainer.visibility = View.GONE

                mBinding.paymentWv.visibility = View.VISIBLE
                mBinding.paymentWv.loadUrl("javascript:HtmlViewer.showHTML(document.getElementsByTagName('body')[0].innerHTML);")
                mBinding.paymentWv.loadUrl("javascript:HtmlViewer")

                Log.e("dl-js2", url.toString())
                super.onPageFinished(view, url)
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                isLoaded = false
                val errorMessage = "Got Error! $error"
                Log.e("dl-js", errorMessage.toString())
                finish()
                //mBinding.shimmerViewContainer.stopShimmer()
                mBinding.shimmerViewContainer.visibility = View.GONE

                super.onReceivedError(view, request, error)
            }

        }
    }


    private fun showToastToExit() {
        when {
            doubleBackToExitPressedOnce -> {
                onBackPressed()
            }

            else -> {
                doubleBackToExitPressedOnce = true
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
                if (mBinding.paymentWv.canGoBack()) {
                    onBackPressed()
                } else {
                    showToastToExit()
                }
                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }

    override fun onPause() {
        super.onPause()
        mBinding.paymentFeeWv.onPause()
        mBinding.paymentFeeWv.pauseTimers()
    }

    override fun onResume() {
        super.onResume()
        mBinding.paymentFeeWv.onResume()
        mBinding.paymentFeeWv.resumeTimers()
    }


}