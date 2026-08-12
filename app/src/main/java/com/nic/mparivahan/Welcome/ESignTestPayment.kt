package com.nic.mparivahan.Welcome

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.webkit.*
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Model.SearchChallanResultModel
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.databinding.ActivityInformationalWebViewBinding
import org.json.JSONObject
import java.io.UnsupportedEncodingException
import java.security.NoSuchAlgorithmException
import java.security.SecureRandom
import java.util.*
import javax.crypto.Cipher
import javax.crypto.spec.SecretKeySpec
import javax.xml.bind.DatatypeConverter

class ESignTestPayment : AppCompatActivity()
{


    private var secretKey: SecretKeySpec? = null
    var key: ByteArray? = null
    var myKey = "CBE58EF6B565715AC14A82CA2F28ED46"

    private class MyJavaScriptInterface(private val ctx: ESignTestPayment)
    {
        @JavascriptInterface
        fun showHTML(html: String?)
        {
            try
            {
                val jsonObject = html?.let { JSONObject(it) }
                if (jsonObject != null)
                {
                    if (jsonObject.has("response"))
                    {
                        var string = jsonObject.getString("response")
                        if (!string.isNullOrEmpty())
                        {
                            Log.e("Test Link",string.toString())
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
    private var doubleBackToExitPressedOnce = false
     var paymentUrl: String = " "

    lateinit var state_code:String
    var appl_no:String =" "
    lateinit var rc_no:String
    lateinit var purpose_code:String
    lateinit var paymentRequest: BeforePaymentRequest
    var isFaceless: Boolean = false

    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    lateinit var languageKeySession:LanguageKeySession
    var esignWebUrl:String = "http://staging.parivahan.gov.in/vahanEsignApp/doc-upload?"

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
        paymentRequest = intent.getSerializableExtra(VContant.FINAL_SUBMIT) as BeforePaymentRequest
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS,false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails

        intUI()
    }

    override fun onBackPressed()
    {
        super.onBackPressed()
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
        CookieManager.getInstance().setAcceptCookie(true)

        var URL:String = "https://staging.parivahan.gov.in/vahanEsignApp/doc-upload?eSignRequest=LEH7hq+RuORGNp6PTbOyAHxk6VgfR3PQ+JG8Kyp77+QaW6kLb+2HnjnGPizDzhofIRxJmATT14ToV4S7IslPIGyCCj+yidXXEGpRbF4J06Jy1C6Vl1YzuPHBIa8LFEC7BKLNBCR3z4nea7ygEqEnDFMaiv355geg8r/VU0SCYtgrqmwJDMyJ+h40Edbmq1NvTRatA10OEBOXIWlVIyDut5QM9y2f2GmX6nphbp0FUWKZxrLMv5a3w9SD91/EpPoGzo57Fk+EfcEfCr232f2LJkuc97wTSzbwmdN7t2n7iq0a3nK9Yl15j1CKAiWPgCIEW075j5d7DLdV3UxVogiq0xD6dFRPBSZqy1XK4eT6cMM="
        binding.paymentWv.loadUrl(URL)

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

    private fun openHomeActivity()
    {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

//    fun getEsignLink(
//        applno: String,
//        regNo: String,
//        offcd: String,
//        state: String,
//        purpose: String,
//        pur_desc: String,
//        permitType: String,
//        transType: String,
//        permitCat: String,
//        signType: String,
//        return_url: String,
//        purposeReasonCode: String
//    ): String? {
//        var esignLink: String =
//            (esignWebUrl + "applno=" + applno + "&regNo=" + regNo + "&offcd=" + offcd + "&state=" + state
//                    + "&purpose=" + purpose + "&pur_desc=" + pur_desc + "&permitType=" + permitType + "&transType="
//                    + transType + "&permitCat=" + permitCat + "&signType=" + signType + "&returnUrl="
//                    + getURLWithContextPath() + return_url)
//
//        // "&serviceRgn=" + purposeReasonCode
//        return esignWebUrl + "eSignRequest=" + encrypt(esignLink)
//    }


    fun encoding() {
        try {
            val message = "hello world".toByteArray(charset("UTF-8"))
            val str: String = DatatypeConverter.printBase64Binary(message)
        }
        catch (e: java.lang.Exception)
        {

        }
    }



}