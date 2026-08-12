package com.nic.mparivahan.Echallan.EchallanNew

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.http.SslError
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.print.PrintAttributes
import android.print.PrintDocumentAdapter
import android.print.PrintManager
import android.provider.Settings
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.webkit.SslErrorHandler
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.EchallanConstant
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.PrintChallanWebViewBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class PrintChallanWebView : AppCompatActivity() {

    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    private var printUrl: String = ""
    private var receiptUrl: String = ""
    private var challanNo: String = ""
    private var fromActivity: String = ""
    lateinit var langSession: LanguageKeySession
    private lateinit var binding: PrintChallanWebViewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = PrintChallanWebViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@PrintChallanWebView)
        printUrl = intent.getStringExtra(EchallanConstant.CHALLAN_PDF_URL)!!
        receiptUrl = intent.getStringExtra(EchallanConstant.CHALLAN_RECEIPT_URL)!!
        challanNo = intent.getStringExtra(EchallanConstant.CHALLAN_NO)!!
        fromActivity = intent.getStringExtra(EchallanConstant.FROM_ACTIVITY)!!
        initUI()
    }

    @SuppressLint("SetJavaScriptEnabled", "NewApi")
    private fun initUI() {
        binding.paymentWv.settings.javaScriptEnabled = true

        if (!isOnline()) {
            showNoNetSnackBar()
            return
        } else if (isOnline() && !isLoaded) loadWebView()

        binding.echallanHolder.mvvmBack.setOnClickListener {
            if (binding.paymentWv.canGoBack()) {
                if (fromActivity.isNotEmpty() && fromActivity.equals("byPassPayment", true)) {
                    val intent = Intent(this, PaymentSearchChallan::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    startActivity(intent)
                    finish()
                } else {
                    binding.paymentWv.goBack()
                }
            } else {
                showToastToExit()
            }
        }

        binding.echallanHolder.nexGenHolder.setOnClickListener { openHomeActivity() }

        if (Utility.isNotNullEmpty(fromActivity)) {
            if (fromActivity.equals("paymentSearchChallanDetails", true)) {
                binding.echallanHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT_SEARCH,
                    getString(R.string.online_challan_payment)
                )
            } else if (fromActivity.equals("reprintReceiptActivity", true)) {
                binding.echallanHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_REPRINT_RECEIPT,
                    getString(R.string.reprint_receipt)
                )
            } else if (fromActivity.equals("searchChallanDetails", true)) {
                binding.echallanHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_STATUS,
                    getString(R.string.challan1)
                )
            } else if (fromActivity.equals("printReceiptActivity", true)) {
                binding.echallanHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PRINT_RECEIPT, getString(
                        R.string.print_receipt
                    )
                )
            } else if (fromActivity.equals("verifyPaymentChallanDetails", true)) {
                binding.echallanHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT_SEARCH,
                    getString(R.string.online_challan_payment)
                )
            }else if (fromActivity.equals("printChallan", true)) {
                binding.echallanHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DOWNLOAD,
                    getString(R.string.challan_print)
                )
            }
        }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun loadWebView() {
        var currentUrl = printUrl
        if (Utility.isNotNullEmpty(receiptUrl)) {
            currentUrl = receiptUrl
        }
        val newUA = "Mozilla/5.0 (X11; U; Linux i686; en-US; rv:1.9.0.4) Gecko/20100101 Firefox/4.0"
        binding.paymentWv.settings.userAgentString = newUA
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
        binding.paymentWv.loadUrl(currentUrl)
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
                super.onPageFinished(view, url)
                isLoaded = true
                setProgressDialogVisibility(false)
                createWebPrintJob(view!!)
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                isLoaded = false
                Log.d("Error", error.toString())
                //val errorMessage = "Got Error! $error"
                //Toast.makeText(this@PrintChallanWebView, errorMessage, Toast.LENGTH_SHORT).show()
                setProgressDialogVisibility(false)
                super.onReceivedError(view, request, error)
            }

            override fun onReceivedSslError(
                view: WebView?,
                handler: SslErrorHandler,
                error: SslError
            ) {
                handler.cancel()
                var message = "SSL Certificate error."
                when (error.primaryError) {
                    SslError.SSL_UNTRUSTED -> message =
                        "The certificate authority is not trusted."

                    SslError.SSL_EXPIRED -> message = "The certificate has expired."
                    SslError.SSL_IDMISMATCH -> message = "The certificate Hostname mismatch."
                    SslError.SSL_NOTYETVALID -> message = "The certificate is not yet valid."
                }

                Log.e("dl-ssl", message)
            }
        }
    }

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (visible) progress = Progress(this, R.string.blank, cancelable = true)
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

    private fun showNoNetSnackBar() {
        val snack = Snackbar.make(
            binding.rootView,
            langSession.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                getString(R.string.service_unavable_please_try)
            )!!, Snackbar.LENGTH_INDEFINITE
        )
        snack.setAction(getString(R.string.settings)) {
            startActivity(Intent(Settings.ACTION_WIFI_SETTINGS))
        }
        snack.show()
    }

    private fun showToastToExit() {
        when {
            doubleBackToExitPressedOnce -> {
                if (fromActivity.isNotEmpty() && fromActivity.equals("byPassPayment", true)) {
                    val intent = Intent(this, PaymentSearchChallan::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    startActivity(intent)
                    finish()
                } else {
                    onBackPressed()
                }
            }

            else -> {
                doubleBackToExitPressedOnce = true
                Toast.makeText(
                    this,
                    langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_DOUBLE_CLICK_EXIT,
                        getString(R.string.double_click_to_exit)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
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
                    if (fromActivity.isNotEmpty() && fromActivity.equals("byPassPayment", true)) {
                        val intent = Intent(this, PaymentSearchChallan::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                        startActivity(intent)
                        finish()
                    } else {
                        binding.paymentWv.goBack()
                    }
                } else {
                    showToastToExit()
                }
                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }


    @SuppressLint("NewApi")
    private fun createWebPrintJob(webView: WebView) {

        val printManager: PrintManager =
            this.getSystemService(Context.PRINT_SERVICE) as PrintManager

        val printAdapter: PrintDocumentAdapter = webView.createPrintDocumentAdapter(challanNo)

        val jobName = getString(R.string.app_name) + challanNo
        printManager.print(jobName, printAdapter, PrintAttributes.Builder().build())
    }

}