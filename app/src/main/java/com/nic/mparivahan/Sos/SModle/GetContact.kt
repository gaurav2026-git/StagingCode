package com.nic.mparivahan.Sos.SModle

import androidx.annotation.Keep


@Keep

data class GetContact(
    val mparSosContact: ArrayList<MparSosContact>,
    val statusCode: String,
    val statusDesc: String
)