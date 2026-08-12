package com.nic.mparivahan.VahanServices.VahanView

import android.annotation.SuppressLint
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
import android.view.KeyEvent
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.FileProvider
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_face_less_confirmation
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanApplication
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.databinding.VahanConfirmationFacelessBinding
import com.nic.mparivahan.dlservices.utilities.checkStoragePermission
import java.io.File
import java.io.FileOutputStream

class VahanFaceLessConfirmation : AppCompatActivity() {
    lateinit var binding: VahanConfirmationFacelessBinding
    lateinit var application: String
    lateinit var Rc: String
    lateinit var state_code: String
    lateinit var rc_number: String
    lateinit var purpose_code: String
    lateinit var off_code: String
    var isFaceless: Boolean = false
    lateinit var languageKeySession: LanguageKeySession


    override fun onBackPressed() {
        //super.onBackPressed()
        exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )

    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            if (keyCode == KeyEvent.KEYCODE_BACK) {
                exitAppPopUp(
                    this,
                    languageKeySession.getPrefsData(
                        LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                        this.getString(R.string.are_you_sure_you_want_to_leave)
                    )
                )

                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }


    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vahan_confirmation_faceless)
        binding = VahanConfirmationFacelessBinding.inflate(layoutInflater)
        setContentView(binding.root)

        vahan_face_less_confirmation(this, binding)
        languageKeySession = LanguageKeySession(this)

        state_code = intent.getStringExtra("state_code").toString()
        rc_number = intent.getStringExtra("rc_number").toString()
        application = intent.getStringExtra(VContant.APP_NO).toString()
        purpose_code = intent.getStringExtra("purpose_code").toString()
        val service_name = VContant.service_name(this, purpose_code)
        binding.topHolder.vahanServiceLable.text = service_name


        binding.confirmTxt.text =
            "Your application has been successfully submitted  $service_name with application no. $application for further process. "
        binding.applStatusLink.setOnClickListener {
            val intent = Intent(this, VahanApplication::class.java)
            startActivity(intent)
            finish()

        }

        binding.topHolder.mvvmBack.setOnClickListener {

            exitAppPopUp(
                this,
                languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )

        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.okButton.setOnClickListener {
            val intent = Intent(this, DashBoard::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }


        binding.saveAsImage.setOnClickListener {

            if (checkStoragePermission(this)) {
                loadBitmapFromView(binding.containerCl)
            }

        }

    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    fun exitAppPopUp(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)
        val tv_title: TextView = d.findViewById(R.id.tv_title)

        val langSession = LanguageKeySession(context)
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))
        cancle.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_BTN_CANCEL,
            context.getString(R.string.cancel)
        )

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
            if (!pdfFile.exists()) {
                pdfFile.mkdirs()
            }

            val newFileValue = File(path + "screenshot" + application + ".png")

            val fileOutputStream = FileOutputStream(newFileValue)
            bitmap.compress(Bitmap.CompressFormat.PNG, 70, fileOutputStream)
            fileOutputStream.flush()
            fileOutputStream.close()

            shareScreenShot(newFileValue)
        } catch (e: Throwable) {
            e.printStackTrace()
        }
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
            Toast.makeText(this, "No Application available to view pdf", Toast.LENGTH_LONG)
                .show()
        }
    }


}