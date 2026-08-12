package com.nic.mparivahan.Tax.Model

import androidx.annotation.Keep


@Keep
data class CalculateTaxResponse(
    val applNo: Any,
    val appl_no: Any,
    val deal_cd: String,
    val finalTaxAmount: Double,
    val finalTaxFrom: String,
    val finalTaxUpto: String,
    val no_adv_units: Int,
    val off_cd: Int,
    val op_dt: Long,
    val ownerName: String,
    val payMode: Any,
    val paymentMode: String,
    val paymntCollectionBean: List<Any>,
    val previousAdjustment: Double,
    val pur_cd: Int,
    val rcptDate: Any,
    val rcptNo: Any,
    val rcpt_dt: Any,
    val regnNo: String,
    val state_cd: String,
    val status: Any,
    val taxBreakDetails: ArrayList<TaxBreakDetail>,
    val taxGroupDetails: ArrayList<TaxGroupDetail>,
    val taxMode: Any,
    val taxPurcdDesc: Any,
    val taxhead: Any,
    val totalAmount: Double,
    val totalPaybaleInterest: Double,
    val totalPaybalePenalty: Double,
    val totalPaybaleRebate: Double,
    val totalPaybaleSurcharge: Double,
    val totalPaybaleTax: Double,
    val totalPaybaleTax1: Double,
    val totalPaybaleTax2: Double,
    val userID: Any,
    val vtTaxFinalFine: Double,
    val vtTaxFinalTax: Double,
    val userChrg: Double,
    val totalTransactionChrg: Double
    )