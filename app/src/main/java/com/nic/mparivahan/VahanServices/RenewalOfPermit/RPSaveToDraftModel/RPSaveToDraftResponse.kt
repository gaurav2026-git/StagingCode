package com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftModel

import androidx.annotation.Keep


@Keep
data class RPSaveToDraftResponse(
    val apiMessage: ApiMessage,
    val `data`: Data
):java.io.Serializable