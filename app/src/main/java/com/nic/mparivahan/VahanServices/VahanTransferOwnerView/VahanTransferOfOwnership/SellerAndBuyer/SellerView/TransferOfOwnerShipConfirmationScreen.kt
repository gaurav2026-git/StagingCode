package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerView

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.view.KeyEvent
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.FileProvider
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_common_confirmation_screen_multiTO
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dashboard.ui.VehicleServiceHomeNew
import com.nic.mparivahan.PushNotification.LocalNotification
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.TranferOfOwnerShipConfirmationSellerBinding
import com.nic.mparivahan.dlservices.utilities.CheckPermission
import java.io.File
import java.io.FileOutputStream


class TransferOfOwnerShipConfirmationScreen : AppCompatActivity() {
    lateinit var binding: TranferOfOwnerShipConfirmationSellerBinding
     var application: String = " "


    var isFaceless: Boolean = false
    override fun onBackPressed()
    {
        //super.onBackPressed()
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

    lateinit var rcdetails: NrvDetails
    lateinit var languageKeySession: LanguageKeySession
    lateinit var rc_number:String
    var multiServiceList: java.util.ArrayList<String>? = java.util.ArrayList<String>()

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tranfer_of_owner_ship_confirmation_seller)
        binding = TranferOfOwnerShipConfirmationSellerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_common_confirmation_screen_multiTO(this,binding)

        languageKeySession = LanguageKeySession(this)
        application = intent.getSerializableExtra(VContant.APP_NO) as String
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        multiServiceList = intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?

        rc_number = rcdetails.rc_regn_no.toString()
        binding.topHolder.vahanServiceLable.text =   languageKeySession.getPrefsData(
            LanguageConstants.toSellerHeader,
            "Transfer of Ownership" + "(Seller)"
        ).toString()
        binding.confirmTxt.text = "Application for "+getMutliSeviceNameString(multiServiceList)+ "has been initiated with application No.\n" +application+" \n\n An SMS has been sent on buyer's mobile number entered by you. \n\n Please ask the buyer to process further on NextGen mParivahan app using the option 'Transfer of Ownership (Buyer)' with\n\n" +
                "partially completed application No."
        showNotification(binding.topHolder.vahanServiceLable.text.toString(),binding.confirmTxt.text.toString(),this)
        binding.topHolder.multiServiceLabel.visibility = View.VISIBLE
        binding.topHolder.multiServiceLabel.text = rc_number
        val strUnderLine =  SpannableString(rc_number)
        strUnderLine.setSpan(UnderlineSpan(),0,strUnderLine.length,0)
        binding.topHolder.multiServiceLabel.text = strUnderLine
        binding.topHolder.multiServiceLabel.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
        }


        binding.topHolder.mvvmBack.setOnClickListener {
            exitAppPopUp(this, "Are you sure you want to leave?")
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.okButton.setOnClickListener {
            if (checkStoragePermission(this)) {
                loadBitmapFromView(binding.containerCl)
            }
        }

        binding.home.setOnClickListener {
            exitAppPopUp(this, "Are you sure you want to leave?")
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

            val viewmore = Intent(this, VehicleServiceHomeNew::class.java)
            viewmore.putExtra("state_code",rcdetails.state_cd)
            startActivity(viewmore)
            finish()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    fun exitAppPopUpMesage(context: Context, message: String?)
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

            val viewmore = Intent(this, VehicleServiceHomeNew::class.java)
            viewmore.putExtra("state_code",rcdetails.state_cd)
            startActivity(viewmore)
            finish()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }



    private fun loadBitmapFromView(containerView: ConstraintLayout) {
        try {
            val bitmap = Bitmap.createBitmap(
                containerView.width,
                containerView.height, Bitmap.Config.ARGB_8888
            )

            val canvas = Canvas(bitmap)
            containerView.draw(canvas)

            val path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                    .toString() + "/" + "/"
            } else {
                Environment.getExternalStorageDirectory()
                    .toString() + "/" + "/"
            }

            val pdfFile = File(path)
            if (!pdfFile.exists())
            {
                pdfFile.mkdirs()
            }
            val newFileValue = File(path + "screenshot" + application + ".png")
            val fileOutputStream = FileOutputStream(newFileValue)
            bitmap.compress(Bitmap.CompressFormat.PNG, 70, fileOutputStream)
            fileOutputStream.flush()
            fileOutputStream.close()
            shareScreenShot(newFileValue)
        }
        catch (e: Throwable)
        {
            e.printStackTrace()
        }
    }
    fun checkStoragePermission(activity: Activity): Boolean {
        val sdkVersion = Build.VERSION.SDK_INT
        if(sdkVersion > Build.VERSION_CODES.R)
        {
            return true
        }
        else if (CheckPermission.checkIsMarshMallowVersion() && !CheckPermission.checkStoragePermission(activity))
        {
            CheckPermission.requestStoragePermission(activity, CheckPermission.RC_STORAGE_PERMISSION)
            return false
        }
        return true
    }

    private fun shareScreenShot(file: File) {

        val path = FileProvider.getUriForFile(this, BuildConfig.APPLICATION_ID + ".provider", file)
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.setDataAndType(path, "image/*")
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            startActivity(intent)
        } catch (e: java.lang.Exception) {
            Toast.makeText(
                this,
                languageKeySession.getPrefsData(
                    LanguageConstants.POPUP_PDF_ERROR,
                    getString(R.string.pdf_error)
                ),
                Toast.LENGTH_LONG
            )
                .show()
        }
    }
    fun getMutliSeviceNameString(multiServiceList:ArrayList<String>?):String
    {
        var multiString = ""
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

    //For sending the Notification - --->
    fun showNotification(title: String?, message: String?,context: Context)
    {
        LocalNotification.showNotification(title,message,context)
    }

/*
    fun isDarkModeOn(): Boolean {
        val nightModeFlags = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        val isDarkModeOn = nightModeFlags == Configuration.UI_MODE_NIGHT_YES
        return isDarkModeOn
    }
*/

/*
    fun  changeToLightMode()
    {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
    }
*/



}