package com.nic.mparivahan.Welcome

import android.util.Log
import com.nic.mparivahan.Conts.SecNapix
import com.nic.mparivahan.Security.SecurityNexGen
import okhttp3.Credentials
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response

class BasicAuthInterceptor :Interceptor
 {
     private var credentials: String? = null
     constructor(user: String?, password: String?)
     {
         try
         {
           // Log.e("UserNme",SecNapix.decryptWithAES(user).get("KEY").toString())
           //  Log.e("UserNme",SecNapix.decryptWithAES(user).toString())
             credentials = Credentials.basic(SecNapix.decryptWithAES(user).get("KEY").toString(), SecNapix.decryptWithAES(password).get("KEY").toString())
         }
         catch (e:Exception)
         {

         }

         //credentials = Credentials.basic(SecurityNexGen.decUser(user)?.get("Gap001"), SecurityNexGen.decUser(password)?.get("Gap001"))
         // credentials = Credentials.basic(SecurityNexGen.decryptWithAES("1663581356079",user), SecurityNexGen.decryptWithAES("1663581356079",password))
     }

     override fun intercept(chain: Interceptor.Chain): Response
     {
         val request: Request = chain.request()
         val authenticatedRequest: Request = request.newBuilder().header("Authorization", credentials.toString()).build()
         return chain.proceed(authenticatedRequest)
     }
 }