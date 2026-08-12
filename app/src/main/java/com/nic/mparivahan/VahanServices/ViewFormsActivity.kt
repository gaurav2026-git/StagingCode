package com.nic.mparivahan.VahanServices

import android.Manifest
import android.annotation.SuppressLint
import android.app.DownloadManager
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.*
import android.util.Log
import android.view.KeyEvent
import android.webkit.*
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.databinding.ViewFormsBinding

class ViewFormsActivity : AppCompatActivity() {

    private lateinit var binding: ViewFormsBinding
    private var appendedUrl: String = ""
    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private val PERMISSION_CODE_READ_EXTERNAL_STORAGE: Int = 10211
    private var doubleBackToExitPressedOnce = false
    private var formType: String = ""
    private var applNo: String = ""
    lateinit var pDialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.view_forms)
        binding = ViewFormsBinding.inflate(layoutInflater)
        setContentView(binding.rootView)

        if (intent != null) {
            appendedUrl = intent.getStringExtra("url")!!
            formType = intent.getStringExtra("formType")!!
            applNo = intent.getStringExtra("applNo")!!
        }

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        createReadPermission()
        initUI()
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun initUI() {
        binding.holder.mvvmBack.setOnClickListener {
            if (binding.paymentWv.canGoBack()) {
                binding.paymentWv.goBack()
            } else {
                showToastToExit()
            }
        }

        binding.holder.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.paymentWv.settings.javaScriptEnabled = true
        // loadWebView()
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun loadWebView() {
        try
        {
            pDialog.show()
            val newUrl = "https://drive.google.com/viewerng/viewer?embedded=true&url=$appendedUrl"
            setWebViewSetting(binding.paymentWv)
            binding.paymentWv.loadUrl(newUrl)
            Log.e("Form URL ->",newUrl)
            binding.paymentWv.webViewClient = object : WebViewClient() {
                var checkOnPageStartedCalled = false
                @SuppressLint("NewApi")
                override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                    val url = request?.url.toString()
                    view?.loadUrl(url)
                    return super.shouldOverrideUrlLoading(view, request)
                }

                override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                    checkOnPageStartedCalled = true
                    super.onPageStarted(view, url, favicon)
                }

                override fun onPageFinished(view: WebView?, url: String?) {
                    if (checkOnPageStartedCalled) {
                        pDialog.dismiss()
                        try {
                            download()
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }

                    super.onPageFinished(view, url)
                }

                override fun onReceivedError(view: WebView, request: WebResourceRequest, error: WebResourceError) {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }
                    super.onReceivedError(view, request, error)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
        }

    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun setWebViewSetting(webView: WebView) {
        try {
            webView.settings.builtInZoomControls = true
            webView.settings.setSupportZoom(true)
            webView.settings.useWideViewPort = true
            webView.settings.javaScriptEnabled = true
            webView.settings.mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
            webView.settings.domStorageEnabled = true
            webView.settings.mediaPlaybackRequiresUserGesture = true
            webView.settings.allowFileAccess = true
            webView.settings.allowContentAccess = true

            val cm: CookieManager = CookieManager.getInstance()
            if (cm != null) {
                cm.setAcceptThirdPartyCookies(webView, true)
            } else {
                Log.d("Tag", "Failed to set Webview to accept 3rd party cookie")
            }
        }catch (e: Exception){
            e.printStackTrace()
        }
    }

    @SuppressLint("ObsoleteSdkInt")
    private fun createReadPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
                val permissions = arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE)
                requestPermissions(permissions, PERMISSION_CODE_READ_EXTERNAL_STORAGE)

            } else {
                loadWebView()
            }
        } else {
            loadWebView()
        }

    }

    private fun showToastToExit() {
        when {
            doubleBackToExitPressedOnce -> {
                finish()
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

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_CODE_READ_EXTERNAL_STORAGE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                loadWebView()
            } else {
                Toast.makeText(this, "Please grant permission to proceed", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }

    private fun download() {
        try {

            val downloadManager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            val downloadReq = DownloadManager.Request(Uri.parse(appendedUrl))
            downloadReq.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            downloadReq.setDestinationInExternalFilesDir(
                applicationContext,
                Environment.DIRECTORY_DOWNLOADS,
                ""
            )
            downloadReq.setTitle(applNo + formType)
            downloadManager.enqueue(downloadReq)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


}