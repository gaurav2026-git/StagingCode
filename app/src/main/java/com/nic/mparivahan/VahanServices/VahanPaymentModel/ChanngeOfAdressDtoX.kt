package com.nic.mparivahan.VahanServices.VahanPaymentModel

import androidx.annotation.Keep

@Keep

data class ChanngeOfAdressDtoX(
    val action_cd: Int,
    val action_code: Int,
    val appl_no: String,
    val c_add1: String,
    val c_add2: String,
    val c_add3: String,
    val c_district: Int,
    val c_pincode: Int,
    val c_state: String,
    val facelessmessge: String,
    val flow_slno: Int,
    val from_dt: String,
    val messege: String,
    val off_cd: Int,
    val op_dt: String,
    val p_add1: String,
    val p_add2: String,
    val p_add3: String,
    val p_district: Int,
    val p_pincode: Int,
    val p_state: String,
    val pur_cd: Int,
    val regn_no: String,
    val state_cd: String,
    val state_header: String
)