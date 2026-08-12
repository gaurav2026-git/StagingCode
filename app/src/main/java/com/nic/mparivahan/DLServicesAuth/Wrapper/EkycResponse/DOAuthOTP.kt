package com.nic.mparivahan.DLServicesAuth.Wrapper.EkycResponse

import android.os.Parcelable
import androidx.annotation.Keep
import kotlinx.parcelize.Parcelize
@Keep
@Parcelize
data class DOAuthOTP(
    val actionErrorCode: String,
    val email: String,
    val errorCode: String,
    val last_four_mobile: String,
    val mobileverify: Boolean,
    val reason: String,
    val status: String,
    val uidtkn: String
): Parcelable