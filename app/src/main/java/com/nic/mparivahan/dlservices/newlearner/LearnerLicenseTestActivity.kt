package com.nic.mparivahan.dlservices.newlearner

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.http.SslError
import android.os.Bundle
import android.util.Log
import android.view.View
import android.webkit.*
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.LlTestActivityBinding


class LearnerLicenseTestActivity : AppCompatActivity() {

    private lateinit var binding: LlTestActivityBinding
    lateinit var sarthiSession: SarthiSession
    private var isLoaded: Boolean = false
    lateinit var permissionRequest: PermissionRequest
    val REQUEST_ID_MULTIPLE_PERMISSIONS = 7090
    private var newUrl = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = LlTestActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        newUrl = "https://164.100.69.249:8443/sarathiservicemob/authenticationaction.do?authtype=Anumathi"

        initUI()
    }


    @SuppressLint("SetJavaScriptEnabled")
    private fun initUI() {
        sarthiSession = SarthiSession(this@LearnerLicenseTestActivity)
        binding.headerLayout.serviceLabel.text = sarthiSession.getName()
        binding.headerLayout.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.paymentWv.settings.allowFileAccess = true
        binding.paymentWv.settings.allowContentAccess = true
        binding.paymentWv.settings.javaScriptCanOpenWindowsAutomatically = true
        binding.paymentWv.settings.setSupportMultipleWindows(true)

        binding.paymentWv.settings.javaScriptEnabled = true
        binding.paymentWv.settings.domStorageEnabled = true
        binding.paymentWv.settings.useWideViewPort = true
        binding.paymentWv.settings.loadWithOverviewMode = true
        binding.paymentWv.settings.builtInZoomControls = true
        binding.paymentWv.clearCache(true)
        binding.paymentWv.reload()
        binding.paymentWv.requestFocus(View.FOCUS_DOWN)



        CookieManager.getInstance().setAcceptCookie(true)

        createReadPermission()

        binding.paymentWv.webChromeClient = object : WebChromeClient() {
            override fun onPermissionRequest(request: PermissionRequest) {
                permissionRequest = request
                val requestedResources = request.resources
                for (r in requestedResources) {
                    if (r.equals(PermissionRequest.RESOURCE_VIDEO_CAPTURE)) {
                        val pictureDialog = AlertDialog.Builder(this@LearnerLicenseTestActivity)
                        pictureDialog.setTitle(MultiServiceConstants.allow_permission)

                        pictureDialog.setPositiveButton(
                            MultiServiceConstants.Allow
                        ) { dialog, id ->
                            dialog.dismiss()
                            permissionRequest.grant(arrayOf(PermissionRequest.RESOURCE_VIDEO_CAPTURE))
                        }

                        pictureDialog.setNegativeButton(
                            MultiServiceConstants.Deny
                        ) { p0, p1 ->
                            p0!!.dismiss()
                            permissionRequest.deny()
                        }

                        val dialog: AlertDialog = pictureDialog.create()

                        dialog.show()
                        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(ContextCompat.getColor(this@LearnerLicenseTestActivity , R.color.blue_color))
                        dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setTextColor(ContextCompat.getColor(this@LearnerLicenseTestActivity , R.color.red_new))
                    }
                }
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
                Log.e("dl-url_finish", url)



                return true
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                binding.shimmerViewContainer.startShimmerAnimation()

                super.onPageStarted(view, url, favicon)
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                isLoaded = true
                binding.shimmerViewContainer.stopShimmerAnimation()
                binding.shimmerViewContainer.visibility = View.GONE

                binding.paymentWv.visibility = View.VISIBLE
                binding.paymentWv.loadUrl(MultiServiceConstants.javascript)
                binding.paymentWv.loadUrl(MultiServiceConstants.javascript_html)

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

                Toast.makeText(
                    this@LearnerLicenseTestActivity,
                    MultiServiceConstants.went_wrong,
                    Toast.LENGTH_LONG
                ).show()

                binding.shimmerViewContainer.stopShimmerAnimation()
                binding.shimmerViewContainer.visibility = View.GONE

                super.onReceivedError(view, request, error)
            }

        }

    }


    private fun createReadPermission() {
        val readImagePermission = Manifest.permission.CAMERA
        if (checkSelfPermission(readImagePermission) == PackageManager.PERMISSION_DENIED) {
            val permissions = arrayOf(readImagePermission)
            requestPermissions(permissions, REQUEST_ID_MULTIPLE_PERMISSIONS)
        } else {
            binding.paymentWv.loadUrl(newUrl)
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_ID_MULTIPLE_PERMISSIONS) {
            if (grantResults.isNotEmpty() && grantResults[0] != PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, MultiServiceConstants.permission_proceed, Toast.LENGTH_SHORT)
                    .show()
                createReadPermission()
            } else {
                binding.paymentWv.loadUrl(newUrl)
            }
        }
    }


}