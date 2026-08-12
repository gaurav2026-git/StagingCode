package com.nic.mparivahan.Sos.SModle

import androidx.annotation.Keep


@Keep

data class MparRelation(
    val relId: Int,
    val relName: String,
    val relStatus: Int
)