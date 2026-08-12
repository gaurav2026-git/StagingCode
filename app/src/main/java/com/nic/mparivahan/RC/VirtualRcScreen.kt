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
import android.provider.Settings
import android.util.Log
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
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.logout_msg
import com.nic.mparivahan.Conts.Contstant.Companion.randomString
import com.nic.mparivahan.Conts.LanguageChange.Companion.virtual_rc_screen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.NrvDetails
import com.nic.mparivahan.RC.RcInterface.AllIndiaPermit
import com.nic.mparivahan.RC.RcInterface.RcImpoundService
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.Repository.PermitRepository
import com.nic.mparivahan.RC.Repository.RcImpoundRepository
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.ViewModel.PermitViewModel
import com.nic.mparivahan.RC.ViewModel.PermitViewModelFactory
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
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.*

class VirtualRcScreen : AppCompatActivity() {
    private lateinit var binding: ActivityVirtualRcScreenBinding
    lateinit var databaseHelper: DatabaseHelper
    var rcdetails: NrvDetails? = null
    lateinit var qrImg: ImageView
    lateinit var qrBmp: Bitmap
    //lateinit var refresh_nexgen: ImageView
    lateinit var pDialog: ProgressDialog

    lateinit var mRcViewModel: RcViewModel
    lateinit var mRcService: RcService
    lateinit var rcImpoundModel: RcImpoundModel
    private lateinit var rcImpoundService: RcImpoundService

    lateinit var session: LanguageKeySession
    lateinit var userSessionManager: UserSessionManager
    lateinit var rc_number: String
    private lateinit var permitService: AllIndiaPermit
    lateinit var rcPermitModel: PermitViewModel

    //Protect AI change
    private lateinit var mSecurityViewModal: SecurityViewModal
    private lateinit var mGenerateSecurity: GenerateSecurity

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        binding = ActivityVirtualRcScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        virtual_rc_screen(this@VirtualRcScreen, binding)

        mRcService = RcService.getInstance(this@VirtualRcScreen)
        permitService = AllIndiaPermit.getInstance(this@VirtualRcScreen)
        userSessionManager = UserSessionManager(this)
        session = LanguageKeySession(this@VirtualRcScreen)

        rcImpoundService = RcImpoundService.getInstanceForImpound(this@VirtualRcScreen)
        rcPermitModel = ViewModelProvider(this, PermitViewModelFactory(PermitRepository(permitService))).get(PermitViewModel::class.java)

        qrImg = findViewById(R.id.rc_qr_img);
        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        //Protect AI change
        mGenerateSecurity = GenerateSecurity.getInstance(this@VirtualRcScreen)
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
                    val docId = databaseHelper.getDocIdByRc(rc_number)
                    rcdetails?.rc_regn_no?.let { it1 ->
                        mRcViewModel.doUpdatelRC(
                            userSessionManager.getID(),
                            docId, this
                        )
                    }
                } else {
                    Toast.makeText(this@VirtualRcScreen, it.statusDesc, Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@VirtualRcScreen,
                    getString(R.string.something_please_try_after_some_time),
                    Toast.LENGTH_LONG
                ).show()
            }

        }

        mSecurityViewModal.errorM.observe(this) {
            pDialog.dismiss()
            Toast.makeText(
                this@VirtualRcScreen,
                getString(R.string.something_please_try_after_some_time),
                Toast.LENGTH_LONG
            ).show()
        }

        try
        {
            rc_number = intent.getStringExtra("RcNumber").toString().trim()
            databaseHelper = DatabaseHelper.getInstance(this)
            rcdetails = databaseHelper.getRCDetails(rc_number)
            if (!DashUtils.is_Null(rc_number))
            {
                binding.rcNumberTextview.text = rc_number
                rcdetails?.let {
                    setRcData(binding, it, rc_number)
                }
            }

            binding.saveButton.setOnClickListener {
                val intent = Intent(this, DashBoard::class.java)
                startActivity(intent)
                finishAffinity()

            }
            binding.nexgenArrow.setOnClickListener {
                onBackPressed()
            }
            binding.refreshNexgen.setOnClickListener {
                if (CheckConnection.checkForInternet(this))
                {
                    if (databaseHelper.getDocIdByRc(rc_number) != null)
                    {
                        pDialog.show()
                        val docId = databaseHelper.getDocIdByRc(rc_number)
                        mRcViewModel.update_virtualRcDoc(docId, "RC", this)
                    }
                }
                else
                {
                    Toast.makeText(
                        applicationContext,
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                            getString(R.string.kindly_check_your_internet_connection)
                        ),
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        } catch (error: Error)
        {

        }

        mRcViewModel = ViewModelProvider(
            this,
            RcViewModelFactory(RcRepository(mRcService))
        ).get(RcViewModel::class.java)
        rcImpoundModel = ViewModelProvider(
            this,
            RcImpoundViewModelFactory(RcImpoundRepository(rcImpoundService))
        ).get(RcImpoundModel::class.java)

        mRcViewModel.UpdateRC.observe(this)
        {
            pDialog.dismiss()
            try
            {
                if (it.statusCode.toString().equals("NP001", true))
                {
                    try
                    {
                        databaseHelper.UploadRc(it.nrvDetails.rc_regn_no?.trim(), it.nrvDetails, 0)
                    }
                    catch (error: Exception)
                    {
                        error.printStackTrace()
                    }
                    shareDiloge(this, session.getPrefsData(LanguageConstants.virtualrc_updated,
                        "Virtual RC successfully updated!"))
                }
                else
                {
                    shareDiloge(this, session.getPrefsData(LanguageConstants.unable_update_rc,
                        "Unable to Update the Virtual RC, Please try after some time"))
                }
            }
            catch (ERROR: Exception)
            {
                pDialog.dismiss()
                shareDiloge(this, session.getPrefsData(LanguageConstants.unable_update_rc,
                    "Unable to Update the Virtual RC, Please try after some time"))
            }
        }

        mRcViewModel.UpdateRCError.observe(this) {

            pDialog.dismiss()
            shareDiloge(this, session.getPrefsData(LanguageConstants.unable_update_rc,
                "Unable to Update the Virtual RC, Please try after some time"))
        }

        rcPermitModel.permitLiveData.observe(this) {
            pDialog.cancel()
            try
            {
                var hashkeys = it
                if(hashkeys!=null)
                {
                    binding.linearAitpLayout.visibility = View.VISIBLE
                    binding.linearAitpnumberLayout.visibility = View.VISIBLE

                    binding.aitpPermitNumberTxt.text = hashkeys.get("permitNo")
                    binding.aitpPermitValidUpto.text = hashkeys.get("permitUpto")
                }
            }
            catch (e:Exception)
            {
                binding.linearAitpLayout.visibility = View.GONE
                binding.linearAitpnumberLayout.visibility = View.GONE
            }
        }

        rcPermitModel.permitLiveDataError.observe(this) {
            pDialog.cancel()
        }

        binding.impoundStatus.setOnClickListener {
            try
            {
                if (pDialog.isShowing)
                {
                    pDialog.dismiss()
                }
                if (CheckConnection.checkForInternet(this))
                {
                    pDialog.show()
                    val mId = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID)
                    val UserSessionManager = UserSessionManager(this@VirtualRcScreen)
                    val jsonObject = JSONObject()
                    jsonObject.put("did", mId)
                    jsonObject.put("mid", UserSessionManager.getMobileNo())
                    jsonObject.put("tid", UserSessionManager.getCitizenToken())
                    jsonObject.put("recordId", UserSessionManager.getID().toLong())
                    jsonObject.put("rc_no", rcdetails?.rc_regn_no.toString().trim())
                    rcImpoundModel.getRcImpound(jsonObject)
                }
                else
                {
                    Toast.makeText(
                        applicationContext,
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                            getString(R.string.kindly_check_your_internet_connection)
                        ),
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
            catch (e: Exception)
            {
                e.printStackTrace()
            }

        }

        rcImpoundModel.rcImpoundSuccess.observe(this) {
            if (pDialog.isShowing)
            {
                pDialog.dismiss()
            }
            binding.impoundStatus.visibility = View.GONE
            binding.vehicleImpoundLl.visibility = View.GONE
            binding.seizureImpoundLl.visibility = View.GONE

            for (i in it.result.indices)
            {
                if (it.result[i].impound_type.equals("document", true)) {
                    binding.seizureImpoundLl.visibility = View.VISIBLE
                    val textValue = TextView(this@VirtualRcScreen)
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

            popUpMsgImpound(this, session.getPrefsData(LanguageConstants.no_impound_rc,
                "No Vehicle or Seizure Document impound against the searched RC number."))
        }

        //For handling update Rc callback
        mRcViewModel.updateVirtualDocSuccess.observe(this) {
            if (it.statusCode == "VTLD001")
            {
                //Protect AI change
                Contstant.keySet = randomString(10)
                var request = generateRequest()
                mSecurityViewModal.generateUserIdApi(request)

                /*                val docId = databaseHelper.getDocIdByRc(rc_number)
                                rcdetails?.rc_regn_no?.let { it1 ->
                                    mRcViewModel.doUpdatelRC(
                                        userSessionManager.getID(),
                                        docId, this
                                    )
                                }*/
            }
            else if (it.statusCode.equals("VTLD090", true))
            {
                pDialog.dismiss()
                logout_msg(this, it.statusDesc, 1)
            }
            else if (it.statusCode.equals("VTLD091", true))
            {
                pDialog.dismiss()
                logout_msg(this, it.statusDesc, 2)
            }
            else
            {
                pDialog.dismiss()
            }

        }

        mRcViewModel.updateVirtualDocError.observe(this) {
            if (pDialog.isShowing)
            {
                pDialog.dismiss()
            }
            shareDiloge(this, session.getPrefsData(LanguageConstants.unable_update_rc,
                "Unable to Update the Virtual RC, Please try after some time"))
        }
    }

    fun popUpMsgImpound(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView
        txt_dialog.text = message

        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK,getString(R.string.ok_txt))
        parivahan.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN,getString(R.string.app_name))

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    @SuppressLint("SetTextI18n")
    fun setRcData(
        binding: ActivityVirtualRcScreenBinding,
        rcdetails: NrvDetails,
        rc_number: String
    ) {
        try
        {

            binding.parentLayout.visibility = View.VISIBLE
            binding.ownerNameTxt.text = rcdetails.rc_owner_name
            binding.relationNameTxt.text = rcdetails.rc_f_name
            binding.chassisNoTxt.text = rcdetails.rc_chasi_no
            binding.engineNoTxt.text = rcdetails.rc_eng_no
            binding.rcMakerDesc.text = rcdetails.rc_maker_desc
            binding.registrationDtTxt.text = rcdetails.rc_regn_dt
            binding.addressTVTxt.text = rcdetails.rc_present_address
            binding.mobileTxt.text = rcdetails.rc_mobile_no

            if(CheckConnection.checkForInternet(this))
            {
                var jsonRequest =  JSONObject()
                jsonRequest.put("regnNo",rc_number)
                rcPermitModel.getAllIndiaPermit(jsonRequest)
            }
            if (!DashUtils.is_Null(rcdetails.rc_mobile_no))
            {
                binding.mobileTxt.text = rcdetails.rc_mobile_no
            }
            else
            {
                binding.mobileTxt.text = "NA"
            }
            if (!DashUtils.is_Null(rcdetails.rc_tax_upto))
            {
                binding.taxValidUpTo.text = rcdetails.rc_tax_upto
            }
            else
            {
                binding.taxlinear.visibility = View.GONE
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
            binding.rcStatus.text = rcdetails.rc_status

            if(!DashUtils.is_Null(rcdetails.rc_norms_desc))
            {
                binding.rcNormsDecVal.text = rcdetails.rc_norms_desc
            }
            else
            {
                binding.rcNormsDesLinear.visibility = View.VISIBLE
                binding.rcNormsDecVal.text = "Not Available|Applicable"

            }
            if (!DashUtils.is_Null(rcdetails.rc_pucc_no))
            {
                binding.puccNo.text = rcdetails.rc_pucc_no
            }
            else
            {
                binding.puccNo.text = "NA"
            }

            if (!DashUtils.is_Null(rcdetails.rc_pucc_upto))
            {
                binding.puccValidatityTxt.text = rcdetails.rc_pucc_upto
            }
            else
            {
                binding.puccValidatityTxt.text = "NA"
            }

            binding.rtoTxt.text = rcdetails.rc_registered_at
            if (Utility.isNotNullEmpty(rcdetails.rc_maker_model)) {
                binding.rcModelDesc.text = rcdetails.rc_maker_model
            } else {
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
            if (!DashUtils.is_Null(rcdetails.rc_blacklist_status)) {
                binding.layoutBlacklist.visibility = View.VISIBLE
                binding.txtRcBlackList.text = rcdetails.rc_blacklist_status
            } else {
                binding.layoutBlacklist.visibility = View.GONE
            }

            if (!DashUtils.is_Null(rcdetails.rc_np_no)) {
                binding.txtPermitNumber.text = rcdetails.rc_np_no
                if (binding.txtPermitNumber.text.isEmpty()) {
                    binding.llPermitNumber.visibility = View.GONE
                } else {
                    binding.llPermitNumber.visibility = View.VISIBLE
                }

            } else {
                binding.llPermitNumber.visibility = View.GONE

            }


            if (!DashUtils.is_Null(rcdetails.rc_np_upto)) {
                binding.txtPermitNumberValid.text = rcdetails.rc_np_upto
                if (binding.txtPermitNumberValid.text.isEmpty()) {
                    binding.llPermitNumberValid.visibility = View.GONE
                } else {
                    binding.llPermitNumberValid.visibility = View.VISIBLE
                }
            }
            else
            {
                binding.llPermitNumberValid.visibility = View.GONE
            }
            if (!DashUtils.is_Null(rcdetails.rc_permit_valid_upto))
            {
                binding.txtPermitNumberValidTwo.text = rcdetails.rc_permit_valid_upto
                if (binding.txtPermitNumberValidTwo.text.isEmpty()) {
                    binding.llPermitNumberValidTwo.visibility = View.GONE
                } else {
                    binding.llPermitNumberValidTwo.visibility = View.VISIBLE
                }
            }
            else
            {
                binding.llPermitNumberValidTwo.visibility = View.GONE
            }

            if (Utility.isNotNullEmpty(rcdetails.rc_hsrp)) {
                if (rcdetails.rc_hsrp.equals("Y", true)) {
                    binding.rcHsrpTxtValue.text = "Yes"
                } else if (rcdetails.rc_hsrp.equals("N", true)) {
                    binding.rcHsrpTxtValue.text = "No"
                } else {
                    binding.rcHsrpTxtValue.text = rcdetails.rc_hsrp
                }
            }

            if (!DashUtils.is_Null(rcdetails.rc_owner_desc))
            {
                binding.ownershipTypeTxt.text = rcdetails.rc_owner_desc
            }
            else
            {
                binding.ownershiplayout.visibility = View.GONE
            }
            try
            {
                qrBmp = generateQrCode(AES.encrypt(getRcDetailsJSON(rcdetails), APIController.getInstance().EcQr001()))!!
                val icon = BitmapFactory.decodeResource(resources, R.drawable.bc1)
                val resized = Bitmap.createScaledBitmap(icon, 80, 80, true)
                val bmp1: Bitmap =
                    drawTextToBitmap(this, mergeBitmaps(qrBmp, resized), "RC No : $rc_number")
                qrImg.setImageBitmap(bmp1)
            }
            catch (e: java.lang.Exception)
            {
                Toast.makeText(
                    applicationContext,
                    getString(R.string.qr_generate_failed),
                    Toast.LENGTH_LONG
                ).show()

            }

            try{
                val formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH)
                val dateStr1 = rcdetails.rc_fit_upto
                val date2 = LocalDate.now()

                val date1 = LocalDate.parse(dateStr1, formatter)
                var daysBetween = ChronoUnit.DAYS.between(date2, date1)

                if(daysBetween < 0 && rc_number.take(2) == "JH"){
                    binding.rcStatus.text = "Fitness Expired"
                    binding.rcStatusPly.visibility = View.VISIBLE
                }else{
                    binding.rcStatus.text = rcdetails.rc_status
                    binding.rcStatusPly.visibility = View.GONE
                }
            }catch (e : Exception){}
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
            Log.e("createRCJSON: ", parentJSON.toString())
            return parentJSON.toString()
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }
        return null

    }

    fun mergeBitmaps(QRImg: Bitmap, appIcon: Bitmap): Bitmap
    {
        val bmOverlay = Bitmap.createBitmap(QRImg.width, QRImg.height, QRImg.config!!)
        val canvas = Canvas(bmOverlay)
        canvas.drawBitmap(QRImg, Matrix(), null)
        canvas.drawBitmap(
            appIcon,
            ((QRImg.width - appIcon.width) / 2).toFloat(),
            ((QRImg.height - appIcon.height) / 2).toFloat(),
            null)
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


    fun shareDiloge(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView

        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK,getString(R.string.ok_txt))
        parivahan.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN,getString(R.string.app_name))

        txt_dialog.text = message

        /* when (message) {
            "Unable to update the Virtual RC, Please try after some time!" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_unbl_upd_rc, "Unable to update the Virtual RC, Please try after some time!")
            }
            "Virtual Rc Sucessfully Updated!" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_virt_rc_succ, "Virtual RC Successfully Updated!")
            }

        }*/

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }

    private fun generateRequest(): NewUserIdRequest {
        val mm = UserSessionManager(this@VirtualRcScreen)
        return NewUserIdRequest(
            citizenLogin = CitizenLogin(
                ctzRecordId = mm.getID().toInt(), ctzMobile = mm.getMobileNo()
            ), recordId = mm.getID().toInt(), mid = mm.getMobileNo(), cgid = Contstant.keySet
        )
    }

}