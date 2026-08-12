package com.nic.mparivahan.VahanServices

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.webkit.CookieManager
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.databinding.ActivityVehicleFitnessTestingBinding

class VehicleFitnessTestingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVehicleFitnessTestingBinding
    private var progress: Progress? = null

    @Override
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVehicleFitnessTestingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        progress = Progress(this, R.string.blank, cancelable = true)
        initUI()
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun initUI() {
        binding.topHolder.mvvmBack.setOnClickListener {
            try {
                openHomeActivity()
            } catch (e: Exception) {
                e.printStackTrace()

            }
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.topHolder.vahanServiceLable.text = VContant.service_name(this, VContant.VEHICLE_FITNESS_TESTING_PURPOSE_CODE)
        CookieManager.getInstance().setAcceptCookie(true)
        binding.vehicleTestingWb.settings.javaScriptEnabled = true
        binding.vehicleTestingWb.settings.domStorageEnabled = true
        binding.vehicleTestingWb.settings.useWideViewPort = true
        binding.vehicleTestingWb.settings.loadWithOverviewMode = true
        binding.vehicleTestingWb.settings.builtInZoomControls = true
        binding.vehicleTestingWb.clearCache(true)
        binding.vehicleTestingWb.reload()
        binding.vehicleTestingWb.requestFocus(View.FOCUS_DOWN)
        val url = "https://vahan.parivahan.gov.in/AFMS/#/"
        binding.vehicleTestingWb.loadUrl(url)

        binding.vehicleTestingWb.webViewClient = object : WebViewClient() {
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
                setProgressDialogVisibility(true)
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?)
            {
                setProgressDialogVisibility(false)
                super.onPageFinished(view, url)
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                setProgressDialogVisibility(false)
                super.onReceivedError(view, request, error)
            }
        }

    }

    private fun openHomeActivity() {
//        val intent = Intent(this, DashBoard::class.java)
//        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
//        startActivity(intent)
        finish()
    }

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (!visible){
                progress?.dismiss()
            } else {
                progress?.show()
            }
        } catch (e: WindowManager.BadTokenException) {
            e.printStackTrace()
        }
    }
}