package com.nic.mparivahan.VahanServices.VahanPaymentModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep

data class HpaDto(
    val appl_no: String,
    val fncr_add1: String,
    val fncr_add2: String,
    val fncr_add3: String,
    val fncr_district: Int,
    val fncr_name: String,
    val fncr_pincode: Int,
    val fncr_state: String,
    val from_dt: String,
    val off_cd: Int,
    val op_dt: String,
    val regn_no: String,
    val sr_no: Int,
    val state_cd: String
):Serializable