package com.nic.mparivahan.VahanEkyc

import android.os.Parcelable
import androidx.annotation.Keep
import com.nic.mparivahan.VahanEkyc.AadharModle.DOAuthOTP
import com.nic.mparivahan.VahanEkyc.AadharModle.DOEkyc
import kotlinx.parcelize.Parcelize

@Keep

class Aadarkyc {

    @Keep
    class DOAuthOTP
    {
        var mobileverify: Boolean? = false
        var status: String? = " "
        var last_four_mobile: String? = " "
        val actionErrorCode: String=" "
        val email: String=" "
        val errorCode: String=""
        val reason: String=" "
        val uidtkn: String=""
    }
    @Keep
    @Parcelize
    class DOEkyc
        (
        var name: String? = "",
        var localityIfAny: String? = "",
        var house: String? = "",
        var street: String? = "",
        var state: String? = "",
        var pincode: String? = "",
        var dist: String? = "",
        var aadhaarNo: Int  = 0,
        var careOf: String = "",
        var code: String="",
        var dob: String = "",
        var gender: String="",
        var landMark: String = "",
        var phone: Int = 0,
        var pht: String = "",
        var status: String = "",
        var villageTownCity: String = "",
        var xmlUID: String = "",
        var subDist : String = ""
    ): Parcelable

    @Keep
    class DoAadhaarResponse
    {
        var finalxml: String? = null
        var reason: String? = null
        var status: String? = null
        var txnNo: String? = null
        var dOAuthOTP: DOAuthOTP? = null
        var dOEkyc: DOEkyc? = null
    }


    @Keep
    class Response
    {
        var responseBody: String? = null
        var doAadhaarResponse: DoAadhaarResponse? = null
    }
}