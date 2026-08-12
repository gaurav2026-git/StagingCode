package com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel

import androidx.annotation.Keep


@Keep
data class DupfitDto(
    val appl_no: String,
    val fir_dt: String,
    val fir_no: Int,
    val off_cd: Int,
    val op_dt: String,
    val police_station: String,
    val pur_cd: Int,
    val reason: String,
    val regn_no: String,
    val state_cd: String
):java.io.Serializable