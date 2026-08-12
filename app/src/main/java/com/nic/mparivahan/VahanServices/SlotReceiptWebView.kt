package com.nic.mparivahan.VahanServices

import android.Manifest
import android.annotation.SuppressLint
import android.app.DownloadManager
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.*
import android.print.PrintAttributes
import android.print.PrintDocumentAdapter
import android.print.PrintManager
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


class SlotReceiptWebView : AppCompatActivity() {

    private val PERMISSION_CODE_READ_EXTERNAL_STORAGE: Int = 10210
    lateinit var binding: SlotReceiptActivityBinding
    private var receiptUrl: String = ""
    private var oldUrl : String = ""
    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    private var apptId: String = ""

    private val myExecutor = Executors.newSingleThreadExecutor()
    private val myHandler = Handler(Looper.getMainLooper())
    lateinit var pDialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.slot_receipt_activity)
        binding = SlotReceiptActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        if (intent != null) {
            if (intent.hasExtra("receiptUrl"))
                receiptUrl = intent.getStringExtra("receiptUrl")!!

            if (intent.hasExtra("apptId"))
                apptId = intent.getStringExtra("apptId")!!
        }
        oldUrl = receiptUrl
       // receiptUrl = "https://drive.google.com/viewerng/viewer?embedded=true&url=" + receiptUrl.trim()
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

        Log.v("Url", receiptUrl)

        binding.homeBtn.setOnClickListener {
           // getExternalStoragePublicDirectory

            myExecutor.execute {
                val fileUrl = oldUrl
                var fileName = apptId
                var path = ""

                path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT)
                {
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                        .toString() + "/" + "mParivahan" + "/"
                }
                else
                {
                    Environment.getExternalStorageDirectory()
                        .toString() + "/" + "mParivahan" + "/"
                }
                val folder = File(path, "Slot")
                if (!folder.exists())
                {
                    folder.mkdir()
                }

                fileName = folder.getPath() + "/" + fileName + ".pdf"
                val f = File(fileName)

              //  val pdfFile = File(folder, "$fileName.pdf")
                downloadFile(fileUrl, f)

                myHandler.post {
                    Toast.makeText(this, "File Downloaded", Toast.LENGTH_SHORT).show()
                }
            }
        }



    }

    private fun loadWebView(){
      //  binding.paymentWv.loadUrl(receiptUrl)

        try
        {
            pDialog.show()
            binding.paymentWv.invalidate()
            binding.paymentWv.getSettings().setJavaScriptEnabled(true)
            binding.paymentWv.getSettings().setSupportZoom(true)
            binding.paymentWv.loadUrl("http://docs.google.com/gview?embedded=true&url=$receiptUrl")
            binding.paymentWv.setWebViewClient(object : WebViewClient() {
                var checkOnPageStartedCalled = false

                @Override
                override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                    checkOnPageStartedCalled = true

                    Log.e("test", url.toString())
                }

                @Override
                override fun onPageFinished(view: WebView?, url: String?) {
                    if (checkOnPageStartedCalled)
                    {
                        //  binding.paymentReceiptWv.loadUrl(removePdfTopIcon)

                        pDialog.dismiss()
                     //   createWebPrintJob(view!!)


                        try
                        {
                            download()

                        }
                        catch (e:Exception)
                        {

                        }
                    }
                    else
                    {
                        loadWebView()
                    }
                }
            })


        }
        catch (e: Exception)
        {
            e.printStackTrace()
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

    private fun createReadPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
                val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                requestPermissions(permissions, PERMISSION_CODE_READ_EXTERNAL_STORAGE)

            } else {
                loadWebView()
            }
        } else {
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


    @SuppressLint("NewApi")
    private fun createWebPrintJob(webView: WebView) {

        val printManager: PrintManager =
                this.getSystemService(Context.PRINT_SERVICE) as PrintManager

        val printAdapter: PrintDocumentAdapter = webView.createPrintDocumentAdapter(apptId)

        val jobName = getString(R.string.app_name) + apptId
        printManager.print(jobName, printAdapter, PrintAttributes.Builder().build())
    }



    private fun download()
    {
        try
        {
            val downloadManager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            val downloadReq = DownloadManager.Request(Uri.parse(oldUrl))
            downloadReq.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            downloadReq.setDestinationInExternalFilesDir(applicationContext, Environment.DIRECTORY_DOWNLOADS, "")
            downloadReq.setTitle(apptId)
            downloadManager.enqueue(downloadReq)
        }
        catch (e: Exception)
        {
            e.printStackTrace()
        }
    }
}