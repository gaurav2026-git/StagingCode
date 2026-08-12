package com.nic.mparivahan.Conts

import android.content.Context
import android.util.Log
import com.scottyab.rootbeer.RootBeer


class RootUtils
{
    companion object
    {
        fun isRootedDevice(context: Context): Boolean
        {
            val rootBeer = RootBeer(context)
            val isRooted = rootBeer.isRooted
            val hasSuBinary = rootBeer.detectRootManagementApps()
            val hasRootManagementApps = rootBeer.checkForSuBinary()
            val hasDangerousApps = rootBeer.detectPotentiallyDangerousApps()
            val hasNativeLibrary: Boolean = rootBeer.checkForNativeLibraryReadAccess()
            val hasRootNativeBinary = rootBeer.detectRootCloakingApps()
            val hasDangerousProps = rootBeer.checkForDangerousProps()
            val hasRWPaths = rootBeer.checkForRWPaths()
            val hasBusyBoxBinary = rootBeer.checkForBusyBoxBinary()
            Log.e("isRooted",isRooted.toString())
            Log.e("hasSuBinary",hasSuBinary.toString())
            Log.e("hasRootManagementApps",hasRootManagementApps.toString())
            Log.e("hasDangerousApps",hasDangerousApps.toString())
           // Log.e("hasNativeLibrary",hasNativeLibrary.toString())
            Log.e("hasRootNativeBinary",hasRootNativeBinary.toString())
            Log.e("hasDangerousProps",hasDangerousProps.toString())
            Log.e("hasRWPaths",hasRWPaths.toString())
            Log.e("hasBusyBoxBinary",hasBusyBoxBinary.toString())

            if (isRooted || hasSuBinary || hasRootManagementApps || hasDangerousApps ||
                  hasRootNativeBinary || hasDangerousProps || hasRWPaths ||
                hasBusyBoxBinary)
            {

                return true
            }


            /*
            var rootedDevice = false
            val buildTags = Build.TAGS
            if (buildTags != null && buildTags.contains("test-keys"))
            {
              //  Log.e("Root Detected", "1")
                rootedDevice = true
            }
            try
            {
                val file = File("/system/app/Superuser.apk")
                if (file.exists()) {
              //      Log.e("Root Detected", "2")
                    rootedDevice = true
                }
            }
            catch (e1: Throwable)
            {

            }
            //check if SU command is executable or not
            try {
                Runtime.getRuntime().exec("su")
              //  Log.e("Root Detected", "3")
                rootedDevice = true
            } catch (localIOException: IOException) {
            }
            //check weather busy box application is installed
            val packageName = "stericson.busybox" //Package for busy box app
            val pm: PackageManager = context.getPackageManager()
            try {
               // Log.e("Root Detected", "4")
                pm.getPackageInfo(packageName, PackageManager.GET_ACTIVITIES)
                rootedDevice = true
            } catch (e: PackageManager.NameNotFoundException) {
            }
*/
            return false
        }

    }

}