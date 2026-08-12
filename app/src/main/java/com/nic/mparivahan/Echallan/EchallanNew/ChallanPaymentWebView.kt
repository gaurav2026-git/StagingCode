package com.nic.mparivahan.Echallan.EchallanNew

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.webkit.CookieManager
import android.webkit.JavascriptInterface
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.Model.SearchChallanResultModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ChallanPaymentWebviewBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import org.json.JSONObject

class ChallanPaymentWebView : AppCompatActivity() {


    private class MyJavaScriptInterface(private val ctx: Context, private val selectedChallan: SearchChallanResultModel, private val searchType : String, private val paymentType: String) {
        @JavascriptInterface
        fun showHTML(html: String?) {
            try {
                val jsonObject = html?.let { JSONObject(it) }
                if (jsonObject != null) {
                    if (jsonObject.has(EchallanConstant.TRANS_ID)){
                        val intent = Intent(
                            ctx,
                            ResponsePaymentActivity::class.java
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
                        var paymentDate = ""
                        var receiptNo = ""
                        if (jsonObject.has(EchallanConstant.ENC_DATA)){
                            recipietDataEncoded = jsonObject.getString(EchallanConstant.ENC_DATA)
                        }

                        if (jsonObject.has(EchallanConstant.PAYMENT_DATE)){
                            paymentDate = jsonObject.getString(EchallanConstant.PAYMENT_DATE)
                        }

                        if (jsonObject.has(EchallanConstant.RECEIPT_NO))
                            receiptNo = jsonObject.getString(EchallanConstant.RECEIPT_NO)


                        intent.putExtra(EchallanConstant.STATUS, statusValue)
                        intent.putExtra(EchallanConstant.CHALLAN_NO, jsonObject.getString(EchallanConstant.CHALLANNO))
                        intent.putExtra(EchallanConstant.VEHICLE_NO, jsonObject.getString(EchallanConstant.RC_NO))
                        intent.putExtra(EchallanConstant.TRANSACTION_ID, jsonObject.getString(EchallanConstant.TRANS_ID))
                        intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, recipietDataEncoded)
                        intent.putExtra(EchallanConstant.AMOUNT, jsonObject.getString(EchallanConstant.CHALLAN_AMT))
                        intent.putExtra(EchallanConstant.PAYMENTDATE, paymentDate)
                        intent.putExtra(EchallanConstant.RECEIPTNO, receiptNo)
                        intent.putExtra(EchallanConstant.DTPCD, selectedChallan.dptCd)
                        intent.putExtra(EchallanConstant.RTOCD, selectedChallan.rtoCd)
                        intent.putExtra(EchallanConstant.CHALLANDATE, selectedChallan.dateTime)
                        intent.putExtra(EchallanConstant.STATECD, selectedChallan.stateCd)
                        intent.putExtra(EchallanConstant.SEARCHTYPE, searchType)
                        intent.putExtra(EchallanConstant.PAYMENTTYPE, paymentType)
                        ctx.startActivity(intent)
                    }
                }


            }catch (e: Exception){
                e.printStackTrace()
            }

        }
    }

    var selectedChallan: SearchChallanResultModel? = null
    var searchType : String = ""
    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    private lateinit var binding : ChallanPaymentWebviewBinding
    lateinit var langSession: LanguageKeySession
    private var paymentType: String = ""
    private var fromActivity : String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.challan_payment_webview)
        binding = ChallanPaymentWebviewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@ChallanPaymentWebView)
        progress = Progress(this, R.string.blank, cancelable = true)
        selectedChallan = intent.getParcelableExtra(EchallanConstant.SELECTED_DATA)
        fromActivity = intent.getStringExtra(EchallanConstant.FROM_ACTIVITY)!!
        if (intent.hasExtra(EchallanConstant.TYPE))
            searchType = intent.getStringExtra(EchallanConstant.TYPE)!!
        paymentType = intent.getStringExtra(EchallanConstant.PAYMENTTYPE)!!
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
        if (Utility.isNotNullEmpty(fromActivity)){
            if (fromActivity.equals("challanPayment", true)){
                binding.holder1.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT_SEARCH,
                    getString(R.string.online_challan_payment)
                )
            } else {
                binding.holder1.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_VERIFY_PAYMENT_STATUS,
                    getString(R.string.verify_challan_payment)
                )
            }
        }

        binding.paymentWv.settings.javaScriptEnabled = true
        binding.paymentWv.settings.domStorageEnabled = true
        binding.paymentWv.settings.useWideViewPort = true
        binding.paymentWv.settings.loadWithOverviewMode = true
        binding.paymentWv.settings.builtInZoomControls = true
        binding.paymentWv.clearCache(true)
        binding.paymentWv.reload()
        binding.paymentWv.requestFocus(View.FOCUS_DOWN)
        val userSession = UserSessionManager(this)
        var newUrl = ""
        newUrl = if (Contstant.Nexgendebug) {
            "https://staging.parivahan.gov.in/echallan/mparivahan-api/payment?" + EchallanConstant.CHALLANNO+"=" + selectedChallan?.challanNo + "&"+ EchallanConstant.MOBILE_NO + "=" + userSession.getMobileNo()
        } else {
            APIController.getInstance().echallanPaymentPro() + EchallanConstant.CHALLANNO+"=" + selectedChallan?.challanNo + "&"+ EchallanConstant.MOBILE_NO + "=" + userSession.getMobileNo()
        }
        Log.d("Payment Url", newUrl)
        //val newUrl: String = "https://staging.parivahan.gov.in/echallan/mparivahan-api/payment?" + "challan_no=" + selectedChallan?.challanNo + "&mobile_no=" + userSession.getMobileNo()
        CookieManager.getInstance().setAcceptCookie(true)
        //Log.v("Payment Url", newUrl)
        binding.paymentWv.loadUrl(newUrl)
        binding.paymentWv.addJavascriptInterface(MyJavaScriptInterface(this, selectedChallan!!, searchType, paymentType), "HtmlViewer")

        binding.paymentWv.webViewClient = object : WebViewClient() {
            @SuppressLint("NewApi")
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val url = request?.url.toString()
                view?.loadUrl(url)
                return true
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                //setProgressDialogVisibility(true)
                progress?.show()
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?)
            {
                isLoaded = true
                setProgressDialogVisibility(false)
                binding.paymentWv.loadUrl("javascript:HtmlViewer.showHTML(document.getElementsByTagName('body')[0].innerHTML);")
                //binding.paymentWv.loadUrl("javascript:HtmlViewer")
                super.onPageFinished(view, url)
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                isLoaded = false
                //val errorMessage = "Got Error! $error"
                //Toast.makeText(this@ChallanPaymentWebView, errorMessage, Toast.LENGTH_SHORT).show()
                setProgressDialogVisibility(false)
                super.onReceivedError(view, request, error)
            }
        }

    }

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
//            if (visible) progress = Progress(this, R.string.please_wait, cancelable = true)
//            progress?.apply { if (visible) show() else dismiss() }
            if (!visible){
                progress?.dismiss()
            }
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
                Toast.makeText(this, langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_DOUBLE_CLICK_EXIT, getString(R.string.double_click_to_exit)), Toast.LENGTH_SHORT).show()
                Handler(Looper.myLooper()!!).postDelayed({ doubleBackToExitPressedOnce = false }, 2000)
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