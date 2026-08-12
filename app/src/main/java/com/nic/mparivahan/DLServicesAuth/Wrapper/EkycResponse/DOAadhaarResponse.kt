package com.nic.mparivahan.DLServicesAuth.Wrapper.EkycResponse

import android.os.Parcelable
import androidx.annotation.Keep
import kotlinx.parcelize.Parcelize
@Keep
@Parcelize
data class DOAadhaarResponse(
    val biodeviceinfo: String,
    val dOAuthOTP: DOAuthOTP,
    val dOEkyc: DOEkyc,
    val finalxml: String,
    val pur_cd: Int,
    val reason: String,
    val regn_no: String,
    val status: String,
    val txnNo: String
): Parcelable