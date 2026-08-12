package com.nic.mparivahan.Echallan

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Base64
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.webkit.*
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.startActivity
import com.nic.mparivahan.DPTNotice.NoticeSearch
import com.nic.mparivahan.DPTNotice.VerifyNoticePaymentResponseScreen
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.Echallan.Model.SearchChallanResultModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ChallanPaymentWebviewBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import org.json.JSONObject

class DTPNoticeVerifyWebView : AppCompatActivity() {


    private class MyJavaScriptInterface(private val ctx: Context, private val serviceName: String) {
        @JavascriptInterface
        fun showHTML(html: String?) {
            Log.e("Result-->", html!!)
            try {
                val jsonObject = JSONObject(html)
                if (jsonObject.has(EchallanConstant.CHALLANNO)){
                    val intent = Intent(
                        ctx,
                        VerifyNoticePaymentResponseScreen::class.java
                    )
                    var statusValue = ""
                    when {
                        jsonObject.getInt(EchallanConstant.RESP_CD) == 0 -> {
                            statusValue = EchallanConstant.PENDING
                        }
                        jsonObject.getInt(EchallanConstant.RESP_CD) == 1 -> {
                            statusValue = EchallanConstant.SUCCESS
                        }
                        jsonObject.getInt(EchallanConstant.RESP_CD) == 2 -> {
                            statusValue = EchallanConstant.FAILED
                        }
                        jsonObject.getInt(EchallanConstant.RESP_CD) == 3 -> {
                            statusValue = EchallanConstant.CANCELLED
                        }
                    }
                    var recipietDataEncoded = ""
                    var receiptBaseUrl = ""
                    var finalReceiptUrl = ""
                    var paymentDate = ""
                    var receiptNo = ""
//                    if (jsonObject.has("ecodedata")){
//                        recipietDataEncoded = jsonObject.getString("ecodedata")
//                    }

                    if (jsonObject.has(EchallanConstant.RECEIPT_BASE_URL)){
                        receiptBaseUrl = jsonObject.getString(EchallanConstant.RECEIPT_BASE_URL)
                    }

//                    if (recipietDataEncoded.isNotEmpty()){
//                        val datasd = Base64.decode(recipietDataEncoded, Base64.DEFAULT)
//                        val text = String(datasd, charset("UTF-8"))
//
//                        finalReceiptUrl = "$receiptBaseUrl=$text"
//                    }

                    if (jsonObject.has(EchallanConstant.PAYMENT_DATE)){
                        paymentDate = jsonObject.getString(EchallanConstant.PAYMENT_DATE)
                    }

                    if (jsonObject.has(EchallanConstant.RECEIPT_NO))
                        receiptNo = jsonObject.getString(EchallanConstant.RECEIPT_NO)

                    //Log.v("Final Receipt Url", finalReceiptUrl)

                    intent.putExtra(EchallanConstant.STATUS, statusValue)
                    intent.putExtra(EchallanConstant.CHALLAN_NO, jsonObject.getString(EchallanConstant.CHALLANNO))
                    intent.putExtra(EchallanConstant.VEHICLE_NO, jsonObject.getString(EchallanConstant.RC_NO))
                    intent.putExtra(EchallanConstant.TRANSACTION_ID, jsonObject.getString(EchallanConstant.TRANS_ID))
                    intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, receiptBaseUrl)
                    intent.putExtra(EchallanConstant.AMOUNT, jsonObject.getString(EchallanConstant.CHALLAN_AMT))
                    intent.putExtra(EchallanConstant.PAYMENTDATE, paymentDate)
                    intent.putExtra(EchallanConstant.RECEIPTNO, receiptNo)
                    intent.putExtra(EchallanConstant.SERV_NAME, serviceName)
//                    intent.putExtra("dptCd", selectedChallan.dptCd)
//                    intent.putExtra("rtoCd", selectedChallan.rtoCd)
//                    intent.putExtra("challanDate", selectedChallan.dateTime)
//                    intent.putExtra("stateCd", selectedChallan.stateCd)
//
                    ctx.startActivity(intent)
                }


            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
    }

    private var pgiUrl: String = ""
    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    private var fromActivity = ""
    private var serviceName = ""
    private lateinit var binding: ChallanPaymentWebviewBinding
    lateinit var langSession: LanguageKeySession
    private var serviceCode: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.challan_payment_webview)
        binding = ChallanPaymentWebviewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (intent != null) {
            pgiUrl = intent.getStringExtra(EchallanConstant.PGI_URL)!!
            fromActivity = intent.getStringExtra(EchallanConstant.FROM_ACTIVITY)!!
            serviceName = intent.getStringExtra(EchallanConstant.SEARCHTYPE)!!
        }
        if (intent.hasExtra(EchallanConstant.SERVICE_CODE)) {
            serviceCode = intent.getStringExtra(EchallanConstant.SERVICE_CODE)!!
        }
        langSession = LanguageKeySession(this@DTPNoticeVerifyWebView)

        intUI()
    }

    @SuppressLint("SetJavaScriptEnabled", "NewApi", "JavascriptInterface", "AddJavascriptInterface")
    private fun intUI() {
        binding.holder1.mvvmBack.setOnClickListener {
            if (binding.paymentWv.canGoBack()) {
                binding.paymentWv.goBack()
            } else {
                showToastToExit()
            }
        }

        binding.holder1.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }

        if (Utility.isNotNullEmpty(serviceCode)) {
            if (serviceCode.equals("111", true) || serviceCode.equals(
                    "112",
                    true
                ) || serviceCode.equals("112", true)
            ) {
                binding.holder1.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_NOTICE_PAYMENT, getString(
                        R.string.notice_payment
                    )
                )
            }
        }

        binding.paymentWv.settings.builtInZoomControls = true
        binding.paymentWv.settings.setSupportZoom(true)
        binding.paymentWv.isVerticalScrollBarEnabled = true
        binding.paymentWv.settings.javaScriptEnabled = true

        binding.paymentWv.loadUrl(pgiUrl)

        binding.paymentWv.addJavascriptInterface(MyJavaScriptInterface(this, serviceName), "HtmlViewer")

        binding.paymentWv.webViewClient = object : WebViewClient() {
            @SuppressLint("NewApi")
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val url = request?.url.toString()
                view?.loadUrl(url)
                return super.shouldOverrideUrlLoading(view, request)
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                setProgressDialogVisibility(true)
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                isLoaded = true
                setProgressDialogVisibility(false)
                binding.paymentWv.loadUrl("javascript:HtmlViewer.showHTML(document.getElementsByTagName('body')[0].innerHTML);")

                binding.paymentWv.loadUrl("javascript:HtmlViewer")
                super.onPageFinished(view, url)
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                isLoaded = false
                setProgressDialogVisibility(false)
                super.onReceivedError(view, request, error)
            }
        }

    }

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (visible) progress = Progress(this, R.string.please_wait, cancelable = true)
            progress?.apply { if (visible) show() else dismiss() }
        } catch (e: WindowManager.BadTokenException) {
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
                Toast.makeText(this, langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_DOUBLE_CLICK_EXIT, getString(R.string.double_click_to_exit)), Toast.LENGTH_SHORT)
                    .show()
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
                if (binding.paymentWv.canGoBack()) {
                    onBackPressed()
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
}