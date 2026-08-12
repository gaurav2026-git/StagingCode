package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class GenerateUserVerify(
    val aadharNo: String?,
    val aadharType: String?,
    val chasiNo: String?,
    val did: String?,
    val eKYC: String?,
    val ipaddress: String?,
    val mid: String?,
    val mobileNo: String?,
    val otp: String?,
    val otpGenerated: Boolean,
    val purCd: List<String>,
    val regNo: String?,
    val stateCd: String?,
    val tid: String?,
    val txNo: String?,
    val userId: String?
):Serializable