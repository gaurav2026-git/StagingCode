package com.nic.mparivahan.Security

import android.util.Log
import okhttp3.Interceptor
import okhttp3.Response
import java.lang.Exception

class ErrorInterceptor: Interceptor
{
    override fun intercept(chain: Interceptor.Chain): Response
    {
        val response = chain.proceed(chain.request())
        if (response.code == 500)
        {

        }
        return  response

    }


}