package com.nic.mparivahan.ClServices.View

import android.Manifest
import android.annotation.SuppressLint
import android.app.Dialog
import android.app.DownloadManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.net.http.SslError
import android.os.*
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.webkit.*
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.lifecycle.ViewModelProvider
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.android.volley.RequestQueue
import com.nic.mparivahan.ClServicesMainScreens.ClDetailsTop
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.DlLog.DlLogUpdateFee
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityClFeePaymentBinding
import com.nic.mparivahan.dlservices.data.model.ApplFlowStatusListItem
import com.nic.mparivahan.dlservices.ui.DLServiceFinalSubmitedActivity
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusVM
import com.nic.mparivahan.dlservices.ui.slots.DlRenewalSlotsActivity
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_APPNO
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_DOB
import com.nic.mparivahan.dlservices.utilities.Utility
import org.json.JSONObject

class ClFeePayment : AppCompatActivity() {

    private lateinit var cBinding: ActivityClFeePaymentBinding

    private val mRequestQueue: RequestQueue? = null

    private lateinit var mApplNo: String
    private lateinit var mApplDob: String

    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    private lateinit var viewModel: DlApplStatusVM

    var dlNo: String? = ""
    var dob: String? = ""
    var Mobile_no: String? = ""
    var lastEndorseRto: String = ""
    var lastEndorseRTOCode: String = ""
    var clName: String = ""
    var clPhoto: String = ""
    var fatherName: String = ""
    var address: String = ""
    var cl_Status: String = ""
    var issuing_authority: String = ""
    var validity: String = ""


    lateinit var mSessionmanger: UserSessionManager
    lateinit var sarthiSession : SarthiSession

    private class MyJavaScriptInterface(
        val context: Context
    ) {
        @JavascriptInterface
        fun showHTML(mResponse: String?) {
            //   Log.e("dl-print", mResponse.toString())
            try {
                val jsonObject = JSONObject(mResponse)
                if (jsonObject.has(MultiServiceConstants.applNum) || jsonObject.has(MultiServiceConstants.respCode)) {
                    val appNum = jsonObject.getString(MultiServiceConstants.applNum)
                    val respCode = jsonObject.getString(MultiServiceConstants.respCode)
                    sendMessage(appNum, respCode);

                }
                if (jsonObject.has(MultiServiceConstants.receipt_no)) {
                    var receipt_no = jsonObject.getString(MultiServiceConstants.receipt_no)
                }


            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        private fun sendMessage(appNum: String, respCode: String) {
            //Log.d("sender", "Broadcasting message")
            val intent = Intent(MultiServiceConstants.success_payment_event)
            intent.putExtra(MultiServiceConstants.applNum, appNum)
            intent.putExtra(MultiServiceConstants.respCode, respCode)
            LocalBroadcastManager.getInstance(context).sendBroadcast(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        cBinding = ActivityClFeePaymentBinding.inflate(layoutInflater)
        setContentView(cBinding.root)
        sarthiSession = SarthiSession(this)
        viewModel = ViewModelProvider(this).get(DlApplStatusVM::class.java)

        intUI()
        initViewModel()
        webviewSetting()

        multiService()

        cBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        cBinding.headerLayout.mvvmBack.setOnClickListener {
            finish()
        }

    }

    private fun multiService() {
        cBinding.multiHead.serviceLabel.text = sarthiSession.getName()
        cBinding.multiHead.serviceLabelDl.paintFlags = cBinding.multiHead.serviceLabelDl.paintFlags or
                Paint.UNDERLINE_TEXT_FLAG
        cBinding.multiHead.serviceLabelDl.text = dlNo!!.trim()

        if(sarthiSession.getCode() == MultiServiceConstants.FFO){
            cBinding.multiHead.serviceLabelDl.visibility  = View.GONE
        }else{
            cBinding.multiHead.serviceLabelDl.visibility  = View.VISIBLE
        }

        cBinding.multiHead.serviceLabelDl.setOnClickListener {

            if(sarthiSession.getCode() != MultiServiceConstants.FFO){
                try{
                    val intent = Intent(this, ClDetailsTop::class.java)
                    intent.putExtra(MultiServiceConstants.dlValue, dlNo.toString().trim())
                    intent.putExtra(MultiServiceConstants.dobValue, dob)
                    intent.putExtra(MultiServiceConstants.fatherName, fatherName)
                    intent.putExtra(MultiServiceConstants.clName, clName)
                    intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
                    intent.putExtra(MultiServiceConstants.address, address).toString()
                    intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
                    intent.putExtra(MultiServiceConstants.validity, validity).toString()
                    intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

                    startActivity(intent)

                }catch (e : Exception){

                }
            }

        }

    }


    @SuppressLint("SetJavaScriptEnabled", "NewApi", "JavascriptInterface", "AddJavascriptInterface")
    private fun intUI() {

        LocalBroadcastManager.getInstance(this)
            .registerReceiver(mMessageReceiver, IntentFilter("success-payment-event"))

        if (intent != null) {

            try{
                mApplNo = intent.extras?.get(EXTRA_ST_SIGN_APPNO).toString()
                mApplDob = intent.extras?.get(EXTRA_ST_SIGN_DOB).toString()

                dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
                dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
                Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
                lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String

                clName = intent.getStringExtra(MultiServiceConstants.clName) as String
                fatherName = intent.getStringExtra(MultiServiceConstants.fatherName) as String
                address = intent.getStringExtra(MultiServiceConstants.address).toString()
                issuing_authority = intent.getStringExtra(MultiServiceConstants.issuing_authority).toString()
                validity = intent.getStringExtra(MultiServiceConstants.validity).toString()
                cl_Status = intent.getStringExtra(MultiServiceConstants.cl_Status).toString()
                clPhoto = intent.getStringExtra(MultiServiceConstants.clPhoto) as String
            }catch (e : Exception){

            }

            cBinding.headerLayout.serviceLabel.text = sarthiSession.getName()
            /*
                        if (clPhoto.isNullOrEmpty()) {
                            cBinding.headerLayout.roundCardView.visibility = View.GONE
                        } else {
                            cBinding.headerLayout.roundCardView.visibility = View.VISIBLE
                            cBinding.headerLayout.ivReportTrafficViolationIcon.setImageBitmap(Utility.decodeBase64Bitmap(clPhoto))
                        }
            */

        }
    }

    fun goBackPopup(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.confirmation_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        txt_dialog.text = message

        val okButton = d.findViewById(R.id.pop_up_proceed) as TextView
        okButton.text = "OK"

        okButton.setOnClickListener { onBackPressed() }
        val cancelButton = d.findViewById(R.id.pop_up_cancel) as TextView
        cancelButton.setOnClickListener { d.dismiss() }

        d.show()

    }

    private fun initViewModel() {

        viewModel.getDlApplStatus.observe(this) {
            if (it?.statusCode.equals("00")) {
                if (it?.applStatusDetails?.isNotEmpty() == true) {
                    val applStatusDetails = it.applStatusDetails[0]
                    if (applStatusDetails?.applFlowStatusList?.isNotEmpty() == true) {
                        setUpFlowList(applStatusDetails.applFlowStatusList)
                    }
                }
            }
        }
    }

    private fun webviewSetting() {

        val newUA = "Mozilla/5.0 (X11; U; Linux i686; en-US; rv:1.9.0.4) Gecko/20100101 Firefox/4.0"
        cBinding.paymentWv.getSettings().setUserAgentString(newUA)
        cBinding.paymentWv.settings.allowFileAccess = true
        cBinding.paymentWv.settings.allowContentAccess = true
        cBinding.paymentWv.settings.javaScriptCanOpenWindowsAutomatically = true
        cBinding.paymentWv.settings.setSupportMultipleWindows(true)

        cBinding.paymentWv.settings.javaScriptEnabled = true
        cBinding.paymentWv.settings.domStorageEnabled = true
        cBinding.paymentWv.settings.useWideViewPort = true
        cBinding.paymentWv.settings.loadWithOverviewMode = true
        cBinding.paymentWv.settings.builtInZoomControls = true
        cBinding.paymentWv.clearCache(true)
        cBinding.paymentWv.reload()
        cBinding.paymentWv.requestFocus(View.FOCUS_DOWN)

        cBinding.paymentWv.setDownloadListener { url, userAgent, contentDisposition, mimetype, contentLength ->

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                } else {
                    ActivityCompat.requestPermissions(
                        this,
                        arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE),
                        1
                    )
                }

            } else {
                //Log.e("dl-downloadDialog", url + userAgent + contentDisposition + mimetype)
            }
        }

        var newUrl =  NapixCons.getPaymentUrl() + "ePayment.jsp?applno=$mApplNo&dob=$mApplDob&umang=P"

        //Log.d("url_new", newUrl.toString())

        CookieManager.getInstance().setAcceptCookie(true)

        cBinding.paymentWv.loadUrl(newUrl)
        cBinding.paymentWv.addJavascriptInterface(MyJavaScriptInterface(this), MultiServiceConstants.HtmlViewer)

        cBinding.paymentWv.webChromeClient = object : WebChromeClient() {

            override fun onJsAlert(
                view: WebView?,
                url: String?,
                message: String?,
                result: JsResult?
            ): Boolean {
                //Log.e("dl-js1", result.toString())

                return super.onJsAlert(view, url, message, result)
            }
        }

        cBinding.paymentWv.webViewClient = object : WebViewClient() {

            @SuppressLint("NewApi")
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val url = request?.url.toString()
                view?.loadUrl(url)
                //Log.e("dl-url_finish", url)
                return true
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                cBinding.shimmerViewContainer.startShimmerAnimation()

                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                isLoaded = true
                cBinding.shimmerViewContainer.stopShimmerAnimation()
                cBinding.shimmerViewContainer.visibility = View.GONE

                cBinding.paymentWv.visibility = View.VISIBLE
                cBinding.paymentWv.loadUrl(MultiServiceConstants.javascript)
                cBinding.paymentWv.loadUrl(MultiServiceConstants.javascript_html)

                //Log.e("dl-js2", url.toString())
                super.onPageFinished(view, url)
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                isLoaded = false
                val errorMessage = "Got Error! $error"
                //Log.e("dl-js", errorMessage.toString())

//                Toast.makeText(
//                    this@ClFeePayment,
//                    "Service is temporary unavailable. Try After some time",
//                    Toast.LENGTH_LONG
//                ).show()

                cBinding.shimmerViewContainer.stopShimmerAnimation()
                cBinding.shimmerViewContainer.visibility = View.GONE

                super.onReceivedError(view, request, error)
            }

            override fun onReceivedSslError(
                view: WebView?,
                handler: SslErrorHandler,
                error: SslError
            ) {
                handler.proceed()
                var message = "SSL Certificate error."
                when (error.getPrimaryError()) {
                    SslError.SSL_UNTRUSTED -> message =
                        "The certificate authority is not trusted."

                    SslError.SSL_EXPIRED -> message = "The certificate has expired."
                    SslError.SSL_IDMISMATCH -> message = "The certificate Hostname mismatch."
                    SslError.SSL_NOTYETVALID -> message = "The certificate is not yet valid."
                }

                Log.e("dl-ssl", message)
            }

        }
    }

    private fun showToastToExit() {
        when {
            doubleBackToExitPressedOnce -> {
                onBackPressed()
            }
            else -> {
                doubleBackToExitPressedOnce = true
                Handler(Looper.myLooper()!!).postDelayed(
                    { doubleBackToExitPressedOnce = false },
                    2000
                )
            }
        }
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            if (keyCode == KeyEvent.KEYCODE_BACK) {
                if (cBinding.paymentWv.canGoBack()) {
                    onBackPressed()
                } else {
                    showToastToExit()
                }
                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }

    private var applNum = ""
    private val mMessageReceiver: BroadcastReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            applNum = intent?.getStringExtra("applNum").toString()
            val respCode = intent?.getStringExtra("respCode")
            if (applNum.isNotEmpty() && respCode?.isNotEmpty() == true) {

                var newReceiptUrl =  NapixCons.getPaymentUrl() + "PrintConformMob.jsp?applno=$mApplNo&dob=$mApplDob"

                //Log.d("newReceiptUrl", newReceiptUrl.toString())
                cBinding.paymentWv.visibility = View.GONE
                feeReceiptWebviewInit(newReceiptUrl)

            }
            //Log.d("receiver", "Got message: $respCode")
        }
    }

    override fun onDestroy() {

        LocalBroadcastManager.getInstance(this).unregisterReceiver(mMessageReceiver)
        super.onDestroy()
    }

    private fun setUpFlowList(applFlowStatusList: List<ApplFlowStatusListItem?>) {
        //val flowActionList = applFlowStatusList.sortedBy { it?.flowSlno }
        val flowActionList = applFlowStatusList

        var nextScreen: Int? = null
        for (i in applFlowStatusList.indices) {
            if (applFlowStatusList[i]!!.status == MultiServiceConstants.Pending && applFlowStatusList[i]!!.acCd != 455) {
                nextScreen = applFlowStatusList[i]!!.acCd
                break
            }
        }

        if (nextScreen == null) {
            val goToFinalStep = DLServiceFinalSubmitedActivity()
            goToFinalStep.start(this)
        } else {
            try {
                DlLogUpdateFee.DlLogUpdateFee(
                    this,
                    mApplDob,
                    mApplNo.toLong(),
                    Integer.parseInt(mSessionmanger.getID()),
                    dob!!,
                    dlNo!!,
                    mApplDob,
                    lastEndorseRTOCode
                )
            } catch (e: Exception) {
            }

            onAppFlowAction(nextScreen)
        }
    }

    fun onAppFlowAction(acCd: Int?) {
        when (acCd) {
            135 -> {
                startPhotoActivity()
            }
            134 -> {
                startFeeActivity()
            }
            123 -> {
                startDocActivity()
            }
            371 -> {
                startSlotsActivity()
            }
            455 -> {
                pop_up_move(MultiServiceConstants.e_sign)
            }
        }
    }


    private fun pop_up_move(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            val intent = Intent(this, DashBoard::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
        d.show()
    }


    private fun startPhotoActivity() {
        try {
            val intent = Intent(this, ClPhotoSignature::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)

            intent.putExtra(MultiServiceConstants.fatherName, fatherName)
            intent.putExtra(MultiServiceConstants.clName, clName)
            intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
            intent.putExtra(MultiServiceConstants.address, address).toString()
            intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
            intent.putExtra(MultiServiceConstants.validity, validity).toString()
            intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

            startActivity(intent)
            finish()
        } catch (e: Exception) {

        }
    }

    private fun startDocActivity() {
        try {
            val intent = Intent(this, ClDocumentsUpload::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)

            intent.putExtra(MultiServiceConstants.fatherName, fatherName)
            intent.putExtra(MultiServiceConstants.clName, clName)
            intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
            intent.putExtra(MultiServiceConstants.address, address).toString()
            intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
            intent.putExtra(MultiServiceConstants.validity, validity).toString()
            intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

            startActivity(intent)
            finish()
        } catch (e: Exception) {
        }
    }

    private fun startFeeActivity() {
        try {
            val intent = Intent(this, ClFeePayment::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)

            intent.putExtra(MultiServiceConstants.fatherName, fatherName)
            intent.putExtra(MultiServiceConstants.clName, clName)
            intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
            intent.putExtra(MultiServiceConstants.address, address).toString()
            intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
            intent.putExtra(MultiServiceConstants.validity, validity).toString()
            intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

            startActivity(intent)
            finish()

        } catch (e: Exception) {

        }
    }

    private fun startSlotsActivity() {
        try {
            val intent = Intent(this, ClSots::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)

            intent.putExtra(MultiServiceConstants.fatherName, fatherName)
            intent.putExtra(MultiServiceConstants.clName, clName)
            intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
            intent.putExtra(MultiServiceConstants.address, address).toString()
            intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
            intent.putExtra(MultiServiceConstants.validity, validity).toString()
            intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

            startActivity(intent)
            finish()

        } catch (e: Exception) {
        }
    }

    private fun feeReceiptWebviewInit(url: String) {
        cBinding.paymentFeeWv.visibility = View.VISIBLE

        cBinding.paymentFeeWv.loadUrl(url)
        cBinding.paymentFeeWv.settings.javaScriptEnabled = true
        cBinding.paymentFeeWv.setDownloadListener { url, userAgent, contentDisposition, mimetype, contentLength ->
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

        cBinding.paymentFeeWv.webChromeClient = object : WebChromeClient() {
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

        cBinding.paymentFeeWv.webViewClient = object : WebViewClient() {
            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
//                Log.e("url", url.toString())
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
//                Log.e("url_app", url.toString())

                //if (url?.contains("callback/sarathiPGResponse") == true) {
                if (url?.contains(MultiServiceConstants.payment_call_back) == true) {
                    viewModel.checkDlApplStatus(applNum, mApplDob)
                }

            }

        }
    }

    override fun onPause() {
        super.onPause()
        cBinding.paymentFeeWv.onPause()
        cBinding.paymentFeeWv.pauseTimers()
    }

    override fun onResume() {
        super.onResume()
        cBinding.paymentFeeWv.onResume()
        cBinding.paymentFeeWv.resumeTimers()
    }

    fun downloadDialog(
        oldUrl: String,
        userAgent: String,
        contentDisposition: String,
        mimetype: String
    ) {
        Log.e("url", oldUrl)
        val url = "$oldUrl?applno=$mApplNo&vsno=1"
        Log.e("urlnew", url)

        //val filename = URLUtil.guessFileName(url, contentDisposition, mimetype)
        /*
                val builder = AlertDialog.Builder(this, R.style.feeDialog)
                builder.setTitle("Download")
                builder.setMessage("Do you want to save Payment Receipt?")
                builder.setPositiveButton("Yes")
                { dialog, which ->
                    val request = DownloadManager.Request(Uri.parse(url))
                    val cookie = CookieManager.getInstance().getCookie(url)
                    request.addRequestHeader("Cookie", cookie)
                    request.addRequestHeader("User-Agent", userAgent)
                    request.allowScanningByMediaScanner()
                    request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                    val downloadmanager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
                    request.setDestinationInExternalPublicDir(
                        Environment.DIRECTORY_DOWNLOADS,
                        "PayReceipt$mApplNo.pdf"
                    )
                    downloadmanager.enqueue(request)
                }
                builder.setNegativeButton("Cancel") { dialog, which ->
                    dialog.cancel()
                }
                val dialog: AlertDialog = builder.create()
                dialog.show()
        */
        val screen16 = Dialog(this)

        screen16.setContentView(R.layout.screen_16)
        screen16.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val title_popup = screen16.findViewById(R.id.title_popup) as TextView
        val pop_up_msg = screen16.findViewById(R.id.pop_up_msg) as TextView
        val pop_up_close = screen16.findViewById(R.id.pop_up_close) as TextView
        val pop_up_cancel = screen16.findViewById(R.id.pop_up_cancel) as TextView

        title_popup.text = MultiServiceConstants.Download
        pop_up_msg.text = MultiServiceConstants.save_payment_rec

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

    }


}