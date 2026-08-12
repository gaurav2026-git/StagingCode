package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class GetCitizenDetails(
    val mparCitizenUser: MparCitizenUser,
    val statusCode: String,
    val statusDesc: String
):Serializable