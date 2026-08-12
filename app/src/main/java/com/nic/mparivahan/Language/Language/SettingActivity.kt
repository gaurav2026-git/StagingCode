package com.nic.mparivahan.Language

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.Window
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Account.View.DeleteAccount
import com.nic.mparivahan.Conts.LanguageChange.Companion.settingView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.SettingActivityBinding

class SettingActivity : AppCompatActivity()
{

    private lateinit var binding: SettingActivityBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.setting_activity)
        binding = SettingActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        settingView(this@SettingActivity, binding)
        initUI()
    }

    private fun initUI()
    {
        val session_manger = UserSessionManager(this)
        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.changeLangRl.setOnClickListener {
            // startActivity(Intent(this, ChooseLanguagScreen::class.java))
            pop_up_msg(this)
        }

        binding.changeMpinRl.setOnClickListener {
            if(session_manger.getMpin().equals("null", true))
            {
                ValidationDilogempin(this, "You haven't set the MPIN yet, Please set MPIN.")
            }
            else
            {
                startActivity(Intent(this, ChangeMpinActivity::class.java))
            }
        }
		
		binding.deleteAccRl.setOnClickListener {
            startActivity(Intent(this, DeleteAccount::class.java))
        }
    }

    fun ValidationDilogempin(context: Context, title: String)
    {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.mvvm_number_dialog)
        val body = dialog.findViewById(R.id.txt_dialog) as TextView
        body.text = title
        val yesBtn = dialog.findViewById(R.id.ok) as TextView
        yesBtn.setOnClickListener {
            dialog.dismiss()
        }
        dialog.show()
    }

    fun pop_up_msg(context: Context?)
    {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = "Available Soon\n" +
                "(Under Development)"

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }

}