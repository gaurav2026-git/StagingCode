package com.nic.mparivahan.Sos.SModle

import androidx.annotation.Keep


@Keep

data class MparSosContacts(
    val soscCreatedAt: String,
    val soscCtzId: Int,
    val soscMobile: String,
    val soscName: String,
    val soscRecordId: Int,
    val soscRelation: Int,
    val soscStatus: Int,
    val soscUpdatedAt: String
)