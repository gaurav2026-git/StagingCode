package com.nic.mparivahan.VahanServices.VahanMultiService.Payment

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.webkit.CookieManager
import android.webkit.JavascriptInterface
import android.webkit.JsResult
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.Echallan.Model.SearchChallanResultModel
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox.MyCustomAlertDiaolg
import com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel.MultiServiceBeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.databinding.ActivityInformationalWebViewBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import org.apache.http.util.EncodingUtils
import org.json.JSONObject

class VahanMultiServicePayment : AppCompatActivity()
{
    private class MyJavaScriptInterface(private val ctx: VahanMultiServicePayment)
    {
        @JavascriptInterface
        fun showHTML(html: String?)
        {
            try
            {
                val jsonObject = html?.let { JSONObject(it) }
                if (jsonObject != null) {
                    if (jsonObject.has("response")) {
                        val string = jsonObject.getString("response")
                        if (!string.isNullOrEmpty())
                        {
                            try
                            {
                                val int_payment = Intent(ctx, VahanPaymentMultiServiceStatusScreen::class.java)
                                int_payment.putExtra("EncString", string)
                                int_payment.putExtra(VContant.FINAL_SUBMIT, ctx.paymentRequest)
                                int_payment.putExtra(VContant.NEXGEN_isFACELESS, ctx.isFaceless)
                                int_payment.putExtra("RC", ctx.rc_number)
                                int_payment.putExtra("RcDetails", ctx.rcdetails)
                                int_payment.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY,ctx.multiServiceList)

                                int_payment?.putExtra(
                                        VContant.NEXGEN_addahar_name,
                                        ctx.aadhar_name
                                );
                                int_payment?.putExtra(
                                        VContant.NEXGEN_addahar_address,
                                        ctx.aadhar_address
                                );
                                int_payment.putExtra("isPaymentPending", true)
                                ctx.startActivity(int_payment)
                                (ctx as Activity).finish()

                            } catch (e: Exception) {
                                e.printStackTrace()
                            }


                        }
                    }
                }
            }
            catch (e: Exception)
            {
                e.printStackTrace()
            }

        }
    }
    lateinit var binding: ActivityInformationalWebViewBinding
    var selectedChallan: SearchChallanResultModel? = null
    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    lateinit var paymentUrl: String

    lateinit var state_code:String
    var appl_no:String =" "
    lateinit var rc_no:String
    lateinit var purpose_code:String
    lateinit var paymentRequest: MultiServiceBeforePaymentRequest
    var isFaceless: Boolean = false

    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    lateinit var languageKeySession:LanguageKeySession
    var multiServiceList:ArrayList<String>? = ArrayList<String>()
    private var paymentType: String = ""
    private var encData: String = ""

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_informational_web_view)
        binding = ActivityInformationalWebViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        languageKeySession = LanguageKeySession(this)
        progress = Progress(this, R.string.please_wait, cancelable = true)
        intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
        paymentUrl = intent.getStringExtra("URL").toString()
        state_code = intent.getStringExtra("state_code")!!
        rc_no = intent.getStringExtra("rc_number")!!
        purpose_code = intent.getStringExtra("purpose_code")!!
        paymentRequest = intent.getSerializableExtra(VContant.FINAL_SUBMIT) as MultiServiceBeforePaymentRequest
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS,false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        multiServiceList = intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?
        if (intent.hasExtra("PaymentType")) {
            paymentType = intent.getStringExtra("PaymentType")!!
        }
        if (intent.hasExtra("EncData")) {
            encData = intent.getStringExtra("EncData")!!
        }
        binding.holder1.vahanServiceLable.text = VContant.service_name(this,purpose_code)
        appl_no = paymentRequest.appl_no

        val ServicetitleUnderLine =  SpannableString("RC Services")
        ServicetitleUnderLine.setSpan(UnderlineSpan(),0,ServicetitleUnderLine.length,0)
        binding.holder1.vahanServiceLable.text = ServicetitleUnderLine

        if(multiServiceList?.contains(VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE)==true)
        {
            binding.holder1.vahanServiceLable.text = "Transfer of OwnerShip" + "(Buyer)"
        }
        else
        {
            binding.holder1.vahanServiceLable.text = "RC Services"
        }

        binding.holder1.multiServiceLabel.visibility = View.VISIBLE
        binding.holder1.multiServiceLabel.text = rc_number
        val strUnderLine =  SpannableString(rc_number)
        strUnderLine.setSpan(UnderlineSpan(),0,strUnderLine.length,0)
        binding.holder1.multiServiceLabel.text = strUnderLine

        intUI()

        binding.holder1.vahanServiceLable.setOnClickListener {
            try {
                MyCustomAlertDiaolg.myCustomAlert(this, multiServiceList)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

    }

    override fun onBackPressed()
    {
        showToastToExit()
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

        binding.holder1.nexGenHolder.setOnClickListener { openHomeActivity() }
        val newUA = "Mozilla/5.0 (X11; U; Linux i686; en-US; rv:1.9.0.4) Gecko/20100101 Firefox/4.0"
        binding.paymentWv.getSettings().setUserAgentString(newUA)
        binding.paymentWv.settings.allowFileAccess = true
        binding.paymentWv.settings.allowContentAccess = true
        binding.paymentWv.settings.javaScriptCanOpenWindowsAutomatically = true
        binding.paymentWv.settings.javaScriptEnabled = true
        binding.paymentWv.settings.domStorageEnabled = true
        binding.paymentWv.settings.useWideViewPort = true
        binding.paymentWv.settings.loadWithOverviewMode = true
        binding.paymentWv.settings.builtInZoomControls = true
        binding.paymentWv.settings.setSupportMultipleWindows(true)
        binding.paymentWv.clearCache(true)
        binding.paymentWv.reload()
        binding.paymentWv.requestFocus(View.FOCUS_DOWN)
        val newUrl: String = paymentUrl
       // Log.e("Url-->",newUrl)
        CookieManager.getInstance().setAcceptCookie(true)
        val headers = mapOf("X-Referer" to "NextGen_mParivahan")
        if (Utility.isNotNullEmpty(paymentType) && paymentType.equals("eTransePGI", true)) {
            val post: String = EchallanConstant.ENCRYPTED_DATA + "=" + encData

            Log.d("Etrans Pgi Multi", post)
            binding.paymentWv.postUrl(newUrl, EncodingUtils.getBytes(post, EchallanConstant.BASE64))

        } else {
            val finalPgiUrl = newUrl + encData
            Log.d("Final Url Multi", finalPgiUrl)
            binding.paymentWv.loadUrl(finalPgiUrl, headers)
        }
        //binding.paymentWv.loadUrl(newUrl)

        if(intent.getStringExtra(VContant.NEXGEN_INTENT_CODE).equals(VContant.RCPARTICULAR_CODE.toString(), true)|| intent.getStringExtra(VContant.NEXGEN_INTENT_CODE).equals(VContant.HYPOTHECATION_CONTINUATION_CODE.toString(), true))
        {
            binding.paymentWv.addJavascriptInterface(MyJavaScriptInterface(this), "HtmlViewer")
        }
        else
        {
            binding.paymentWv.addJavascriptInterface(MyJavaScriptInterface(this), "HtmlViewer")
        }

        binding.paymentWv.webChromeClient = object : WebChromeClient() {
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
            if (!visible){
                progress?.dismiss()
            }
        } catch (e: WindowManager.BadTokenException) {
            Log.e("Error", e.printStackTrace().toString())
        }
    }

    private fun showToastToExit() {

        VUtility.exitAppPopUp(this,languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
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