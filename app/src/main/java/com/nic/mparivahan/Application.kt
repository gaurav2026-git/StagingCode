package com.nic.mparivahan

import ai.protectt.app.security.main.AppProtecttInteractor
import ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo
import android.app.Application
import android.provider.Settings
import android.util.Log
import com.nic.mparivahan.Conts.Contstant

class Application : Application() {

    //FOR UAT
    external fun clientId(): String
    external fun channelId(): String
    external fun appName(): String
    external fun packageName(): String
    external fun password(): String
    external fun channelLicenseKey(): String

    //FOR PROD
    /*external fun clientIdProd(): String
    external fun channelIdProd(): String
    external fun appNameProd(): String
    external fun packageNameProd(): String
    external fun passwordProd(): String
    external fun channelLicenseKeyProd(): String*/

    init {
        try {
            System.loadLibrary("appprotectt")
        } catch (e: Exception) {
            Log.d("Ex", e.localizedMessage)
        }
    }

    override fun onCreate() {
        super.onCreate()
        //    Log.i("TrustID", "${AppProtecttInteractor.getTrust(this)}")
        AppProtecttInteractor.registerCallbackActivities(this)
        val clientInfo = ClientInfo()
        /*AppProtecttInteractor.Companion.triggerCheck = true*/
        //FOR UAT
        clientInfo.clientId = clientId().toInt()// client id
        clientInfo.channelId = channelId().toInt()// channel id
        clientInfo.appName = appName() // app name
        clientInfo.packageName = packageName() // package name
        clientInfo.password = password() // password id
        clientInfo.channelLicenseKey = channelLicenseKey() // license key

        //FOR PROD
        /*clientInfo.clientId =  clientIdProd().toInt()// client id
        clientInfo.channelId =  channelIdProd().toInt()// channel id
        clientInfo.appName = appNameProd() // app name
        clientInfo.packageName = packageNameProd() // package name
        clientInfo.password = passwordProd() // password id
        clientInfo.channelLicenseKey = channelLicenseKeyProd() // license key*/

        clientInfo.mainAppVersionCode = BuildConfig.VERSION_CODE.toString()
        clientInfo.appVersionName = BuildConfig.VERSION_NAME
        AppProtecttInteractor.setClientInfo(clientInfo)

        var dilogType: Int
        if (Contstant.selfTest) {
            dilogType = 2
        } else {
            dilogType = 1
        }

/*        AppProtecttInteractor(this).initAppProtectt(
            "LauncherActivity",
            R.layout.alert_layout_logo,
            R.mipmap.ic_launcher, 0,
            BuildConfig.BUILD_TYPE,
            2,
            "nonprod",
            //ai.protectt.app.security.BuildConfig.BUILD_TIME
            BuildConfig.BUILD_TIME
        )*/


        val mId = Settings.Secure.getString(this.contentResolver, Settings.Secure.ANDROID_ID)
        AppProtecttInteractor.Companion.updateCustRefIdAPI(mId)
    }
}