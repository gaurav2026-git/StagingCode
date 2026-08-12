package com.nic.mparivahan.Tax.payment

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.http.SslError
import android.os.*
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.webkit.*
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat.startActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.PdfViewer.PdfViewActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanPayment.VahanPaymentStatusScreen
import com.nic.mparivahan.databinding.ActivityDlRenewalFeePaymentBinding
import com.nic.mparivahan.databinding.TaxpaymentscreenBinding
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusVM
import org.json.JSONObject

class TaxPaymentActivity : AppCompatActivity() {

    var beforepaymenturl: String = ""
    private lateinit var mBinding: TaxpaymentscreenBinding
    private lateinit var viewModel: DlApplStatusVM
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
    lateinit var rcdetails: NrvDetails


    private class MyJavaScriptInterface(val context: TaxPaymentActivity)
    {
        @JavascriptInterface
        fun showHTML(mResponse: String?) {
            try {
                val jsonObject = JSONObject(mResponse)
                if (jsonObject.has("response")) {
                    var receipt_no = jsonObject.getString("response")
                    Log.e("dl-print", receipt_no)

                    var int_payment = Intent(context, PayTaxPaymentStatusScreen::class.java)
                    int_payment.putExtra("EncString", receipt_no)
                    int_payment.putExtra("RcDetails",context.rcdetails)
                    context.startActivity(int_payment)
                    (context as Activity).finish()
                }


            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = DataBindingUtil.setContentView(this, R.layout.taxpaymentscreen)
        viewModel = ViewModelProvider(this).get(DlApplStatusVM::class.java)
        var session = VahanSession(this)
        mBinding.headerLayout.serviceLabel.text =  VContant.displayServiceName(this, session)
        intUI()
        webviewSetting()
    }


    @SuppressLint("SetJavaScriptEnabled", "NewApi", "JavascriptInterface", "AddJavascriptInterface")
    private fun intUI() {

        mBinding.headerLayout.mvvmBack.setOnClickListener {
            goBackPopup("Are you sure want to go back?")
        }

        if (intent != null) {
            beforepaymenturl = intent.extras?.get("url").toString()
            rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails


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
        CookieManager.getInstance().setAcceptCookie(true)
        mBinding.paymentWv.loadUrl(beforepaymenturl)
        mBinding.paymentWv.addJavascriptInterface(MyJavaScriptInterface(this), "HtmlViewer")
        mBinding.paymentWv.webViewClient = object : WebViewClient() {

            @SuppressLint("NewApi")
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val url = request?.url.toString()
                view?.loadUrl(url)
                Log.e("dl-url_finish", url)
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

                Log.e("dl-js2", url.toString())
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
                finish()
                mBinding.shimmerViewContainer.stopShimmerAnimation()
                mBinding.shimmerViewContainer.visibility = View.GONE

                super.onReceivedError(view, request, error)
            }

            override fun onReceivedSslError(
                view: WebView?,
                handler: SslErrorHandler,
                error: SslError?
            ) {
               // handler.proceed() // Ignore SSL certificate errors
                handler.cancel()  // Always cancel the load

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

   /* private var applNum = ""
    private val mMessageReceiver: BroadcastReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            applNum = intent?.getStringExtra("applNum").toString()
            val respCode = intent?.getStringExtra("respCode")
            if (applNum.isNotEmpty() && respCode?.isNotEmpty() == true) {
                //
                var newReceiptUrl = ""
                if (Contstant.Nexgendebug) {
                    newReceiptUrl =
                        "http://sarathi.parivahan.gov.in/payments/PrintConformMob.jsp?applno=$mApplNo&dob=$mApplDob"
                } else {
                    newReceiptUrl =
                        "http://sarathi.parivahan.gov.in/payments/PrintConformMob.jsp?applno=$mApplNo&dob=$mApplDob"
                }
                Log.d("newReceiptUrl", newReceiptUrl.toString())
                mBinding.paymentWv.visibility = View.GONE
                feeReceiptWebviewInit(newReceiptUrl)

            }
            Log.d("receiver", "Got message: $respCode")
        }
    }
*/
    override fun onDestroy() {
        // Unregister since the activity is about to be closed.
        super.onDestroy()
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


}