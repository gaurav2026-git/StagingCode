package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class tp(
    val action_cd: Int,
    val appl_no: String,
    val channgeOfAdressDto: Any,
    val chassis: Any,
    val comp_cd: Any,
    val duplicateRCDto: Any,
    val fir_dt: Any,
    val fir_no: Any,
    val flow_slno: Int,
    val hpadto: Any,
    val hptdto: Any,
    val idv: Any,
    val ins_from: Any,
    val ins_type: Any,
    val ins_upto: Any,
    val messege: Any,
    val nocDobj: Any,
    val off_cd: Int,
    val off_descr: String,
    val op_dt: Any,
    val owner_name: String,
    val payment_mode: String,
    val police_station: Any,
    val policy_no: Any,
    val pur_cd: Int,
    val rcp_dt: Long,
    val rcpt_NO: String,
    val rcpt_amt: Double,
    val rcpt_dt: Long,
    val reason: Any,
    val regn_date: String,
    val regn_no: String,
    val response_code: String,
    val serviceDto: Any,
    val state_cd: String,
    val state_header: String,
    val status: String,
    val status_desc: String,
    val tax_mode: Any,
    val treasury_REF_NO: Any,
    val vh_class: String
)