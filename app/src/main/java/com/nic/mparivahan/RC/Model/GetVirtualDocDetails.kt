package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class GetVirtualDocDetails(
    val mparCitizenDocInfo: ArrayList<MparCitizenDocInfo>,
    val statusCode: String,
    val statusDesc: String
): Serializable