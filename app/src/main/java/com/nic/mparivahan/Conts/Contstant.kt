package com.nic.mparivahan.Conts

import android.annotation.SuppressLint
import android.app.Activity
import android.app.ActivityManager
import android.app.AlertDialog
import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.ConnectivityManager
import android.os.Build
import android.os.Debug
import android.provider.Settings
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import android.widget.TextView
import androidx.core.app.ActivityCompat.finishAffinity
import com.google.gson.Gson
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Account.Model.StateMaster
import com.nic.mparivahan.Account.View.SignInScreen
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.PushNotification.NaxpToKenService
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.ApiCallingTimer
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.PaggingSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Welcome.SplashScreen
import com.squareup.picasso.OkHttp3Downloader
import com.squareup.picasso.Picasso
import okhttp3.Cache
import okhttp3.CertificatePinner
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import java.io.File
import java.security.KeyStore
import java.text.SimpleDateFormat
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Date
import javax.net.ssl.HostnameVerifier
import javax.net.ssl.SSLContext
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.TrustManagerFactory
import javax.net.ssl.X509TrustManager

class Contstant {
    companion object {
        val base_language = "english"
        val Unauthorized = "Unauthorized"
        val SessionExpiredCode = "401"
        val ChallanNotiTitla = "eChallan(MORTH)"
        val IntentFlag = "IntentFlag"
        val IntentChallVal = 1
        val IntentOtherVal = 2
        const val Nexgendebug: Boolean = true
        const val selfTest: Boolean = true
        val CHALLAN = "E"
        val MPARIVAHAN_DOC = "V"
        val VAHAN_SERVICE = "Vahan"
        val NextGen_SERVICE = "NextGen"
        val SARTHI_SERVICE = "Sarathi"
        val SessionTimeOut = "504"
        val SessionTimeOutMessage = "Connection Time Out"
        val CTZ_MPN = "CTZ_MPN"
        val CTZ_SIG = "CTZ_SIG"
        val CTZ_ECH = "CTZ_ECH"
        val BY_PASS = "bypass"
        val USERALREADY = "User already registered, Please Sign In"
        val PERMITSUCCESS = "202"

        //Protect AI change
        var hashKey = ""
        var keySet = ""
        var keyAfterLogin = ""
        var ngec = true

        fun Logs(): Interceptor {
            if (Nexgendebug) {
                return HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
            } else {
                return HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
            }
        }

        fun getCurrenTime(): String {
            try {
                val current = LocalDateTime.now()
                val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
                val formatted: String = current.format(formatter)
                return formatted
            } catch (e: Exception) {
                e.printStackTrace()
            }
            return " "
        }

        @SuppressLint("SimpleDateFormat")
        fun changeTimeStampToDate(timeStampValue: String): String {
            return try {
                val changedLong = timeStampValue.toLong()
                val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                val formatter = SimpleDateFormat("yyyy-MM-dd")
                val date = Date(changedLong)
                val formatOutputDate = formatter.parse(dateFormat.format(date))
                formatter.format(formatOutputDate as Date)
            } catch (e: Exception) {
                e.printStackTrace()
                timeStampValue.toString()
            }
        }

        fun logout_msg(context: Context?, message: String?, value: Int) {
            val d = Dialog(context!!)
            d.setContentView(R.layout.msg_dialog)
            d.setCancelable(true)
            d.setCanceledOnTouchOutside(true)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
            val ok_button = d.findViewById(R.id.pop_up_close) as TextView
            txt_dialog.text = message

            ok_button.setOnClickListener {
                d.dismiss()
                if (value == 1) {
                    val intent = Intent(context, SignInScreen::class.java)
                    context.startActivity(intent)
                    finishAffinity(context as Activity)
                } else {
                    var sessionManager = UserSessionManager(context)
                    if (sessionManager.isloggin()) {
                        sessionManager.logoutUser()
                        val helper: DatabaseHelper = DatabaseHelper.getInstance(context)
                        helper.deleteCreateDocTable()
                        helper.close()
                        var alert = ApiCallingTimer(context)
                        alert.logoutUser()
                        NaxpToKenService.NapixToken(context)
                        val intent = Intent(context, SplashScreen::class.java)
                        context.startActivity(intent)
                        finishAffinity(context as Activity)
                    }
                }
            }
            d.show()
        }

        fun getLanguageCode(context: Context?): String {
            var langSession = LanguageKeySession(context)
            return langSession.getlangCode().toString()
        }

        fun guardDebugger(function: (() -> Unit)) {
            val isDebuggerAttached = Debug.isDebuggerConnected() || Debug.waitingForDebugger()
            if (!isDebuggerAttached) {
                function.invoke()
            }
        }

        fun getStatecodeByStateName(stateName: String): String {
            try {
                val stateList = HashMap<String, String>()
                stateList.put("Andaman and Nicobar Islands", "AN");
                stateList.put("ANDAMAN AND NICOBAR ISLANDS", "AN");
                stateList.put("Andhra Pradesh", "AP");
                stateList.put("ANDHRA PRADESH", "AP");
                stateList.put("Arunachal Pradesh", "AR");
                stateList.put("ARUNACHAL PRADESH", "AR");
                stateList.put("Assam", "AS");
                stateList.put("ASSAM", "AS");
                stateList.put("Bihar", "BR");
                stateList.put("BIHAR", "BR");
                stateList.put("Chandigarh", "CH");
                stateList.put("CHANDIGARH", "CH");
                stateList.put("Chhattisgarh", "CG");
                stateList.put("CHHATTISGARH", "CG");
                stateList.put("Dadra and Nagar Haveli", "DH");
                stateList.put("DADRA AND NAGAR HAVELI", "DH");
                stateList.put("Daman and Diu", "DD");
                stateList.put("DAMAN AND DIU", "DD");
                stateList.put("Delhi", "DL");
                stateList.put("DELHI", "DL");
                stateList.put("New Delhi", "DL");
                stateList.put("NEW DELHI", "DL");
                stateList.put("Goa", "GA");
                stateList.put("GOA", "GA");
                stateList.put("Gujarat", "GJ");
                stateList.put("GUJARAT", "GJ");
                stateList.put("Haryana", "HR");
                stateList.put("HARYANA", "HR");
                stateList.put("Himachal Pradesh", "HP");
                stateList.put("HIMACHAL PRADESH", "HP");
                stateList.put("Jammu and Kashmir", "JK");
                stateList.put("JAMMU AND KASHMIR", "JK");
                stateList.put("Jharkhand", "JH");
                stateList.put("JHARKHAND", "JH");
                stateList.put("Karnataka", "KA");
                stateList.put("KARNATAKA", "KA");
                stateList.put("Kerala", "KL");
                stateList.put("KERALA", "KL");
                stateList.put("Lakshadweep", "LD");
                stateList.put("LAKSHADWEEP", "LD");
                stateList.put("Madhya Pradesh", "MP");
                stateList.put("MADHYA PRADESH", "MP");
                stateList.put("Maharashtra", "MH");
                stateList.put("MAHARASHTRA", "MH");
                stateList.put("Manipur", "MN");
                stateList.put("MANIPUR", "MN");
                stateList.put("Meghalaya", "ML");
                stateList.put("MEGHALAYA", "ML");
                stateList.put("Mizoram", "MZ");
                stateList.put("MIZORAM", "MZ");
                stateList.put("Nagaland", "NL");
                stateList.put("NAGALAND", "NL");
                stateList.put("Odisha", "OR");
                stateList.put("ODISHA", "OR");
                stateList.put("Puducherry", "PY");
                stateList.put("PUDUCHERRY", "PY");
                stateList.put("Punjab", "PB");
                stateList.put("PUNJAB", "PB");
                stateList.put("Rajasthan", "RJ");
                stateList.put("RAJASTHAN", "RJ");
                stateList.put("Sikkim", "SK");
                stateList.put("SIKKIM", "SK");
                stateList.put("Tamil Nadu", "TN");
                stateList.put("TAMIL NADU", "TN");
                stateList.put("Telangana", "TS");
                stateList.put("TELANGANA", "TS");
                stateList.put("Tripura", "TR");
                stateList.put("TRIPURA", "TR");
                stateList.put("Uttarakhand", "UK");
                stateList.put("UTTARAKHAND", "UK");
                stateList.put("Uttar Pradesh", "UP");
                stateList.put("UTTAR PRADESH", "UP");
                stateList.put("West Bengal", "WB");
                stateList.put("WEST BENGAL", "WB");

                return stateList[stateName].toString()
            } catch (e: Exception) {
                return "NA"
            }
        }

        fun isDebugModeEnable(context: Context?): Boolean {
            if (!Nexgendebug) {
                return false
            } else {
                val adbEnabled: Int = Settings.Secure.getInt(
                    context!!.contentResolver,
                    Settings.Global.DEVELOPMENT_SETTINGS_ENABLED,
                    0
                )
                if (adbEnabled > 0) {
                    return true
                } else {
                    return false
                }
            }
            return false
        }

        fun isProxyEnable(context: Context?): Boolean {
            val proxyHost = System.getProperty("http.proxyHost")
            val proxyPort = System.getProperty("http.proxyPort")

            val cm = context?.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager?
            val activeNetwork = cm!!.activeNetworkInfo

            if (activeNetwork != null) {
                if (activeNetwork.type == ConnectivityManager.TYPE_WIFI) {
                    // WiFi network, check for proxy if needed
                    if (proxyHost != null && proxyPort != null) {
                        // Proxy is configured
                        return true
                    } else {
                        // No proxy configured
                        Log.d("ProxyCheck", "No proxy configured")
                        return false

                    }
                } else if (activeNetwork.type == ConnectivityManager.TYPE_MOBILE) {
                    // Mobile data network, check for proxy if needed
                    if (proxyHost != null && proxyPort != null) {
                        // Proxy is configured
                        return true

                        Log.d("ProxyCheck", "Proxy Host: $proxyHost, Proxy Port: $proxyPort")
                    } else {
                        return false

                        // No proxy configured
                        Log.d("ProxyCheck", "No proxy configured")
                    }
                }
            } else {
                // No active network
                Log.d("ProxyCheck", "No active network")
                return false
            }
            return false
        }

        fun alertDilogSec(context: Context?, message: String?) {
            val dialogBuilder = AlertDialog.Builder(context)
            dialogBuilder.setMessage(message)
                .setCancelable(false)
                .setPositiveButton("Okay", DialogInterface.OnClickListener { dialog, id ->
                    // finishAffinity(context as Activity)

                    val intent = Intent(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS)
                    context?.startActivity(intent)
                })

            val alert = dialogBuilder.create()
            alert.setTitle("NextGen mParivahan\n")
            alert.show()
        }

        fun checkAndroidEmulatorDevice(context: Context?) {
            val model = Build.MODEL
            val product = Build.PRODUCT
            var isEmulator = false
            if (product != null) {
                if (Contstant.Nexgendebug) {
                    isEmulator = false
                } else {
                    isEmulator =
                        product == "sdk" || product.contains("_sdk") || product.contains("sdk_")
                }
            }
            if (isEmulator) {
                val dialogBuilder = AlertDialog.Builder(context)
                dialogBuilder.setMessage("It seems device is virtual, Please proceed with real device.")
                    .setCancelable(false)
                    .setPositiveButton("Okay", DialogInterface.OnClickListener {

                            dialog, id ->
                        finishAffinity(context as Activity)

                    })

                val alert = dialogBuilder.create()
                alert.setTitle("Information")
                alert.show()
            }
//            else if(isDebugModeEnable(context) && Nexgendebug == false)
//            {
//                alertDilogSec(context, context?.getString(R.string.usbdebug))
//            }
        }


        private fun checkRootedDevice(context: Context?) {
            if (RootUtils.isRootedDevice(context!!)) {
                val dialogBuilder = AlertDialog.Builder(context)
                dialogBuilder.setMessage("It seems device don't pass basic integrity & uncertified by Google")
                    .setCancelable(false)
                    .setPositiveButton("Okay") {

                            _, _ ->
                        finishAffinity(context as Activity)
                    }

                val alert = dialogBuilder.create()
                alert.setTitle("Information")
                alert.show()
            }
        }


        fun hideKeyboard(activity: Activity) {
            val imm = activity.getSystemService(Activity.INPUT_METHOD_SERVICE) as InputMethodManager
            var view = activity.currentFocus
            if (view == null) {
                view = View(activity)
            }
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }


        fun getTempisNull() {
            var map = HashMap<String, String>()
        }

        // mPin same as previous mpin--
        fun ismPinSameAsOld(mPin: String, oldMin: String): Boolean {
            try {
                if (mPin.toInt() == oldMin.toInt()) {
                    return true
                } else {
                    return false
                }
            } catch (e: java.lang.NumberFormatException) {
                return false
            } catch (e: Exception) {
                return false
            }
        }

        //if all the digit is same
        fun ismPindigitSame(mPin: String): Boolean {
            val sb: StringBuilder = StringBuilder(mPin)
            sb.reverse()
            if (mPin.toInt() == sb.toString().toInt()) {
                return true
            } else {
                return false
            }
        }

        fun isSequenceMatch(mPin: String): Boolean {
            if ("012345".contains(mPin) || "543210".contains(mPin) || ("123456".contains(mPin)) || ("654321".contains(
                    mPin
                ))
            ) {
                return true
            } else {
                return false
            }

        }

        fun isRepeatedDigit(mPin: String): Boolean {
            val repeatedDigitPattern = Regex("(\\d)\\1{2,}")
            if (repeatedDigitPattern.containsMatchIn(mPin)) {
                return true
            } else {
                return false
            }

        }


        fun getInsOfSSL(): CertificatePinner {
            val certificatePinner: CertificatePinner = CertificatePinner.Builder().add(
                APIController.getInstance().NPU(),
                APIController.getInstance().NPK()
            ).build()

            return certificatePinner
        }

        fun loadImages(context: Context?): Picasso {
            val trustManagerFactory =
                TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm())
            trustManagerFactory.init(null as KeyStore?)

// Create an SSLContext that uses the TrustManager
            val sslContext = SSLContext.getInstance("TLS")
            sslContext.init(null, trustManagerFactory.trustManagers, null)
            val cacheSize: Long = 10 * 1024 * 1024 // 10 MB
            val cacheDirectory = File(context?.cacheDir, "picasso-cache")
            val cache = Cache(cacheDirectory, cacheSize)

// Create an OkHttpClient with SSL pinning
            val okHttpClient = OkHttpClient.Builder()
                .sslSocketFactory(
                    UnsafeOkSSL.getUnsafeOkHttpClient().get("sslSocketFactory") as SSLSocketFactory,
                    UnsafeOkSSL.getUnsafeOkHttpClient().get("trustAllCerts") as X509TrustManager
                )
                .hostnameVerifier(HostnameVerifier { hostname, session -> true })
                .cache(cache)
                .build()

// Configure Picasso with the custom OkHttpClient
            val downloader = OkHttp3Downloader(okHttpClient)
            val picasso = Picasso.Builder(context!!)
                .downloader(downloader)
                .build()
            return picasso
        }


        fun slotConts(): String {
            return "vahancapi/bookappointment/service/getappointmentreceipt/"
        }


        fun forScreenCapture(activity: Activity) {
            if (Contstant.Nexgendebug) {
                activity.getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            } else {
                activity.getWindow().setFlags(
                    WindowManager.LayoutParams.FLAG_SECURE,
                    WindowManager.LayoutParams.FLAG_SECURE
                )
                activity.getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            }
        }

        fun isMemoryUsageHigh(context: Context): Boolean {
            val activityManager =
                context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
            val memoryInfo = ActivityManager.MemoryInfo()
            activityManager.getMemoryInfo(memoryInfo)

            // Check if the available memory is low
            return memoryInfo.lowMemory || memoryInfo.availMem < memoryInfo.threshold
        }

        fun randomString(length: Int): String {
            val chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"
            return chars.toList()
                .shuffled()
                .take(length)
                .joinToString("")
        }

        private val stateMap = hashMapOf(
            "AN" to "Andaman and Nicobar Islands",
            "AP" to "Andhra Pradesh",
            "AR" to "Arunachal Pradesh",
            "AS" to "Assam",
            "BR" to "Bihar",
            "CG" to "Chhattisgarh",
            "CH" to "Chandigarh",
            "DD" to "Daman and Diu",
            "DL" to "Delhi",
            "GA" to "Goa",
            "GJ" to "Gujarat",
            "HR" to "Haryana",
            "HP" to "Himachal Pradesh",
            "JK" to "Jammu and Kashmir",
            "JH" to "Jharkhand",
            "KA" to "Karnataka",
            "KL" to "Kerala",
            "LA" to "Ladakh",
            "LD" to "Lakshadweep",
            "MP" to "Madhya Pradesh",
            "MH" to "Maharashtra",
            "MN" to "Manipur",
            "ML" to "Meghalaya",
            "MZ" to "Mizoram",
            "NL" to "Nagaland",
            "OD" to "Odisha",
            "PB" to "Punjab",
            "PY" to "Puducherry",
            "RJ" to "Rajasthan",
            "SK" to "Sikkim",
            "TN" to "Tamil Nadu",
            "TS" to "Telangana",
            "TR" to "Tripura",
            "UP" to "Uttar Pradesh",
            "UK" to "Uttarakhand",
            "WB" to "West Bengal"
        )

        fun getStateNameByCode(stateCode: String?): String {
            if (stateCode.isNullOrBlank()) return ""
            val cleanCode = stateCode.trim().uppercase()
            return stateMap[cleanCode] ?: ""
        }

        fun stateCheck(context: Context, sCode: String): Boolean {

            var stateMas = PaggingSession(context)
            var state = stateMas.getStateMaster()

            val gson = Gson()
            val mStateMaster: StateMaster = gson.fromJson(
                state,
                StateMaster::class.java
            )

            return mStateMaster.states
                .firstOrNull { it.stateCode.equals(sCode, ignoreCase = true) }
                ?.isNgec ?: true
        }

    }


}