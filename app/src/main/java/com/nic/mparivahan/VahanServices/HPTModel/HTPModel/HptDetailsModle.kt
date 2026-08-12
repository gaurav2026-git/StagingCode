package com.nic.mparivahan.VahanServices.HPTModel.HTPModel

import androidx.annotation.Keep

@Keep

data class HptDetailsModle(
    val fncr_add1: String? = " ",
    val fncr_add2: String?=" ",
    val fncr_add3: String?= " ",
    val fncr_district: String?=" ",
    val fncr_name: String?=" ",
    val fncr_pincode: String,
    val fncr_state: String,
    val from_dt: String?=" ",
    val hp_type: String,
    val op_dt: String,
    val vTHypthEntityByid: VTHypthEntityByid
)