package com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class Durcdto(
    val appl_no: String? = "",
    val comp_cd: Int? = 0,
    val fir_dt: String? = "",
    val fir_no: String? = "",
    val idv: Int? = 0,
    val ins_from: String? = "",
    val ins_type: Int? = 0,
    val ins_upto: String? = "",
    val msg: String? = "",
    val off_cd: Int? = 0,
    val op_dt: String? = "",
    val police_station: String? = "",
    val policy_no: String? = "",
    val pur_cd: Int? = 0,
    val rcp_dt: String? = "",
    val rcpt_NO: String? = "",
    val rcpt_amt: Int? = 0,
    val reason: String? = "",
    val regn_no: String? = "",
    val state_cd: String? = "",
    val state_header: String? = "",
    val status: String? = "",
    val tax_mode: String? = "",
    val vh_class: Int? = 0
) : Serializable