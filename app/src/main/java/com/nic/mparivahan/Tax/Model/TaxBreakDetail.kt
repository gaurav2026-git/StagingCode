package com.nic.mparivahan.Tax.Model

import androidx.annotation.Keep


@Keep
data class TaxBreakDetail(
    val amount: Double,
    val amount1: Double,
    val amount2: Double,
    val applicationstatus: String,
    val fine: Double,
    val g_TAX_UPTO: Any,
    val gamount: Double,
    val interest: Double,
    val pay_due_date: Any,
    val penalty: Double,
    val prv_ADJ: Int,
    val pur_CD: Int,
    val rcpt_dt: String,
    val rebate: Double,
    val receipt_no: Any,
    val sr_no: Int,
    val surcharge: Double,
    val tax_EXAM_UPTO: String,
    val tax_FROM: String,
    val tax_HEAD: String,
    val tax_MODE: String,
    val tax_UPTO: String,
    val tax_clear_upto: String,
    val tax_from_date: String,
    val tax_upto_date: String,
    val transaction_no: String
)