package com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel

import androidx.annotation.Keep

@Keep
data class ChanngeOfAdressDto(
    val action_cd: Int? = 0,
    val action_code: Int? = 0,
    val appl_no: String? = "",
    val c_add1: String? = "",
    val c_add2: String? = "",
    val c_add3: String? = "",
    val c_district: Int? = 0,
    val c_pincode: Int? = 0,
    val c_state: String? = "",
    val facelessmessge: String? = "",
    val flow_slno: Int? = 0,
    val from_dt: String? = "",
    val messege: String? = "",
    val off_cd: Int? = 0,
    val op_dt: String? = "",
    val p_add1: String? = "",
    val p_add2: String? = "",
    val p_add3: String? = "",
    val p_district: Int? = 0,
    val p_pincode: Int? = 0,
    val p_state: String? = "",
    val pur_cd: Int? = 0,
    val regn_no: String? = "",
    val state_cd: String? = "",
    val state_header: String? = ""
):java.io.Serializable