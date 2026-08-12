package com.nic.mparivahan.Citizen.Activities

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.webkit.*
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.EvidenceVideoPlayBinding

class EvidenceVideoPlayActivity : AppCompatActivity() {

    private lateinit var binding: EvidenceVideoPlayBinding
    private var videoUrl: String = ""

    private var progress: Progress? = null
    private var isLoaded: Boolean = false
    private var doubleBackToExitPressedOnce = false
	lateinit var session: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.evidence_video_play)
        binding = EvidenceVideoPlayBinding.inflate(layoutInflater)
        setContentView(binding.root)
        videoUrl = intent.getStringExtra("videoUrl")!!
        Log.e("VideoLink--> ",videoUrl)

        initUI()

	session = LanguageKeySession(this@EvidenceVideoPlayActivity)
        binding.topHolder.vahanServiceLable.text = session.getPrefsData(
            LanguageConstants.report_accident,
            "Report Accident"
        )
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun initUI() {
        binding.topHolder.mvvmBack.setOnClickListener {
            if (binding.videoWv.canGoBack()) {
                binding.videoWv.goBack()
            } else {
                showToastToExit()
            }
        }
        binding.videoWv.setInitialScale(1)
        binding.videoWv.settings.javaScriptEnabled = true
        binding.videoWv.settings.domStorageEnabled = true
        binding.videoWv.settings.useWideViewPort = true
        binding.videoWv.settings.loadWithOverviewMode = true
        binding.videoWv.settings.builtInZoomControls = true
        binding.videoWv.scrollBarStyle = WebView.SCROLLBARS_OUTSIDE_OVERLAY
        binding.videoWv.isScrollbarFadingEnabled = false
        binding.videoWv.clearCache(true)
        binding.videoWv.reload()
        binding.videoWv.requestFocus(View.FOCUS_DOWN)

        CookieManager.getInstance().setAcceptCookie(true)
        binding.videoWv.loadUrl(videoUrl)


        binding.videoWv.webViewClient = object : WebViewClient() {
            @SuppressLint("NewApi")
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val url = request?.url.toString()
                view?.loadUrl(url)
                return super.shouldOverrideUrlLoading(view, request)
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                setProgressDialogVisibility(true)
                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                isLoaded = true
                setProgressDialogVisibility(false)
                super.onPageFinished(view, url)
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                isLoaded = false
               /* val errorMessage = "Got Error! $error"
                Toast.makeText(this@EvidenceVideoPlayActivity, errorMessage, Toast.LENGTH_SHORT)
                    .show()*/
                setProgressDialogVisibility(false)
                Log.d("evidence_Error", error.toString())
                super.onReceivedError(view, request, error)
            }
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }
    }

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (visible) progress = Progress(this, R.string.please_wait, cancelable = true)
            progress?.apply { if (visible) show() else dismiss() }
        } catch (e: WindowManager.BadTokenException) {

        }
    }

    private fun showToastToExit() {
        when {
            doubleBackToExitPressedOnce -> {
                onBackPressed()
            }
            else -> {
                doubleBackToExitPressedOnce = true
                Toast.makeText(this, getString(R.string.double_click_to_exit), Toast.LENGTH_SHORT)
                    .show()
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
                if (binding.videoWv.canGoBack()) {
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