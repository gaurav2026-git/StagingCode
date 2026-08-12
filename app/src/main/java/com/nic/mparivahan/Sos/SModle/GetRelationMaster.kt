package com.nic.mparivahan.Sos.SModle

import androidx.annotation.Keep


@Keep

data class GetRelationMaster(
    val mparRelation: List<MparRelation>,
    val statusCode: String,
    val statusDesc: String
)