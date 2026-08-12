package com.nic.mparivahan.dlservices

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.location.LocationManager
import android.os.Build
import android.os.Bundle
import android.os.Vibrator
import android.provider.Settings
import android.view.View
import android.view.Window
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import com.google.android.material.snackbar.Snackbar
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.dlservices.widget.MyTextView

abstract class BaseActivity : AppCompatActivity() {
    private var context: Context? = null
    private var session: LanguageKeySession? = null

    //private MyProgressBar mProgressBar;
    protected var mToolbar: Toolbar? = null
    private val locationManager: LocationManager? = null

    //**************************************************************************
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        context = this
        session = LanguageKeySession(context)
    }

    protected fun initToolbar(toolbar: Toolbar?) {
        mToolbar = toolbar
        if (mToolbar != null) {
            setSupportActionBar(mToolbar)
        }
    }

    protected fun enableBack(goBack: Boolean) {
        if (mToolbar == null) {
            return
        }
        if (goBack) {
            val actionBar = supportActionBar
            if (actionBar != null) {
                actionBar.setDisplayHomeAsUpEnabled(true)
                actionBar.setDisplayShowHomeEnabled(true)
            }
        }
    }

    protected fun showToolbarLogo(resId: Int) {
        if (mToolbar == null) {
            return
        }
        val actionBar = supportActionBar
        if (actionBar != null) {
            actionBar.setDisplayShowHomeEnabled(true)
            if (findViewById<View?>(resId) == null) {
                actionBar.setIcon(R.drawable.nexgenarrow)
            } else {
                actionBar.setIcon(resId)
            }
        }
    }

    protected fun enableClose(close: Boolean) {
        enableBack(close)
        if (close) {
            val actionBar = supportActionBar
            actionBar?.setHomeAsUpIndicator(R.drawable.nexgenarrow)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }

    protected fun setTitle(title: String?) {
        if (mToolbar != null && title != null) {
            val actionBar = supportActionBar
            if (actionBar != null) {
                actionBar.title = title
            }
        }
    }

    protected fun setSubTitle(subTitle: String?) {
        if (mToolbar != null && subTitle != null) {
            val actionBar = supportActionBar
            if (actionBar != null) {
                actionBar.subtitle = subTitle
            }
        }
    }

    /***
     * Title message for popup, if not default : mParivahan
     * message is mandatory
     * buttonDisable enable 0 for Non, 1 for only cancel, 2 for only yes
     * callback only in case of proceed
     */


    fun sarathiCustomDailog(title: String, message: String, buttonDisable: Int,
                            yesMsg: String = session!!.getPrefsData(
                                LanguageConstants.BUTTON_PROCEED,
                                "Proceed"
                            )!!,
                            cancelMsg: String = session!!.getPrefsData(
                                LanguageConstants.BUTTON_CANCEL,
                                "Cancel"
                            )!!,
                            onProceed: (result: String) -> Unit) {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.sarathi_confirm_dialog)
        dialog.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        dialog.window?.attributes?.windowAnimations = R.style.PauseDialogAnimation

        val titleTv = dialog.findViewById<MyTextView>(R.id.sarathi_popup_title)
        val messageTv = dialog.findViewById<MyTextView>(R.id.sarathi_popup_message)
        val yes = dialog.findViewById<TextView>(R.id.sarathi_pop_up_proceed)
        val cancel = dialog.findViewById<TextView>(R.id.sarathi_pop_up_cancel)
        val cross_button = dialog.findViewById<LinearLayout>(R.id.cancel)

        yes.text = yesMsg
        cancel.text = cancelMsg

        titleTv.text = title
        messageTv.text = message

        if (buttonDisable == 2)
        {
            yes.visibility = View.GONE
        }
        else if (buttonDisable == 1)
        {
          //  cancel.setText("Add")
          //  cancel.background=getResources().getDrawable(R.drawable.background_shape_blue);
            cancel.visibility = View.GONE
        }

        else if (buttonDisable == 10)
        {
            //  cancel.setText("Add")
            //  cancel.background=getResources().getDrawable(R.drawable.background_shape_blue);

                cross_button.visibility = View.VISIBLE
            cancel.setText("Add")
            cancel.background=getResources().getDrawable(R.drawable.background_shape_blue);        }

        else
        {

          //  cancel.visibility = View.GONE
        }

        yes.setOnClickListener { v: View? ->
            onProceed.invoke("Yes")

            getHapticFeedback(this)
            dialog.dismiss()
        }
        cancel.setOnClickListener { v: View? ->
            onProceed.invoke("No")
//            getHapticFeedback(this)
            dialog.dismiss()
        }
        cross_button.setOnClickListener { v: View? ->
                       dialog.dismiss()
        }

        dialog.show()
    }

    @SuppressLint("MissingPermission")
    fun getHapticFeedback(context: Context) {
        val myVib = context.getSystemService(VIBRATOR_SERVICE) as Vibrator
        return  myVib.vibrate(50)
    }
    /*   public MyProgressBar createProgressBar(String detailsLabel, MyProgressBar.Style style) {
        mProgressBar = MyProgressBar.create(this)
                .setStyle(style)
                .setLabel("Please wait...")
                .setDetailsLabel(detailsLabel).setWindowColor(getResources().getColor(R.color.colorBlack))
                .setDimAmount(0.5f);
        return mProgressBar;
    }*/
    /*    public void showProgressBar(final String label) {
            if (!isFinishing()) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        progressBar.setDetailsLabel(label);
                        progressBar.show();
                    }
                });
            }
    }

    public void hideProgressBar() {
        if (progressBar != null && progressBar.isShowing()) {
            progressBar.dismiss();
        }
    }*/
    /* public void startActivityWithAnimation(Intent intent) {
        startActivity(intent);
        overridePendingTransition(R.anim.en, R.anim.exit);
    }

    public void finishWithAnimation() {
        finish();
        overridePendingTransition(R.anim.reverse_enter, R.anim.reverse_exit);
    }*/
    fun hideKeyboard() {
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        //Find the currently focused view, so we can grab the correct window token from it.
        var view = currentFocus
        //If no view currently has focus, create a new one, just so we can grab a window token from it
        if (view == null) {
            view = View(this)
        }
        assert(imm != null)
        imm.hideSoftInputFromWindow(view.windowToken, 0)
    }

    private fun alertMessage(mRoot: View, message: String) {
        val snack = Snackbar.make(mRoot, message, Snackbar.LENGTH_LONG)
        val view = snack.view
        val tv = view.findViewById<TextView>(R.id.snackbar_text)
        tv.setTextColor(Color.WHITE)
        snack.show()
    }

    fun showSnackBar(message: String?, view: View?) {
        if (view == null) {
            return
        } else {
            val snack = Snackbar.make(view, message!!, 6000)
            snack.setAction("Close") {
                snack.dismiss()
            }
            snack.view.setBackgroundColor(ContextCompat.getColor(context!!, R.color.never_mix))
            snack.setActionTextColor(Color.WHITE)
            val sbView = snack.view
            val snckBarTv = sbView.findViewById<TextView>(R.id.snackbar_text)
            snckBarTv.setTextColor(ContextCompat.getColor(context!!, R.color.white))
            snckBarTv.maxLines = 5
            snack.show()
        }
    }

    fun showSnackBarQuick(message: String?, view: View?) {
        if (view == null) {
        } else {
            val snackbar = Snackbar
                .make(view, message!!, 3000)
            snackbar.setAction("") { view1: View? -> snackbar.dismiss() }
            snackbar.view.setBackgroundColor(ContextCompat.getColor(context!!, R.color.never_mix))
            snackbar.setActionTextColor(Color.WHITE)
            snackbar.show()
        }
    }

    fun getImageDir(context: Context): String {
        return context.filesDir.absolutePath + "/" + FOLDER + "/"
    }

    companion object {
        private const val FOLDER = "NIC_mParivahan"
        private const val VIBRATION_DURATION_IN_MS: Long = 500
        val deviceName: String
            get() {
                val manufacturer = Build.MANUFACTURER
                val model = Build.MODEL
                return if (model.startsWith(manufacturer)) {
                    capitalize(model)
                } else {
                    capitalize(manufacturer) + " " + model
                }
            }
        val deviceVersion: Int
            get() = Build.VERSION.SDK_INT

        private fun capitalize(s: String?): String {
            if (s == null || s.length == 0) {
                return ""
            }
            val first = s[0]
            return if (Character.isUpperCase(first)) {
                s
            } else {
                Character.toUpperCase(first).toString() + s.substring(1)
            }
        }

        fun getUniqueId(context: Context?): String {
            return if (context != null) {
                Settings.Secure.getString(
                    context.contentResolver,
                    Settings.Secure.ANDROID_ID
                )
            } else ""
        }

        fun is_first_two_is_numeric(s: String): Boolean {
            var result = false
            if (Character.isDigit(s[0])) {
                result = true
            }
            if (Character.isDigit(s[1])) {
                result = true
            }
            return result
        }
    }
}