package com.nic.mparivahan.VahanEkyc.Wrapper.EkycResponse

import androidx.annotation.Keep


@Keep
data class DOAadhaarResponse(
    val biodeviceinfo: String,
    val dOAuthOTP: DOAuthOTP,
    val dOEkyc: DOEkyc?,
    val finalxml: String,
    val pur_cd: Int,
    val reason: String,
    val regn_no: String,
    val status: String,
    val txnNo: String
):java.io.Serializable