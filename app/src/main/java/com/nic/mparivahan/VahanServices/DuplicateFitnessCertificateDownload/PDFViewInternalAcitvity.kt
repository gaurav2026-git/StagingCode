package com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload

import android.app.*
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageView
import androidx.coordinatorlayout.widget.CoordinatorLayout
import com.github.barteksc.pdfviewer.PDFView
import com.google.android.material.snackbar.Snackbar
import com.nic.mparivahan.R
import com.nic.mparivahan.dlservices.widget.CustomWegetLayout
import java.io.*

class PDFViewInternalAcitvity : AppCompatActivity() {
    lateinit var namePDF:String
    lateinit var mainLayout:CoordinatorLayout
    lateinit var  vahan_service_lable:TextView

    @RequiresApi(Build.VERSION_CODES.S)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pdfview_internal_acitvity)
        val pdfView = findViewById<PDFView>(R.id.pdfView)
        val download = findViewById<CustomWegetLayout>(R.id.downloadpdf)
        val backButton = findViewById<AppCompatImageView>(R.id.mvvm_back)
        mainLayout = findViewById(R.id.layout_main)
        vahan_service_lable = findViewById(R.id.vahan_service_lable)
        namePDF = intent.getStringExtra("pdfname").toString()
        var HeaderName =   intent.getStringExtra("HeaderName").toString()
        vahan_service_lable.text = HeaderName
        var fileName = "fitness_pdf_file.pdf"

        val filesDir = filesDir
        val pdfFile = File(filesDir, fileName)

        pdfView.fromFile(pdfFile).load()



        download.setOnClickListener {
            downloadPdf()
        }

        backButton.setOnClickListener(View.OnClickListener {
            finish()
        })
    }
    @RequiresApi(Build.VERSION_CODES.S)
    fun downloadPdf() {
        val sourceFile = File(filesDir, "fitness_pdf_file.pdf")
        val destinationPath =
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                .toString() + File.separator + namePDF+".pdf"
        val destinationFile = File(destinationPath)

        try {
            val inputStream: InputStream = FileInputStream(sourceFile)
            val outputStream: OutputStream = FileOutputStream(destinationFile)
            val buffer = ByteArray(1024)
            var length: Int
            while (inputStream.read(buffer).also { length = it } > 0) {
                outputStream.write(buffer, 0, length)
            }
            outputStream.close()
            inputStream.close()
            Log.e("fileDown","success")
        //    Toast.makeText(this,"downloaded successfully",Toast.LENGTH_LONG).show()
            showNotifcation()

            // File copied successfully
        } catch (e: IOException) {
            e.printStackTrace()
            // Handle copy failure
        }

    }

    @RequiresApi(Build.VERSION_CODES.S)
    private fun showNotifcation() {
        val snackbar: Snackbar = Snackbar
            .make(mainLayout, "Download successful", 5000)
            .setAction("Open", object : View.OnClickListener {
                override fun onClick(view: View?) {
                    startActivity(Intent(DownloadManager.ACTION_VIEW_DOWNLOADS));
                }
            })


        snackbar.show()
    }

}