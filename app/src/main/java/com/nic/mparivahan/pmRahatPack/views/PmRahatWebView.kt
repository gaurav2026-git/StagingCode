package com.nic.mparivahan.pmRahatPack.views

import android.annotation.SuppressLint
import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.CookieManager
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.downloader.PRDownloader
import com.downloader.PRDownloaderConfig
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.PaggingSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.PmRahatWebviewActivityBinding
import java.io.File
import java.io.InputStream
import java.security.KeyStore
import java.security.SecureRandom
import java.security.cert.CertificateFactory
import javax.net.ssl.HttpsURLConnection
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManagerFactory

class PmRahatWebView : AppCompatActivity() {

    private var progress: Progress? = null
    private lateinit var binding: PmRahatWebviewActivityBinding
    private var title: String = ""
    private var pdfName: String = ""

    lateinit var progressBar: ProgressBar



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.pm_rahat_webview_activity)
        binding = PmRahatWebviewActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        progress = Progress(this, R.string.blank, cancelable = true)
        title = intent.getStringExtra("Title")!!
        pdfName = intent.getStringExtra("PdfName")!!

        progressBar = findViewById(R.id.progressBar)
        progressBar.visibility = View.VISIBLE

        intUI()
        downloadPdfAndShow()


    }

    override fun onBackPressed() {
        var saveValue = PaggingSession(this@PmRahatWebView)
        saveValue.savePage(1010)
        finish()
    }

    @SuppressLint("SetJavaScriptEnabled", "NewApi", "JavascriptInterface", "AddJavascriptInterface")
    private fun intUI() {
        PRDownloader.initialize(applicationContext, getPRDownloaderConfigPinning(this))
        binding.holder1.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.holder1.vahanServiceLable.text = title
        val layoutParams = binding.holder1.vahanServiceLable.layoutParams

        // Set the height to WRAP_CONTENT
        layoutParams.height = ViewGroup.LayoutParams.WRAP_CONTENT

        // Apply the modified parameters back to the TextView
        binding.holder1.vahanServiceLable.layoutParams = layoutParams


    }

    @SuppressLint("Range")
    private fun downloadPdfAndShow() {
        try {
            var pdfUrl = ""
            if(Contstant.Nexgendebug){
                pdfUrl = "https://staging.parivahan.nic.in/mparivahan/pdf/$pdfName.pdf"
            }else{

            }

            val sessionManager = UserSessionManager(this)
            val cookie = CookieManager.getInstance().getCookie(pdfUrl)
            val downloadManager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager

            val file = File(getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "$pdfName.pdf")
            val destinationUri = Uri.fromFile(file)
//            val destinationUri = Uri.fromFile(
//                File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "$pdfName.pdf")
//            )

            // Prepare request
            val request = DownloadManager.Request(Uri.parse(pdfUrl))
                .addRequestHeader("Cookie", cookie ?: "")
                .addRequestHeader("Authorization", "Bearer ${sessionManager.getToken()}")
                .addRequestHeader("Content-Type", "application/pdf")
                .setTitle(pdfName)
                .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                .setDestinationInExternalFilesDir(
                    this,
                    Environment.DIRECTORY_DOWNLOADS,
                    "$pdfName.pdf"
                )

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
//                                    Toast.makeText(
//                                        this,
//                                        "$pdfName downloaded successfully also",
//                                        Toast.LENGTH_SHORT
//                                    ).show()
                                    progressBar.visibility = View.GONE
                                    // Show PDF in PDFView
                                    binding.pdfView.fromUri(destinationUri)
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