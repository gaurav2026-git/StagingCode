package com.nic.mparivahan.VahanServices.VahanMultiService.Confirmation

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.KeyEvent
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_MultService_confirmation_screen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.PushNotification.LocalNotification.Companion.showNotification
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.Model.DoorStepReq
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanLog.VahanDoorStep
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.MultiServiceDraft
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiService
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity.MultiServiceFeesDetailsScreen
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.databinding.MultiserviceConfirmationBinding

class VahanMultiServiceConfirmationScreen : AppCompatActivity() {
    lateinit var binding: MultiserviceConfirmationBinding
    var isFaceless: Boolean = false
    lateinit var multiService : MultiService
    var multiServiceList:ArrayList<String>? = ArrayList()
    var multiServiceobj : MultiServiceDraft? = null

    override fun onBackPressed()
    {
        exitAppPopUp(this, languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN)
        {
            if (keyCode == KeyEvent.KEYCODE_BACK)
            {
                VUtility.exitAppPopUp(this,languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }

    lateinit var aadhar_name: String
    override fun onResume() {
        super.onResume()
        try
        {
          //  SaveVahanLogService(this, rcdetails, isFaceless,application,purpose_code,rc_number.substring(0,4))
        }
        catch (e:Exception)
        {
            e.printStackTrace()
        }

    }
    lateinit var aadhar_address: String
    lateinit var rcdetails: NrvDetails
    lateinit var languageKeySession: LanguageKeySession
    var authType = "M"

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.multiservice_confirmation)
        binding = MultiserviceConfirmationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_MultService_confirmation_screen(this,binding)
        languageKeySession = LanguageKeySession(this)
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS,false)
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        multiServiceobj = intent.getSerializableExtra(VContant.MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraft
        multiServiceList = intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?

        if(isFaceless)
        {
            authType ="A"
        }

        try
        {
            val session = UserSessionManager(this)
            val doorStep = DoorStepReq(multiServiceobj!!.applNo,authType,rcdetails.rc_off_cd!!.toInt(),
                Contstant.getCurrenTime(),VContant.convertStringListToInteger(multiServiceList),rcdetails.rc_regn_no.toString(),rcdetails.state_cd.toString(),"DF",session.getID().toInt())
            VahanDoorStep.doorStep(this,doorStep)
        }
        catch (e:Exception)
        {
            e.printStackTrace()
        }


        if(multiServiceList?.contains(VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE)==true)
        {
            binding.topHolder.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.toBuyerHeader,
                "Transfer of Ownership" + "(Buyer)")
        }
        else
        {
            binding.topHolder.vahanServiceLable.text = getMutliSeviceNameString(multiServiceList)
        }

        binding.confirmTxt.text = "Application for " +getMutliSeviceNameString(multiServiceList)+ " saved successfully in draft with application no."+multiServiceobj!!.applNo
        showNotification(binding.topHolder.vahanServiceLable.text.toString(),binding.confirmTxt.text.toString(),this)


        binding.topHolder.mvvmBack.setOnClickListener {
            exitAppPopUp(this, "Are you sure you want to leave?")
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.okButton.setOnClickListener {
            try {
                val intent_redirect = Intent(this, MultiServiceFeesDetailsScreen::class.java)
                intent_redirect.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, multiServiceList)
                intent_redirect.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiServiceobj)
                intent_redirect.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent_redirect.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent_redirect.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                intent_redirect.putExtra("RcDetails", rcdetails)
                startActivity(intent_redirect)
                finish()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    fun exitAppPopUp(context: Context, message: String?)
    {
        val d = Dialog(context)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    fun getMutliSeviceNameString(multiServiceList:ArrayList<String>?):String
    {
        val array = ArrayList<String>()
        if(multiServiceList!!.size>0)
        {
            for(item in multiServiceList.indices)
            {
                val purCode = multiServiceList[item]
                array.add(VContant.getServiceName(this,purCode))
            }
        }
        val servicenames =   array.joinToString(", ")
        return servicenames
    }


}