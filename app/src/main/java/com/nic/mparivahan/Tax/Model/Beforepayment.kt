package com.nic.mparivahan.Tax.Model

import androidx.annotation.Keep


@Keep
data class Beforepayment(
    var applNo: String? = "",
    var appl_no: String? = "",
    var deal_cd: String? = "",
    var finalTaxAmount: Double? = 0.0,
    var finalTaxFrom: String? = "",
    var finalTaxUpto: String? = "",
    var no_adv_units: Double? = 0.0,
    var off_cd: Int? = 0,
    var op_dt: String? = "",
    var ownerName: String? = "",
    var payMode: String? = "",
    var paymentMode: String? = "",
    var paymntCollectionBean: List<PaymntCollectionBean>,
    var previousAdjustment: Double? = 0.0,
    var pur_cd: Int? = 0,
    var rcptDate: String? = "",
    var rcptNo: String? = "",
    var rcpt_dt: String? = "",
    var regnNo: String? = "",
    var state_cd: String? = "",
    var status: String? = "",
    var taxBreakDetails: List<TaxBreakDetail>,
    var taxGroupDetails: List<TaxGroupDetail>,
    var taxMode: String? = "",
    var taxPurcdDesc: String? = "",
    var taxhead: String? = "",
    var totalAmount: Double? = 0.0,
    var totalPaybaleInterest: Double? = 0.0,
    var totalPaybalePenalty: Double? = 0.0,
    var totalPaybaleRebate: Double? = 0.0,
    var totalPaybaleSurcharge: Double? = 0.0,
    var totalPaybaleTax: Double? = 0.0,
    var totalPaybaleTax1: Double? = 0.0,
    var totalPaybaleTax2: Double? = 0.0,
    var userID: String? = "",
    var vtTaxFinalFine: Double? = 0.0,
    var vtTaxFinalTax: Double? = 0.0
)
{
    data class PaymntCollectionBean(
        var amount: Double? = 0.0,
        var bank_name: String? = "",
        var branch: String? = "",
        var dated: String? = "",
        var instrument: String? = "",
        var number: String? = "",
        var varidationMessage: String? = ""
    )

    data class TaxBreakDetail(
        var amount: Double? = 0.0,
        var amount1: Double? = 0.0,
        var amount2: Double? = 0.0,
        var applicationstatus: String? = "",
        var fine: Double? = 0.0,
        var g_TAX_UPTO: String? = "",
        var gamount: Double? = 0.0,
        var interest: Double? = 0.0,
        var pay_due_date: String? = "",
        var penalty: Double? = 0.0,
        var prv_ADJ: Double? = 0.0,
        var pur_CD: Double? = 0.0,
        var rcpt_dt: String? = "",
        var rebate: Double? = 0.0,
        var receipt_no: String? = "",
        var sr_no: Double? = 0.0,
        var surcharge: Double? = 0.0,
        var tax_EXAM_UPTO: String? = "",
        var tax_FROM: String? = "",
        var tax_HEAD: String? = "",
        var tax_MODE: String? = "",
        var tax_UPTO: String? = "",
        var tax_clear_upto: String? = "",
        var tax_from_date: String? = "",
        var tax_upto_date: String? = "",
        var transaction_no: String? = ""
    )

    data class TaxGroupDetail(
        var amount: Double? = 0.0,
        var amount1: Double? = 0.0,
        var amount2: Double? = 0.0,
        var applicationstatus: String? = "",
        var fine: Double? = 0.0,
        var g_TAX_UPTO: String? = "",
        var gamount: Double? = 0.0,
        var interest: Double? = 0.0,
        var pay_due_date: String? = "",
        var penalty: Double? = 0.0,
        var prv_ADJ: Double? = 0.0,
        var pur_CD: Int,
        var rcpt_dt: String? = "",
        var rebate: Double? = 0.0,
        var receipt_no: String? = "",
        var sr_no: Int,
        var surcharge: Double? = 0.0,
        var tax_EXAM_UPTO: String? = "",
        var tax_FROM: String? = "",
        var tax_HEAD: String? = "",
        var tax_MODE: String? = "",
        var tax_UPTO: String? = "",
        var tax_clear_upto: String? = "",
        var tax_from_date: String? = "",
        var tax_upto_date: String? = "",
        var transaction_no: String? = ""
    )
}