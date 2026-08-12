package com.nic.mparivahan.VahanServices.VahanPayment

import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.view.KeyEvent
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.databinding.VahanPaymentReceiptBinding

class VahanPaymentReceiptActivity : AppCompatActivity() {

    private lateinit var binding: VahanPaymentReceiptBinding
    private var receiptNo: String = ""
    private lateinit var url:String
    lateinit var pDialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vahan_payment_receipt)
        binding = VahanPaymentReceiptBinding.inflate(layoutInflater)
        setContentView(binding.root)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        url = intent.getStringExtra("vahanReceiptUrl")!!
        receiptNo = intent.getStringExtra("receiptNo")!!
        showPdfFile(url.trim())
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            if (keyCode == KeyEvent.KEYCODE_BACK) {

                finish()
                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }


    private fun showPdfFile(imageString: String) {

       pDialog.show()
        binding.webView.invalidate()
        binding.webView.getSettings().setJavaScriptEnabled(true)
        binding.webView.getSettings().setSupportZoom(true)
        binding.webView.loadUrl("https://docs.google.com/gview?embedded=true&url=$imageString")
        binding.webView.setWebViewClient(object : WebViewClient() {
            var checkOnPageStartedCalled = false
            override fun onPageStarted(view: WebView, url: String, favicon: Bitmap) {
                checkOnPageStartedCalled = true
            }

            override fun onPageFinished(view: WebView, url: String) {
                if (checkOnPageStartedCalled) {
                    //  binding.paymentReceiptWv.loadUrl(removePdfTopIcon)

                   pDialog.dismiss()
                } else {
                    showPdfFile(imageString)
                }
            }
        })
    }


}