package com.nic.mparivahan.Dashboard.EnabledServices

import android.app.Activity
import android.content.Context
import android.util.Log
import androidx.core.app.ActivityCompat
import com.nic.mparivahan.Account.Utility.EmulatorDetector
import com.nic.mparivahan.Conts.RootUtils

class CF300(context: Context)
{
    init
    {
        if(RootUtils.isRootedDevice(context)|| EmulatorDetector.checkfire(context)|| EmulatorDetector.isRunningOnEmulator(context))
        {
            ActivityCompat.finishAffinity(context as Activity)
        }
        else
        {
            Log.e("isRootedDevice---", RootUtils.isRootedDevice(context).toString())
            Log.e("checkfire=-----", EmulatorDetector.checkfire(context).toString())
            Log.e("isRunningOnEmulator=----", EmulatorDetector.isRunningOnEmulator(context).toString())

        }
    }

}