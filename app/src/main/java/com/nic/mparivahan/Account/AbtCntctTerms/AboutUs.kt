package com.nic.mparivahan.AbtCntctTerms

import android.annotation.SuppressLint
import android.net.http.SslError
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.webkit.SslErrorHandler
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageView
import android.widget.TextView
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.InformationService.InformationalWebView
import com.nic.mparivahan.Language.Modle.Language
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession

class AboutUs : AppCompatActivity() {

    lateinit var mvvm_back: ImageView
    lateinit var aboutUsWv: WebView
    lateinit var service_label: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about_us)
        mvvm_back = findViewById(R.id.mvvm_Back)
        aboutUsWv = findViewById(R.id.aboutUsWv)
        service_label = findViewById(R.id.service_label)
        var languageSession = LanguageKeySession(this)
        service_label.setText( languageSession.getPrefsData(LanguageConstants.LABEL_ABOUT_US,  "About Us"))

        mvvm_back.setOnClickListener {
            finish()
        }

        val aboutUsUrl: String = NapixCons.getNapixPages() +languageSession.getlangCode()+"/mparivahan-info-about-us.html"

        aboutUsWv.webViewClient = AboutUs.MyWebViewClient()
        aboutUsWv.loadUrl(aboutUsUrl)
       // aboutUsWv.clearCache(true)
    }


    class MyWebViewClient : WebViewClient() {

        @SuppressLint("NewApi")
        override fun shouldOverrideUrlLoading(
            view: WebView?,
            request: WebResourceRequest?
        ): Boolean {
            val url = request?.url.toString()
            view?.loadUrl(url)
            return true
        }

        override fun onReceivedError(
            view: WebView,
            request: WebResourceRequest,
            error: WebResourceError
        )
        {
            super.onReceivedError(view, request, error)
        }

    }

}