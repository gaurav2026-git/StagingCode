package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVModel

import androidx.annotation.Keep

@Keep
data class AlertReqBeforePayment(
    val aadhaartxno: String?,
    val aadharauth: String?,
    val appl_no: String?,
    val application_status: Boolean,
    val off_cd: String,
    val pur_cd: String,
    val regn_no: String,
    val state_cd: String,
    val status: String
):java.io.Serializable