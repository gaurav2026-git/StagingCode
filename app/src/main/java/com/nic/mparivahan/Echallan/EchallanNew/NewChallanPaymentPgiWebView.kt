package com.nic.mparivahan.Echallan.EchallanNew

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.webkit.CookieManager
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.Model.SearchChallanResultModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ChallanPaymentWebviewBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class NewChallanPaymentPgiWebView : AppCompatActivity() {

    var selectedChallan: SearchChallanResultModel? = null
    var searchType : String = ""
    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    private lateinit var binding : ChallanPaymentWebviewBinding
    lateinit var langSession: LanguageKeySession
    private var paymentType: String = ""
    private var fromActivity : String = ""
    private var paymentPgiUrl = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.challan_payment_webview)
        binding = ChallanPaymentWebviewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@NewChallanPaymentPgiWebView)
        progress = Progress(this, R.string.blank, cancelable = true)
        selectedChallan = intent.getParcelableExtra(EchallanConstant.SELECTED_DATA)
        fromActivity = intent.getStringExtra(EchallanConstant.FROM_ACTIVITY)!!
        if (intent.hasExtra(EchallanConstant.TYPE))
            searchType = intent.getStringExtra(EchallanConstant.TYPE)!!
        paymentType = intent.getStringExtra(EchallanConstant.PAYMENTTYPE)!!
        if (intent.hasExtra(EchallanConstant.REQUEST_URL)) {
            paymentPgiUrl = intent.getStringExtra(EchallanConstant.REQUEST_URL)!!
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
        if (Utility.isNotNullEmpty(fromActivity)){
            if (fromActivity.equals("challanPayment", true)){
                binding.holder1.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT_SEARCH,
                    getString(R.string.online_challan_payment)
                )
            } else {
                binding.holder1.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_VERIFY_PAYMENT_STATUS,
                    getString(R.string.verify_challan_payment)
                )
            }
        }

        binding.paymentWv.settings.javaScriptEnabled = true
        binding.paymentWv.settings.domStorageEnabled = true
        binding.paymentWv.settings.useWideViewPort = true
        binding.paymentWv.settings.loadWithOverviewMode = true
        binding.paymentWv.settings.builtInZoomControls = true
        binding.paymentWv.clearCache(true)
        binding.paymentWv.reload()
        binding.paymentWv.requestFocus(View.FOCUS_DOWN)
        val userSession = UserSessionManager(this)

        Log.d("Payment Url", paymentPgiUrl)
        //val newUrl: String = "https://staging.parivahan.gov.in/echallan/mparivahan-api/payment?" + "challan_no=" + selectedChallan?.challanNo + "&mobile_no=" + userSession.getMobileNo()
        CookieManager.getInstance().setAcceptCookie(true)
        //Log.v("Payment Url", newUrl)
        binding.paymentWv.loadUrl(paymentPgiUrl)
        //binding.paymentWv.addJavascriptInterface(MyJavaScriptInterface(this, selectedChallan!!, searchType, paymentType), "HtmlViewer")

        binding.paymentWv.webViewClient = object : WebViewClient() {
            @SuppressLint("NewApi")
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {

                val url = request?.url.toString()

                Log.d("Override Url", url)

                // Detect payment response URL
                if (url.contains("data=")) {

                    try {

                        val uri = request?.url
                        val response = uri?.getQueryParameter("data")

                        Log.d("PAYMENT_RESPONSE", response ?: "NULL")

                        if (!response.isNullOrEmpty()) {

                            val intent = Intent(
                                this@NewChallanPaymentPgiWebView,
                                NewPaymentResponseActivity::class.java
                            )

                            intent.putExtra(
                                EchallanConstant.AFTER_PAYMENT_STRING,
                                response
                            )

                            intent.putExtra(
                                EchallanConstant.FROM_ACTIVITY,
                                fromActivity
                            )

                            intent.putExtra(
                                EchallanConstant.SEARCHTYPE,
                                searchType
                            )

                            intent.putExtra(
                                EchallanConstant.PAYMENTTYPE,
                                paymentType
                            )

                            intent.putExtra(
                                EchallanConstant.STATECD,
                                selectedChallan?.stateCd
                            )

                            intent.putExtra(
                                EchallanConstant.DTPCD,
                                selectedChallan?.trafficPolice
                            )

                            startActivity(intent)
                            finish()

                            return true
                        }

                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }

                view?.loadUrl(url)
                return true
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                //setProgressDialogVisibility(true)
                /*if (!isFinishing && !isDestroyed) {
                    try {
                        progress?.show()
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }*/
                setProgressDialogVisibility(true)
                Log.d("Started", url.toString())
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?)
            {
                isLoaded = true
                Log.d("Finish Url", url.toString())
                setProgressDialogVisibility(false)
                //binding.paymentWv.loadUrl("javascript:HtmlViewer.showHTML(document.getElementsByTagName('body')[0].innerHTML);")
                //binding.paymentWv.loadUrl("javascript:HtmlViewer")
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
            if (!isFinishing && !isDestroyed) {
                if (visible) {
                    progress?.show()
                } else {
                    progress?.dismiss()
                }
            }
        } catch (e: Exception) {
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
                Toast.makeText(this, langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DOUBLE_CLICK_EXIT, getString(
                        R.string.double_click_to_exit)), Toast.LENGTH_SHORT).show()
                Handler(Looper.myLooper()!!).postDelayed({ doubleBackToExitPressedOnce = false }, 2000)
            }
        }
    }
    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            if (keyCode == KeyEvent.KEYCODE_BACK) {
                if (binding.paymentWv.canGoBack()) {
                    binding.paymentWv.goBack()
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

    override fun onDestroy() {
        progress?.dismiss()
        super.onDestroy()
    }
}