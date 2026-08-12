package com.nic.mparivahan.VahanServices.DRcModle

import androidx.annotation.Keep
import java.io.Serializable
@Keep

data class dulicateRcResponseModle(
    val appl_no: String?,
    val channgeOfAdressDto: Any?,
    val comp_cd: Int,
    val duprcDto: DuprcDto?,
    val fir_dt: String?,
    val fir_no: String?,
    val hpaDto: Any?,
    val hptDto: Any?,
    val idv: Int,
    val ins_from: String?,
    val ins_type: Int,
    val ins_upto: String?,
    val msg: String?,
    val nocDto: Any?,
    val off_cd: String?,
    val op_dt: String?,
    val police_station: String?,
    val policy_no: String?,
    val pur_cd: Int,
    val rcp_dt: String?,
    val rcpt_NO: String?,
    val rcpt_amt: Int,
    val reason: String?,
    val regn_no: String?,
    val state_cd: String?,
    val state_header: String?,
    val status: String?,
    val tax_mode: String?,
    val vh_class: Int,
    val aadhaartxno: String?

):Serializable