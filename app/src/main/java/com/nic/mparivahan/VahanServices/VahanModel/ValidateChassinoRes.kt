package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class ValidateChassinoRes(
    val c_pincode: Int?,
    val c_state: String?,
    val c_state_name: String?,
    val chasi_no: String?,
    val errorcode: String?,
    val errorDesc: String?,


    )