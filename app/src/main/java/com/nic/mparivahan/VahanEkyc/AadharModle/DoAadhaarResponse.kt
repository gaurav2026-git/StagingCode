package com.nic.mparivahan.VahanEkyc.AadharModle

import androidx.annotation.Keep
import com.nic.mparivahan.VahanEkyc.AadarkycVerify
import com.nic.mparivahan.VahanEkyc.Wrapper.EkycResponse.DOEkyc

@Keep
data class DoAadhaarResponse(
    val dOAuthOTP: AadarkycVerify.dOEkyc?,
    val dOEkyc: DOEkyc,
    val finalxml: String?,
    val regn_no: String?,
    val status: String?,
    var txnNo: String?,
    var pur_cd: Int?,
) : java.io.Serializable