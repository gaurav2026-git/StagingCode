package com.nic.mparivahan.dlservices.ui.payment

import android.app.Application
import android.graphics.Bitmap
import android.os.Build
import android.util.Log
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.webkit.SafeBrowsingResponseCompat
import androidx.webkit.WebResourceErrorCompat
import androidx.webkit.WebViewClientCompat
import androidx.webkit.WebViewFeature

class MyWebViewClient(val app: Application) : WebViewClientCompat() {
    // Automatically go "back to safety" when attempting to load a website that
    // Google has identified as a known threat. An instance of WebView calls
    // this method only after Safe Browsing is initialized, so there's no
    // conditional logic needed here.
    override fun onSafeBrowsingHit(view: WebView, request: WebResourceRequest, threatType: Int,
        callback: SafeBrowsingResponseCompat) {
        // The "true" argument indicates that your app reports incidents like
        // this one to Safe Browsing.
        if (WebViewFeature.isFeatureSupported(WebViewFeature.SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY)) {
            callback.backToSafety(true)
            Toast.makeText(view.context, "Unsafe web page blocked.", Toast.LENGTH_LONG).show()
        }
    }

    override fun shouldOverrideUrlLoading(view: WebView, url: String?): Boolean {

            Log.e("error_wv", "has a internet + shouldOverrideUrlLoading")
            view.loadUrl(url!!)

        return true
    }

    override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
        super.onPageStarted(view, url, favicon)

            Log.e("error_wv", "has a internet + onPageStarted")

    }

    @RequiresApi(Build.VERSION_CODES.LOLLIPOP)
    override fun onReceivedError(view: WebView, request: WebResourceRequest,
                                 error: WebResourceErrorCompat) {

            view.loadUrl("file:///android_asset/internet_not_availalibility.html");
            Log.e("error_wv", "no internet + onReceivedError")

            /*val snackBar = Snackbar.make(rootView, "onReceivedError : " + error.description, Snackbar.LENGTH_INDEFINITE)

            snackBar.setAction("Reload") {
                view.loadUrl("javascript:window.location.reload( true )")
            }
            snackBar.show()*/

            Log.e("error_wv", "has a internet + onReceivedError")

            /* val snackBar =
                 Snackbar.make(rootView, "No Internet Connection ", Snackbar.LENGTH_INDEFINITE)
             snackBar.setAction("Enable Data") {

                 startActivityForResult(Intent(Settings.ACTION_WIRELESS_SETTINGS), 0)

                 snackBar.dismiss()
             }
             snackBar.show()*/

        super.onReceivedError(view, request, error)
    }

    override fun onReceivedHttpError(
        view: WebView,
        request: WebResourceRequest,
        errorResponse: WebResourceResponse
    ) {
            Log.e("error_wv", "no internet + onReceivedHttpError")
           // view.loadUrl("file:///android_asset/default_for_not_availalibility.html");
            /*val snackBar = Snackbar.make(
                rootView,
                "HttpError : " + errorResponse.reasonPhrase,
                Snackbar.LENGTH_INDEFINITE
            )
            snackBar.setAction(
                "Reload"
            ) { webView.loadUrl("javascript:window.location.reload( true )") }
            snackBar.show()*/
            Log.e("error_wv", "has a internet + onReceivedHttpError")
           /* val snackBar =
                Snackbar.make(rootView, "No Internet Connection ", Snackbar.LENGTH_INDEFINITE)
            snackBar.setAction("Enable Data") {
                startActivityForResult(Intent(Settings.ACTION_WIRELESS_SETTINGS), 0)
                webView.loadUrl("javascript:window.location.reload( true )")
                snackBar.dismiss()
            }
            snackBar.show()*/

    super.onReceivedHttpError(view, request, errorResponse)
    }

    override fun onPageFinished(view: WebView?, url: String?) {
        super.onPageFinished(view, url)

            Log.e("error_wv", "has a internet + onPageFinished")

    }
}