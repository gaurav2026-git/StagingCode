package com.nic.mparivahan.Tax.Model

import androidx.annotation.Keep


@Keep
data class Afterpayment(
    val bank_CODE: String,
    val bank_FILE_NAME: String,
    val bankdesc: String,
    val cart_NAME: String,
    val cart_TRANS_DATE: String,
    val chassis: String,
    val deal_CD: String,
    val exceptionheader: String,
    val is_MULTIPLE_PAYMENT: String,
    val off_CD: Int,
    val off_descr: String,
    val owner_name: String,
    val pay_MODE: String,
    val pgidecyresp: String,
    val pgidesc: String,
    val pgiencyresp: String,
    val pur_CD: Int,
    val rcp_dt: String,
    val rcpt_AMT: Int,
    val rcpt_DT: String,
    val rcpt_NO: String,
    val rcpt_amt: Int,
    val regn_NO: String,
    val regn_date: String,
    val response_CODE: String,
    val return_RCPT_NO: String,
    val state_CD: String,
    val state_header: String,
    val status_DESC: String,
    val tax_FROM: String,
    val tax_MODE: String,
    val tax_UPTO: String,
    val trans_NO: String,
    val treasury_FLAG: String,
    val treasury_REF_NO: String,
    val vh_class: String
)