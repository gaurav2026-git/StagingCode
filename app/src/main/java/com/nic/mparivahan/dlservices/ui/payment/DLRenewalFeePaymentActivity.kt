package com.nic.mparivahan.dlservices.ui.payment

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
import android.view.Gravity
import android.view.KeyEvent
import android.view.View
import android.view.Window
import android.webkit.*
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.View.DlServiceDetailsActivity
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.DlLog.DlLogUpdateFee
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityDlRenewalFeePaymentBinding
import com.nic.mparivahan.dlservices.data.model.ApplFlowStatusListItem
import com.nic.mparivahan.dlservices.ui.DLServiceFinalSubmitedActivity
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusVM
import com.nic.mparivahan.dlservices.ui.dms.DlDocActivity
import com.nic.mparivahan.dlservices.ui.photoandsign.DlPhotoAndSignatureActivity
import com.nic.mparivahan.dlservices.ui.slots.DlExpireSlots
import com.nic.mparivahan.dlservices.ui.slots.DlRenewalSlotsActivity
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_DL_DETAILS
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_APPNO
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_DOB
import com.nic.mparivahan.dlservices.utilities.Utility
import org.json.JSONObject
import java.util.ArrayList

class DLRenewalFeePaymentActivity : AppCompatActivity() {

    private val mRequestQueue: RequestQueue? = null
    private val mStringRequest: StringRequest? = null

    private lateinit var mBinding: ActivityDlRenewalFeePaymentBinding

    private lateinit var mApplNo: String
    private lateinit var mApplDob: String

    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    private lateinit var viewModel: DlApplStatusVM
    lateinit var dlDetails: DldetobjX

    var dlNo: String? = ""
    var dob: String? = ""
    var Mobile_no: String? = ""
    var lastEndorseRto: String = ""
    var lastEndorseState: String = ""
    var lastEndorseStateCode: String = ""
    var lastEndorseRTOCode: String = ""

    lateinit var mSessionmanger: UserSessionManager

    // Multi Service Changes
    lateinit var multiListName: ArrayList<String>
    lateinit var listHeaderSteps: ArrayList<String>
    lateinit var sarthiSession: SarthiSession
    lateinit var langSession: LanguageKeySession

    private class MyJavaScriptInterface(
        val context: Context
    ) {
        @JavascriptInterface
        fun showHTML(mResponse: String?) {
            //   Log.e("dl-print", mResponse.toString())
            try {
                val jsonObject = JSONObject(mResponse)
                if (jsonObject.has("applNum") || jsonObject.has("respCode")) {
                    val appNum = jsonObject.getString("applNum")
                    val respCode = jsonObject.getString("respCode")
                    sendMessage(appNum, respCode);

                }
                if (jsonObject.has("receipt_no")) {
                    var receipt_no = jsonObject.getString("receipt_no")
                }


            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        private fun sendMessage(appNum: String, respCode: String) {
            //Log.d("sender", "Broadcasting message")
            val intent = Intent("success-payment-event")
            intent.putExtra("applNum", appNum)
            intent.putExtra("respCode", respCode)
            LocalBroadcastManager.getInstance(context).sendBroadcast(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = DataBindingUtil.setContentView(this, R.layout.activity_dl_renewal_fee_payment)
        viewModel = ViewModelProvider(this).get(DlApplStatusVM::class.java)

        sarthiSession = SarthiSession(this@DLRenewalFeePaymentActivity)

        intUI()
        initViewModel()
        webviewSetting()

        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        if (sarthiSession.getCode() == "950") {
            try{
                multiListName = intent.getSerializableExtra("multiList") as ArrayList<String>
                listHeaderSteps = intent.getSerializableExtra("listHeaderSteps") as ArrayList<String>
                if(listHeaderSteps.size == 1){
                    mBinding.multiHead.serviceLabel.text = listHeaderSteps[0]
                }else{
                    mBinding.multiHead.serviceLabel.text = langSession.getPrefsData(
                        LanguageConstants.dl_services,
                        getString(R.string.dl_services)
                    )!!
                    mBinding.multiHead.serviceLabel.paintFlags = mBinding.multiHead.serviceLabel.paintFlags or
                            Paint.UNDERLINE_TEXT_FLAG
                }

            }catch (e : Exception){}
        } else {
            mBinding.multiHead.serviceLabel.text = sarthiSession.getName()
        }

        // Multi Service Changes
        if (Contstant.Nexgendebug) {

            mBinding.multiHead.serviceLabelDl.text = dlNo.toString().trim()
            mBinding.multiHead.serviceLabelDl.paintFlags =  mBinding.multiHead.serviceLabelDl.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        } else {
            mBinding.multiHead.serviceLabelDl.visibility = View.GONE
        }

        mBinding.multiHead.serviceLabelDl.setOnClickListener {
            try {
                val intent = Intent(this, DlServiceDetailsActivity::class.java)
                intent.putExtra("DL", dlNo)
                intent.putExtra("dob", dob)
                intent.putExtra("DLDetails", dlDetails)
                intent.putExtra("Mobile_no", Mobile_no)
                intent.putExtra("lastEndorsedRTO", lastEndorseRto)
                intent.putExtra("lastEndorsedState", lastEndorseState)
                intent.putExtra("lastEndorsedRTOCode", lastEndorseRTOCode)
                intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)
                if(sarthiSession.getCode() == "950"){
                    intent.putExtra("multiList", multiListName)
                }

                startActivity(intent)

            } catch (e: Exception) {
            }
        }

        mBinding.multiHead.serviceLabel.setOnClickListener {
            try{
                if(sarthiSession.getCode() == "950" ){

                    if(listHeaderSteps.size > 1){

                        val d = Dialog(this)
                        d.setContentView(R.layout.layout_multi)
                        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


                        val service_label_cross = d.findViewById(R.id.service_label_cross) as ImageView
                        val pop_up_close = d.findViewById(R.id.pop_up_close) as TextView
                        val service_label_list = d.findViewById(R.id.service_label_list) as TextView
                        val service_label_list_serial = d.findViewById(R.id.service_label_list_serial) as TextView

                        service_label_cross.setOnClickListener {
                            d.dismiss()
                        }

                        var servicesName = ""
                        var servicesSerial = ""

                        for(item in listHeaderSteps.indices)
                        {
                            servicesName += listHeaderSteps[item] + "\n"
                            servicesSerial += (item+1).toString() + "." + "\n"
                        }

                        service_label_list.text = servicesName
                        service_label_list_serial.text = servicesSerial

                        pop_up_close.setOnClickListener {
                            d.dismiss()
                        }

                        val window: Window = d.window!!
                        window.setGravity(Gravity.TOP)

                        window.setLayout(
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                        )
                        d.show()

                    }
                }
            }catch (e : Exception){}
        }
    }


    @SuppressLint("SetJavaScriptEnabled", "NewApi", "JavascriptInterface", "AddJavascriptInterface")
    private fun intUI() {
        LocalBroadcastManager.getInstance(this)
            .registerReceiver(mMessageReceiver, IntentFilter("success-payment-event"))

        mBinding.headerLayout.mvvmBack.setOnClickListener {
            goBackPopup("Are you sure want to go back?")
        }
        var sarthiSession = SarthiSession(this)

        if (intent != null) {
            mApplNo = intent.extras?.get(EXTRA_ST_SIGN_APPNO).toString()
            mApplDob = intent.extras?.get(EXTRA_ST_SIGN_DOB).toString()

            dlNo = intent.getStringExtra("DL").toString()
            dob = intent.getStringExtra("dob").toString()
            Mobile_no = intent.getStringExtra("Mobile_no").toString()
            dlDetails = intent.getSerializableExtra("DLDetails") as DldetobjX
            lastEndorseRto = intent.getStringExtra("lastEndorsedRTO") as String
            lastEndorseState = intent.getStringExtra("lastEndorsedState") as String
            lastEndorseStateCode = intent.getStringExtra("lastEndorseStateCode") as String
            dlDetails = intent.getSerializableExtra("DLDetails") as DldetobjX

            dlDetails = intent.extras?.getSerializable(EXTRA_ST_DL_DETAILS) as DldetobjX

            mBinding.headerLayout.serviceLabel.text = sarthiSession.getName()
            if (dlDetails.bioImgObj?.biPhoto.isNullOrEmpty()) {
                mBinding.headerLayout.roundCardView.visibility = View.INVISIBLE
            } else {
                mBinding.headerLayout.roundCardView.visibility = View.VISIBLE
                mBinding.headerLayout.ivReportTrafficViolationIcon.setImageBitmap(Utility.decodeBase64Bitmap(dlDetails.bioImgObj?.biPhoto))
            }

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
                        //      Log.e("before", applStatusDetails.applFlowStatusList.toString())
                        setUpFlowList(applStatusDetails.applFlowStatusList)
                    }
                }
            }
        }
    }

    private fun webviewSetting() {

        val newUA = "Mozilla/5.0 (X11; U; Linux i686; en-US; rv:1.9.0.4) Gecko/20100101 Firefox/4.0"
        mBinding.paymentWv.getSettings().setUserAgentString(newUA)
        mBinding.paymentWv.settings.allowFileAccess = true
        mBinding.paymentWv.settings.allowContentAccess = true
        mBinding.paymentWv.settings.javaScriptCanOpenWindowsAutomatically = true
        mBinding.paymentWv.settings.setSupportMultipleWindows(true)

        mBinding.paymentWv.settings.javaScriptEnabled = true
        mBinding.paymentWv.settings.domStorageEnabled = true
        mBinding.paymentWv.settings.useWideViewPort = true
        mBinding.paymentWv.settings.loadWithOverviewMode = true
        mBinding.paymentWv.settings.builtInZoomControls = true
        mBinding.paymentWv.clearCache(true)
        mBinding.paymentWv.reload()
        mBinding.paymentWv.requestFocus(View.FOCUS_DOWN)

        mBinding.paymentWv.setDownloadListener { url, userAgent, contentDisposition, mimetype, contentLength ->
            //checking Runtime permissions
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                    //Do this, if permission granted
                    //   Log.e("dl-downloadDialog", url + userAgent + contentDisposition + mimetype)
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
                Log.e("dl-downloadDialog", url + userAgent + contentDisposition + mimetype)

                // downloadDialog(url, userAgent, contentDisposition, mimetype)
            }
        }
        var newUrl =  NapixCons.getPaymentUrl() + "ePayment.jsp?applno=$mApplNo&dob=$mApplDob&umang=P"

        Log.d("url_new", newUrl.toString())

        CookieManager.getInstance().setAcceptCookie(true)

        mBinding.paymentWv.loadUrl(newUrl)
        mBinding.paymentWv.addJavascriptInterface(MyJavaScriptInterface(this), "HtmlViewer")

        mBinding.paymentWv.webChromeClient = object : WebChromeClient() {
            //Other methods for your WebChromeClient here, if needed..
            override fun onJsAlert(
                view: WebView?,
                url: String?,
                message: String?,
                result: JsResult?
            ): Boolean {
                Log.e("dl-js1", result.toString())

                return super.onJsAlert(view, url, message, result)
            }
        }

        mBinding.paymentWv.webViewClient = object : WebViewClient() {

            @SuppressLint("NewApi")
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val url = request?.url.toString()
                view?.loadUrl(url)
                //Log.e("dl-url_finish", url)

                /* return try {
                     val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                     view!!.context.startActivity(intent)
                     true
                 } catch (e: java.lang.Exception) {
                     Log.i("dl-url", "shouldOverrideUrlLoading Exception:" + e);
                     true
                 }*/

                return true
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                mBinding.shimmerViewContainer.startShimmerAnimation()

                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                isLoaded = true
                mBinding.shimmerViewContainer.stopShimmerAnimation()
                mBinding.shimmerViewContainer.visibility = View.GONE

                mBinding.paymentWv.visibility = View.VISIBLE
                mBinding.paymentWv.loadUrl("javascript:HtmlViewer.showHTML(document.getElementsByTagName('body')[0].innerHTML);")
                mBinding.paymentWv.loadUrl("javascript:HtmlViewer")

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
                Log.e("dl-js", errorMessage.toString())

//                Toast.makeText(
//                    this@DLRenewalFeePaymentActivity,
//                    "Service is temporary unavailable. Try After some time",
//                    Toast.LENGTH_LONG
//                ).show()

                mBinding.shimmerViewContainer.stopShimmerAnimation()
                mBinding.shimmerViewContainer.visibility = View.GONE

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

    /*    private fun setProgressDialogVisibility(visible: Boolean) {
            try {
                if (visible) progress = Progress(this, R.string.please_wait, cancelable = true)
                progress?.apply { if (visible) show() else dismiss() }
            } catch (e: WindowManager.BadTokenException) {

            }
        }*/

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
                if (mBinding.paymentWv.canGoBack()) {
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

                Log.d("newReceiptUrl", newReceiptUrl.toString())
                mBinding.paymentWv.visibility = View.GONE
                feeReceiptWebviewInit(newReceiptUrl)

            }
            //Log.d("receiver", "Got message: $respCode")
        }
    }

    override fun onDestroy() {
        // Unregister since the activity is about to be closed.
        LocalBroadcastManager.getInstance(this).unregisterReceiver(mMessageReceiver)
        super.onDestroy()
    }

    private fun setUpFlowList(applFlowStatusList: List<ApplFlowStatusListItem?>) {
        //val flowActionList = applFlowStatusList.sortedBy { it?.flowSlno }
        val flowActionList = applFlowStatusList

        var nextScreen: Int? = null
        for (i in applFlowStatusList.indices) {
            if (applFlowStatusList[i]!!.status == "Pending") {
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
                pop_up_move("Next process is E-Sign Document")
            }
        }
    }


    /*
        private fun setUpFlowList(applFlowStatusList: List<ApplFlowStatusListItem?>) {
            val flowActionList = applFlowStatusList.sortedBy { it?.flowSlno }

            var actionActivity: ApplFlowStatusListItem? = null
            flowActionList.forEach {
                if (it?.status.equals("pending", true)) {
                    if (it != null && actionActivity == null) {
                        actionActivity = it
                    }
                }
            }


            if (actionActivity == null) {
                val goToFinalStep =
                    DLServiceFinalSubmitedActivity()//Intent(this, DashBoard::class.java)
                goToFinalStep.start(this)
            } else {
                mSessionmanger = UserSessionManager(this)


                DlLogUpdate.DlLogUpdateService(
                    this,
                    mApplDob,
                    Integer.parseInt(mApplNo),
                    Integer.parseInt(mSessionmanger.getID()),
                    dob!!,
                    dlNo!!,
                    mApplDob,
                    lastEndorseRTOCode
                )

                actionActivity?.let { onAppFlowAction(it) }
            }

        }

        fun onAppFlowAction(item: ApplFlowStatusListItem) {
            when (item.acCd) {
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
                455 ->{
                    pop_up_move("Next process is E-Sign Document")
                }

            }
        }
    */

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
            val intent = Intent(this, DlPhotoAndSignatureActivity::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)

            intent.putExtra("DL", dlNo)
            intent.putExtra("dob", dob)
            intent.putExtra("DLDetails", dlDetails)
            intent.putExtra("Mobile_no", Mobile_no)
            intent.putExtra("lastEndorsedRTO", lastEndorseRto)
            intent.putExtra("lastEndorsedState", lastEndorseState)
            intent.putExtra("lastEndorsedRTOCode", lastEndorseRTOCode)
            intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)

            startActivity(intent)
            finish()
        } catch (e: Exception) {

        }
    }

    private fun startDocActivity() {
        try {
            val intent = Intent(this, DlDocActivity::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)

            intent.putExtra("DL", dlNo)
            intent.putExtra("dob", dob)
            intent.putExtra("DLDetails", dlDetails)
            intent.putExtra("Mobile_no", Mobile_no)
            intent.putExtra("lastEndorsedRTO", lastEndorseRto)
            intent.putExtra("lastEndorsedState", lastEndorseState)
            intent.putExtra("lastEndorsedRTOCode", lastEndorseRTOCode)
            intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)

            startActivity(intent)
            finish()
        } catch (e: Exception) {
        }
    }

    private fun startFeeActivity() {
        try {
            val intent = Intent(this, DLRenewalFeePaymentActivity::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)

            intent.putExtra("DL", dlNo)
            intent.putExtra("dob", dob)
            intent.putExtra("DLDetails", dlDetails)
            intent.putExtra("Mobile_no", Mobile_no)
            intent.putExtra("lastEndorsedRTO", lastEndorseRto)
            intent.putExtra("lastEndorsedState", lastEndorseState)
            intent.putExtra("lastEndorsedRTOCode", lastEndorseRTOCode)
            intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)

            startActivity(intent)
            finish()

        } catch (e: Exception) {

        }
    }

    private fun startSlotsActivity() {
        if(sarthiSession.getCode() == MultiServiceConstants.FT_SEVEN){
            try {
                val intent = Intent(this, DlExpireSlots::class.java)
                intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
                intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
                intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)

                intent.putExtra("DL", dlNo)
                intent.putExtra("dob", dob)
                intent.putExtra("DLDetails", dlDetails)
                intent.putExtra("Mobile_no", Mobile_no)
                intent.putExtra("lastEndorsedRTO", lastEndorseRto)
                intent.putExtra("lastEndorsedState", lastEndorseState)
                intent.putExtra("lastEndorsedRTOCode", lastEndorseRTOCode)
                intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)

                startActivity(intent)
                finish()

            } catch (e: Exception) {
            }
        }else{
            try {
                val intent = Intent(this, DlRenewalSlotsActivity::class.java)
                intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
                intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
                intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)

                intent.putExtra("DL", dlNo)
                intent.putExtra("dob", dob)
                intent.putExtra("DLDetails", dlDetails)
                intent.putExtra("Mobile_no", Mobile_no)
                intent.putExtra("lastEndorsedRTO", lastEndorseRto)
                intent.putExtra("lastEndorsedState", lastEndorseState)
                intent.putExtra("lastEndorsedRTOCode", lastEndorseRTOCode)
                intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)

                startActivity(intent)
                finish()

            } catch (e: Exception) {
            }
        }

    }


    private fun feeReceiptWebviewInit(url: String) {
        mBinding.paymentFeeWv.visibility = View.VISIBLE

        mBinding.paymentFeeWv.loadUrl(url)
        mBinding.paymentFeeWv.settings.javaScriptEnabled = true
        mBinding.paymentFeeWv.setDownloadListener { url, userAgent, contentDisposition, mimetype, contentLength ->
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

        mBinding.paymentFeeWv.webChromeClient = object : WebChromeClient() {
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

        mBinding.paymentFeeWv.webViewClient = object : WebViewClient() {
            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                //Log.e("url", url.toString())
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                //Log.e("url", url.toString())

                if (url?.contains("callback/sarathiPGResponse") == true) {
                    viewModel.checkDlApplStatus(applNum, mApplDob)
                }

            }

        }
    }

    override fun onPause() {
        super.onPause()
        mBinding.paymentFeeWv.onPause()
        mBinding.paymentFeeWv.pauseTimers()
    }

    override fun onResume() {
        super.onResume()
        mBinding.paymentFeeWv.onResume()
        mBinding.paymentFeeWv.resumeTimers()
    }

    fun downloadDialog(
        oldUrl: String,
        userAgent: String,
        contentDisposition: String,
        mimetype: String
    ) {
        Log.e("url", oldUrl)
        val url = "$oldUrl?applno=$mApplNo&vsno=1"
        //Log.e("urlnew", url)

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
                "PayReceipt$mApplNo.pdf"
            )
            downloadmanager.enqueue(request)
            screen16.dismiss()
        }

        pop_up_cancel.setOnClickListener { screen16.dismiss() }
        screen16.show()

    }

}