package com.nic.mparivahan.Sarathithreeservices.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import java.util.concurrent.TimeUnit

class ApiInstance {

    companion object {

        var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)

        var okHttpClient = OkHttpClient.Builder()
                .connectTimeout(1, TimeUnit.MINUTES)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(15, TimeUnit.SECONDS).addInterceptor(logging)
                .build()

        var getAppInfoSarathi: GetApplStatusService? = null

/*        fun getApiInstanceSarathi(): GetApplStatusService {
            if (getAppInfoSarathi == null) {
                val retrofit= Retrofit.Builder()
                        .baseUrl(SARATHI_WEB_SERVICE_URL)
                        .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                        .build()
                getAppInfoSarathi = retrofit.create(GetApplStatusService::class.java)
            }
            return getAppInfoSarathi!!
        }*/

        var getAppInfoParivahan: GetApplStatusService? = null

/*        fun getApiInstanceMParivahan(): GetApplStatusService {
            if (getAppInfoParivahan == null) {
                val retrofit= Retrofit.Builder()
                        .baseUrl(MPARIVAHAN_WEB_SERVICE_URL)
                        .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                        .build()

                getAppInfoParivahan = retrofit.create(GetApplStatusService::class.java)
            }
            return getAppInfoParivahan!!
        }*/
    }
}