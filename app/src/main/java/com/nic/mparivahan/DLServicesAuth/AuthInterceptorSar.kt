package com.nic.mparivahan.DLServicesAuth

import android.util.Log
import com.nic.mparivahan.Conts.LanguageConstants
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptorSar() : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {

        //Log.d("Authorization Bearer Token -- ", LanguageConstants.sarathi_aadhar_token)
        val newRequest = chain.request().newBuilder()
            .addHeader("Authorization", "Bearer " + LanguageConstants.sarathi_aadhar_token)
            .build()
        return chain.proceed(newRequest)
    }
}