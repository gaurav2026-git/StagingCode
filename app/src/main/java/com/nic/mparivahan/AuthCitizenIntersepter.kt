package com.nic.mparivahan

import android.content.Context
import android.util.Log
import com.nic.mparivahan.Session.UserSessionManager
import okhttp3.Interceptor
import okhttp3.Response
import java.io.EOFException

class AuthCitizenIntersepter(context: Context) : Interceptor
{
    private val sessionManager = UserSessionManager(context)

    @Throws(Exception::class)
    override fun intercept(chain: Interceptor.Chain): Response {
        val requestBuilder = chain.request().newBuilder()

        // If token has been saved, add it to the request
            requestBuilder.addHeader("Authorization", "Bearer ${sessionManager.getTokenChallan()}")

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
