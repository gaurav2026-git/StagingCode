package com.nic.mparivahan.Security

import android.content.Context
import android.util.Log
import com.google.gson.Gson
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Welcome.Model.DataParam
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okio.Buffer


class EncryptionInterceptor(context: Context): Interceptor
{
    @Throws(Exception::class)
    override fun intercept(chain: Interceptor.Chain): Response {
        var JsonRequest: String = ""
        var gsonRequest = Gson()
        var request: Request = chain.request()
        val rawBody: RequestBody? = request.body
        var htemp = request.header(APIController.getInstance().h)
        val buffer = Buffer()
        rawBody?.writeTo(buffer)
        val strOldBody: String = buffer.readUtf8()
        var encryptedBody = ""
        val mediaType: MediaType? = "application/json; charset=utf-8".toMediaTypeOrNull()
        encryptedBody = SecurityNexGen.encrypt(strOldBody.toString(), htemp.toString()).toString()
        var data: DataParam = DataParam(encryptedBody)
        JsonRequest = gsonRequest.toJson(data)
    // Log.e("Enc--",strOldBody.toString())
        val body = RequestBody.create(mediaType, JsonRequest)
        request = request.newBuilder()
                .header("Content-Type", "application/json")
                .header("Content-Length", body.contentLength().toString())
                .method(request.method, body).build()

        return chain.proceed(request)
    }
}



//        catch (e: Exception)
//            {
//                e.printStackTrace()
//
//              //  request = request.newBuilder().build()
////                        .header("Content-Type", "application/json")
////                        .header("Content-Length", body.contentLength().toString())
////                        .method(request.method(), body).build()
//
//                return chain.proceed(request)
//
//
//
//            }










