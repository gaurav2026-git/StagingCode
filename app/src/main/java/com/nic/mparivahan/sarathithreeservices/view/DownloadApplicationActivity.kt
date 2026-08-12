package com.nic.mparivahan.Sarathithreeservices.view

import android.Manifest
import android.annotation.SuppressLint
import android.app.Dialog
import android.app.DownloadManager
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.net.http.SslError
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.util.Log
import android.view.WindowManager
import android.webkit.CookieManager
import android.webkit.SslErrorHandler
import android.webkit.URLUtil
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.app.ActivityCompat
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityDownloadApplicationBinding
import com.nic.mparivahan.dlservices.BaseActivity

class DownloadApplicationActivity: BaseActivity() {

    private lateinit var mBinding: ActivityDownloadApplicationBinding
    private lateinit var app_no: String
    private lateinit var dob: String
    lateinit var back_icon: AppCompatImageView
    private var progress: Progress? = null
    lateinit var langSession: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = ActivityDownloadApplicationBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        langSession = LanguageKeySession(this@DownloadApplicationActivity)
        mBinding.include3.serviceLabel.text = langSession.getPrefsData(
            LanguageConstants.LOGO_REPRINT_RECEIPT,
            getString(R.string.reprint_receipt))

        back_icon = findViewById(R.id.back_icon)
        back_icon.setOnClickListener {


            mBinding.webView.destroy()

//            val intent = Intent()
//            intent.setClass(this, ApplicationDetailsActivity::class.java)
//            intent.putExtra(MultiServiceConstants.app_no,app_no)
//            intent.putExtra(MultiServiceConstants.dob,dob)
//            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
//            startActivity(intent)
//
//            finish()
        }

        initView()
        listener()
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun initView() {
        app_no = intent.getStringExtra("app_no") as String
        dob = intent.getStringExtra("dob") as String
        // mBinding.webView.loadUrl("http://164.100.94.236/payments/PrintConformMob.jsp?applno=$app_no&dob=$dob")

        mBinding.webView.loadUrl(NapixCons.getPaymentUrl() + "PrintConformMob.jsp?applno=$app_no&dob=$dob")
        //enables javascript in webview
        mBinding.webView.settings.javaScriptEnabled = true
        mBinding.webView.webViewClient = object : WebViewClient() {

            override fun shouldOverrideUrlLoading(view: WebView, Url: String): Boolean {
                view.loadUrl(Url)
                return true
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                setProgressDialogVisibility(true)
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                setProgressDialogVisibility(false)
                super.onPageFinished(view, url)
                if (url?.contains(MultiServiceConstants.sarathiPGResponse) == true) {
                    finish()
                }
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                val errorMessage = "Got Error! $error"
                Log.e("dl-js", errorMessage.toString())

                super.onReceivedError(view, request, error)
            }

        }

        mBinding.webView.setDownloadListener { url, userAgent, contentDisposition, mimetype, contentLength ->
            //checking Runtime permissions
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                    //Do this, if permission granted
                    downloadDialog(url, userAgent, contentDisposition, mimetype, contentLength)
                } else {
                    //Do this, if there is no permission
                    ActivityCompat.requestPermissions(
                        this,
                        arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE),
                        1
                    )
                }
            } else {
                //Code for devices below API 23 or Marshmallow
                downloadDialog(url, userAgent, contentDisposition, mimetype, contentLength)
            }
        }
    }

    private fun listener() {

        mBinding.include3.backIcon.setOnClickListener {
            mBinding.webView.destroy()
//            val intent = Intent()
//            intent.setClass(this, ApplicationDetailsActivity::class.java)
//            intent.putExtra(MultiServiceConstants.app_no,app_no)
//            intent.putExtra(MultiServiceConstants.dob,dob)
//            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
//            startActivity(intent)
            finish()
        }
    }

    @Suppress("DEPRECATION")
    fun downloadDialog(url: String, userAgent: String, contentDisposition: String, mimetype: String, contentLength: Long) {

        //getting file name from url
        val filename = URLUtil.guessFileName(url, contentDisposition, mimetype)
        Log.d("File Name", filename)
        Log.d("Content Length", contentLength.toString())

        val d = Dialog(this)
        d.setContentView(R.layout.dialog_download_file)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val title = d.findViewById(R.id.msg_title) as TextView
        val body = d.findViewById(R.id.msg_body) as TextView
        val ok = d.findViewById(R.id.pop_up_ok) as TextView
        val cancel = d.findViewById(R.id.pop_up_cancel) as TextView

        d.show()

        title.text = getString(R.string.download_rcpt)
        body.text = getString(R.string.do_you_want).plus("Fee_Receipt_$app_no")
        ok.text = getString(R.string.ok_text)
        ok.setOnClickListener {

            val request = DownloadManager.Request(Uri.parse(url))
            request.setMimeType(mimetype)
            request.addRequestHeader(MultiServiceConstants.cookie, CookieManager.getInstance().getCookie(url))
            request.addRequestHeader(MultiServiceConstants.user_Agent, userAgent)
            request.setDescription(MultiServiceConstants.download_file)
            request.setTitle("Fee_Receipt_$app_no")
            request.allowScanningByMediaScanner()
            request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            //request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "PayReceipt$mApplNo.pdf"
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "PayReceipt$app_no.pdf")
            val dm = getSystemService(DOWNLOAD_SERVICE) as DownloadManager
            dm.enqueue(request)
            Toast.makeText(applicationContext, MultiServiceConstants.Downloading_File, Toast.LENGTH_LONG).show()
            d.dismiss()
        }
        cancel.setOnClickListener {
            d.dismiss()
        }
    }

    /*class MyClient : WebViewClient() {
        override fun shouldOverrideUrlLoading(view: WebView, Url: String): Boolean {
            view.loadUrl(Url)
            return true

        }
    }*/

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (visible) progress = Progress(this, R.string.please_wait, cancelable = true)
            progress?.apply { if (visible) show() else dismiss() }
        } catch (e: WindowManager.BadTokenException) {
            e.printStackTrace()
        }
    }

    @SuppressLint("MissingSuperCall")
    override fun onBackPressed() {
        /*
                if (mBinding.webView.canGoBack()) {
                    mBinding.webView.goBack()
                }else {
                    super.onBackPressed()
                }
                mBinding.webView.destroy()
                val intent = Intent()
                intent.setClass(this, ApplicationDetailsActivity::class.java)
                intent.putExtra("app_no",app_no)
                intent.putExtra("dob",dob)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                startActivity(intent)
        */
        finish()
    }
}