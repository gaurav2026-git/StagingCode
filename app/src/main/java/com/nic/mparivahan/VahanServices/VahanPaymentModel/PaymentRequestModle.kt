package com.nic.mparivahan.VahanServices.VahanPaymentModel

import androidx.annotation.Keep


@Keep

data class PaymentRequestModle(
    val appl_no: String,
    val channgeOfAdressDto: ChanngeOfAdressDto,
    val comp_cd: String?=null,
    val fir_dt: String?=null,
    val fir_no: String?=null,
    val idv: String?=null,
    val ins_from: String?=null,
    val ins_type: String?=null,
    val ins_upto: String?=null,
    val msg: String?=null,
    val off_cd: String?=null,
    val op_dt: String?=null,
    val police_station: String?=null,
    val policy_no: String?=null,
    val pur_cd: String?=null,
    val rcp_dt: String?=null,
    val rcpt_NO: String?=null,
    val rcpt_amt: String?=null,
    val reason: String?=null,
    val regn_no: String?=null,
    val state_cd: String?=null,
    val state_header: String?=null,
    val status: String?=null,
    val tax_mode: String?=null,
    val vh_class: String?=null
)

