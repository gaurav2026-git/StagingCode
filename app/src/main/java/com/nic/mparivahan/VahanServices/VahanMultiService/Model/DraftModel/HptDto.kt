package com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel

import androidx.annotation.Keep

@Keep
data class HptDto(
    val appl_no: String? = "",
    val fncr_add1: String? = "",
    val fncr_add2: String? = "",
    val fncr_add3: String? = "",
    val fncr_district: Int? = 0,
    val fncr_district_descr: String? = "",
    val fncr_name: String? = "",
    val fncr_pincode: Int? = 0,
    val fncr_state: String? = "",
    val fncr_state_name: String? = "",
    val fncr_taluk: Int? = 0,
    val fncr_taluk_descr: String? = "",
    val fncr_village: Int? = 0,
    val fncr_village_descr: String? = "",
    val from_dt: String? = "",
    val from_dt_descr: String? = "",
    val hp_type: String? = "",
    val hp_type_descr: String? = "",
    val off_cd: Int? = 0,
    val op_dt: String? = "",
    val pur_cd: Int? = 0,
    val regn_no: String? = "",
    val sr_no: Int? = 0,
    val state_cd: String? = "",
    val term_dt: String? = "",
    val term_dt_descr: String? = "",
    val upto_dt: String? = "",
    val upto_dt_descr: String? = ""
):java.io.Serializable