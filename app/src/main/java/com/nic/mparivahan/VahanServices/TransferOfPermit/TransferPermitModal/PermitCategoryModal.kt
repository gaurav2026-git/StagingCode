package com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal

import androidx.annotation.Keep

@Keep
data class PermitCategoryModal(
    val stateCd: String = "",
    val permitCatgCode: Int = 0,
    val permitCatgDescr: String = "",
    val permitType: Int = 0,
    val pmtOfferFlag: Boolean = false,
)
