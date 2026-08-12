package com.nic.mparivahan.Welcome

import android.Manifest
import android.app.AlertDialog
import android.app.Dialog
import android.widget.ImageView
import android.app.DownloadManager
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.util.Log
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.nic.mparivahan.R
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_APPNO
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_DOB

class ReprintReceipttEST : AppCompatActivity() {

    private lateinit var reprint_rec: WebView
    private lateinit var mvvm_back: ImageView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reprint)

        reprint_rec = findViewById(R.id.reprint_rec)
        mvvm_back = findViewById(R.id.mvvm_back)
        mvvm_back.setOnClickListener {
            finish()
        }

        try
        {
            val newReceiptUrl = ""
            feeReceiptWebviewInit(newReceiptUrl)

        }
        catch (e: Exception)
        {

        }

    }

    private fun feeReceiptWebviewInit(url: String) {

        reprint_rec.loadUrl(url)
        reprint_rec.settings.javaScriptEnabled = true
        reprint_rec.setDownloadListener { url, userAgent, contentDisposition, mimetype, contentLength ->
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M)
            {
                if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                    downloadDialog(url, userAgent, contentDisposition, mimetype)
                } else {
                    ActivityCompat.requestPermissions(
                        this,
                        arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE),
                        1
                    )
                }
            } else {
                downloadDialog(url, userAgent, contentDisposition, mimetype)
            }
        }

        reprint_rec.webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                super.onProgressChanged(view, newProgress)

                if (newProgress == 100) {
                    //progressbar.visibility = View.GONE
                }
            }

            override fun onReceivedIcon(view: WebView?, icon: Bitmap?) {
                super.onReceivedIcon(view, icon)
            }
        }

        reprint_rec.webViewClient = object : WebViewClient() {
            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                Log.e("url", url.toString())
if(url.toString().contains("sarathiPGResponse"))
{
                    finish()
                }
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
if(url.toString().contains("sarathiPGResponse")){
                    finish()
                }
                Log.e("url", url.toString())
            }

        }
    }

    fun downloadDialog(
        oldUrl: String,
        userAgent: String,
        contentDisposition: String,
        mimetype: String
    ) {
        Log.e("url", oldUrl)
        val url = oldUrl + "?applno=" + "4645677" + "&" + "vsno=1"
        Log.e("urlnew", url)


        val screen16 = Dialog(this)
        screen16.setContentView(R.layout.screen_16)
        screen16.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val title_popup = screen16.findViewById(R.id.title_popup) as TextView
        val pop_up_msg = screen16.findViewById(R.id.pop_up_msg) as TextView
        val pop_up_close = screen16.findViewById(R.id.pop_up_close) as TextView
        val pop_up_cancel = screen16.findViewById(R.id.pop_up_cancel) as TextView

        title_popup.text = "Download"
        pop_up_msg.text = "Do you want to save Payment Receipt ?"

        pop_up_close.setOnClickListener {
            val request = DownloadManager.Request(Uri.parse(url))
            val cookie = CookieManager.getInstance().getCookie(url)
            request.addRequestHeader("Cookie", cookie)
            request.addRequestHeader("User-Agent", userAgent)
            request.allowScanningByMediaScanner()
            request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            val downloadmanager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            request.setDestinationInExternalPublicDir(
                Environment.DIRECTORY_DOWNLOADS,
                "PayReceipt2334.pdf"
            )
            downloadmanager.enqueue(request)
            screen16.dismiss()
        }

        pop_up_cancel.setOnClickListener { screen16.dismiss() }
        screen16.show()

        /*Alert dialog of fee receipt*/
/*
        val builder = AlertDialog.Builder(this, R.style.feeDialog)
        builder.setTitle("Download")
        builder.setMessage("Do you want to save Payment Receipt?")
        builder.setPositiveButton("Yes") { dialog, which ->
            val request = DownloadManager.Request(Uri.parse(url))
            val cookie = CookieManager.getInstance().getCookie(url)
            request.addRequestHeader("Cookie", cookie)
            request.addRequestHeader("User-Agent", userAgent)
            request.allowScanningByMediaScanner()
            request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            val downloadmanager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            request.setDestinationInExternalPublicDir(
                Environment.DIRECTORY_DOWNLOADS,
                "PayReceipt.pdf"
            )
            downloadmanager.enqueue(request)
        }
        builder.setNegativeButton("Cancel") { dialog, which ->
            dialog.cancel()
        }
        val dialog: AlertDialog = builder.create()
        dialog.show()
*/

    }

}