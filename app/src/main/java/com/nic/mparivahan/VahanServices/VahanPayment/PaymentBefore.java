package com.nic.mparivahan.VahanServices.VahanPayment;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.nic.mparivahan.R;

import java.util.Locale;



/**
 * Created by 105 on 04-Nov-16.
 */

class PaymentBefore extends AppCompatActivity {
    private WebView mWebView;
    private volatile WebChromeClient mWebChromeClient;
    String callFrom, backHandle, ownerName, vehicleClass, regDate;
    private boolean isDoubleBackPressed;
    ProgressDialog progressDialog;
    String webUrl = "";
    String localWebUrl = "";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_informational_web_view);
        initViews();
        // mWebView.setVisibility(View.GONE);
        mWebView.getSettings().setJavaScriptEnabled(true);
        mWebView.getSettings().setDomStorageEnabled(true);
        mWebView.getSettings().setUseWideViewPort(true);
        mWebView.getSettings().setLoadWithOverviewMode(true);
        mWebView.getSettings().setBuiltInZoomControls(true);
        mWebView.clearCache(true);
        mWebView.clearView();
        mWebView.reload();
        mWebView.requestFocus(View.FOCUS_DOWN);
        String url = getIntent().getStringExtra("URL");
        //url = url.replace("https://", "http://");
        Log.e("onCreate: ", url);
        CookieManager.getInstance().setAcceptCookie(true);
        mWebView.addJavascriptInterface(new MyJavaScriptInterface(this), "HtmlViewer");
//        mWebView.setWebChromeClient(new WebChromeClient() {
//            public void onProgressChanged(WebView view, int progress)
//            {
//
//            }
//
//        });


        mWebView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
            //    Log.d("webclient", url);
                view.loadUrl(url);
                return true;
            }



            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                if (progressDialog == null) {
                    // in standard case YourActivity.this
                    progressDialog = new ProgressDialog(PaymentBefore.this);
                    progressDialog.setMessage(getResources().getString(R.string.loading_msg));
                    progressDialog.setCancelable(false);
                    progressDialog.show();
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                        // Do something for lollipop and above versions
                    } else {
                        // do something for phones running an SDK before lollipop
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                if (progressDialog != null) {
                                    progressDialog.dismiss();
                                    progressDialog = null;
                                }

                            }
                        }, 12000);
                    }
                }
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                if (progressDialog != null) {

                    progressDialog.dismiss();
                    progressDialog = null;


                }


                Log.e("url_in_web_view", url.toString());
                mWebView.loadUrl("javascript:HtmlViewer.showHTML" + "(document.getElementsByTagName('pre')[0].innerHTML);");

              //  mWebView.loadUrl("javascript:HtmlViewer");

                // Log.e("onPageFinished: ", url);


                /*mWebView.loadUrl(getUrl());*/


            }

        });

        //   setContentView(mWebView);
      //  Log.d("webview", url);
        mWebView.loadUrl(url);
    }

    public void loadURL(final String url) {

        PaymentBefore.this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                mWebView.loadUrl(url);
            }
        });

    }

    private void initViews() {
        mWebView = (WebView) findViewById(R.id.paymentWv);
    }


    private class MyJavaScriptInterface {
        private Context ctx;

        MyJavaScriptInterface(Context ctx) {
            this.ctx = ctx;
        }

        @JavascriptInterface
        public void showHTML(String html)
        {
           Log.e("Result-->", html);

            String dec_Responce = null;

        }
    }
    @Override
    public void onBackPressed() {

        paymentEndWarning();


    }

    private void paymentEndWarning() {
        if (isDoubleBackPressed) {
            finish();
        }
        this.isDoubleBackPressed = true;
        Toast.makeText(PaymentBefore.this, getString(R.string.confirm_payment_decline), Toast.LENGTH_SHORT).show();
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                isDoubleBackPressed = false;
            }
        }, 2000);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                paymentEndWarning();

                break;
        }
        return true;
    }

    //added below by Lalit kumar on 07.feb.2020 at 11:34 AM
    @Override
    protected void attachBaseContext(Context newBase)
    {
        super.attachBaseContext(newBase);
        final Configuration override = new Configuration(newBase.getResources().getConfiguration());
        override.fontScale = 1.0f;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            applyOverrideConfiguration(override);
        }
    }

    //added below by Lalit kumar on 07.feb.2020 at 11:34 AM
    public void setLocale(String lang) {
        Locale locale = new Locale(lang);
        Resources res = getResources();
        DisplayMetrics dm = res.getDisplayMetrics();
        Configuration conf = new Configuration();
        conf.locale = locale;
        //getBaseContext().getResources().updateConfiguration(conf, null);
        res.updateConfiguration(conf, dm);
    }
}
