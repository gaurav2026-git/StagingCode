package com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal

import androidx.annotation.Keep

@Keep
data class VermitTypeModal(
    val permitTypeCode: Int = 0,
    val permitTypeDescr: String = "",
    val transportCatg: String = "",

)
