package com.nic.mparivahan.Tax.Adapter.TaxModle

data class DotaxDetail(
    val amount1: Double,
    val cess: Double,
    val fine: Double,
    val gamount: Double,
    val interest: Double,
    val penalty: Double,
    val pur_CD: Long,
    val rebate: Double,
    val surcharge: Double,
    val tax_AMOUNT: Double,
    val tax_FROM: String,
    val tax_HEAD: String,
    val tax_MODE: String,
    val tax_UPTO: String,
    var taxBreakup:ArrayList<TaxBreakup>

)