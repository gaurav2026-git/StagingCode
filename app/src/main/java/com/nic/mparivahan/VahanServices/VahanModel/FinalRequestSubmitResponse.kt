package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class FinalRequestSubmitResponse(
    val appl_no: String,
    val channgeOfAdressDto: ChanngeOfAdressDto,
    val comp_cd: Int,
    val durcdto: Any,
    val fir_dt: Any,
    val fir_no: String,
    val hpaDto: Any,
    val hptDto: Any,
    val idv: Int,
    val ins_from: Any,
    val ins_type: Int,
    val ins_upto: Any,
    val msg: String,
    val nocDto: Any,
    val off_cd: Int,
    val op_dt: Any,
    val police_station: String,
    val policy_no: String,
    val pur_cd: Int,
    val rcp_dt: Any,
    val rcpt_NO: String,
    val rcpt_amt: Double,
    val reason: String,
    val regn_no: String,
    val state_cd: String,
    val state_header: String,
    val status: String,
    val tax_mode: String,
    val vh_class: Int,
    val application_status:Boolean


)