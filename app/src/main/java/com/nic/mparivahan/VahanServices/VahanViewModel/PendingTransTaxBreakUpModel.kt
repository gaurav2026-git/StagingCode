package com.nic.mparivahan.VahanServices.VahanViewModel

import androidx.annotation.Keep

@Keep

data class PendingTransTaxBreakUpModel(
        val tax_pay_dobj: ArrayList<PendingTransTaxBreakListModel>,
        val renderChckBtn: Boolean,
        val renderFeeTable: Boolean,
        val renderTaxTable: Boolean
)
