package com.nic.mparivahan

import android.content.Context
import android.util.Log
import com.nic.mparivahan.Session.UserSessionManager
import okhttp3.Interceptor
import okhttp3.Response
import java.io.EOFException

class AuthInterceptor(context: Context) : Interceptor
{
    private val sessionManager = UserSessionManager(context)
    @Throws(Exception::class)
    override fun intercept(chain: Interceptor.Chain): Response {
        val requestBuilder = chain.request().newBuilder()

        // If token has been saved, add it to the request
        sessionManager.getToken().let {
            requestBuilder.addHeader("Authorization", "Bearer $it")
            requestBuilder.addHeader("Param2", BuildConfig.VERSION_NAME)

            if(sessionManager.isloggin())
            {
                requestBuilder.addHeader("Param1", sessionManager.getCitizenToken())
            }
            else
            {
                requestBuilder.addHeader("Param1", "")
            }

       }
        return chain.proceed(requestBuilder.build())
/*
        try
        {
            return chain.proceed(requestBuilder.build())
        }
        catch (e: EOFException)
        {
            return null
        }
*/
    }
}

