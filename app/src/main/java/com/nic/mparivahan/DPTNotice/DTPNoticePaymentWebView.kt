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
import com.nic.mparivahan.DPTNotice.DataClass.DPTNoticeDataModel
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ChallanPaymentWebviewBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import org.json.JSONObject

class DTPNoticePaymentWebView : AppCompatActivity() {


    private class MyJavaScriptInterface(
        private val ctx: Context,
        private val selectedChallan: DPTNoticeDataModel,
        private val searchType: String
    ) {
        @JavascriptInterface
        fun showHTML(html: String?) {
            //Log.e("Result-->", html!!)
            try {
                val jsonObject = html?.let { JSONObject(it) }
                if (jsonObject != null) {
                    if (jsonObject.has(EchallanConstant.TRANS_ID)) {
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
                        var receiptBaseUrl = ""
                        var finalReceiptUrl = ""
                        var paymentDate = ""
                        var receiptNo = ""
                        if (jsonObject.has(EchallanConstant.ENC_DATA)) {
                            recipietDataEncoded = jsonObject.getString(EchallanConstant.ENC_DATA)
                        }

                        if (jsonObject.has(EchallanConstant.RECEIPT_BASE_URL)) {
                            receiptBaseUrl = jsonObject.getString(EchallanConstant.RECEIPT_BASE_URL)
                        }

                        if (recipietDataEncoded.isNotEmpty()) {
                            val datasd = Base64.decode(recipietDataEncoded, Base64.DEFAULT)
                            val text = String(datasd, charset("UTF-8"))

                            finalReceiptUrl = "$receiptBaseUrl=$text"
                        }

                        if (jsonObject.has(EchallanConstant.PAYMENT_DATE)) {
                            paymentDate = jsonObject.getString(EchallanConstant.PAYMENT_DATE)
                        }

                        if (jsonObject.has(EchallanConstant.RECEIPT_NO))
                            receiptNo = jsonObject.getString(EchallanConstant.RECEIPT_NO)


                        intent.putExtra(EchallanConstant.STATUS, statusValue)
                        intent.putExtra(
                            EchallanConstant.CHALLAN_NO,
                            jsonObject.getString(EchallanConstant.CHALLANNO)
                        )
                        intent.putExtra(
                            EchallanConstant.VEHICLE_NO,
                            jsonObject.getString(EchallanConstant.RC_NO)
                        )
                        intent.putExtra(
                            EchallanConstant.TRANSACTION_ID,
                            jsonObject.getString(EchallanConstant.TRANS_ID)
                        )
                        intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, finalReceiptUrl)
                        intent.putExtra(
                            EchallanConstant.AMOUNT,
                            jsonObject.getString(EchallanConstant.CHALLAN_AMT)
                        )
                        intent.putExtra(EchallanConstant.PAYMENTDATE, paymentDate)
//                        intent.putExtra("receiptNo", receiptNo)
//                        intent.putExtra("dptCd", selectedChallan.dptCd)
//                        intent.putExtra("rtoCd", selectedChallan.rtoCd)
//                        intent.putExtra("challanDate", selectedChallan.dateTime)
//                        intent.putExtra("stateCd", selectedChallan.stateCd)
//                        intent.putExtra("searchType", searchType)
//                        ctx.startActivity(intent)
                    }
                }


            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
    }

    var selectedChallan: DPTNoticeDataModel? = null
    var searchType: String = ""
    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false

    //Production
    //val paymentUrl: String = "https://echallan.parivahan.gov.in/mparivahan-api/payment?"
    val paymentUrl: String = "https://traffic.delhipolice.gov.in/notice/api/pay-notice?"

    //Staging
    //val paymentUrl: String = "https://staging.parivahan.gov.in/notice/api/pay-notice?"
    private lateinit var binding: ChallanPaymentWebviewBinding
    lateinit var langSession: LanguageKeySession
    private var serviceCode: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.challan_payment_webview)
        binding = ChallanPaymentWebviewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@DTPNoticePaymentWebView)
        progress = Progress(this, R.string.blank, cancelable = true)
        selectedChallan = intent.getParcelableExtra(EchallanConstant.SELECTED_DATA)
        if (intent.hasExtra(EchallanConstant.TYPE))
            searchType = intent.getStringExtra(EchallanConstant.TYPE)!!

        if (intent.hasExtra(EchallanConstant.SERVICE_CODE)) {
            serviceCode = intent.getStringExtra(EchallanConstant.SERVICE_CODE)!!
        }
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

        binding.paymentWv.settings.javaScriptEnabled = true
        binding.paymentWv.settings.domStorageEnabled = true
        binding.paymentWv.settings.useWideViewPort = true
        binding.paymentWv.settings.loadWithOverviewMode = true
        binding.paymentWv.settings.builtInZoomControls = true
        binding.paymentWv.clearCache(true)
        binding.paymentWv.reload()
        binding.paymentWv.requestFocus(View.FOCUS_DOWN)
        val newUrl: String =
            paymentUrl + EchallanConstant.NOTICE_NO + "=" + selectedChallan?.challan_no
        Log.d("DTP Payment Url", newUrl)
        CookieManager.getInstance().setAcceptCookie(true)
        binding.paymentWv.loadUrl(newUrl)
        binding.paymentWv.addJavascriptInterface(
            MyJavaScriptInterface(
                this,
                selectedChallan!!,
                searchType
            ), "HtmlViewer"
        )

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
                progress?.show()
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                isLoaded = true
                setProgressDialogVisibility(false)
                binding.paymentWv.loadUrl("javascript:HtmlViewer.showHTML(document.getElementsByTagName('body')[0].innerHTML);")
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
            if (!visible) {
                progress!!.dismiss()
            }
        } catch (e: WindowManager.BadTokenException) {
            e.printStackTrace()
        }
    }

    private fun showToastToExit() {
        when {
            doubleBackToExitPressedOnce -> {
                setProgressDialogVisibility(false)
                onBackPressed()
            }

            else -> {
                doubleBackToExitPressedOnce = true
                Toast.makeText(
                    this,
                    langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_DOUBLE_CLICK_EXIT,
                        getString(R.string.double_click_to_exit)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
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