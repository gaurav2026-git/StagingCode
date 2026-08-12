package com.nic.mparivahan.VahanEkyc.Wrapper.EkycResponse

import androidx.annotation.Keep


@Keep
data class Data(
    val aadharNo: String,
    val aadharType: String,
    val chasiNo: String,
    val dOAadhaarResponse: DOAadhaarResponse,
    val eKYC: String,
    val ipaddress: String,
    val lastFourMobileNumber: String,
    val mobileNo: String,
    val otp: String,
    val otpGenerated: Boolean,
    val purCd: List<String>,
    val regNo: String?,
    val stateCd: String,
    val txNo: String,
    val userId: String
):java.io.Serializable