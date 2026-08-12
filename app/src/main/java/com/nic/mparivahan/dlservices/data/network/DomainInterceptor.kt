package com.nic.mparivahan.dlservices.data.network

import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.Interceptor
import okhttp3.Response

class DomainInterceptor : Interceptor {

    @Throws(Exception::class)
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        return chain.proceed(
                request.newBuilder().url(
                    request.url.toString().replace("", "").toHttpUrlOrNull() ?: request.url
                )
                        .build()
        )
    }
}