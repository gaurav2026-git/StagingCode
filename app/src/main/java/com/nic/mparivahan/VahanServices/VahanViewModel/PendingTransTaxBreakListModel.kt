package com.nic.mparivahan.VahanServices.VahanViewModel

import androidx.annotation.Keep


@Keep

data class PendingTransTaxBreakListModel(
        val state_cd: String,
        val off_cd: String,
        val totalAmount: Long,
        val regnNo : String,
        val finalTaxAmount: Long,
        val pur_cd: Int,
        val totalPaybaleTax : Long,
        val totalPaybalePenalty: Long,
        val totalPaybaleSurcharge : Long,
        val totalPaybaleRebate : Long,
        val totalPaybaleInterest : Long,
        val totalPaybaleTax1 : Long,
        val totalPaybaleTax2 : Long,
        val vtTaxFinalTax : Long,
        val previousAdjustment : Long,
        val no_adv_units: Int,
        val vtTaxFinalFine : Long,
        val taxPurcdDesc : String,
        val applNo: String
)
