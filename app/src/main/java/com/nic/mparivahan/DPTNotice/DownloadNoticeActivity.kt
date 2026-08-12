package com.nic.mparivahan.DPTNotice

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.print.PrintAttributes
import android.print.PrintDocumentAdapter
import android.print.PrintManager
import android.provider.Settings
import android.view.KeyEvent
import android.view.WindowManager
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.RelativeLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.PrintChallanWebViewBinding

class DownloadNoticeActivity: AppCompatActivity() {

    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    private var printUrl : String = ""
    private var challanNo : String = ""
    private var fromActivity: String = ""
    private lateinit var nexGenHolder : RelativeLayout
    lateinit var langSession: LanguageKeySession
    lateinit var binding: PrintChallanWebViewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = PrintChallanWebViewBinding.inflate(layoutInflater)
        setContentView(binding.rootView)
        langSession = LanguageKeySession(this@DownloadNoticeActivity)
        printUrl = intent.getStringExtra(EchallanConstant.CHALLAN_PDF_URL)!!
        challanNo = intent.getStringExtra(EchallanConstant.CHALLAN_NO)!!
        fromActivity = intent.getStringExtra(EchallanConstant.FROM_ACTIVITY)!!
        binding.echallanHolder.vahanServiceLable.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_DOWNLOAD_NOTICE, getString(
                R.string.download_notice
            )
        )
        initUI()
    }

    @SuppressLint("SetJavaScriptEnabled", "NewApi")
    private fun initUI() {

        binding.echallanHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }
        nexGenHolder = findViewById(R.id.nexGenHolder)
        binding.paymentWv.settings.javaScriptEnabled = true

        if (!isOnline()) {
            showNoNetSnackBar()
            return
        }else if (isOnline() && !isLoaded) loadWebView()

        binding.echallanHolder.mvvmBack.setOnClickListener {
            if (binding.paymentWv.canGoBack()) {
                binding.paymentWv.goBack()
            } else {
                showToastToExit()
            }
        }

        nexGenHolder.setOnClickListener { openHomeActivity() }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    private fun loadWebView() {
        binding.paymentWv.loadUrl(printUrl)
        binding.paymentWv.webViewClient = object : WebViewClient() {
            @SuppressLint("NewApi")
            override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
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
                createWebPrintJob(view!!)
                super.onPageFinished(view, url)
            }

            override fun onReceivedError(view: WebView, request: WebResourceRequest, error: WebResourceError) {
                isLoaded = false
                setProgressDialogVisibility(false)
                super.onReceivedError(view, request, error)
            }
        }
    }

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (visible) progress = Progress(this, R.string.blank, cancelable = true)
            progress?.apply { if (visible) show() else dismiss() }
        }catch (e: WindowManager.BadTokenException){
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
                    return true
                }
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> {
                     return true
                }
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> {
                     return true
                }
            }
        }
        return false
    }

    private fun showNoNetSnackBar() {
        val snack = Snackbar.make(binding.rootView,
            langSession.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE, getString(
                    R.string.service_unavable_please_try))!!, Snackbar.LENGTH_INDEFINITE)
        snack.setAction(getString(R.string.settings)) {
            startActivity(Intent(Settings.ACTION_WIFI_SETTINGS))
        }
        snack.show()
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


    @SuppressLint("NewApi")
    private fun createWebPrintJob(webView: WebView) {

        val printManager: PrintManager =
            this.getSystemService(Context.PRINT_SERVICE) as PrintManager

        val printAdapter: PrintDocumentAdapter = webView.createPrintDocumentAdapter(challanNo)

        val jobName = getString(R.string.app_name) + challanNo
        printManager.print(jobName, printAdapter, PrintAttributes.Builder().build())
    }
}