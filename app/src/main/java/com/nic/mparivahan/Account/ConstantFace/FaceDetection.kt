package com.nic.mparivahan.Account.ConstantFace

import android.content.Context
import android.os.Build
import android.view.View
import android.widget.Toast
import androidx.biometric.BiometricManager
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.MvvmSignInBinding


class FaceDetection
{
    companion object
    {

        const val RC_BIOMETRICS_ENROLL = 10
        const val RC_DEVICE_CREDENTIAL_ENROLL = 18

        fun checkDeviceCanAuthenticateWithBiometrics(context: Context,binding: MvvmSignInBinding)
        {
            val biometricManager = BiometricManager.from(context)
            when (biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_WEAK or BiometricManager.Authenticators.DEVICE_CREDENTIAL))
            {
                BiometricManager.BIOMETRIC_SUCCESS ->
                {
                    var sessionManager = UserSessionManager(context)
                    if(sessionManager.isloggin() && sessionManager.getMpin()!=null)
                    {
                        binding.loginWithFaceLinear.visibility = View.VISIBLE
                    }
                    else
                    {
                        binding.loginWithFaceLinear.visibility = View.GONE
                    }
                }
                BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE ->
                {
                    binding.loginWithFaceLinear.visibility = View.GONE
                }
                BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE -> {

                    binding.loginWithFaceLinear.visibility = View.GONE
                }
                BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED -> {
                    // checkAPILevelAndProceed()
                    binding.loginWithFaceLinear.visibility = View.GONE
                }
                BiometricManager.BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED -> {

                    binding.loginWithFaceLinear.visibility = View.GONE

                }
                BiometricManager.BIOMETRIC_ERROR_UNSUPPORTED -> {

                    binding.loginWithFaceLinear.visibility = View.GONE
                }
                BiometricManager.BIOMETRIC_STATUS_UNKNOWN -> {
                    binding.loginWithFaceLinear.visibility = View.GONE
                }

            }
        }
    }


}