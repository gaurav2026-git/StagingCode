package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import java.io.Serializable

@Keep

data class ChaangeOfAddressStatus(
    val action_cd: String,
    val action_code: String,
    val appl_no: String,
    val c_add1: String,
    val c_add2: String,
    val c_add3: String,
    val c_district: String,
    val c_pincode: String,
    val c_state: String,
    val facelessmessge: String,
    val flow_slno: String,
    val from_dt: String,
    val messege: String,
    val off_cd: String,
    val op_dt: String,
    val p_add1: String,
    val p_add2: String,
    val p_add3: String,
    val p_district: String,
    val p_pincode: String,
    val p_state: String,
    val pur_cd: String,
    val regn_no: String,
    val state_cd: String,
    val state_header: String,
    val aadhaartxno: String?

): Serializable