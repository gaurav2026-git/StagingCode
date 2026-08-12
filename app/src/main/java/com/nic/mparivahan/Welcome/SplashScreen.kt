package com.nic.mparivahan.Welcome

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.WindowManager
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.google.android.play.core.install.model.AppUpdateType
import com.nic.mparivahan.Account.Utility.EmulatorDetector
import com.nic.mparivahan.Account.View.SignInDashBoard
import com.nic.mparivahan.Account.View.SignInScreen
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.Nexgendebug
import com.nic.mparivahan.Conts.RootUtils
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.PushNotification.DownLoadLangService
import com.nic.mparivahan.PushNotification.StateMaseterService
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.ApiCallingTimer
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.Version.UpdateManager
import com.nic.mparivahan.Welcome.Repository.NapixRepoitory
import com.nic.mparivahan.Welcome.Repository.VersionRepoitory
import com.nic.mparivahan.Welcome.ViewModel.MyViewModelFactory
import com.nic.mparivahan.Welcome.ViewModel.NapixViewModel
import com.nic.mparivahan.Welcome.ViewModel.NapixViewModelFactory
import com.nic.mparivahan.Welcome.ViewModel.WelcomeViewModel
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Date


class SplashScreen : AppCompatActivity()
{
    private var progressBar: ProgressBar? = null
    lateinit var viewModel: WelcomeViewModel
    private lateinit var retrofitService : VersionService
    lateinit var napixViewModel: NapixViewModel
    private val napixService = NapixService.getInstance()
    lateinit var session_manger:UserSessionManager;
    lateinit var mUpdateManager: UpdateManager

  //  external fun checkAnalyticsEnabled(): Boolean
 //   external fun initAnalytics(): String
  //  external fun getLoggingStatus(): String
  lateinit var viewModelAddMob: VahanProViewModle
    lateinit var retrofitServiceAddMob: VahanProService

    @RequiresApi(Build.VERSION_CODES.O)
    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.mvvm_splash)
        //getLoggingStatus()
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        ValAppUser.asc(this)
        progressBar = findViewById<ProgressBar>(R.id.progress_bar) as ProgressBar;
        session_manger = UserSessionManager(this)

        retrofitServiceAddMob = VahanProService.getInstance(this)
        viewModelAddMob = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitServiceAddMob))
        )[VahanProViewModle::class.java]


        // Alert pop up code
        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        prefs.edit().putBoolean("POPUP_SHOWN", false).apply()

    }

    override fun onStart()
    {
        super.onStart()
        retrofitService = VersionService.getInstance(this@SplashScreen)
        napixViewModel = ViewModelProvider(this, NapixViewModelFactory(NapixRepoitory(napixService))).get(NapixViewModel::class.java)
        viewModel = ViewModelProvider(this, MyViewModelFactory(VersionRepoitory(retrofitService))).get(WelcomeViewModel::class.java)
        try
        {
            if (CheckConnection.checkForInternet(this))
            {
                if(!Nexgendebug)
                {
                    checkUpdate()
                }
                requestNapixToken()
                //napixViewModel.getNapixToken()
            }
        }
        catch (e:Exception)
        {

        }
    }

    override fun onResume()
    {
        super.onResume()
       /* LoggingServiceUtil.printLog(this, this)
        LogUtil.doLogging(this, this)
        if (!checkAnalyticsEnabled()) {
            LogUtil.writeLog("appresumed")
            GlobalScope.launch {
                delay(2000)
                if (!checkAnalyticsEnabled()) {
                    initAnalytics()
                }
            }
        }*/
        napixViewModel.getTokenLiveData.observe(this, Observer {
            var userSessionManager = UserSessionManager(this)
            userSessionManager.saveToken(it.access_token)
            StateMaseterService.doStateMaster(this)
            //BannerServices.getBannerService(this)
            if(!DashUtils.is_Null(it.access_token))
            {
                try
                {

                    if (session_manger.isloggin())
                    {
                        var intent = Intent(this, SignInScreen::class.java)
                        intent.putExtra(Contstant.IntentFlag, Contstant.IntentOtherVal)
                        startActivity(intent)
                        finish()
                    }
                    else
                    {
                        var intent = Intent(this, SignInDashBoard::class.java)
                        startActivity(intent)
                        finish()
                    }

                    var validateTimer =  ApiCallingTimer(this)
                    val dateFormat: DateFormat = SimpleDateFormat("dd-MM-yyyy")
                    val date = Date()
                    var TodayDate = dateFormat.format(date)
                    if(!TodayDate.equals(validateTimer.getLangTimer()))
                    {
                        DownLoadLangService.downLoadLanguage(this)
                    }
                    else
                    {

                    }
                }
                catch (e:Exception)
                {

                }
            }
        })

        napixViewModel.TokenerrorMessage.observe(this, Observer
        {
            if (session_manger.isloggin())
            {
                var intent = Intent(this, SignInScreen::class.java)
                intent.putExtra(Contstant.IntentFlag, Contstant.IntentOtherVal)
                startActivity(intent)
                finish()
            }
            else
            {
                var intent = Intent(this, SignInDashBoard::class.java)
                startActivity(intent)
                finish()
            }

        })
        viewModel.versionlist.observe(this, Observer
        {

            if (it.statusCode.equals("VER001", true))
            {
                progressBar!!.visibility = View.GONE
                if (session_manger.isloggin())
                {

                    var intent = Intent(this, SignInScreen::class.java)
                    intent.putExtra(Contstant.IntentFlag, Contstant.IntentOtherVal)
                    startActivity(intent)
                    finish()
                }
                else
                {
                    var intent = Intent(this, SignInDashBoard::class.java)
                    startActivity(intent)
                    finish()
                }
            }
            else
            {
                progressBar!!.visibility = View.GONE
                if (session_manger.isloggin())
                {
                    var intent = Intent(this, SignInScreen::class.java)
                    intent.putExtra(Contstant.IntentFlag, Contstant.IntentOtherVal)
                    startActivity(intent)
                    finish()
                }
                else
                {
                    var intent = Intent(this, SignInDashBoard::class.java)
                    startActivity(intent)
                    finish()
                }
            }
        })

        viewModel.errorMessage.observe(this, Observer
        {
            progressBar!!.visibility = View.GONE
            if (session_manger.isloggin())
            {
                var intent = Intent(this, SignInScreen::class.java)
                intent.putExtra(Contstant.IntentFlag, Contstant.IntentOtherVal)
                startActivity(intent)
                finish()
            }
            else {
                var intent = Intent(this, SignInDashBoard::class.java)
                startActivity(intent)
                finish()


            }
        })

        Handler(Looper.getMainLooper()).postDelayed({
            try
            {
                if (!EmulatorDetector.isEmulator() && !RootUtils.isRootedDevice(baseContext) && !Contstant.isDebugModeEnable(this))
                {
                    if (CheckConnection.checkForInternet(this))
                    {
                        viewModel.getMparivahanVersion()
                    }
                    else
                    {
                        if (session_manger.isloggin())
                        {
                            var intent = Intent(this, SignInScreen::class.java)
                            intent.putExtra(Contstant.IntentFlag, Contstant.IntentOtherVal)
                            startActivity(intent)
                            finish()
                        }
                        else
                        {
                            var intent = Intent(this, SignInDashBoard::class.java)
                            startActivity(intent)
                            finish()
                        }
                    }
                }
            } catch (eroor: Exception) {
                progressBar!!.visibility = View.GONE

            }
        }, 1000)

    }
    private fun requestNapixToken()
    {
        if(RootUtils.isRootedDevice(baseContext))
        {
            val dialogBuilder = AlertDialog.Builder(this)
            dialogBuilder.setMessage("It seems device don't pass basic integrity & uncertified by Google")
                .setCancelable(false)
                .setPositiveButton("Okay", DialogInterface.OnClickListener {

                        dialog, id ->
                    finish()

                })

            val alert = dialogBuilder.create()
            alert.setTitle("Information")
            alert.show()
        }
        else  if (EmulatorDetector.isEmulator())
        {
            val dialogBuilder = AlertDialog.Builder(this)
            dialogBuilder.setMessage("It seems device is virtual, Please proceed with real device.")
                .setCancelable(false)
                .setPositiveButton("Okay", DialogInterface.OnClickListener {

                        dialog, id ->
                    finish()
                })

            val alert = dialogBuilder.create()
            alert.setTitle("Information")
            alert.show()
        }

//        else if(Contstant.isDebugModeEnable(this))
//        {
//            alertDilogSec(this,getString(R.string.usbdebug))
//        }
        else
        {
            napixViewModel.getNapixToken()
        }
    }


    fun pop_up_msg(context: Context?)
    {
        val d = Dialog(context!!)
        d.setContentView(R.layout.update_pop_up)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val remind_later = d.findViewById<View>(R.id.remind_later) as TextView
        val now = d.findViewById<View>(R.id.now) as TextView
        val updated_txt = d.findViewById<View>(R.id.updated_txt) as TextView
        val click_txt = d.findViewById<View>(R.id.click_txt) as TextView
        d.setCancelable(false)
        d.show()
        remind_later.setOnClickListener {

            if (session_manger.isloggin())
            {
                var intent = Intent(this, SignInScreen::class.java)
                intent.putExtra(Contstant.IntentFlag, Contstant.IntentOtherVal)
                startActivity(intent)
                finish()
            }
            else
            {
                var intent = Intent(this, SignInDashBoard::class.java)
                startActivity(intent)
                finish()

            }


        }
        now.setOnClickListener {
            d.dismiss()
            try
            {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + BuildConfig.APPLICATION_ID)))
            }
            catch (e: java.lang.Exception)
            {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + "com.nic.mparivahan")))
            }
        }
    }


    private fun checkUpdate() {
        mUpdateManager = UpdateManager.Builder(this)!!.mode(AppUpdateType.IMMEDIATE);
        mUpdateManager.start();
        mUpdateManager.addUpdateInfoListener(object : UpdateManager.UpdateInfoListener {
            override fun onReceiveVersionCode(code: Int)
            {

            }

            override fun onReceiveStalenessDays(days: Int) {

            }
        })
        mUpdateManager.addFlexibleUpdateDownloadListener(object :
            UpdateManager.FlexibleUpdateDownloadListener {
            override fun onDownloadProgress(bytesDownloaded: Long, totalBytes: Long) {

            }
        })
    }
}