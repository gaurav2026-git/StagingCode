package com.nic.mparivahan.VahanServices

import android.Manifest
import android.app.Activity
import android.app.Dialog
import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.util.Log
import android.view.View
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.net.toFile
import com.downloader.Error
import com.downloader.OnDownloadListener
import com.downloader.PRDownloader
import com.nic.mparivahan.PdfViewer.PdfViewActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.UserSessionManager
import com.pdfview.PDFView
import java.io.File

class DownLoadFormsService : AppCompatActivity() {

    private lateinit var reprint_rec: WebView
    private lateinit var mvvm_back: ImageView

    companion object {
        private const val PDF_SELECTION_CODE = 99
    }

    private lateinit var pdfView: PDFView
    private lateinit var progressBar: ProgressBar
    lateinit var sessionManager: UserSessionManager
    var newReceiptUrl:String = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pdf)
        init()

        try
        {
             newReceiptUrl = intent.getStringExtra("url").toString()
        }
        catch (e: Exception)
        {

        }

    }


    private fun init()
    {
        pdfView = findViewById(R.id.pdfView)
        progressBar = findViewById(R.id.progressBar)
        sessionManager = UserSessionManager(this)
        PRDownloader.initialize(applicationContext)
        // pass your url here
        checkPdfAction(newReceiptUrl)
        downloadDialog(newReceiptUrl)
    }

    private fun checkPdfAction(url: String) {
        progressBar.visibility = View.VISIBLE
        val fileName = intent.getStringExtra("formType")+"_"+intent.getStringExtra("applNo") + "_" + System.currentTimeMillis() + ".pdf"

        downloadPdfFromInternet(url, getRootDirPath(this), fileName)
    }



    override fun onBackPressed() {
       // super.onBackPressed()

        finish()
    }


    fun downloadDialog(
            oldUrl: String,

    ) {
        val url = oldUrl


        try
        {
            val sessionManager = UserSessionManager(this)
            Toast.makeText(this,intent.getStringExtra("formType")+" successfully saved in storage.", Toast.LENGTH_LONG).show()

            val downloadManager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            val request = DownloadManager.Request(Uri.parse(url))

            val cookie = CookieManager.getInstance().getCookie(url)

            request.addRequestHeader("Cookie", cookie)
            // request.addRequestHeader("User-Agent", userAgent)
            request.addRequestHeader("Content-Type", "application/pdf")
            request.addRequestHeader("Authorization", "Bearer " + sessionManager.getToken())
            request.allowScanningByMediaScanner()
            request.setTitle(intent.getStringExtra("formType"))
            request.setDescription("NextGen mParivahan  "+intent.getStringExtra("formType"))

            request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            request.setDestinationInExternalPublicDir(
                    Environment.DIRECTORY_DOWNLOADS,
                    intent.getStringExtra("formType")+"_"+intent.getStringExtra("applNo") + "_" + System.currentTimeMillis() + ".pdf"
            )
            downloadManager.enqueue(request)
            Toast.makeText(this,"Receipt Saved Successfully in the Storage",Toast.LENGTH_SHORT).show()
        }
        catch (e: Exception)
        {
            e.printStackTrace()
        }






    }





    private fun downloadPdfFromInternet(url: String, dirPath: String, fileName: String) {
        PRDownloader.download(url, dirPath, fileName)
                .setHeader("Authorization", "Bearer " + "AAIgNjYxYmFkN2U3M2Y2ZTM0YmI4NjI1OTc0OTY2YjliNGbDPw9h50HTiW1PisP03GtXP-vNd8HNTbbqd9KnmFLVpJAjBxY9qASruQONFn7QrmYPr72omo-yvgmcuMaZysESOGgxDIcJzqPIdIKNYkaWd8KSfmdidqntIpbwgZPY1gQ")
                .build()
                .start(object : OnDownloadListener {
                    override fun onDownloadComplete() {
                        // Toast.makeText(this@PdfViewActivity, "Download Complete", Toast.LENGTH_LONG).show()
                        val downloadedFile = File(dirPath, fileName)
                        progressBar.visibility = View.GONE
                        showPdfFromFile(downloadedFile)
                    }

                    override fun onError(error: Error?) {
                        progressBar.visibility = View.GONE
                        Toast.makeText(
                                this@DownLoadFormsService,
                                "Error in Downloading File : $error",
                                Toast.LENGTH_LONG
                        )
                                .show()
                    }
                })
    }

    private fun showPdfFromUri(uri: Uri?) {
        if (uri != null) {
            pdfView.fromFile(uri.toFile()).show()
        }
    }

    private fun showPdfFromFile(file: File) {
        pdfView.fromFile(file).show()

    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PdfViewActivity.PDF_SELECTION_CODE && resultCode == Activity.RESULT_OK && data != null) {
            val selectedPdfFromStorage = data.data
            showPdfFromUri(selectedPdfFromStorage)
        }
    }

    fun getRootDirPath(context: Context): String {
        return if (Environment.MEDIA_MOUNTED == Environment.getExternalStorageState()) {
            val file: File = ContextCompat.getExternalFilesDirs(
                    context.applicationContext,
                    null
            )[0]
            file.absolutePath
        } else {
            context.applicationContext.filesDir.absolutePath
        }
    }



}