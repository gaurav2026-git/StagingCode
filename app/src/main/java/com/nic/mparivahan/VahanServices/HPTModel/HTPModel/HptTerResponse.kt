package com.nic.mparivahan.VahanServices.HPTModel.HTPModel

import androidx.annotation.Keep
import java.io.Serializable

@Keep

data class HptTerResponse(
    val appl_no: String,
    val fncr_add1: String,
    val fncr_add2: String,
    val fncr_add3: String,
    val fncr_district: Int,
    val fncr_district_descr: String,
    val fncr_name: String,
    val fncr_pincode: Int,
    val fncr_state: String,
    val fncr_state_name: String,
    val fncr_taluk: Int,
    val fncr_taluk_descr: String,
    val fncr_village: Int,
    val fncr_village_descr: String,
    val from_dt: String,
    val from_dt_descr: String,
    val hp_type: String,
    val hp_type_descr: String,
    val off_cd: String,
    val op_dt: String,
    val pur_cd: Int,
    val regn_no: String,
    val sr_no: Int,
    val state_cd: String,
    val term_dt: String,
    val term_dt_descr: String,
    val upto_dt: String,
    val upto_dt_descr: String,
    val aadhaartxno: String?
):Serializable