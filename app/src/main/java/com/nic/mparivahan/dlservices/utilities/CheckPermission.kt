package com.nic.mparivahan.dlservices.utilities

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

/**
 * @author Avanish Singh  on 05/7/18.
 */
object CheckPermission {
    const val RC_LOCATION_PERMISSION = 111
    const val RC_CAMERA_PERMISSION = 222
    const val RC_VIDEO_CAMERA_PERMISSION = 333
    const val RC_CONTACT_PERMISSION = 444
    const val RC_SMS_PERMISSION = 555
    const val RC_STORAGE_PERMISSION = 666
    const val RC_PHONE_CALL_PERMISSION = 777
    const val RC_READ_PHONE_STATE_PERMISSION = 888

    /**
     * check is marshmallow or greater version
     * @return {true} if marshmallow or greater version else {false}
     */
    fun checkIsMarshMallowVersion(): Boolean {
        val sdkVersion = Build.VERSION.SDK_INT
        return sdkVersion >= Build.VERSION_CODES.M
    }

    /**
     * check Storage permission
     * @param context current application context
     * @return {true} if Storage permission granted else {false}
     */
    fun checkStoragePermission(context: Context?): Boolean {
        val result =
            ContextCompat.checkSelfPermission(context!!, Manifest.permission.WRITE_EXTERNAL_STORAGE)
        return result == PackageManager.PERMISSION_GRANTED
    }

    /**
     * request Storage permission
     * @param activity current application context
     * @param RC_STORAGE_PERMISSION request code for Storage permission
     */
    fun requestStoragePermission(activity: Activity?, RC_STORAGE_PERMISSION: Int) {
        if (ActivityCompat.shouldShowRequestPermissionRationale(
                activity!!,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            )
        ) {
            ActivityCompat.requestPermissions(
                activity,
                arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE),
                RC_STORAGE_PERMISSION
            )
        } else {
            ActivityCompat.requestPermissions(
                activity,
                arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE),
                RC_STORAGE_PERMISSION
            )
        }
    }

    /**
     * check location permission
     * @param context current application context
     * @return {true} if location permission granted else {false}
     */
    fun checkLocationPermission(context: Context?): Boolean {
        val result =
            ContextCompat.checkSelfPermission(context!!, Manifest.permission.ACCESS_COARSE_LOCATION)
        val result1 =
            ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION)
        return result == PackageManager.PERMISSION_GRANTED && result1 == PackageManager.PERMISSION_GRANTED
    }

    /**
     * request location permission
     * @param activity current application context
     * @param RC_LOCATION_PERMISSION request code for location permission
     */
    fun requestLocationPermission(activity: Activity?, RC_LOCATION_PERMISSION: Int) {
        if (ActivityCompat.shouldShowRequestPermissionRationale(
                activity!!,
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
            || ActivityCompat.shouldShowRequestPermissionRationale(
                activity,
                Manifest.permission.ACCESS_FINE_LOCATION
            )
        ) {
            ActivityCompat.requestPermissions(
                activity, arrayOf(
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                    Manifest.permission.ACCESS_FINE_LOCATION
                ), RC_LOCATION_PERMISSION
            )
        } else {
            ActivityCompat.requestPermissions(
                activity, arrayOf(
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                    Manifest.permission.ACCESS_FINE_LOCATION
                ), RC_LOCATION_PERMISSION
            )
        }
    }

    /**
     * check camera permission
     * @param context current application context
     * @return {true} if camera permission granted else {false}
     */
    fun checkCameraPermission(context: Context?): Boolean {
        val result =
            ContextCompat.checkSelfPermission(context!!, Manifest.permission.WRITE_EXTERNAL_STORAGE)
        val result1 = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
        return result == PackageManager.PERMISSION_GRANTED && result1 == PackageManager.PERMISSION_GRANTED
    }
    fun checkCameraPerm(context: Context?): Boolean {
        val result1 = ContextCompat.checkSelfPermission(context!!, Manifest.permission.CAMERA)
        return result1 == PackageManager.PERMISSION_GRANTED
    }


    /**
     * request camera permission
     * @param activity current application context
     * @param RC_CAMERA_PERMISSION request code for camera permission
     */
    fun requestCameraPermission(activity: Activity?, RC_CAMERA_PERMISSION: Int) {
        if (ActivityCompat.shouldShowRequestPermissionRationale(
                activity!!,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            )
            || ActivityCompat.shouldShowRequestPermissionRationale(
                activity,
                Manifest.permission.CAMERA
            )
        ) {
            ActivityCompat.requestPermissions(
                activity, arrayOf(
                    Manifest.permission.WRITE_EXTERNAL_STORAGE,
                    Manifest.permission.CAMERA
                ), RC_CAMERA_PERMISSION
            )
        } else {
            ActivityCompat.requestPermissions(
                activity, arrayOf(
                    Manifest.permission.WRITE_EXTERNAL_STORAGE,
                    Manifest.permission.CAMERA
                ), RC_CAMERA_PERMISSION
            )
        }
    }

    /**
     * check video camera permission
     * @param context current application context
     * @return {true} if video camera permission granted else {false}
     */
    fun checkVideoCameraPermission(context: Context?): Boolean {
        val result =
            ContextCompat.checkSelfPermission(context!!, Manifest.permission.WRITE_EXTERNAL_STORAGE)
        val result1 = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
        val result2 = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO)
        return result == PackageManager.PERMISSION_GRANTED && result1 == PackageManager.PERMISSION_GRANTED && result2 == PackageManager.PERMISSION_GRANTED
    }

    /**
     * request video camera permission
     * @param activity current application context
     * @param RC_VIDEO_CAMERA_PERMISSION request code for video camera permission
     */
    fun requestVideoCameraPermission(activity: Activity?, RC_VIDEO_CAMERA_PERMISSION: Int) {
        if (ActivityCompat.shouldShowRequestPermissionRationale(
                activity!!,
                Manifest.permission.RECORD_AUDIO
            )
            || ActivityCompat.shouldShowRequestPermissionRationale(
                activity,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            )
            || ActivityCompat.shouldShowRequestPermissionRationale(
                activity,
                Manifest.permission.CAMERA
            )
        ) {
            ActivityCompat.requestPermissions(
                activity, arrayOf(
                    Manifest.permission.WRITE_EXTERNAL_STORAGE,
                    Manifest.permission.CAMERA
                ), RC_VIDEO_CAMERA_PERMISSION
            )
        } else {
            ActivityCompat.requestPermissions(
                activity, arrayOf(
                    Manifest.permission.WRITE_EXTERNAL_STORAGE,
                    Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO
                ), RC_VIDEO_CAMERA_PERMISSION
            )
        }
    }

    /**
     * check contacts permission
     * @param context current application context
     * @return {true} if contact permission granted else {false}
     */
    fun checkContactsPermission(context: Context?): Boolean {
        val result = ContextCompat.checkSelfPermission(context!!, Manifest.permission.READ_CONTACTS)
        return result == PackageManager.PERMISSION_GRANTED
    }

    /**
     * request contacts permission
     * @param activity current application context
     * @param RC_CONTACT_PERMISSION request code for contacts permission
     */
    fun requestContactsPermission(activity: Activity?, RC_CONTACT_PERMISSION: Int) {
        if (ActivityCompat.shouldShowRequestPermissionRationale(
                activity!!,
                Manifest.permission.READ_CONTACTS
            )
        ) {
            ActivityCompat.requestPermissions(
                activity,
                arrayOf(Manifest.permission.READ_CONTACTS),
                RC_CONTACT_PERMISSION
            )
        } else {
            ActivityCompat.requestPermissions(
                activity,
                arrayOf(Manifest.permission.READ_CONTACTS),
                RC_CONTACT_PERMISSION
            )
        }
    }

    /**
     * check SMS permission
     * @param context current application context
     * @return {true} if sms permission granted else {false}
     */
    fun checkSMSPermission(context: Context?): Boolean {
        val result1 = ContextCompat.checkSelfPermission(context!!, Manifest.permission.READ_SMS)
        val result2 = ContextCompat.checkSelfPermission(context, Manifest.permission.RECEIVE_SMS)
        return result1 == PackageManager.PERMISSION_GRANTED && result2 == PackageManager.PERMISSION_GRANTED
    }

    /**
     * request SMS permission
     * @param activity current application context
     * @param RC_SMS_PERMISSION request code for SMS permission
     */
    fun requestSMSPermission(activity: Activity?, RC_SMS_PERMISSION: Int) {
        if (ActivityCompat.shouldShowRequestPermissionRationale(
                activity!!,
                Manifest.permission.READ_SMS
            ) ||
            ActivityCompat.shouldShowRequestPermissionRationale(
                activity,
                Manifest.permission.RECEIVE_SMS
            )
        ) {
            ActivityCompat.requestPermissions(
                activity,
                arrayOf(Manifest.permission.READ_SMS, Manifest.permission.RECEIVE_SMS),
                RC_SMS_PERMISSION
            )
        } else {
            ActivityCompat.requestPermissions(
                activity,
                arrayOf(Manifest.permission.READ_SMS, Manifest.permission.RECEIVE_SMS),
                RC_SMS_PERMISSION
            )
        }
    }

    /**
     * check PHONE call permission
     * @param context current application context
     * @return {true} if PHONE permission granted else {false}
     */
    fun checkPhoneCallPermission(context: Context?): Boolean {
        val result = ContextCompat.checkSelfPermission(context!!, Manifest.permission.CALL_PHONE)
        return result == PackageManager.PERMISSION_GRANTED
    }

    /**
     * request PHONE permission
     * @param activity current application context
     * @param RC_PHONE_CALL_PERMISSION request code for PHONE permission
     */
    fun requestPhoneCallPermission(activity: Activity?, RC_PHONE_CALL_PERMISSION: Int) {
        if (ActivityCompat.shouldShowRequestPermissionRationale(
                activity!!,
                Manifest.permission.CALL_PHONE
            )
        ) {
            ActivityCompat.requestPermissions(
                activity,
                arrayOf(Manifest.permission.CALL_PHONE),
                RC_PHONE_CALL_PERMISSION
            )
        } else {
            ActivityCompat.requestPermissions(
                activity,
                arrayOf(Manifest.permission.CALL_PHONE),
                RC_PHONE_CALL_PERMISSION
            )
        }
    }

    /**
     * check PHONE call permission
     * @param context current application context
     * @return {true} if PHONE permission granted else {false}
     */
    fun checkReadPhoneStatePermission(context: Context?): Boolean {
        val result =
            ContextCompat.checkSelfPermission(context!!, Manifest.permission.READ_PHONE_STATE)
        return result == PackageManager.PERMISSION_GRANTED
    }

    /**
     * request PHONE permission
     * @param activity current application context
     * @param RC_PHONE_CALL_PERMISSION request code for PHONE permission
     */
    fun requestReadPhoneStatePermission(activity: Activity?, RC_PHONE_CALL_PERMISSION: Int) {
        if (ActivityCompat.shouldShowRequestPermissionRationale(
                activity!!,
                Manifest.permission.READ_PHONE_STATE
            )
        ) {
            ActivityCompat.requestPermissions(
                activity,
                arrayOf(Manifest.permission.READ_PHONE_STATE),
                RC_PHONE_CALL_PERMISSION
            )
        } else {
            ActivityCompat.requestPermissions(
                activity,
                arrayOf(Manifest.permission.READ_PHONE_STATE),
                RC_PHONE_CALL_PERMISSION
            )
        }
    }
}