package com.nic.mparivahan.pmRahatPack.pojos

import androidx.annotation.Keep

@Keep
data class Nodal(
    val mparStateNodalList: ArrayList<MparStateNodal>,
    val statusCode: String,
    val statusDesc: String
)