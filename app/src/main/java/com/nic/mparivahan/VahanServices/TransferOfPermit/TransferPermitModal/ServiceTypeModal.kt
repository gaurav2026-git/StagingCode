package com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal

import androidx.annotation.Keep

@Keep
data class ServiceTypeModal(
    val serviceCode: Int = 0,
    val serviceDescription: String = "",
    val acFitted: String = ""
)
