package com.nic.mparivahan.PdfViewer

import android.annotation.SuppressLint
import android.app.Activity
import android.app.DownloadManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.database.Cursor
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.util.Log
import android.view.View
import android.webkit.CookieManager
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.net.toFile
import androidx.databinding.DataBindingUtil
import com.downloader.OnDownloadListener
import com.downloader.PRDownloader
import com.downloader.PRDownloaderConfig
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityPdfBinding
import com.nic.mparivahan.databinding.ActivityPdfNewBinding
import com.nic.mparivahan.dlservices.BaseActivity
import java.io.File
import java.io.InputStream
import java.security.KeyStore
import java.security.SecureRandom
import java.security.cert.CertificateFactory
import javax.net.ssl.HttpsURLConnection
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManagerFactory


class PdfViewActivity : BaseActivity() {

    companion object {
        const val PDF_SELECTION_CODE = 99
    }

    private lateinit var mBinding: ActivityPdfNewBinding

    lateinit var sessionManager: UserSessionManager
    private lateinit var downloadedFile: File
    var newReceiptUrl: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pdf_new)
        mBinding = DataBindingUtil.setContentView(this, R.layout.activity_pdf_new)
        newReceiptUrl = intent.getStringExtra("url").toString()
        //   Log.e("newReceiptUrl",newReceiptUrl)
        var languageKeySession = LanguageKeySession(this)
        if (intent.getStringExtra("formType").equals("RC Particular Certificate", true)) {
            mBinding.holder1.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.print_rc_particular,
                "RC Particular Certificate"
            )
        } else if (intent.getStringExtra("formType").equals("Fee Receipt", true)) {
            mBinding.holder1.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.LABEL_FEE_RECEIPT,
                "Fee Receipt"
            )
        } else if (intent.getStringExtra("formType")!!.contains("Form", true)) {
            mBinding.holder1.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.download_forms,
                "Download " + intent.getStringExtra("formType").toString()
            )
        } else if (intent.getStringExtra("formType")!!.contains("Appointment Receipt", true)) {
            mBinding.holder1.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.DOWNLOAD_APPOINTMENT_RECEIPT,
                "Download Appointment Receipt"
            )
        } else if (intent.getStringExtra("formType")!!.contains("NOC", true)) {
            mBinding.holder1.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.DOWNLOAD_APPOINTMENT_RECEIPT,
                "Download NOC Certificate"
            )
        } else if (intent.getStringExtra("formType").equals("Tax Receipt", true)) {
            mBinding.holder1.vahanServiceLable.text = "Download Checkpost Tax Receipt"
        } else {
        }

        mBinding.holder1.mvvmBack.setOnClickListener {
            finish()
        }

        init()
        //download()
        downloadPdfAndShow()
    }

    override fun onBackPressed() {
        // super.onBackPressed()
        finish()
    }

    private fun init() {
        sessionManager = UserSessionManager(this)
        PRDownloader.initialize(applicationContext, getPRDownloaderConfigPinning(this))
        // pass your url here
        //checkPdfAction(newReceiptUrl)

        mBinding.share.setOnClickListener {
            Toast.makeText(
                this@PdfViewActivity,
                "Error in Downloading File : ",
                Toast.LENGTH_LONG
            )
            if (downloadedFile.exists()) {
                val uri =
                    if (Build.VERSION.SDK_INT < 24) Uri.fromFile(downloadedFile) else Uri.parse(
                        downloadedFile.path
                    )
                val shareIntent = Intent().apply {
                    action = Intent.ACTION_SEND
                    type = "application/pdf"
                    putExtra(Intent.EXTRA_STREAM, uri)
                }
                startActivity(Intent.createChooser(shareIntent, "Share Via"))

            }

        }
    }

   /* private fun checkPdfAction(url: String) {
        mBinding.progressBar.visibility = View.VISIBLE
        val fileName = "myFile.pdf"
        downloadPdfFromInternet(url, getRootDirPath(this), fileName)
    }*/

   /* private fun downloadPdfFromInternet(url: String, dirPath: String, fileName: String) {
        PRDownloader.download(url, dirPath, fileName)
            .setHeader("Authorization", "Bearer " + sessionManager.getToken())
            .build()
            .start(object : OnDownloadListener {
                override fun onDownloadComplete() {
                    // Toast.makeText(this@PdfViewActivity, "Download Complete", Toast.LENGTH_LONG).show()
                    downloadedFile = File(dirPath, fileName)
                    mBinding.progressBar.visibility = View.GONE
                    showPdfFromFile(downloadedFile)
                }

                override fun onError(error: com.downloader.Error?) {
                    mBinding.progressBar.visibility = View.GONE
                    Toast.makeText(
                        this@PdfViewActivity,
                        "Error in Downloading File : $error",
                        Toast.LENGTH_LONG
                    )
                        .show()
                }
            })
    }*/

    private fun showPdfFromUri(uri: Uri?) {
        /*if (uri != null) {
            mBinding.pdfView.fromFile(uri.toFile()).show()
        }*/
    }

    private fun showPdfFromFile(file: File) {
        //mBinding.pdfView.fromFile(file).show()

    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PDF_SELECTION_CODE && resultCode == Activity.RESULT_OK && data != null) {
            val selectedPdfFromStorage = data.data
            showPdfFromUri(selectedPdfFromStorage)
        }
    }

    /*fun getRootDirPath(context: Context): String {
        return if (Environment.MEDIA_MOUNTED == Environment.getExternalStorageState()) {
            val file: File = ContextCompat.getExternalFilesDirs(
                context.applicationContext,
                null
            )[0]
            file.absolutePath
        } else {
            context.applicationContext.filesDir.absolutePath
        }
    }*/

    /*private fun download() {
        try {
            val url = newReceiptUrl
            val sessionManager = UserSessionManager(this)
            val cookie = CookieManager.getInstance().getCookie(url)
            val downloadManager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            val downloadReq = DownloadManager.Request(Uri.parse(url))
            downloadReq.addRequestHeader("Cookie", cookie)
            //downloadReq.addRequestHeader("User-Agent", userAgent)
            downloadReq.addRequestHeader("Content-Type", "application/pdf")
            downloadReq.addRequestHeader("Authorization", "Bearer " + sessionManager.getToken())
            downloadReq.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            downloadReq.setDestinationInExternalPublicDir(
                Environment.DIRECTORY_DOWNLOADS,
                intent.getStringExtra("formType") + "_" + intent.getStringExtra("applNo") + "_" + System.currentTimeMillis() + ".pdf"
            )

            downloadReq.setTitle(intent.getStringExtra("formType"))
            var receipt_name = intent.getStringExtra("formType")
            var myDownloadReference = downloadManager.enqueue(downloadReq)
            // Toast.makeText(this, intent.getStringExtra("formType") + " successfully saved in storage.", Toast.LENGTH_LONG).show()

            val intentFilter = IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE)
            var receiverDownloadComplete = object : BroadcastReceiver() {
                override fun onReceive(context: Context?, intent: Intent) {
                    val extraId = DownloadManager.EXTRA_DOWNLOAD_ID
                    val reference = intent.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1)
                    if (reference == myDownloadReference) {
                        //Toast.makeText(getActivity(),"Downloaded",Toast.LENGTH_SHORT).show();
                        val query = DownloadManager.Query()
                        query.setFilterById(reference)
                        val cursor: Cursor = downloadManager.query(query)
                        cursor.moveToFirst()
                        val columnIndex: Int = cursor.getColumnIndex(DownloadManager.COLUMN_STATUS)
                        val status: Int = cursor.getInt(columnIndex)
                        val columnReason: Int = cursor.getColumnIndex(DownloadManager.COLUMN_REASON)
                        val reason: Int = cursor.getInt(columnReason)
                        when (status) {
                            DownloadManager.STATUS_SUCCESSFUL -> {
                                val columnLocalUri =
                                    cursor.getColumnIndex(DownloadManager.COLUMN_LOCAL_URI)
                                val localUri = cursor.getString(columnLocalUri)
                                if (localUri != null) {
                                    val fileUri = Uri.parse(localUri)
                                    val file = File(fileUri.path ?: "")
                                    if (file.exists()) {
                                        showPdfFromFile(file)
                                    }
                                }
                                Toast.makeText(
                                    this@PdfViewActivity,
                                    receipt_name + " successfully saved in storage.",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }

                            DownloadManager.STATUS_FAILED -> {
                                var failedReason = ""
                                when (reason) {
                                    DownloadManager.ERROR_CANNOT_RESUME -> failedReason =
                                        "ERROR_CANNOT_RESUME"

                                    DownloadManager.ERROR_DEVICE_NOT_FOUND -> failedReason =
                                        "ERROR_DEVICE_NOT_FOUND"

                                    DownloadManager.ERROR_FILE_ALREADY_EXISTS -> failedReason =
                                        "ERROR_FILE_ALREADY_EXISTS"

                                    DownloadManager.ERROR_FILE_ERROR -> failedReason =
                                        "ERROR_FILE_ERROR"

                                    DownloadManager.ERROR_HTTP_DATA_ERROR -> failedReason =
                                        "ERROR_HTTP_DATA_ERROR"

                                    DownloadManager.ERROR_INSUFFICIENT_SPACE -> failedReason =
                                        "ERROR_INSUFFICIENT_SPACE"

                                    DownloadManager.ERROR_TOO_MANY_REDIRECTS -> failedReason =
                                        "ERROR_TOO_MANY_REDIRECTS"

                                    DownloadManager.ERROR_UNHANDLED_HTTP_CODE -> failedReason =
                                        "ERROR_UNHANDLED_HTTP_CODE"

                                    DownloadManager.ERROR_UNKNOWN -> failedReason = "ERROR_UNKNOWN"
                                }
                                Toast.makeText(
                                    this@PdfViewActivity,
                                    "Download failed because $failedReason",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    }
                }
            }
            registerReceiver(receiverDownloadComplete, intentFilter)

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }*/

    @SuppressLint("Range")
    private fun downloadPdfAndShow() {
        try {
            mBinding.progressBar.visibility = View.VISIBLE
            val pdfUrl = newReceiptUrl
            Log.d("PdfUrl", pdfUrl)

            val sessionManager = UserSessionManager(this)
            val cookie = CookieManager.getInstance().getCookie(pdfUrl)
            val downloadManager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager

            // Destination file name
            val pdfName = intent.getStringExtra("formType") + "_" + intent.getStringExtra("applNo") + "_" + System.currentTimeMillis()
            val destinationUri = Uri.fromFile(
                File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "$pdfName.pdf")
            )

            // Prepare request
            val request = DownloadManager.Request(Uri.parse(pdfUrl))
                .addRequestHeader("Cookie", cookie ?: "")
                .addRequestHeader("Authorization", "Bearer ${sessionManager.getToken()}")
                .addRequestHeader("Content-Type", "application/pdf")
                .setTitle(pdfName)
                .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                .setDestinationUri(destinationUri) // Use app-specific directory

            val downloadId = downloadManager.enqueue(request)

            // Poll the download status in a background thread
            Thread {
                var downloading = true
                while (downloading) {
                    val query = DownloadManager.Query().setFilterById(downloadId)
                    val cursor = downloadManager.query(query)
                    if (cursor != null && cursor.moveToFirst()) {
                        val status = cursor.getInt(cursor.getColumnIndex(DownloadManager.COLUMN_STATUS))
                        val reason = cursor.getInt(cursor.getColumnIndex(DownloadManager.COLUMN_REASON))
                        when (status) {
                            DownloadManager.STATUS_SUCCESSFUL -> {
                                downloading = false
                                runOnUiThread {
                                    mBinding.progressBar.visibility = View.GONE
                                    Toast.makeText(
                                        this,
                                        "$pdfName downloaded successfully also",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                    //progressBar.visibility = View.GONE
                                    // Show PDF in PDFView
                                    mBinding.pdfView.fromUri(destinationUri)
                                        .enableSwipe(true)
                                        .swipeHorizontal(false)
                                        .enableDoubletap(true)
                                        .defaultPage(0)
                                        .spacing(10)
                                        .load()
                                }
                            }
                            DownloadManager.STATUS_FAILED -> {
                                downloading = false
                                runOnUiThread {
                                    mBinding.progressBar.visibility = View.GONE
                                    Toast.makeText(
                                        this,
                                        "Download failed (reason code $reason)",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            }
                        }
                    }
                    cursor?.close()
                    Thread.sleep(500)
                }
            }.start()

        } catch (e: Exception) {
            mBinding.progressBar.visibility = View.GONE
            e.printStackTrace()
            Toast.makeText(this, "Error downloading PDF: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    fun getPRDownloaderConfigPinning(context: Context): PRDownloaderConfig {
        try {
            // Load your server's certificate
            val certificateFactory = CertificateFactory.getInstance("X.509")
            var inputStream: InputStream? = null
            if (Contstant.Nexgendebug) {
                inputStream =
                    context.resources.openRawResource(R.raw.staging_parivahan_ssl_cert) // Your certificate file in res/raw
            } else {
                inputStream =
                    context.resources.openRawResource(R.raw.napix) // Your certificate file in res/raw
            }
            val certificate = certificateFactory.generateCertificate(inputStream)
            inputStream.close()

            // Create a KeyStore and add the server's certificate
            val keyStore = KeyStore.getInstance(KeyStore.getDefaultType())
            keyStore.load(null, null)
            keyStore.setCertificateEntry("server", certificate)

            // Initialize TrustManagerFactory with the custom KeyStore
            val trustManagerFactory =
                TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm())
            trustManagerFactory.init(keyStore)
            val trustManagers = trustManagerFactory.trustManagers

            // Create an SSLContext with the custom TrustManagers
            val sslContext = SSLContext.getInstance("TLS")
            sslContext.init(null, trustManagers, SecureRandom())

            // Set the custom SSLContext to HttpsURLConnection
            HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.socketFactory)

            return PRDownloaderConfig.newBuilder()
                .build()

        } catch (e: Exception) {
            throw RuntimeException("Failed to configure SSL: ${e.message}", e)
        }
    }


}

