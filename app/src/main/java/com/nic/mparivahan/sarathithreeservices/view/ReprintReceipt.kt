package com.nic.mparivahan.Sarathithreeservices.view

import android.Manifest
import android.app.Dialog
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
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityReprintBinding

class ReprintReceipt : AppCompatActivity() {

    private lateinit var mApplNo: String
    private lateinit var mApplDob: String
    private lateinit var reprint_rec: WebView
    lateinit var langSession: LanguageKeySession
    lateinit var mBinding: ActivityReprintBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reprint)

        mBinding = ActivityReprintBinding.inflate(layoutInflater)
        setContentView(mBinding.root)
        langSession = LanguageKeySession(this@ReprintReceipt)

        mBinding.headerLayout.serviceLabel.text = langSession.getPrefsData(
            LanguageConstants.BTN_CHALLAN_PRINT_RECEIPT,
            MultiServiceConstants.Print_Receipt
        )


        reprint_rec = findViewById(R.id.reprint_rec)

        if (intent != null) {
            mApplNo = intent.getStringExtra(MultiServiceConstants.app_no).toString()
            mApplDob = intent.getStringExtra(MultiServiceConstants.app_dob).toString()
        }

        try {
            val newReceiptUrl =
                NapixCons.getPaymentUrl() + "PrintConformMob.jsp?applno=$mApplNo&dob=$mApplDob"
            feeReceiptWebviewInit(newReceiptUrl)

        } catch (e: Exception) {

        }

    }

    private fun feeReceiptWebviewInit(url: String) {

        reprint_rec.loadUrl(url)
        reprint_rec.settings.javaScriptEnabled = true
        reprint_rec.setDownloadListener { url, userAgent, contentDisposition, mimetype, contentLength ->
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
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
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                if (url?.contains(MultiServiceConstants.sarathiPGResponse) == true) {
                    finish()
                }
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
        val url = oldUrl + "?applno=" + mApplNo + "&" + "vsno=1"
        Log.e("urlnew", url)


        val screen16 = Dialog(this)
        screen16.setContentView(R.layout.screen_16)
        screen16.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val title_popup = screen16.findViewById(R.id.title_popup) as TextView
        val pop_up_msg = screen16.findViewById(R.id.pop_up_msg) as TextView
        val pop_up_close = screen16.findViewById(R.id.pop_up_close) as TextView
        val pop_up_cancel = screen16.findViewById(R.id.pop_up_cancel) as TextView

        title_popup.text = "NextGen mParivahan"
        pop_up_msg.text = "Do you want to save Payment Receipt ?"

        pop_up_close.setOnClickListener {
            val request = DownloadManager.Request(Uri.parse(url))
            val cookie = CookieManager.getInstance().getCookie(url)
            request.addRequestHeader(MultiServiceConstants.Cookie, cookie)
            request.addRequestHeader(MultiServiceConstants.user_Agent, userAgent)
            request.allowScanningByMediaScanner()
            request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            val downloadmanager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            request.setDestinationInExternalPublicDir(
                Environment.DIRECTORY_DOWNLOADS,
                "PayReceipt$mApplNo.pdf"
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