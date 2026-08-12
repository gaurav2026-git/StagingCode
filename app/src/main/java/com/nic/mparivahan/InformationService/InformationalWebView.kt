package com.nic.mparivahan.InformationService

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.net.http.SslError
import android.os.Bundle
import android.util.Log
import android.view.View
import android.webkit.SslErrorHandler
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.coordinatorlayout.widget.CoordinatorLayout
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R


class InformationalWebView : AppCompatActivity() {
    lateinit var printUrl: String
    lateinit var titletxt: String

    private lateinit var webView: WebView
    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    private lateinit var rootView: CoordinatorLayout
    lateinit var mvvm_back: ImageView
    lateinit var service_label: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.information_service)
        webView = findViewById(R.id.paymentWv)
        rootView = findViewById(R.id.rootView)
        service_label = findViewById(R.id.service_label)
        printUrl = intent.getStringExtra("URL")!!
     //   Log.d("WebView", "Loading URL (WebResourceRequest): $printUrl")

        titletxt = intent.getStringExtra("title")!!
        service_label.setText(titletxt)
        initUI()

    }

    @SuppressLint("SetJavaScriptEnabled", "NewApi")
    private fun initUI()
    {
        mvvm_back = findViewById(R.id.mvvm_Back)
        mvvm_back.setOnClickListener {
            finish()
        }
        loadWebView()
    }

    private fun loadWebView()
    {
        val webSettings = webView.settings
        webSettings.javaScriptEnabled = true
        webView.settings.allowFileAccess = true
        webView.setLayerType(View.LAYER_TYPE_SOFTWARE, null)
        WebView.setWebContentsDebuggingEnabled(true)
        webView.settings.mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW

        webView.settings.allowContentAccess = true
        webView.settings.javaScriptCanOpenWindowsAutomatically = true
        webView.settings.domStorageEnabled = true
        webView.settings.useWideViewPort = true
        webView.settings.loadWithOverviewMode = true
        webView.settings.builtInZoomControls = true
        webView.settings.setSupportMultipleWindows(true)

        webView.webViewClient = object : WebViewClient() {
            @SuppressLint("NewApi")
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val url = request?.url.toString()
                Log.d("WebView", "Loading URL (WebResourceRequest): $url")
                return handleUrlLoading(view, url)
            }

            override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {
             //   Log.d("WebView", "Loading URL (String): $url")
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                startActivity(intent)
               // return handleUrlLoading(view, url)
                return false
            }

            private fun handleUrlLoading(view: WebView?, url: String?): Boolean {

             //   Log.e("WebView", "Loading URL (String): $url")

                if (url != null) {

                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                    startActivity(intent)
                    // Handle internal and external URLs
                    return if (url.contains("http"))
                    {
                        view?.loadUrl(url) // Internal links
                        true
                    } else {
                        // Open external links in the default browser
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                        startActivity(intent)
                        true
                    }
                }
                return false
            }

            override fun onReceivedSslError(view: WebView, handler: SslErrorHandler, error: SslError) {
                Log.e("WebView", "SSL Error: ${error.primaryError}")
               // handler.proceed() // Handle SSL errors (for debugging only, not recommended for production)
                handler.cancel()  // Always cancel the load

            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                Log.e("WebView", "Error loading URL: ${request.url} - ${error.description}")
                super.onReceivedError(view, request, error)
            }
        }
        webView.loadUrl(printUrl)
    }
}