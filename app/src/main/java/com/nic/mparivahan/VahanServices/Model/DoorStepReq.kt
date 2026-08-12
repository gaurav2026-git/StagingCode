package com.nic.mparivahan.VahanServices.Model

import androidx.annotation.Keep


@Keep
data class DoorStepReq(
    val applNo: String?,
    val authType: String,
    val officeCode: Int,
    val opDate: String,
    val purCd: ArrayList<Int>,
    val regnNo: String,
    val stateCode: String,
    val status: String,
    val userCode: Int
)