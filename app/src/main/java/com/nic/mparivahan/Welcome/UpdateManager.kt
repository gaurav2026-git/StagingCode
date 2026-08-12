package com.nic.mparivahan.Version

import android.R
import android.app.Activity
import android.content.IntentSender
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleObserver
import androidx.lifecycle.OnLifecycleEvent
import com.google.android.material.snackbar.Snackbar
import com.google.android.play.core.appupdate.AppUpdateInfo
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.install.InstallStateUpdatedListener
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.InstallStatus
import com.google.android.play.core.install.model.UpdateAvailability
//import com.google.android.play.core.tasks.Task
import com.google.android.gms.tasks.*
import com.nic.mparivahan.Session.UserSessionManager
import java.lang.ref.WeakReference

class UpdateManager private constructor(activity: AppCompatActivity) : LifecycleObserver {
    private val mActivityWeakReference: WeakReference<AppCompatActivity>

    // Default mode is FLEXIBLE
    private var mode = AppUpdateType.FLEXIBLE

    // Creates instance of the manager.
    private val appUpdateManager: AppUpdateManager?

    // Returns an intent object that you use to check for an update.
    private val appUpdateInfoTask: Task<AppUpdateInfo>
    private var flexibleUpdateDownloadListener: FlexibleUpdateDownloadListener? = null

    val REQUEST_CODE = 781
    fun mode(mode: Int): UpdateManager {
        val strMode = if (mode == AppUpdateType.FLEXIBLE) "FLEXIBLE" else "IMMEDIATE"
        Log.d(TAG, "Set update mode to : $strMode")
        this.mode = mode
        return this
    }

    fun start() {
        if (mode == AppUpdateType.FLEXIBLE) {
            setUpListener()
        }
        checkUpdate()
    }

    private fun checkUpdate() {
        // Checks that the platform will allow the specified type of update.
        Log.d(TAG, "Checking for updates")
        appUpdateInfoTask.addOnSuccessListener { appUpdateInfo ->
            if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
                && appUpdateInfo.isUpdateTypeAllowed(mode)
            ) {
                // Request the update.
                Log.d(TAG, "Update available")
                startUpdate(appUpdateInfo)
            } else {
                Log.d(TAG, "No Update available")
            }
        }
    }

    private fun startUpdate(appUpdateInfo: AppUpdateInfo) {
        try {
            Log.d(TAG, "Starting update")
            appUpdateManager!!.startUpdateFlowForResult(
                appUpdateInfo,
                mode,
                activity!!,
                REQUEST_CODE
            )
        } catch (e: IntentSender.SendIntentException) {
            Log.d(TAG, "" + e.message)
        }
    }

    private val listener: InstallStateUpdatedListener? =
        InstallStateUpdatedListener { installState ->
            if (installState.installStatus() == InstallStatus.DOWNLOADING) {
                val bytesDownloaded = installState.bytesDownloaded()
                val totalBytesToDownload = installState.totalBytesToDownload()
                if (flexibleUpdateDownloadListener != null) {
                    flexibleUpdateDownloadListener!!.onDownloadProgress(
                        bytesDownloaded,
                        totalBytesToDownload
                    )
                }
            }
            if (installState.installStatus() == InstallStatus.DOWNLOADED) {
                // After the update is downloaded, show a notification
                // and request user confirmation to restart the app.
                Log.d(TAG, "An update has been downloaded")
                popupSnackbarForCompleteUpdate()
            }
        }

    private fun setUpListener() {
        appUpdateManager!!.registerListener(listener!!)
    }

    private fun continueUpdate() {
        if (instance!!.mode == AppUpdateType.FLEXIBLE) {
            continueUpdateForFlexible()
        } else {
            continueUpdateForImmediate()
        }
    }

    private fun continueUpdateForFlexible() {
        instance!!.appUpdateManager!!.getAppUpdateInfo()
            .addOnSuccessListener { appUpdateInfo -> // If the update is downloaded but not installed,
                // notify the user to complete the update.
                if (appUpdateInfo.installStatus() == InstallStatus.DOWNLOADED) {
                    Log.d(TAG, "An update has been downloaded")
                    instance!!.popupSnackbarForCompleteUpdate()
                }
            }
    }

    private fun continueUpdateForImmediate() {
        instance!!.appUpdateManager!!.getAppUpdateInfo()
            .addOnSuccessListener { appUpdateInfo ->
                if (appUpdateInfo.updateAvailability()
                    == UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS
                ) {
                    // If an in-app update is already running, resume the update.
                    try {
                        instance!!.appUpdateManager!!.startUpdateFlowForResult(
                            appUpdateInfo,
                            instance!!.mode,
                            activity!!,
                            REQUEST_CODE
                        )
                    } catch (e: IntentSender.SendIntentException) {
                        Log.d(TAG, "" + e.message)
                    }
                }
            }
    }

    private fun popupSnackbarForCompleteUpdate() {
        val snackbar = Snackbar.make(
            activity!!.window.decorView.findViewById(R.id.content),
            "An update has just been downloaded.",
            Snackbar.LENGTH_INDEFINITE
        )
        snackbar.setAction(
            "RESTART"
        ) { appUpdateManager!!.completeUpdate() }
        snackbar.show()
    }

    fun addUpdateInfoListener(updateInfoListener: UpdateInfoListener) {
        appUpdateInfoTask.addOnSuccessListener { appUpdateInfo ->
            if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE) {
                // Request the update.
                Log.d(TAG, "Update available")
                val availableVersionCode = appUpdateInfo.availableVersionCode()
                val stalenessDays =
                    if (appUpdateInfo.clientVersionStalenessDays() != null) appUpdateInfo
                        .clientVersionStalenessDays()!! else -1
                updateInfoListener.onReceiveVersionCode(availableVersionCode)
                updateInfoListener.onReceiveStalenessDays(stalenessDays)

                var userSessionManager = UserSessionManager(activity)
                userSessionManager.saveAppVersion(appUpdateInfo.availableVersionCode().toString())
            } else {
                Log.d(TAG, "No Update available" + appUpdateInfo.availableVersionCode())
                var userSessionManager = UserSessionManager(activity)
                userSessionManager.saveAppVersion(appUpdateInfo.availableVersionCode().toString())
            }
        }
    }

    fun addFlexibleUpdateDownloadListener(flexibleUpdateDownloadListener: FlexibleUpdateDownloadListener?) {
        this.flexibleUpdateDownloadListener = flexibleUpdateDownloadListener
    }

    private val activity: Activity?
        private get() = mActivityWeakReference.get()

    private fun unregisterListener() {
        if (appUpdateManager != null && listener != null) {
            appUpdateManager.unregisterListener(listener)
            Log.d(TAG, "Unregistered the install state listener")
        }
    }

    interface UpdateInfoListener {
        fun onReceiveVersionCode(code: Int)
        fun onReceiveStalenessDays(days: Int)
    }

    interface FlexibleUpdateDownloadListener {
        fun onDownloadProgress(bytesDownloaded: Long, totalBytes: Long)
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private fun onResume() {
        continueUpdate()
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private fun onDestroy() {
        unregisterListener()
    }

    companion object {
        private const val TAG = "InAppUpdateManager"
        private var instance: UpdateManager? = null
        fun Builder(activity: AppCompatActivity): UpdateManager? {
            if (instance == null) {
                instance = UpdateManager(activity)
            }
            Log.d(TAG, "Instance created")
            return instance
        }
    }

    init {
        mActivityWeakReference = WeakReference(activity)
        appUpdateManager = AppUpdateManagerFactory.create(activity)
        appUpdateInfoTask = appUpdateManager.getAppUpdateInfo()
        activity.lifecycle.addObserver(this)
    }
}