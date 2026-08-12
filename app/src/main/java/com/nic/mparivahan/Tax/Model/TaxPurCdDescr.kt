package com.nic.mparivahan.Tax.Model

import androidx.annotation.Keep


@Keep
data class TaxPurCdDescr(
    val Pur_code: String,
    val descr: String,
    val listTaxModes: ArrayList<TaxModes>
    )