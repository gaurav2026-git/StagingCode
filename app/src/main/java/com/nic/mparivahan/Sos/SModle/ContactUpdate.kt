package com.nic.mparivahan.Sos.SModle

import androidx.annotation.Keep


@Keep

data class ContactUpdate(
    val mparSosContacts: MparSosContacts,
    val statusCode: String,
    val statusDesc: String
)