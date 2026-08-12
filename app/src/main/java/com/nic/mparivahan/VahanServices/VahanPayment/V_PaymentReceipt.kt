package com.nic.mparivahan.VahanServices.VahanPayment

import android.annotation.SuppressLint
import android.app.DownloadManager
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.print.PrintAttributes
import android.print.PrintDocumentAdapter
import android.print.PrintManager
import android.util.Log
import android.view.View
import android.webkit.*
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityVPaymentReceiptBinding

class V_PaymentReceipt : AppCompatActivity() {

    override fun onBackPressed() {
        //super.onBackPressed()
        finish()
    }

    private lateinit var binding: ActivityVPaymentReceiptBinding
    private var receiptNo: String = ""
    private lateinit var url:String
    lateinit var pDialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_v__payment_receipt)
        binding = ActivityVPaymentReceiptBinding.inflate(layoutInflater)
        setContentView(binding.root)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        url = intent.getStringExtra("vahanReceiptUrl")!!
        receiptNo = intent.getStringExtra("receiptNo")!!
        showPdfFile(url.trim())

        binding.topHolder.mvvmBack.setOnClickListener(View.OnClickListener {

            finish()
        })

        binding.download.setOnClickListener(View.OnClickListener {

//             var manager:DownloadManager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
//            val uri = Uri.parse(url)
//            val request: DownloadManager.Request = DownloadManager.Request(uri)
//            request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE)
//            val reference: Long = manager.enqueue(request)


      //      download_pdf(url)

        })


    }

    fun showPdfFile(imageString: String)
    {

        try
        {
            pDialog.show()
            val sessionManager = UserSessionManager(this)
            val headerMap: HashMap<String, String> = HashMap()
            //put all headers in this header map
            //put all headers in this header map
            headerMap["Authorization"] = "Bearer " + sessionManager.getToken()

            binding.webView.invalidate()
        binding.webView.getSettings().setJavaScriptEnabled(true)
        binding.webView.getSettings().setSupportZoom(true)


            // binding.webView.loadUrl("http://docs.google.com/gview?embedded=true&url=$imageString",headerMap)
            binding.webView.loadUrl(imageString,headerMap)

            binding.webView.setWebViewClient(object : WebViewClient() {
            var checkOnPageStartedCalled = false

            @Override
            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                checkOnPageStartedCalled = true

                Log.e("test", url.toString())
            }

            @Override
            override fun onPageFinished(view: WebView?, url: String?) {
                if (checkOnPageStartedCalled) {
                    //  binding.paymentReceiptWv.loadUrl(removePdfTopIcon)

                    pDialog.dismiss()
                   // createWebPrintJob(view!!)

                    download()
                } else {
                    showPdfFile(imageString)
                }
            }
        })


        }
        catch (e: Exception)
        {
            e.printStackTrace()
        }

    }


    fun download_pdf(imageString:String )

    {

        binding.webView.invalidate()
        binding.webView.getSettings().setJavaScriptEnabled(true)
        binding.webView.getSettings().setSupportZoom(true)
        binding.webView.loadUrl("http://docs.google.com/gview?embedded=true&url=$imageString")
        binding.webView.setDownloadListener(DownloadListener {
            url,
            userAgent,
            contentDescription,
            mimetype,
            contentLength ->

            // Initialize download request
            val request = DownloadManager.Request(Uri.parse(url))

            // Get the cookie
            val cookies = CookieManager.getInstance().getCookie(url)

            // Add the download request header
            request.addRequestHeader("Cookie",cookies)
            request.addRequestHeader("User-Agent",userAgent)

            // Set download request description
            request.setDescription("Downloading requested file....")

            // Set download request mime tytpe
            request.setMimeType(mimetype)

            // Allow scanning
            request.allowScanningByMediaScanner()

            // Download request notification setting
            request.setNotificationVisibility(
                    DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)

            // Guess the file name
            val fileName = URLUtil.guessFileName(url, contentDescription, mimetype)

            // Set a destination storage for downloaded file
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileName)

            // Set request title
            request.setTitle(URLUtil.guessFileName(url, contentDescription, mimetype));


            // DownloadManager request more settings
            request.setAllowedOverMetered(true)
            request.setAllowedOverRoaming(false)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                request.setRequiresCharging(false)
                request.setRequiresDeviceIdle(false)
            }
            request.setVisibleInDownloadsUi(true)


            // Get the system download service
            val dManager = getSystemService(DOWNLOAD_SERVICE) as DownloadManager

            // Finally, request the download to system download service
            dManager.enqueue(request)
        })

    }



    @SuppressLint("NewApi")
    private fun createWebPrintJob(webView: WebView) {

        val printManager: PrintManager =  this.getSystemService(Context.PRINT_SERVICE) as PrintManager

        val printAdapter: PrintDocumentAdapter = webView.createPrintDocumentAdapter(receiptNo)

        val jobName = getString(R.string.app_name) + receiptNo
        printManager.print(jobName, printAdapter, PrintAttributes.Builder().build())
    }


    private fun download()
    {
        try
        {
            val sessionManager = UserSessionManager(this)
            val cookie = CookieManager.getInstance().getCookie(url)
            val downloadManager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            val downloadReq = DownloadManager.Request(Uri.parse(url))
            downloadReq.addRequestHeader("Cookie", cookie)
            //downloadReq.addRequestHeader("User-Agent", userAgent)
            downloadReq.addRequestHeader("Content-Type", "application/pdf")
            downloadReq.addRequestHeader("Authorization", "Bearer " + sessionManager.getToken())
            downloadReq.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            downloadReq.setDestinationInExternalFilesDir(applicationContext, Environment.DIRECTORY_DOWNLOADS, "")
            downloadReq.setTitle(receiptNo)
            downloadManager.enqueue(downloadReq)
            Toast.makeText(this,"Receipt successfully saved in storage.",Toast.LENGTH_LONG).show()
        }
        catch (e: Exception)
        {
            e.printStackTrace()
        }
    }


}