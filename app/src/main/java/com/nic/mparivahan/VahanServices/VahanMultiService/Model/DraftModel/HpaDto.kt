package com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel

import androidx.annotation.Keep

@Keep
data class HpaDto(
    val appl_no: String? = "",
    val fncr_add1: String? = "",
    val fncr_add2: String? = "",
    val fncr_add3: String? = "",
    val fncr_district: Int? = 0,
    val fncr_name: String? = "",
    val fncr_pincode: Int? = 0,
    val fncr_state: String? = "",
    val from_dt: String? = "",
    val hp_type: String? = "",
    val off_cd: Int? = 0,
    val op_dt: String? = "",
    val pur_cd: Int? = 0,
    val regn_no: String? = "",
    val sr_no: Int? = 0,
    val state_cd: String? = ""
):java.io.Serializable