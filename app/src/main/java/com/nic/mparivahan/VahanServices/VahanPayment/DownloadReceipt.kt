package com.nic.mparivahan.VahanServices

import android.annotation.SuppressLint
import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.util.Log
import android.webkit.CookieManager
import android.webkit.URLUtil
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.databinding.ActivityInformationalWebViewBinding
import com.nic.mparivahan.databinding.SlotReceiptActivityBinding

class DownloadReceipt : AppCompatActivity()
{
    lateinit var binding: SlotReceiptActivityBinding
    private var receiptUrl = ""
    private var oldUrl : String = ""
    private var apptId: String = ""

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?)
    {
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
    //   receiptUrl = "https://docs.google.com/gview?embedded=true&url=" + receiptUrl.trim()
        receiptUrl = receiptUrl.trim()
        binding.paymentWv.loadUrl(receiptUrl)
        binding.paymentWv.webViewClient = MyClient()
        binding.paymentWv.setDownloadListener({ url, userAgent, contentDisposition, mimeType, contentLength ->
            val request = DownloadManager.Request(Uri.parse(url))
            request.setMimeType(mimeType)
            request.addRequestHeader("cookie", CookieManager.getInstance().getCookie(url))
            request.addRequestHeader("User-Agent", userAgent)
            request.setDescription("Downloading file...")
            request.setTitle(URLUtil.guessFileName(url, contentDisposition, mimeType))
            request.allowScanningByMediaScanner()
            request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            request.setDestinationInExternalFilesDir(this@DownloadReceipt, Environment.DIRECTORY_DOWNLOADS, ".pdf")
            val dm = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            dm.enqueue(request)
            Toast.makeText(applicationContext, "Downloading File", Toast.LENGTH_LONG).show()
        })

    }

    class MyClient : WebViewClient() {
        override fun shouldOverrideUrlLoading(view: WebView, Url: String): Boolean {

            Log.e("URL: -->",Url)
            view.loadUrl(Url)
            return true

        }
    }

    override fun onBackPressed() {
        if (binding.paymentWv.canGoBack())
            binding.paymentWv.goBack()
        else
            super.onBackPressed()

    }
}
