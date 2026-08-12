package com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfPermitSaveToDraftModel

import androidx.annotation.Keep


@Keep
data class RenewalOfPermitSaveToDraftResponse(
    val apiMessage: ApiMessage?,
    val `data`: Data?
):java.io.Serializable