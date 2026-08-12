package com.nic.mparivahan.pmRahatPack.pojos

import androidx.annotation.Keep

@Keep
data class GroDetailsPojo(
    val mparStateGroList: ArrayList<MparStateGro>,
    val statusCode: String,
    val statusDesc: String
)