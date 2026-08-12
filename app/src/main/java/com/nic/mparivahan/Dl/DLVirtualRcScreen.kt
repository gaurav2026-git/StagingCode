package com.nic.mparivahan.Dl

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.*
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.provider.Settings
import android.text.Editable
import android.text.TextWatcher
import android.text.format.DateFormat
import android.util.Base64
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.*
import androidx.lifecycle.Observer

import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.WriterException
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import com.nic.mparivahan.APIController
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageChange.Companion.dl_virtual_rc_screen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dl.DlInterface.DlService
import com.nic.mparivahan.Dl.DlUtils.DlUtilFields
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.Dl.Repository.DlRepository
import com.nic.mparivahan.Dl.ViewModel.DlViewModel
import com.nic.mparivahan.Dl.ViewModel.DlViewModelFactory
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.RcInterface.RcImpoundService
import com.nic.mparivahan.RC.Repository.RcImpoundRepository
import com.nic.mparivahan.RC.ViewModel.RcImpoundModel
import com.nic.mparivahan.RC.ViewModel.RcImpoundViewModelFactory
import com.nic.mparivahan.RC.ViewRcChallanActivity
import com.nic.mparivahan.Security.AES.encrypt
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityDLVirtualRcScreenBinding
import org.json.JSONException
import org.json.JSONObject
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class DLVirtualRcScreen : AppCompatActivity() {
    lateinit var databaseHelper: DatabaseHelper
    lateinit var mDldetobj: DldetobjX

    lateinit var dlStatusTxt: TextView
    lateinit var ownerName: TextView
    lateinit var relationName: TextView
    lateinit var issueDate: TextView
    lateinit var validTill: TextView
    lateinit var transportValididty: TextView
    lateinit var bloodGroup: TextView
    lateinit var rtoName: TextView
    lateinit var rtoNameText: TextView
    lateinit var dobText: TextView
    lateinit var owner_image: ImageView
    lateinit var qrImg: ImageView
    lateinit var qrBmp: Bitmap
    lateinit var dl_text: TextView
    lateinit var vehicleClass: TextView
    lateinit var img_back: LinearLayout
    lateinit var rcImpoundModel: RcImpoundModel
    lateinit var valid_licence_linear: LinearLayout
    lateinit var ll_valid_till: LinearLayout
    lateinit var dlNumber: String
    lateinit var referesh: ImageView

    lateinit var mDlViewModel: DlViewModel
    lateinit var mDlService: DlService

    lateinit var pDialog: ProgressDialog
    lateinit var dl_data: DldetobjX
    var Flag: Boolean = false
    private lateinit var rcImpoundService: RcImpoundService

    private lateinit var binding: ActivityDLVirtualRcScreenBinding
    lateinit var session: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDLVirtualRcScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        dl_virtual_rc_screen(this, binding)
        session = LanguageKeySession(this@DLVirtualRcScreen)
        mDlService = DlService.getInstance(this@DLVirtualRcScreen)
        dlStatusTxt = findViewById(R.id.dl_status_text)
        ownerName = findViewById(R.id.driver_name_txt)
        relationName = findViewById(R.id.relation_name_txt)
        issueDate = findViewById(R.id.issue_date_txt)
        validTill = findViewById(R.id.valid_till_txt)
        transportValididty = findViewById(R.id.transport_validity)
        bloodGroup = findViewById(R.id.blood_txt)
        rtoName = findViewById(R.id.rto_txt)
        rtoNameText = findViewById(R.id.rto_name_txt)
        dobText = findViewById(R.id.dob_txt)
        owner_image = findViewById(R.id.owner_image)
        qrImg = findViewById(R.id.qr_img)
        dl_text = findViewById(R.id.dl_text)
        vehicleClass = findViewById(R.id.vehicle_class_txt)
        img_back = findViewById(R.id.nexgenarrow)
        referesh = findViewById(R.id.referesh)

        if (intent != null) {
            Flag = intent.getBooleanExtra("Flag", false)
        }

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        mDlViewModel = ViewModelProvider(
            this,
            DlViewModelFactory(DlRepository(mDlService))
        ).get(DlViewModel::class.java)
        rcImpoundService = RcImpoundService.getInstanceForImpound(this)

        rcImpoundModel = ViewModelProvider(
            this,
            RcImpoundViewModelFactory(RcImpoundRepository(rcImpoundService))
        ).get(RcImpoundModel::class.java)

        img_back.setOnClickListener {
            finish()
        }

        binding.impoundStatus.setOnClickListener {

            try {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                pDialog.show()
                databaseHelper = DatabaseHelper.getInstance(this)
                dl_data = databaseHelper.dlDetailsList[0].dldetails!!
                val str: String = dl_data.dlobj.dlLicno.trim()
                val mId = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID)
                val UserSessionManager = UserSessionManager(this@DLVirtualRcScreen)
                val jsonObject = JSONObject()
                jsonObject.put("did", mId)
                jsonObject.put("mid", UserSessionManager.getMobileNo())
                jsonObject.put("tid", UserSessionManager.getCitizenToken())
                jsonObject.put("recordId", UserSessionManager.getID().toLong())

                jsonObject.put("dl_no", str)
                rcImpoundModel.getImpoundDl(jsonObject)
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        rcImpoundModel.dlImpoundSuccess.observe(this, {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            try {
                for (i in it.result.indices) {
                    if (it.result[i].impound_type.equals("document", true)) {
                        binding.vehicleStatusLayoutArea.visibility = View.VISIBLE
                    }

                    if (it.result[i].impound_type.equals("vehicle", true)) {

                    }
                }
            } catch (e: Exception) {

            }


        })

        rcImpoundModel.dlImpoundError.observe(this, {
            if (pDialog.isShowing) {
                pDialog.dismiss()
                binding.vehicleStatusLayoutArea.visibility = View.GONE

            }
            popUpMsgImpound(
                this, session.getPrefsData(
                    LanguageConstants.no_impound_dl,
                    "No Vehicle or Seizure Document impound against the searched DL number."
                )
            )
        })



        referesh.setOnClickListener {
            try {
                if (CheckConnection.checkForInternet(this)) {
                    pDialog.show()
                    databaseHelper = DatabaseHelper.getInstance(this)
                    dl_data = databaseHelper.dlDetailsList[0].dldetails!!
                    val str: String = dl_data.dlobj.dlLicno.trim()
                    val docId = databaseHelper.getDocIdByDL(str)
                    mDlViewModel.updateDlDoc(
                        docId,
                        "DL",
                        sutils.changeUpdateDlDate(dl_data.bioObj.bioDob.trim()), this
                    )

                } else {
                    Toast.makeText(
                        this,
                        getString(R.string.kindly_check_your_internet_connection),
                        Toast.LENGTH_SHORT
                    ).show()

                }

            } catch (e: Exception) {
                pDialog.dismiss()
            }

        }


        mDlViewModel.dlServiceMYDL3_Livedata.observe(this) {
            try {
                pDialog.dismiss()

                if (it.dldetobj[0].errorcd == 0) {
                    databaseHelper = DatabaseHelper.getInstance(this)
                    val updateResult: Long =
                        databaseHelper.updateDL(it.dldetobj[0].dlobj.dlLicno, it.dldetobj[0])
                    setDLDetails()

                    shareDiloge(
                        this, session.getPrefsData(
                            LanguageConstants.dl_updated,
                            "Virtual DL Successfully Updated!"
                        )
                    )
                } else {
                    shareDiloge(
                        this, session.getPrefsData(
                            LanguageConstants.unable_update_dl,
                            "Unable to update the Virtual DL, Please try after some time"
                        )

                    )

                }


            } catch (error: Exception) {
                error.printStackTrace()
                shareDiloge(
                    this, session.getPrefsData(
                        LanguageConstants.unable_update_dl,
                        "Unable to update the Virtual DL, Please try after some time"
                    )
                )
            }


        }

        mDlViewModel.dlServiceMYDL3_LivedataError.observe(this) {

            try {
                pDialog.dismiss()

                Log.e("Track", "111")
                //  Log.e("Track", it.dldetobj[0].toString())
                shareDiloge(
                    this, session.getPrefsData(
                        LanguageConstants.unable_update_dl,
                        "Unable to update the Virtual DL, Please try after some time"
                    )
                )

            } catch (e: Exception) {
                e.printStackTrace()

            }
        }

        valid_licence_linear = findViewById(R.id.valid_licence_linear)
        ll_valid_till = findViewById(R.id.ll_valid_till)
        databaseHelper = DatabaseHelper(this)

        if (Flag) {
            binding.dlTextTitlle.text = "DL Details with Alerts"

        }


        setDLDetails()

        mDlViewModel.dlVirtualDocUpdateSuccess.observe(this) {

            if (it.statusCode == "VTLD001") {
                mDlViewModel.getDlDetailsServiceV3(
                    dl_data.dlobj.dlLicno.toString().trim(),
                    sutils.changedateformat1(dl_data.bioObj.bioDob.toString().trim()), this
                )
            } else {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }

            }
        }

        mDlViewModel.dlVirtualDocUpdateError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            shareDiloge(
                this, session.getPrefsData(
                    LanguageConstants.unable_update_dl,
                    "Unable to update the Virtual DL, Please try after some time"
                )

            )
        }
    }


    private fun setupDLDetails(mDldetobj: DldetobjX) {
        try {
            //   Log.e("Dl",getDlDetailsJSON(mDldetobj).toString())
            qrBmp = generateQrCode(
                encrypt(
                    getDlDetailsJSON(mDldetobj),
                    APIController.getInstance().EcQr001()
                )
            )!!

            val icon = BitmapFactory.decodeResource(resources, R.drawable.bc1)
            val resized = Bitmap.createScaledBitmap(icon, 80, 80, true)
            val bmp1: Bitmap =
                drawTextToBitmap(this, mergeBitmaps(qrBmp, resized), "DL No : $dlNumber")
            qrImg.setImageBitmap(bmp1)
        } catch (e: java.lang.Exception) {
            Toast.makeText(
                applicationContext,
                getString(R.string.qr_generate_failed),
                Toast.LENGTH_LONG
            ).show()

        }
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


    private fun getDlDetailsJSON(mDldetobj: DldetobjX): String? {
        val parentJSON: JSONObject?
        return try {
            parentJSON = JSONObject()
            parentJSON.put("t", 1) // 1 for DL
            parentJSON.put("dn", dlNumber)
            parentJSON.put("on", mDldetobj.bioObj.bioFullName)
            parentJSON.put("fn", mDldetobj.bioObj.bioSwdFname)
            parentJSON.put("a1", mDldetobj.bioObj.bioPermAdd1)
            parentJSON.toString()
        } catch (e: JSONException) {
            e.printStackTrace()
            null
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
            null
        }

    }


    fun decodeBase64Bitmap(encodedImage: String?): Bitmap? {
        try {
            val decodedString = Base64.decode(encodedImage, Base64.DEFAULT)
            return BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
        } catch (e: Exception) {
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

    fun shareDiloge(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )

        txt_dialog.text = message

        /*when (message) {
            "Unable to update the Virtual DL, Please try after some time!" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_unbl_upd_dl, "Unable to update the Virtual DL, Please try after some time!")
            }
            "Virtual DL successfully updated!" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_virt_dl_succ, "Virtual DL Successfully updated!")
            }

        }*/

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }

    @SuppressLint("SetTextI18n")
    fun setDLDetails() {

        try {
            mDldetobj = databaseHelper.getDLDetails()
            if (mDldetobj.bioObj.bioFullName != null) {
                ownerName.text = mDldetobj.bioObj.bioFullName
            } else {
                ownerName.text = "NA"
            }

            if (mDldetobj.bioObj.bioSwdFullName != null) {
                relationName.text = mDldetobj.bioObj.bioSwdFullName
            } else {
                relationName.text = "NA"
            }

            if (!DashUtils.is_Null(mDldetobj.dlobj?.dlOldLicno)) {
                binding.drivinglicOldnametxt.text = mDldetobj.dlobj?.dlOldLicno
            } else {
                binding.dloldlinear.visibility = View.GONE
            }

            if (mDldetobj.dlobj.dlIssuedt != null) {
                issueDate.text = sutils.dateformatSarthi(mDldetobj.dlobj.dlIssuedt.toString())
            } else {
                issueDate.text = "NA"
            }

            if (mDldetobj.bioObj.bioDob != null) {
                dobText.text = sutils.dateformatSarthi(mDldetobj.bioObj.bioDob)
            } else {
                dobText.text = "NA"
            }

            if (mDldetobj.bioObj.bioBloodGroup != null) {
                bloodGroup.text = mDldetobj.bioObj.bioBloodGroup.trim()
            } else {
                bloodGroup.text = "NA"
            }

            if (mDldetobj.bioObj.bioMobileNo != null)
            {
                binding.mobileTxt.text = maskMobileNumber(mDldetobj.bioObj.bioMobileNo)
            } else {
                binding.mobileTxt.text = "NA"
            }


            if (!DashUtils.is_Null(mDldetobj.dlobj.omRtoFullname)) {
                rtoNameText.text = mDldetobj.dlobj.omRtoFullname
            } else if (!DashUtils.is_Null(mDldetobj.dlobj.olaName)) {
                rtoNameText.text = mDldetobj.dlobj.olaName
            } else {

            }

            if (!DashUtils.is_Null(mDldetobj.dlobj.omRtoFullname)) {
                rtoName.text = mDldetobj.dlobj.dlRtoCode
            }

            if (mDldetobj.dlobj.dlNtValdtoDt == null) {
                ll_valid_till.visibility = View.GONE
            } else {
                ll_valid_till.visibility = View.VISIBLE

                if (DashUtils.is_ValidDate(mDldetobj.dlobj.dlNtValdtoDt.toString()) && DashUtils.checkisvalidate(
                        mDldetobj.dlobj.dlNtValdtoDt.toString()
                    ) && Flag == true
                ) {
                    var validity_text =
                        checkExpireBeforeAfter(mDldetobj.dlobj.dlNtValdtoDt.toString())
                    changeColor(validity_text, validTill)
                } else {
                    validTill.text =
                        sutils.dateformatSarthi(mDldetobj.dlobj.dlNtValdtoDt.toString())

                }
            }

            if (mDldetobj.dlobj.dlTrValdtoDt == null) {
                valid_licence_linear.visibility = View.GONE
            } else {
                valid_licence_linear.visibility = View.VISIBLE

                if (DashUtils.is_ValidDate(mDldetobj.dlobj.dlTrValdtoDt.toString()) && DashUtils.checkisvalidate(
                        mDldetobj.dlobj.dlTrValdtoDt.toString()
                    ) && Flag == true
                ) {
                    var validity_text =
                        checkExpireBeforeAfter(mDldetobj.dlobj.dlTrValdtoDt.toString())
                    changeColor(validity_text, transportValididty)
                } else {
                    transportValididty.text =
                        sutils.dateformatSarthi(mDldetobj.dlobj.dlTrValdtoDt.toString())

                }
            }

            if (mDldetobj.bioImgObj?.biPhoto == null) {
                owner_image.setImageResource(R.drawable.ic_no_pic)
            } else {
                owner_image.setImageBitmap(decodeBase64Bitmap(mDldetobj.bioImgObj?.biPhoto))
            }

            if (mDldetobj.dlobj.dlStatus != null) {
                if (mDldetobj.dlobj.dlStatus == "A" || mDldetobj.dlobj.dlStatus == "Active") {
                    dlStatusTxt.text = "Active"
                    dlStatusTxt.setTextColor(Color.GREEN)
                } else if (mDldetobj.dlobj.dlStatus == "V") {
                    dlStatusTxt.text = "ACTIVE"
                    dlStatusTxt.setTextColor(Color.GREEN)
                } else if (mDldetobj.dlobj.dlStatus == "C" || mDldetobj.dlobj.dlStatus == "Cancelled") {
                    dlStatusTxt.text = "Cancelled"
                    dlStatusTxt.setTextColor(Color.RED)
                } else if (mDldetobj.dlobj.dlStatus == "Suspended" || mDldetobj.dlobj.dlStatus == "S") {
                    dlStatusTxt.text = "Suspended"
                    dlStatusTxt.setTextColor(Color.RED)
                } else if (mDldetobj.dlobj.dlStatus == "Rejected" || mDldetobj.dlobj.dlStatus == "R") {
                    dlStatusTxt.text = "Rejected"
                    dlStatusTxt.setTextColor(Color.RED)
                }
            }


            try {
                var vehicleClassCat: String = ""
                var dlcovs = mDldetobj.dlcovs
                for (item in dlcovs.indices) {
                    vehicleClassCat = vehicleClassCat + dlcovs[item].covabbrv + ", "
                }
                //   Log.e("vehicleClass -> ",vehicleClass)

                if (!DashUtils.is_Null(vehicleClassCat)) {
                    vehicleClass.text =
                        vehicleClassCat.trim().substring(0, vehicleClassCat.length - 2)
                }

            } catch (e: Exception) {

            }

            dlNumber = mDldetobj.dlobj.dlLicno
            dl_text.text = dlNumber
            if (mDldetobj != null) {
                setupDLDetails(mDldetobj)
            }
        } catch (error: Exception) {

        }


    }

    private fun languageData() {
        session = LanguageKeySession(this)
        binding.driverDetailsTitle.text =
            session.getPrefsData(LanguageKey.title_dl_hol_name, "Driving Licence Holder Name")
        binding.relationNameBadge.text =
            session.getPrefsData(LanguageKey.label_son_daug_wife, "Son / Daughter / Wife of")
        binding.issueDateBadge.text =
            session.getPrefsData(LanguageKey.label_dl_issue_date, "Issue Date")
        binding.validTillBadge.text =
            session.getPrefsData(LanguageKey.label_dl_lic_valid, "Licence Validity (Non Transport)")
        binding.textValidTransportLicence.text =
            session.getPrefsData(LanguageKey.label_lv_transport, "Licence Validity (Transport)")
        binding.dobBadge.text = session.getPrefsData(LanguageKey.label_dob, "Date of Birth")
        binding.bloodBadge.text = session.getPrefsData(LanguageKey.label_blood_group, "Blood Group")
        binding.rtoBadge.text =
            session.getPrefsData(LanguageKey.label_dl_lic_auth_code, "Licensing Authority (Code)")
        binding.vehicleClassBadge.text =
            session.getPrefsData(LanguageKey.label_rc_vehicle_class, "Vehicle Class")
        binding.rtoNameBadge.text =
            session.getPrefsData(LanguageKey.label_dl_lic_auth, "Licensing Authority")
        binding.tvDlNote.text = session.getPrefsData(
            LanguageKey.label_dl_note,
            "Note: This information for the Driving Licence is generated by mParivahan as per data provided by the issuing authority in the National Registry of Ministry of Road Transport and Highways.This document is valid as per the IT Act 2000 when used electronically."
        )

    }

    fun changeColor(change_color: String, textView: TextView) {
        //   Log.e("ChangeText", change_color)

        if (change_color.contains("Expired", true)) {
            textView.text = change_color
            textView.setTextColor(ContextCompat.getColor(this, R.color.danger))
        }

        if (change_color.contains("Expiring", true)) {
            textView.text = change_color
            textView.setTextColor(ContextCompat.getColor(this, R.color.vehicle_fit))
        }
    }


//    fun flag(flag1:Boolean)
//    {
//        if(!flag1)
//            relationName.setTextColor(ContextCompat.getColor(this, R.color.vehicle_fit)
//                    ownerName.setTextColor(ContextCompat.getColor(this, R.color.vehicle_fit))
//                    issueDate.setTextColor(ContextCompat.getColor(this, R.color.vehicle_fit))
//                    validTill.setTextColor(ContextCompat.getColor(this, R.color.vehicle_fit))
//            transportValididt.setTextColor(ContextCompat.getColor(this, R.color.vehicle_fit))
//                    bloodGroup.setTextColor(ContextCompat.getColor(this, R.color.vehicle_fit))
//
//            rtoName.setTextColor(ContextCompat.getColor(this, R.color.vehicle_fit))
//
//            rtoNameText.setTextColor(ContextCompat.getColor(this, R.color.vehicle_fit))
//
//            dobText.setTextColor(ContextCompat.getColor(this, R.color.vehicle_fit))
//
//            vehicleClass.setTextColor(ContextCompat.getColor(this, R.color.vehicle_fit))
//    }

    fun checkExpireBeforeAfter(d1: String?): String {
        try {
            val today = Date()
            @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("dd-MMM-yyyy")
            val date1 = sdf.parse(d1)
            if (date1.before(today)) {
                return "Expired on " + d1
            }
            if (date1.after(today)) {
                if (DashUtils.getdays(d1) > 30) {
                    return ""
                } else {
                    return "Expiring on " + d1
                }
            } else {
                return "Expired on " + d1
            }
        } catch (ex: ParseException) {
            ex.printStackTrace()

            return "Expiring on" + d1.toString()

        } catch (ex: java.lang.Exception) {
            ex.printStackTrace()

            //  Log.e("Error---test", d1.toString())
            return d1.toString()

        }
    }


    fun popUpMsgImpound(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )

        txt_dialog.text = message
        ///txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_seiz_doc_impod, "No Vehicle or Seizure Document impound against the searched RC number.")


        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }



    fun maskMobileNumber(mobileNumber:String):String
    {
        if (mobileNumber == null || mobileNumber.length < 10) {
            return "NA"
        }
        return "******" + mobileNumber.substring(mobileNumber.length - 4)
    }


}