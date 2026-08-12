package com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi

import androidx.annotation.Keep
import java.io.Serializable

@Keep

data class UserFullDetails(
    var dOAuthOTP: String,
    var dOEkyc: DOEkycX,
    var ekyid: String,
    var finalxml: String,
    var reason: String,
    var status: String,
    var txnNo: String
): Serializable