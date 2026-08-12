package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep

@Keep

data class FormDetailsSuccessModel(
    var renForm22 : Boolean,
    var renForm25 : Boolean,
    var renForm26 : Boolean,
    var renForm28 : Boolean,
    var renForm29 : Boolean,
    var renForm30 : Boolean,
    var renForm31 : Boolean,
    var renForm32 : Boolean,
    var renForm33 : Boolean,
    var renForm34 : Boolean,
    var renForm35 : Boolean,
    var renForm36 : Boolean,
    var pur_cd : Int,
    var rcpt_no: String,
    var renderForm14: Boolean,
    val errorcode: String?,
    val errorDesc: String?,

    )
