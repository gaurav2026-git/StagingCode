package com.nic.mparivahan.VahanServices.HPA

import androidx.annotation.Keep
import java.io.Serializable
@Keep

data class HPAResModle(
    val appl_no: String,
    val fncr_add1: String,
    val fncr_add2: String,
    val fncr_add3: String,
    val fncr_district: Int,
    val fncr_name: String,
    val fncr_pincode: Int,
    val fncr_state: String,
    val from_dt: String,
    val hp_type: String,
    val off_cd: String?,
    val op_dt: String,
    val pur_cd: Int,
    val regn_no: String,
    val sr_no: Int,
    val state_cd: String,
    val aadhaartxno: String?

):Serializable