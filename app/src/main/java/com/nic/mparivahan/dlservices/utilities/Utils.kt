package com.nic.mparivahan.dlservices.utilities

import android.app.Activity
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.provider.OpenableColumns
import android.util.Base64
import android.util.Log
import android.webkit.MimeTypeMap
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.dlservices.lib.AES
import java.io.*
import java.lang.reflect.Type
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.*

const val LOG_TAG = "dl_renewal_logging"

val MPARIVHAN = "NextGen mParivahan"
val OKAY = "OK"

val DMS_URL_FOR_IMAGE = NapixCons.getimageViewUrl() + "dms-sarthi/search-dms?applno="
val mKey = NapixCons.getsarthiKey()
const val EXTRA_ST_SIGN_APPNO = "dl_st_appl_ackno_no"
const val EXTRA_ST_SIGN_DOB = "dl_st_appl_ackno_no_dob"
const val EXTRA_ST_DL_DETAILS = "dl_st_dl_details_obj"
const val SERVICE_RENEWAL_OF_DL = "Renewal of DL"
const val SERVICE_CHANGE_OF_ADDRESS_DL = "Change of Address in DL"
const val SERVICE_DUBLICATE_OF_DL = "Issue of Duplicate DL"
const val SERVICE_ABS_OF_DL = "DL Extract"
const val SERVICE_REPLACE_OF_DL = "Replacement of DL"
const val SERVICE_IDP_OF_DL = "International Driving Permit"
const val HILL_REGION_DL = "Endorsement to Drive in Hill Region"
const val DOB_CHANGE_DL = "Change of Date of Birth in DL"
const val DOB_CHANGE_Name = "Change of Name in DL"
const val RE_VALIDATION_OF_DL = "RE-VALIDATION OF EXPIRED DL"
const val CHANGE_PHOTO_SIGNATURE = "Change of Photo & Signature in DL"

const val EXTRA_DL_SERVICE_CODE = "EXTRA_DL_SERVICE_CODE"


const val EXTRA_DL_RNEWAL_FEE_URL = "dl_renewal_fee_url"

const val DL_RENEWAL_CURRENT_ADDRESS = "dl-renewal-current-address"
const val DL_RENEWAL_PERMANENT_ADDRESS = "dl-renewal-permanent-addressx"

var DOC_TYPE_DL = "2"
var DOC_TYPE_VIRTUAL_DL = "1"
var PHONE_TYPE = "ANDROID"

fun dateformatSarthi(date: String): String {
    try {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            var odt = OffsetDateTime.parse(date);
            var dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy", Locale.ENGLISH);
            var date_string = dtf.format(odt)
            return date_string
        } else {
            return date

        }
    } catch (e: Exception) {
        e.printStackTrace()
        return ""

    }

}

fun formatdate(fdate: String?): String? {
    var datetime: String? = null
    val inputFormat: DateFormat = SimpleDateFormat("yyyy-MM-dd")
    val d = SimpleDateFormat("dd-MM-yyyy")
    try {
        val convertedDate: Date = inputFormat.parse(fdate)
        datetime = d.format(convertedDate)
    } catch (e: ParseException) {
    }
    return datetime
}

fun formatdate(fdate: String?, inFormType: String, outFormType: String): String? {
    var datetime: String? = null
    val inputFormat: DateFormat = SimpleDateFormat(inFormType)
    val d = SimpleDateFormat(outFormType)
    try {
        val convertedDate: Date = inputFormat.parse(fdate)
        datetime = d.format(convertedDate)
    } catch (e: ParseException) {
    }
    return datetime
}

fun getfileType(context: Context, uri: Uri): String {
    val cR = context.contentResolver
    val mime = MimeTypeMap.getSingleton()
    return mime.getExtensionFromMimeType(cR.getType(uri)).toString()
}

fun getfileName(context: Context, uri: Uri): String {
    val returnCursor = context.contentResolver.query(uri!!, null, null, null, null)
    val nameIndex = returnCursor!!.getColumnIndex(OpenableColumns.DISPLAY_NAME)
    returnCursor.moveToFirst()
    return returnCursor.getString(nameIndex)
}

fun ConvertToString(context: Context, uri: Uri?): String {

    val uriString = uri.toString()
  //  Log.e("uriString", uriString)

    var document = ""
    var finalDocument = ""
    try {
        //val `in` = uri?.let { context.contentResolver.openInputStream(it) }
        val bytes = getBytes(uri, context)
        document = Base64.encodeToString(bytes, Base64.DEFAULT)
        finalDocument = document.replace("\n", "").replace("\r", "")
    } catch (e: java.lang.Exception) {
        e.printStackTrace()
    }
    return finalDocument
}

fun ConvertPdfToString(context: Context, uri: Uri?): String {
        val file = File(uri?.path)
        try {
            val `is`: InputStream? = uri?.let { context.getContentResolver().openInputStream(it) }
            val bytesArray = `is`?.available()?.let { ByteArray(it) }
            `is`?.read(bytesArray)
            val document = Base64.encodeToString(bytesArray, Base64.DEFAULT)
            val finalDocument = document.replace("\n", "").replace("\r", "")
            System.out.println(finalDocument)
            return finalDocument
        } catch (e: FileNotFoundException) {
            e.printStackTrace()
        } catch (e: IOException) {
            e.printStackTrace()
        }
    return ""
}

@Throws(IOException::class)
fun getBytes(uri: Uri?, context: Context): ByteArray {
    var bytes = ByteArray(0)
    val file_name: String = SarRealPathUtil.getPathFromUri(context, uri)
    val file = File(file_name)
    val fis = FileInputStream(file)
    val bos = ByteArrayOutputStream()
    val buf = ByteArray(1024)
    try {
        var readNum: Int
        while (fis.read(buf).also { readNum = it } != -1) {
            bos.write(buf, 0, readNum) //no doubt here is 0
            bytes = bos.toByteArray()
        }
    } catch (ex: IOException) {
    }
    return bytes
}


fun comp(image: Bitmap): String {
    val baos = ByteArrayOutputStream()
    image.compress(Bitmap.CompressFormat.JPEG, 100, baos)
    if (baos.toByteArray().size / 1024 > 800) { //1M,BitmapFactory.decodeStream
        baos.reset() //baosbaos
        image.compress(Bitmap.CompressFormat.JPEG, 50, baos) //50%baos
    } //  w ww  . j av a 2 s. com
    var isBm = ByteArrayInputStream(
        baos.toByteArray()
    )
    val newOpts = BitmapFactory.Options()
    //options.inJustDecodeBounds true
    newOpts.inJustDecodeBounds = true
    var bitmap = BitmapFactory.decodeStream(isBm, null, newOpts)
    newOpts.inJustDecodeBounds = false
    val w = newOpts.outWidth
    val h = newOpts.outHeight
    //800*480
    val hh = 800f //800f
    val ww = 480f //480f
    //
    var be = 1 //be=1
    if (w > h && w > ww) { //
        be = (newOpts.outWidth / ww).toInt()
    } else if (w < h && h > hh) { //
        be = (newOpts.outHeight / hh).toInt()
    }
    if (be <= 0) be = 1
    newOpts.inSampleSize = be //
    //options.inJustDecodeBounds false
    isBm = ByteArrayInputStream(baos.toByteArray())
    bitmap = BitmapFactory.decodeStream(isBm, null, newOpts)
    return compressImage(bitmap) //
}

fun compressImage(image: Bitmap?): String {
    var imageString: String? = null
    val baos = ByteArrayOutputStream()
    image!!.compress(Bitmap.CompressFormat.JPEG, 70, baos) //100baos
    var options = 100
    while (baos.toByteArray().size / 1024 > 100) { //100kb,
        baos.reset() //baosbaos
        image.compress(Bitmap.CompressFormat.JPEG, options, baos) //options%baos
        options -= 10 //10
    }

    val imageBytes = baos.toByteArray()
    imageString = Base64.encodeToString(imageBytes, Base64.DEFAULT)
    imageString = imageString.replace("\n", "").replace("\r", "")
    return imageString
}

fun checkCameraPermission(activity: Activity): Boolean {
    val sdkVersion = Build.VERSION.SDK_INT
    // if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && Build.VERSION.SDK_INT<Build.VERSION_CODES.S)
/*
    if (sdkVersion>=Build.VERSION_CODES.S)
    {
        return true
    }
*/

    if (CheckPermission.checkIsMarshMallowVersion() && !CheckPermission.checkCameraPermission(activity) )
    {
        CheckPermission.requestCameraPermission(activity, CheckPermission.RC_CAMERA_PERMISSION)
        return false
    }

    return true
}

fun checkCameraPermissionForScanner(activity: Activity): Boolean {

    if (CheckPermission.checkIsMarshMallowVersion() && !CheckPermission.checkCameraPermission(activity) )
    {
        CheckPermission.requestCameraPermission(activity, CheckPermission.RC_CAMERA_PERMISSION)
        return false
    }

    return true
}
fun checkStoragePermission(activity: Activity): Boolean {
    val sdkVersion = Build.VERSION.SDK_INT
    if(sdkVersion >= Build.VERSION_CODES.S)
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

fun bitmap(base64: String): Bitmap? {
    val decodedString: ByteArray = Base64.decode(base64, Base64.DEFAULT)
    val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
    return decodedByte
}

fun base64(bitmap: Bitmap?): String {
    val baos = ByteArrayOutputStream()
    bitmap?.compress(Bitmap.CompressFormat.JPEG, 30, baos)
    val imageByte: ByteArray = baos.toByteArray()
    var imgString = Base64.encodeToString(imageByte, Base64.DEFAULT)
    imgString = imgString.replace("\n", "").replace("\r", "")
    return imgString
}

fun <T> getPayload(payloadClass: Class<T>?, response: String?): T {
    val gson = Gson()
    return gson.fromJson(response, payloadClass)
}

fun <T> getPayloadAsList(listType: Type?, response: String?): List<T>? {
    var listType = listType
    val gson = Gson()
    listType = object : TypeToken<List<T>?>() {}.type
    return gson.fromJson(response, listType)
}

fun getRandomIntegerBetweenRange(min: Double, max: Double): Int {
    val x = (Math.random() * (max - min + 1)).toInt() + min
    return x.toInt()
}

fun generateRandomKey(randomNumber: Int): String {
    val dKey = mKey.substring(0, mKey.length - 5)
    return dKey + randomNumber
}

fun encriptedRandomNum(randomNumber: Int): String? {
    return AES.encrypt(randomNumber.toString(), mKey)
}

fun encriptedBody(request: String, key: String): String? {
    return AES.encrypt(request, key)
}

fun decriptedBody(request: String, key: String): String {
    val serverSideRandomNum = AES.decrypt(request, mKey)
    val challanKey2 = serverSideRandomNum + key.substring(5)
    return challanKey2
}

fun decriptedBodyForAI(request: String): String {
    val serverSideRandomNum = AES.decrypt(request, mKey)
    val challanKey2 = mKey.substring(0, mKey.length - 5) + serverSideRandomNum
    return challanKey2
}
