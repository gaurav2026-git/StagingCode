package com.nic.mparivahan.VahanServices.VahanPayment

import android.Manifest
import android.annotation.SuppressLint
import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.webkit.*
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Model.SearchChallanResultModel
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.databinding.EsignDmsBinding
import org.json.JSONObject

class ESign : AppCompatActivity()
{
    private class MyJavaScriptInterface(private val ctx: ESign)
    {
        @JavascriptInterface
        fun showHTML(html: String?)
        {
            try
            {
                val jsonObject = html?.let { JSONObject(it) }
                if (jsonObject != null) {
                    if (jsonObject.has("respCode"))
                    {
                        var string = jsonObject.getString("respCode")
                        if (!string.isNullOrEmpty())
                        {
                            if(string.equals("1",ignoreCase = true))
                            {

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

    override fun onActivityResult(requestCode: Int, resultCode: Int, intent: Intent?) {
        super.onActivityResult(requestCode, resultCode, intent)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            if (requestCode == REQUEST_SELECT_FILE) {
                if (uploadMessage == null) return
                uploadMessage!!.onReceiveValue(
                    WebChromeClient.FileChooserParams.parseResult(
                        resultCode,
                        intent
                    )
                )
                uploadMessage = null
            }
        } else if (requestCode == FILECHOOSER_RESULTCODE) {
            if (null == mUploadMessage) return
            // Use MainActivity.RESULT_OK if you're implementing WebView inside Fragment
            // Use RESULT_OK only if you're implementing WebView inside an Activity
            val result =
                if (intent == null || resultCode != RESULT_OK) null else intent.data
            mUploadMessage!!.onReceiveValue(result)
            mUploadMessage = null
        }
    }


    companion object
    {
        private const val PERMISSION_CODE_READ_EXTERNAL_STORAGE = 5001
        private const val  REQUEST_SELECT_FILE = 100
        private const val FILECHOOSER_RESULTCODE = 1

    }

    lateinit var binding: EsignDmsBinding
    var selectedChallan: SearchChallanResultModel? = null
    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    lateinit var paymentUrl: String
    var appl_no:String =" "
    var isFaceless: Boolean = false
    lateinit var languageKeySession:LanguageKeySession

     var mUploadMessage: ValueCallback<Uri>? = null
     var uploadMessage: ValueCallback<Array<Uri>>? = null


    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.esign_dms)
        binding = EsignDmsBinding .inflate(layoutInflater)
        setContentView(binding.root)
        languageKeySession = LanguageKeySession(this)
        progress = Progress(this, R.string.please_wait, cancelable = true)
        paymentUrl = "https://staging.parivahan.gov.in/vahancapi-EsignApp/doc-upload?eSignRequest=LEH7hq+RuORGNp6PTbOyAHxk6VgfR3PQ+JG8Kyp77+SRT93QWBLZjSpfdLXHszcgTr1E3SR8r4p7QFNIflEkJ44kVW5tskPMqeTH4NA2uonOpEKsynk8vnPrhvKRRMcW/eP05fJ74NIpda30NhMDSyELwtMFenVCjT3FGD38JFPQVz3oNT09jHuiR2Aq1rWBYEWQyNKSIaIuncErwxH1u0B02sKYAeChFqb7RhK4doEKPBNY0+ZffxpHBUO5Y7sBHVLgk8p/h7uL4FeOkn3DhvxTz+gCFMACLghascs+w6iWQfT0j517tEiQXllT6d2yvcnUZwUor9uavkXBLGlY2F0wAkH0vpLiRvUqDlGnHQJnAyRn164C6+dlp5L4GgWowhz4T8SuiFV6YInM5sQImUcRtRqD4PBbxfnrUObIOwI="

        createReadPermission()

        intUI()
    }

    override fun onBackPressed()
    {
        showToastToExit()
    }

    @SuppressLint("SetJavaScriptEnabled", "NewApi", "JavascriptInterface", "AddJavascriptInterface")
    private fun intUI() {
        binding.headerLayout.mvvmBack.setOnClickListener {
            if (binding.paymentWv.canGoBack()) {
                binding.paymentWv.goBack()
            } else {
                showToastToExit()
            }
        }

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
        Log.e("URL",newUrl)
        binding.paymentWv.getSettings().setJavaScriptEnabled(true);
        binding.paymentWv.loadUrl(newUrl)

        if(intent.getStringExtra(VContant.NEXGEN_INTENT_CODE).equals(VContant.RCPARTICULAR_CODE.toString(), true)|| intent.getStringExtra(VContant.NEXGEN_INTENT_CODE).equals(VContant.HYPOTHECATION_CONTINUATION_CODE.toString(), true))
        {
            binding.paymentWv.addJavascriptInterface(ESign.MyJavaScriptInterface(this), "HtmlViewer")
        }
        else
        {
            binding.paymentWv.addJavascriptInterface(ESign.MyJavaScriptInterface(this), "HtmlViewer")
        }

        binding.paymentWv.webChromeClient = object : WebChromeClient() {
            //Other methods for your WebChromeClient here, if needed..
            override fun onJsAlert(
                view: WebView?,
                url: String?,
                message: String?,
                result: JsResult?
            ): Boolean {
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

        binding.paymentWv.setWebChromeClient(object : WebChromeClient() {
            protected fun openFileChooser(uploadMsg: ValueCallback<Uri>, acceptType: String?) {
                mUploadMessage = uploadMsg
                val i = Intent(Intent.ACTION_GET_CONTENT)
                i.addCategory(Intent.CATEGORY_OPENABLE)
                i.type = "image/*"
                startActivityForResult(
                    Intent.createChooser(i, "File Browser"),
                    ESign.FILECHOOSER_RESULTCODE
                )
            }

            // For Lollipop 5.0+ Devices
            override fun onShowFileChooser(
                mWebView: WebView,
                filePathCallback: ValueCallback<Array<Uri>>,
                fileChooserParams: FileChooserParams
            ): Boolean {
                if (uploadMessage != null) {
                    uploadMessage!!.onReceiveValue(null)
                    uploadMessage = null
                }
                uploadMessage = filePathCallback
                var intent: Intent? = null
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    intent = fileChooserParams.createIntent()
                }
                try
                {
                    startActivityForResult(intent!!, ESign.REQUEST_SELECT_FILE)
                }
                catch (e: ActivityNotFoundException)
                {
                    uploadMessage = null
                    return false
                }
                return true
            }

            //For Android 4.1 only
            protected fun openFileChooser(
                uploadMsg: ValueCallback<Uri>,
                acceptType: String?,
                capture: String?
            ) {
                mUploadMessage = uploadMsg
                val intent = Intent(Intent.ACTION_GET_CONTENT)
                intent.addCategory(Intent.CATEGORY_OPENABLE)
                intent.type = "image/*"
                startActivityForResult(
                    Intent.createChooser(intent, "File Browser"),
                    ESign.FILECHOOSER_RESULTCODE
                )
            }

            protected fun openFileChooser(uploadMsg: ValueCallback<Uri>) {
                mUploadMessage = uploadMsg
                val i = Intent(Intent.ACTION_GET_CONTENT)
                i.addCategory(Intent.CATEGORY_OPENABLE)
                i.type = "image/*"
                startActivityForResult(
                    Intent.createChooser(i, "File Chooser"),
                    ESign.FILECHOOSER_RESULTCODE
                )
            }
        })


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

    private fun createReadPermission()
    {
        val readImagePermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) Manifest.permission.READ_MEDIA_IMAGES else Manifest.permission.READ_EXTERNAL_STORAGE
        if (checkSelfPermission(readImagePermission) == PackageManager.PERMISSION_DENIED)
        {
            val permissions = arrayOf(readImagePermission)
            requestPermissions(permissions, PERMISSION_CODE_READ_EXTERNAL_STORAGE)
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_CODE_READ_EXTERNAL_STORAGE)
        {
            if (grantResults.isNotEmpty() && grantResults[0] != PackageManager.PERMISSION_GRANTED)
            {
                Toast.makeText(this, "Please grant permission to proceed", Toast.LENGTH_SHORT).show()
                createReadPermission()
            }
        }
    }


}