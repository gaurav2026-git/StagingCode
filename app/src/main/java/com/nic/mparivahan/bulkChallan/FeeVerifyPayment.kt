package com.nic.mparivahan.bulkChallan

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.webkit.CookieManager
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.bulkChallan.models.MultipleChallan
import com.nic.mparivahan.bullChallan.SearchNumber
import com.nic.mparivahan.databinding.ActivityFeeVerifyPaymentBinding
import org.apache.http.util.EncodingUtils

class FeeVerifyPayment : AppCompatActivity() {

    private lateinit var binding: ActivityFeeVerifyPaymentBinding
    lateinit var langSession: LanguageKeySession

    private var requestedUrl: String = ""
    private var requestedData: String = ""
    private var doubleBackToExitPressedOnce = false
    var searchType: String = ""
    private var paymentType: String = ""
    private var operation: String = ""

    private var isLoaded: Boolean = false
    private var selectedStateCode: String = ""

    private var progress: Progress? = null
    private lateinit var verifyItemsList: List<MultipleChallan>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFeeVerifyPaymentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var languageSession = LanguageKeySession(this@FeeVerifyPayment)
        binding.holder1.vahanServiceLable.text = languageSession.getPrefsData(
            LanguageConstants.fleet_payment,
            "Fleet Payment"
        )

        if (intent != null) {

            requestedUrl = intent.getStringExtra(EchallanConstant.REQUEST_URL)!!
            requestedData = intent.getStringExtra(EchallanConstant.REQUEST_DATA)!!
            searchType = intent.getStringExtra(EchallanConstant.TYPE)!!
            selectedStateCode = intent.getStringExtra("selectedStateCode")!!
            paymentType = intent.getStringExtra(EchallanConstant.PAYMENTTYPE)!!
            operation = intent.getStringExtra("operation")!!
            verifyItemsList =  intent.getParcelableArrayListExtra(EchallanConstant.SELECTED_DATA) ?: emptyList()
        }

        intUI()
    }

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

        val newUA = "Mozilla/5.0 (X11; U; Linux i686; en-US; rv:1.9.0.4) Gecko/20100101 Firefox/4.0"
        binding.paymentWv.settings.userAgentString = newUA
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

        CookieManager.getInstance().setAcceptCookie(true)

        CookieManager.getInstance().setAcceptCookie(true)
        val post: String =
            EchallanConstant.ENCRYPTED_DATA + "=" + requestedData + "&" + EchallanConstant.ENCDATA + "=" + requestedData

        Log.d("Etrans Pgi", post)
        Log.d("Request Url", requestedUrl)

        binding.paymentWv.postUrl(
            requestedUrl,
            EncodingUtils.getBytes(post, EchallanConstant.BASE64)
        )

        binding.paymentWv.webViewClient = object : WebViewClient() {
            @SuppressLint("NewApi")
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {

                val url = request?.url.toString()

                Log.d("Verify Url Main", url)

                if (url.contains("response=")) {

                    try {

                        val uri = request?.url
                        val response = uri?.getQueryParameter("response")

                        Log.d("PAYMENT_RESPONSE", response ?: "NULL")

                        if (!response.isNullOrEmpty()) {

                            val intent = Intent(
                                this@FeeVerifyPayment,
                                FeetAfterPayment::class.java
                            )

                            intent.putExtra(
                                EchallanConstant.AFTER_PAYMENT_STRING,
                                response
                            )

                            intent.putExtra(
                                EchallanConstant.SEARCHTYPE,
                                searchType
                            )

                            intent.putExtra(
                                EchallanConstant.PAYMENTTYPE,
                                paymentType
                            )

                            intent.putExtra(
                                "selectedStateCode",
                                selectedStateCode
                            )

                            intent.putExtra(
                                "operation",
                                "verify"
                            )

                            intent.putParcelableArrayListExtra(
                                EchallanConstant.SELECTED_DATA,
                                ArrayList(verifyItemsList)
                            )

                            intent.putExtra(
                                EchallanConstant.DTPCD,
                                verifyItemsList[0].deptType
                            )

                            startActivity(intent)
                            finish()

                            return true
                        }

                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }

                view?.loadUrl(url)
                return true
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                //setProgressDialogVisibility(true)
                /*if (!isFinishing && !isDestroyed) {
                    try {
                        progress?.show()
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }*/
                setProgressDialogVisibility(true)
                Log.d("Started", url.toString())
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                isLoaded = true
                Log.d("Finish Url", url.toString())
                setProgressDialogVisibility(false)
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

    private fun showToastToExit() {
        when {
            doubleBackToExitPressedOnce -> {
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

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (!visible) {
                progress?.dismiss()
            }
        } catch (e: WindowManager.BadTokenException) {
            e.printStackTrace()
        }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, SearchNumber::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }
}