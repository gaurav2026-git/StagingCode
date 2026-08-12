package com.nic.mparivahan.Session

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.util.Log
import android.widget.TextView
import com.nic.mparivahan.Conts.SecNapix
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Welcome.Model.NapixTokenModel
import com.nic.mparivahan.Welcome.NapixService
import com.nic.mparivahan.Welcome.SplashScreen
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class NapixSessionExpHandler
{
    companion object
    {

        fun validate(context: Context)
        {
            val d = Dialog(context)
            d.setContentView(R.layout.msg_dialog)
            d.setCanceledOnTouchOutside(false)
            d.setCancelable(false)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

            val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
            val ok_button = d.findViewById(R.id.pop_up_close) as TextView
            txt_dialog.text = "Session expired Please login again"

            ok_button.setOnClickListener {
                d.dismiss()
                var intent =  Intent(context, SplashScreen::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                context.startActivity(intent);


            }
            d.show()
        }



        fun getNapixToken(context: Context)
        {
                Log.e("grant_type",SecNapix.decryptWithAES(NapixCons.getNapixUser()).get("KEY").toString())
                Log.e("scope",SecNapix.decryptWithAES(NapixCons.getNapixPass()).get("KEY").toString())

            val napix = NapixService.getInstance()
            val response = napix.getToken("client_credentials","napix",
                SecNapix.decryptWithAES(NapixCons.getNapixUser()).get("KEY").toString(),
                SecNapix.decryptWithAES(NapixCons.getNapixPass()).get("KEY").toString())


            response.enqueue(object : Callback<NapixTokenModel>
            {
                override fun onResponse(call: Call<NapixTokenModel>, response: Response<NapixTokenModel>)
                {
                    try
                    {
                        var userSessionManager =  UserSessionManager(context)
                        userSessionManager.saveToken(response?.body()!!.access_token)
                    }
                    catch (e:Exception)
                    {

                    }
                }

                override fun onFailure(call: Call<NapixTokenModel>, t: Throwable)
                {
                }
            })
        }






    }
}