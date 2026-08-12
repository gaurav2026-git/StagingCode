package com.nic.mparivahan.Tax.Model

import androidx.annotation.Keep

@Keep
data class TaxModes(
    val descr: String?,
    val tax_mode: String?
)