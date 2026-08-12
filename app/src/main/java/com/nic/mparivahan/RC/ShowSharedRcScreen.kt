package com.nic.mparivahan.RC

import ai.protectt.app.security.main.AppProtecttInteractor
import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.*
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.WriterException
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Account.CitizenLogin
import com.nic.mparivahan.Account.GenerateSecurity
import com.nic.mparivahan.Account.Model.SecurityViewModal
import com.nic.mparivahan.Account.NewUserIdRequest
import com.nic.mparivahan.Account.Repository.SecurityRepo
import com.nic.mparivahan.Account.SecurityFactory
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.randomString
import com.nic.mparivahan.Conts.LanguageChange.Companion.virtual_rc_screen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.NrvDetails
import com.nic.mparivahan.RC.RcInterface.RcImpoundService
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.Repository.RcImpoundRepository
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.ViewModel.RcImpoundModel
import com.nic.mparivahan.RC.ViewModel.RcImpoundViewModelFactory
import com.nic.mparivahan.RC.ViewModel.RcViewModel
import com.nic.mparivahan.RC.ViewModel.RcViewModelFactory
import com.nic.mparivahan.Security.AES
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityVirtualRcScreenBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import org.json.JSONObject
import java.util.*

class ShowSharedRcScreen : AppCompatActivity() {
    private lateinit var binding: ActivityVirtualRcScreenBinding
    lateinit var databaseHelper: DatabaseHelper
    lateinit var rcdetails: NrvDetails
    lateinit var qrImg: ImageView
    lateinit var qrBmp: Bitmap
    lateinit var mRcViewModel: RcViewModel
    lateinit var mRcService: RcService
    lateinit var pDialog: ProgressDialog

    lateinit var rcImpoundModel: RcImpoundModel
    private lateinit var rcImpoundService: RcImpoundService
    lateinit var session: LanguageKeySession
    lateinit var sessionManager: UserSessionManager
    var RecordId: String? = "0"
    var DocId: String? = "0"
    var flag: Boolean = false
    var flag_clicked: Boolean = false

    lateinit var rc_number: String

    //Protect AI change
    private lateinit var mSecurityViewModal: SecurityViewModal
    private lateinit var mGenerateSecurity: GenerateSecurity
    var apiNumber = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVirtualRcScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        virtual_rc_screen(this@ShowSharedRcScreen, binding)
        session = LanguageKeySession(this@ShowSharedRcScreen)
        databaseHelper = DatabaseHelper(this)
        mRcService = RcService.getInstance(this@ShowSharedRcScreen)
        rcImpoundService = RcImpoundService.getInstanceForImpound(this@ShowSharedRcScreen)
        qrImg = findViewById(R.id.rc_qr_img);
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        sessionManager = UserSessionManager(this)
        mRcViewModel = ViewModelProvider(
            this,
            RcViewModelFactory(RcRepository(mRcService))
        ).get(RcViewModel::class.java)
        rcImpoundModel = ViewModelProvider(
            this,
            RcImpoundViewModelFactory(RcImpoundRepository(rcImpoundService))
        ).get(RcImpoundModel::class.java)
        binding.parentLayout.visibility = View.INVISIBLE

        //Protect AI change
        mGenerateSecurity = GenerateSecurity.getInstance(this@ShowSharedRcScreen)
        mSecurityViewModal = ViewModelProvider(
            this,
            SecurityFactory(SecurityRepo(mGenerateSecurity))
        )[SecurityViewModal::class.java]

        //Protect AI change
        mSecurityViewModal.mUpdateApiResponse.observe(this) {
            try {
                if (it.statusCode == "TSSP001") {
                    Contstant.keyAfterLogin = AppProtecttInteractor.getProtecttTrust(
                        it.data.toString(),
                        applicationContext,
                        "prod"
                    )

                    when (apiNumber) {
                        1 -> {
                            var doc_id = databaseHelper.getDocIdByRc(rc_number)
                            mRcViewModel.doUpdatelRC(sessionManager.getID(), doc_id, this)
                        }

                        2 -> {
                            var doc_id = databaseHelper.getDocIdByRc(binding.rcNumberTextview.text.toString())
                            mRcViewModel.doUpdatelRC(sessionManager.getID(), doc_id, this)
                        }
                    }

                } else {
                    pop_up_msg(this@ShowSharedRcScreen, it.statusDesc)
                }
            } catch (e: Exception) {
                pop_up_msg(
                    this@ShowSharedRcScreen,
                    getString(R.string.something_please_try_after_some_time)
                )
            }

        }

        mSecurityViewModal.errorM.observe(this) {
            pDialog.dismiss()
            pop_up_msg(this@ShowSharedRcScreen, "Unable to process your request, Please try later.")
        }

        try {

            if (intent != null)
            {
                flag = intent.getBooleanExtra("ShareRecivedFlag", false)
                rc_number = intent.getStringExtra("RcNumber").toString()

                if (flag)
                {
                    RecordId = intent.getStringExtra("RecordId").toString()
                    DocId = intent.getStringExtra("DocId").toString()
                    pDialog.show()
                    mRcViewModel.doReceiveRC(RecordId!!, DocId!!,this)

                }
                else
                {
                    try
                    {
                        pDialog.show()
                        var doc_id = databaseHelper.getDocIdByRc(rc_number)
                        //Protect AI Change
                        apiNumber = 1
                        createRequest()
                        /*
                                                var doc_id = databaseHelper.getDocIdByRc(rc_number)
                                                mRcViewModel.doUpdatelRC(sessionManager.getID(), doc_id, this)
                        */

                    }
                    catch (e: Exception)
                    {

                        e.printStackTrace()
                    }
                }
            }

            binding.saveButton.setOnClickListener {

                finish()
            }


        } catch (error: Error) {

            ///Log.e("error", error.printStackTrace().toString())

        }


        //for Rc Search -- >
        mRcViewModel.UpdateRC.observe(this) {

            pDialog.dismiss()
            if (it.statusCode.equals("NP001", true))
            {
                if (it.nrvDetails != null)
                {
                    if (it != null)
                    {
                        binding.parentLayout.visibility = View.VISIBLE
                        rcdetails = it.nrvDetails
                        binding.rcNumberTextview.text = rcdetails.rc_regn_no
                        setRcData(binding, rcdetails, rcdetails.rc_regn_no.toString())


                        if(flag_clicked)
                        {
                            pop_up_msg(this, session.getPrefsData(
                                LanguageConstants.virtualrc_updated,
                                "Virtual RC successfully updated!"))

                        }
                    }
                }
            }
            else if(it.statusCode.equals("NR090",true))
            {
                binding.parentLayout.visibility = View.INVISIBLE

                pDialog.dismiss()
                Contstant.logout_msg(this, it.statusDesc, 1)

            }
            else if(it.statusCode.equals("NR091",true))
            {
                binding.parentLayout.visibility = View.INVISIBLE

                pDialog.dismiss()
                Contstant.logout_msg(this, it.statusDesc, 2)
            }
            else if(!DashUtils.is_Null(it.statusDesc))
            {
                binding.parentLayout.visibility = View.INVISIBLE
                pop_up_msg(this, it.statusDesc);


            }
            else
            {
                binding.parentLayout.visibility = View.INVISIBLE
            }


        }

        mRcViewModel.UpdateRCError.observe(this) {

            pDialog.dismiss()
            pop_up_msg(this, session.getPrefsData(LanguageConstants.lbl_try_after_some_time,
                "Unable to get the details, Please try after some times"))
        }

//        mRcViewModel.errorMessage.observe(this, Observer
//        {
//            Log.e("error", it.toString())
//            pop_up_msg(mContext, "Try after some time")
//            pDialog.cancel()
//        })

        binding.nexgenArrow.setOnClickListener {
            onBackPressed()
        }

        binding.nexgenlogo.setOnClickListener {
            openHomeActivity()
        }

        binding.refreshNexgen.setOnClickListener {
            try {

                flag_clicked  = true
                if (flag)
                {
                    pDialog.show()
                    mRcViewModel.doReceiveRC(RecordId!!, DocId!!,this)
                }
                else
                {
                    pDialog.show()
                    val docId = databaseHelper.getDocIdByRc(binding.rcNumberTextview.text.toString())
                    mRcViewModel.update_virtualRcDoc(docId, "RC",this)

                }


            } catch (e: Exception) {
                e.printStackTrace()
            }


        }

        mRcViewModel.updateVirtualDocSuccess.observe(this) {

            if (it.statusCode == "VTLD001") {
                try {
                    //Protect AI Change
                    apiNumber = 2
                    createRequest()
                    /*
                                        var doc_id = databaseHelper.getDocIdByRc(binding.rcNumberTextview.text.toString())
                                        mRcViewModel.doUpdatelRC(sessionManager.getID(), doc_id, this)
                    */
                } catch (e: Exception) {

                }

            } else if (it.statusCode.equals("VTLD090", true)) {
                pDialog.dismiss()
                Contstant.logout_msg(this, it.statusDesc, 1)

            } else if (it.statusCode.equals("VTLD091", true)) {
                pDialog.dismiss()
                Contstant.logout_msg(this, it.statusDesc, 2)
            } else {
                pDialog.dismiss()
            }
        }

        mRcViewModel.updateVirtualDocError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            pop_up_msg(this, session.getPrefsData(LanguageConstants.lbl_try_after_some_time,
                "Unable to get the details, Please try after some times"))
        }

        binding.impoundStatus.setOnClickListener {
            try {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }

                pDialog.show()
                val mId = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID)
                val UserSessionManager = UserSessionManager(this@ShowSharedRcScreen)
                val jsonObject = JSONObject()
                jsonObject.put("rc_no", rcdetails.rc_regn_no.toString().trim())
                jsonObject.put("did", mId)
                jsonObject.put("mid", UserSessionManager.getMobileNo())
                jsonObject.put("tid", UserSessionManager.getCitizenToken())
                jsonObject.put("recordId", UserSessionManager.getID().toLong())
                rcImpoundModel.getRcImpound(jsonObject)
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        rcImpoundModel.rcImpoundSuccess.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()

            }
            binding.impoundStatus.visibility = View.GONE
            binding.vehicleImpoundLl.visibility = View.GONE
            binding.seizureImpoundLl.visibility = View.GONE

            for (i in it.result.indices) {
                if (it.result[i].impound_type.equals("document", true)) {
                    binding.seizureImpoundLl.visibility = View.VISIBLE
                    val textValue = TextView(this@ShowSharedRcScreen)
                    textValue.setTextColor(ContextCompat.getColor(this, R.color.red_new))
                    textValue.textSize = 13f
                    textValue.layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                    )
                    textValue.gravity = Gravity.END
                    textValue.text = it.result[i].document
                    binding.txtSeizureImpoundValue.addView(textValue)
                }

                if (it.result[i].impound_type.equals("vehicle", true)) {
                    binding.vehicleImpoundLl.visibility = View.VISIBLE
                }
            }
        }

        rcImpoundModel.rcImpoundError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()

            }
            binding.impoundStatus.visibility = View.VISIBLE
            binding.vehicleImpoundLl.visibility = View.GONE
            binding.seizureImpoundLl.visibility = View.GONE
            pop_up_msg(this, session.getPrefsData(LanguageConstants.no_impound_rc,
                "No Vehicle or Seizure Document impound against the searched RC number."))

        }


    }


    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    @SuppressLint("SetTextI18n")
    fun setRcData(
        binding: ActivityVirtualRcScreenBinding,
        rcdetails: NrvDetails,
        rc_number: String
    ) {
        try {
            binding.ownerNameTxt.text = rcdetails.rc_owner_name
            binding.relationNameTxt.text = rcdetails.rc_f_name
            binding.chassisNoTxt.text = rcdetails.rc_chasi_no
            binding.engineNoTxt.text = rcdetails.rc_eng_no
            binding.rcMakerDesc.text = rcdetails.rc_maker_desc
            binding.registrationDtTxt.text = rcdetails.rc_regn_dt
            binding.addressTVTxt.text = rcdetails.rc_present_address

            if(!DashUtils.is_Null(rcdetails.rc_tax_upto))
            {
                binding.taxValidUpTo.text = rcdetails.rc_tax_upto
            }
            else
            {
                binding.taxValidUpTo.text = "NA"
            }
            binding.vehicleClassTxt.text = rcdetails.rc_vch_catg
            binding.vehicleDescTxt.text = rcdetails.rc_vh_class_desc
            binding.fuelTxt.text = rcdetails.rc_fuel_desc
            binding.colorTxt.text = rcdetails.rc_color
            binding.seatingCapacityTxt.text = rcdetails.rc_seat_cap
            binding.standingCapacityTxt.text = rcdetails.rc_stand_cap
            binding.insuranceUptoTxt.text = rcdetails.rc_insurance_upto
            binding.fitnessupto.text = rcdetails.rc_fit_upto

            if(!DashUtils.is_Null(rcdetails.rc_norms_desc))
            {
                binding.rcNormsDecVal.text = rcdetails.rc_norms_desc
            }
            else
            {
                binding.rcNormsDesLinear.visibility = View.VISIBLE
                binding.rcNormsDecVal.text = "Not Available|Applicable"
            }

            if(!DashUtils.is_Null(rcdetails.rc_pucc_no))
            {
                binding.puccNo.text = rcdetails.rc_pucc_no
            }
            else
            {
                binding.puccNo.text = "NA"
            }

            if(!DashUtils.is_Null(rcdetails.rc_pucc_upto))
            {
                binding.puccValidatityTxt.text = rcdetails.rc_pucc_upto
            }
            else
            {
                binding.puccValidatityTxt.text = "NA"
            }

            binding.rtoTxt.text = rcdetails.rc_registered_at
            if (Utility.isNotNullEmpty(rcdetails.rc_maker_model))
            {
                binding.rcModelDesc.text = rcdetails.rc_maker_model
            }
            else
            {
                binding.rcModelDesc.text = "NA"
            }

            if (Utility.isNotNullEmpty(rcdetails.rc_insurance_comp))
                binding.insuranceCompanyTv.text = rcdetails.rc_insurance_comp
            else
                binding.insuranceCompanyTv.text = "NA"

            if (Utility.isNotNullEmpty(rcdetails.rc_insurance_policy_no))
                binding.insuranceNoTv.text = rcdetails.rc_insurance_policy_no
            else
                binding.insuranceNoTv.text = "NA"

            if (!DashUtils.is_Null(rcdetails.rc_financer))
            {
                binding.financierTxt.text = rcdetails.rc_financer

            }
            else
            {
                binding.financierTxt.text = "NA"
            }



            if(!DashUtils.is_Null(rcdetails.rc_blacklist_status))
            {
                binding.layoutBlacklist.visibility = View.VISIBLE
                binding.txtRcBlackList.text = rcdetails.rc_blacklist_status
            }
            else
            {
                binding.layoutBlacklist.visibility = View.GONE
            }

            if (!DashUtils.is_Null(rcdetails.rc_np_no))
            {
                binding.txtPermitNumber.text = rcdetails.rc_np_no
                if (binding.txtPermitNumber.text.isEmpty()) {
                    binding.llPermitNumber.visibility = View.GONE
                } else {
                    binding.llPermitNumber.visibility = View.VISIBLE
                }

            }
            else
            {
                binding.llPermitNumber.visibility = View.GONE

            }


            if (!DashUtils.is_Null(rcdetails.rc_np_upto))
            {
                binding.txtPermitNumberValid.text = rcdetails.rc_np_upto
                if (binding.txtPermitNumberValid.text.isEmpty()) {
                    binding.llPermitNumberValid.visibility = View.GONE
                } else {
                    binding.llPermitNumberValid.visibility = View.VISIBLE
                }


            } else {

                binding.llPermitNumberValid.visibility = View.GONE

            }


            if (!DashUtils.is_Null(rcdetails.rc_permit_valid_upto)) {
                binding.txtPermitNumberValidTwo.text = rcdetails.rc_permit_valid_upto
                if (binding.txtPermitNumberValidTwo.text.isEmpty()) {
                    binding.llPermitNumberValidTwo.visibility = View.GONE
                } else {
                    binding.llPermitNumberValidTwo.visibility = View.VISIBLE
                }


            } else {

                binding.llPermitNumberValidTwo.visibility = View.GONE

            }

            if (!DashUtils.is_Null(rcdetails.rc_mobile_no))
            {
                binding.mobileTxt.text = rcdetails.rc_mobile_no
            }
            else
            {
                binding.mobileTxt.text = "NA"
            }




            try {
                qrBmp =
                    generateQrCode(AES.encrypt(getRcDetailsJSON(rcdetails), APIController.getInstance().EcQr001()))!!
                val icon = BitmapFactory.decodeResource(resources, R.drawable.bc1)
                val resized = Bitmap.createScaledBitmap(icon, 80, 80, true)
                val bmp1: Bitmap =
                    drawTextToBitmap(this, mergeBitmaps(qrBmp, resized), "RC No : $rc_number")
                qrImg.setImageBitmap(bmp1)
            } catch (e: java.lang.Exception) {
                Toast.makeText(
                    applicationContext,
                    getString(R.string.qr_generate_failed),
                    Toast.LENGTH_LONG
                ).show()

            }
        } catch (error: Exception) {
            error.printStackTrace()
        }
    }

    private fun getRcDetailsJSON(rcdetails: NrvDetails): String? {
        try {
            val parentJSON = JSONObject()
            parentJSON.put("t", 0) //0 for RC
            parentJSON.put("rn", rcdetails.rc_regn_no)
            parentJSON.put("rd", rcdetails.rc_regn_dt)
            parentJSON.put("on", rcdetails.rc_owner_name)
            parentJSON.put("fn", rcdetails.rc_f_name)
            parentJSON.put("en", rcdetails.rc_eng_no)
            parentJSON.put("cn", rcdetails.rc_chasi_no)
            parentJSON.put("vt", rcdetails.rc_vh_class_desc)
            parentJSON.put("ft", rcdetails.rc_fuel_desc)
            parentJSON.put("iv", rcdetails.rc_insurance_upto)
            parentJSON.put("ipn", rcdetails.rc_insurance_policy_no)
            parentJSON.put("fv", rcdetails.rc_fit_upto)
            parentJSON.put("pv", rcdetails.rc_permit_valid_upto)
            parentJSON.put("tv", rcdetails.rc_tax_upto)
            parentJSON.put("c", rcdetails.rc_color)
            parentJSON.put("sc", rcdetails.rc_seat_cap)
            parentJSON.put("stc", rcdetails.rc_stand_cap)
            parentJSON.put("slc", rcdetails.rc_sleeper_cap)
            parentJSON.put("nc", rcdetails.rc_no_cyl)
            parentJSON.put("mm", rcdetails.rc_manu_month_yr)
            parentJSON.put("uw", rcdetails.rc_unld_wt)
            parentJSON.put("lw", rcdetails.rc_gvw)
            parentJSON.put("rat", rcdetails.rc_registered_at)
            parentJSON.put("s", rcdetails.rc_status_as_on)
            parentJSON.put("pc_no", rcdetails.rc_pucc_no)
            parentJSON.put("pc_v", rcdetails.rc_pucc_upto)
            //    Log.e("createRCJSON: ", parentJSON.toString())
            return parentJSON.toString()
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }
        return null

    }

    fun mergeBitmaps(QRImg: Bitmap, appIcon: Bitmap): Bitmap {
        val bmOverlay = Bitmap.createBitmap(QRImg.width, QRImg.height, QRImg.config!!)
        val canvas = Canvas(bmOverlay)
        canvas.drawBitmap(QRImg, Matrix(), null)
        canvas.drawBitmap(
            appIcon,
            ((QRImg.width - appIcon.width) / 2).toFloat(),
            ((QRImg.height - appIcon.height) / 2).toFloat(),
            null
        )
        return bmOverlay
    }

    @Throws(WriterException::class)
    fun generateQrCode(myCodeText: String?): Bitmap? {
        val hintMap = Hashtable<EncodeHintType, ErrorCorrectionLevel>()
        hintMap[EncodeHintType.ERROR_CORRECTION] = ErrorCorrectionLevel.H // H = 30% damage
        val qrCodeWriter = QRCodeWriter()
        val size = 384
        val bitMatrix = qrCodeWriter.encode(myCodeText, BarcodeFormat.QR_CODE, size, size, hintMap)
        //int width = bitMatrix.width();
        val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.RGB_565)
        for (x in 0 until size) {
            for (y in 0 until size) {
                bmp.setPixel(y, x, if (bitMatrix[x, y].toInt() == 0) Color.BLACK else Color.WHITE)
            }
        }
        return bmp

    }

    fun drawTextToBitmap(mContext: Context, bitmap: Bitmap, mText: String): Bitmap {
        val resources = mContext.resources
        val scale = resources.displayMetrics.density
        var bitmapConfig = bitmap.config
        if (bitmapConfig == null) {
            bitmapConfig = Bitmap.Config.ARGB_8888
        }
        // resource bitmaps are imutable,
        // so we need to convert it to mutable one
        // resource bitmaps are imutable,
        // so we need to convert it to mutable one
        val canvas = Canvas(bitmap.copy(bitmapConfig, true))
        // new antialised Paint
        // new antialised Paint
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        // text color - #3D3D3D
        // text color - #3D3D3D
        paint.color = Color.rgb(0, 0, 0)
        // text size in pixels
        // text size in pixels
        paint.setTextSize((7 * scale) as Float)
        // text shadow
        // text shadow
        paint.setShadowLayer(1f, 0f, 1f, Color.DKGRAY)

        // draw text to the Canvas center

        // draw text to the Canvas center
        val bounds = Rect()
        paint.getTextBounds(mText, 0, mText.length, bounds)
        val x = 10
        val y = 10
        canvas.drawText(mText, (bitmap.width / 5).toFloat(), y * scale, paint)
        return bitmap

    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView

        parivahan.text = session.getPrefsData( LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        ok_button.text = session.getPrefsData( LanguageConstants.BTN_OK,"OK")

        txt_dialog.text = message

        /* when (message) {
             "No Vehicle or Seizure Document impound against the searched RC number." -> {
                 txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_seiz_doc_impod, "No Vehicle or Seizure Document impound against the searched RC number.")
             }
             "Unable to Update the Virtual RC, Please try after some times!" -> {
                 txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_unbl_upd_rc, "Unable to Update the Virtual RC, Please try after some times!")
             }
             "Unable to get the details, Please try after some times" -> {
                 txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_unbl_get_detail, "Unable to get the details, Please try after sometimes!")
             }

         }*/

        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }

    private fun languageData() {
        session = LanguageKeySession(this)
        binding.tvVirtRc.text = session.getPrefsData(LanguageKey.title_virtual_rc, "Virtual RC")
        binding.tvOwnerDetails.text =
            session.getPrefsData(LanguageKey.title_rc_owner_details, "Owner Details")
        binding.tvName.text = session.getPrefsData(LanguageKey.label_rc_name, "Name")
        binding.relationNameBadge.text =
            session.getPrefsData(LanguageKey.label_son_daug_wife, "Son / Daughter / Wife of")
        binding.chassisNoBadge.text =
            session.getPrefsData(LanguageKey.label_rc_chassis_no, "Chassis No.")
        binding.engineNoBadge.text =
            session.getPrefsData(LanguageKey.label_rc_engine_no, "Engine No.")
        binding.rcMakerDescTv.text =
            session.getPrefsData(LanguageKey.label_rc_maker_name, "Maker Name")
        binding.registrationDtBedge.text =
            session.getPrefsData(LanguageKey.label_rc_reg_date, "Registration Date")
        binding.taxBadge.text =
            session.getPrefsData(LanguageKey.label_rc_tax_valid_upto, "Tax Valid UpTo")
        binding.vehicleClassBadge.text =
            session.getPrefsData(LanguageKey.label_rc_vehicle_class, "Vehicle Class")
        binding.vehicleDescBadge.text =
            session.getPrefsData(LanguageKey.label_rc_vehi_desc, "Vehicle Description")
        binding.fuelBadge.text = session.getPrefsData(LanguageKey.label_fuel_type, "Fuel Type")
        binding.colorBadge.text = session.getPrefsData(LanguageKey.label_rc_color, "Color")
        binding.seatingCapacityBadge.text =
            session.getPrefsData(LanguageKey.label_rc_seat_capct, "Seat Capacity")
        binding.standingCapacityBadge.text =
            session.getPrefsData(LanguageKey.label_rc_stand_capct, "Standing Capacity")
        binding.financierBadge.text =
            session.getPrefsData(LanguageKey.label_rc_financier, "Financier")
        binding.insuranceUptoBadge.text =
            session.getPrefsData(LanguageKey.label_rc_insurance_valid_upto, "Insurance Valid UpTo")
        binding.fitness.text =
            session.getPrefsData(LanguageKey.label_rc_fit_valid_upto, "Fitness Valid UpTo")
        binding.puccNumber.text = session.getPrefsData(LanguageKey.label_rc_pucc_no, "PUCC No.")
        binding.puccValidatity.text =
            session.getPrefsData(LanguageKey.label_rc_pucc_valid_upto, "PUCC Valid UpTo")
        binding.tvNationalPermit.text =
            session.getPrefsData(LanguageKey.label_rc_national_permit, "National Permit No.")
        binding.tvNationalPermitUpto.text =
            session.getPrefsData(LanguageKey.label_rc_nat_permit_upto, "National Permit Valid UpTo")
        binding.tvPermitValidUpto.text =
            session.getPrefsData(LanguageKey.label_rc_permit_upto, "Permit Valid UpTo")
        binding.rtoCodeBadge.text =
            session.getPrefsData(LanguageKey.label_rc_regt_autority, "Registering Authority")
        binding.tvBlackList.text =
            session.getPrefsData(LanguageKey.label_black_list, "Black list status")
        binding.impoundStatusVehicleTextView.text = session.getPrefsData(
            LanguageKey.title_rc_vehi_impo_seizure,
            "Vehicle Impound & Seizure Document Status"
        )
        binding.noteOne.text = session.getPrefsData(
            LanguageKey.note_rc_status_certificate,
            "If status of pollution Certificate, Insurance, Tax etc, are not available above, same may be verified from physical documents"
        )
        binding.noteTwo.text = session.getPrefsData(
            LanguageKey.note_rc_info,
            "Note: This information for the Certificate of Registration is generated by mParivahan as per data provided by the issuing authority in the National Registry of Ministry of Road Transport and Highways.This document is valid as per the IT Act 2000 when used electronically."
        )
        binding.btnReturnHome.text =
            session.getPrefsData(LanguageKey.butt_rc_return_home, "Return to Home")
    }

    private fun createRequest() {
        Contstant.keySet = randomString(10)
        var request = generateRequest()
        mSecurityViewModal.generateUserIdApi(request)
    }

    private fun generateRequest(): NewUserIdRequest {
        val mm = UserSessionManager(this@ShowSharedRcScreen)
        return NewUserIdRequest(
            citizenLogin = CitizenLogin(
                ctzRecordId = mm.getID().toInt(), ctzMobile = mm.getMobileNo()
            ), recordId = mm.getID().toInt(), mid = mm.getMobileNo(), cgid = Contstant.keySet
        )
    }

}