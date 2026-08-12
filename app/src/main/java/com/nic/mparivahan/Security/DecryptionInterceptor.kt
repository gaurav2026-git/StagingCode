package com.nic.mparivahan.Security

import android.content.Context
import android.text.TextUtils
import android.util.Base64.decode
import android.util.Log
import com.google.gson.Gson
import okhttp3.Interceptor
import okhttp3.MediaType
import okhttp3.Response
import okhttp3.ResponseBody
import okio.BufferedSource
import org.bouncycastle.util.encoders.UTF8
import java.util.*


class DecryptionInterceptor(context: Context): Interceptor
{
    override fun intercept(chain: Interceptor.Chain): Response
    {
        var decryptedString: String? = null
        var gson:Gson = Gson()
        val response = chain.proceed(chain.request())
     //   Log.e("Result",response.body().toString())

        if (response.isSuccessful)
        {
            val newResponse = response.newBuilder()
            var contentType = response.header("Content-Type","application/json")
          // Log.e("Result", response.body()?.string())





//            try
//                {
//                    var json:JSONObject = JSONObject(responseString)
                //   decryptedString = SecurityNexGen.decryptWithAES(currentTime, String(Base64.decode(json.getString("data"))))
//                }
//                catch (e: Exception)
//                {
//                    e.printStackTrace()
//                }
         //   newResponse.body(ResponseBody.create(MediaType.parse(contentType), decryptedString))
            return newResponse.build()
        }
        return response;
    }
}