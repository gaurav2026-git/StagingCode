package com.nic.mparivahan.VahanServices.VahanPayment

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.*
import android.util.Log
import android.view.KeyEvent
import android.view.WindowManager
import android.webkit.*
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.VahanUtils.FileDownloader.Companion.downloadFile
import com.nic.mparivahan.databinding.SlotReceiptActivityBinding
import java.io.*
import java.util.concurrent.Executors


class VahanReceiptDownload : AppCompatActivity() {

    private val PERMISSION_CODE_READ_EXTERNAL_STORAGE: Int = 10210
    lateinit var binding: SlotReceiptActivityBinding
    private var receiptUrl = ""
    private var oldUrl : String = ""
    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    private var apptId: String = ""

    private val myExecutor = Executors.newSingleThreadExecutor()
    private val myHandler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.slot_receipt_activity)
        binding = SlotReceiptActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (intent != null) {
            if (intent.hasExtra("vahanReceiptUrl"))
                receiptUrl = intent.getStringExtra("vahanReceiptUrl")!!

            if (intent.hasExtra("apptId"))
                apptId = intent.getStringExtra("apptId")!!
        }
        oldUrl = receiptUrl
        receiptUrl = "https://docs.google.com/gview?embedded=true&url=" + receiptUrl.trim()
        createReadPermission()
        initUI()
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun initUI() {
        binding.holder1.mvvmBack.setOnClickListener {
            if (binding.paymentWv.canGoBack()) {
                binding.paymentWv.goBack()
            } else {
                showToastToExit()
            }
        }

        binding.holder1.nexGenHolder.setOnClickListener { openHomeActivity() }

        binding.paymentWv.settings.javaScriptEnabled = true

       // Log.v("Url", receiptUrl)

        binding.homeBtn.setOnClickListener {
           // getExternalStoragePublicDirectory

//            myExecutor.execute {
//                val fileUrl = oldUrl
//                val fileName = apptId
//                var path = ""
//
//                path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
//                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
//                        .toString() + "/" + "mParivahan" + "/"
//                } else {
//                    Environment.getExternalStorageDirectory()
//                        .toString() + "/" + "mParivahan" + "/"
//                }
//                val folder = File(path)
//                if (!folder.exists()) {
//                    folder.mkdir()
//                }
//                val pdfFile = File(folder, "$fileName.pdf")
//
//                downloadFile(fileUrl, pdfFile)
//
//                myHandler.post {
//                    Toast.makeText(this, "File Downloaded", Toast.LENGTH_SHORT).show()
//                }
//            }
        }



    }

    private fun loadWebView()
    {
        binding.paymentWv.loadUrl(receiptUrl)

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
                super.onPageFinished(view, url)
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                isLoaded = false
                val errorMessage = "Got Error! $error"
                Toast.makeText(this@VahanReceiptDownload, errorMessage, Toast.LENGTH_SHORT).show()
                setProgressDialogVisibility(false)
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
                Toast.makeText(this, getString(R.string.double_click_to_exit), Toast.LENGTH_SHORT)
                    .show()
                Handler(Looper.myLooper()!!).postDelayed(
                    { doubleBackToExitPressedOnce = false },
                    2000
                )
            }
        }
    }

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (visible) progress = Progress(this, R.string.please_wait, cancelable = true)
            progress?.apply { if (visible) show() else dismiss() }
        } catch (e: WindowManager.BadTokenException) {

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

    private fun createReadPermission()
    {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M)
        {
            if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
                val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                requestPermissions(permissions, PERMISSION_CODE_READ_EXTERNAL_STORAGE)

            }
            else
            {
                loadWebView()
            }
        }
        else
        {
            loadWebView()
        }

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
            }else {
                Toast.makeText(this, "Please grant permission to proceed", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }
}