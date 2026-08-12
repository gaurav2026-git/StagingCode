package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class DataX(
    val aadharNo: String,
    val aadharType: String,
    val applNo: Any,
    val chasiNo: String,
    val dOAadhaarResponse: Any,
    val eKYC: String,
    val ipaddress: String,
    val lastFourMobileNumber: Any,
    val mobileNo: String,
    val otp: String,
    val otpGenerated: Boolean,
    val purCd: List<String>,
    val regNo: String,
    val stateCd: String,
    val txNo: String,
    val userId: String
):Serializable