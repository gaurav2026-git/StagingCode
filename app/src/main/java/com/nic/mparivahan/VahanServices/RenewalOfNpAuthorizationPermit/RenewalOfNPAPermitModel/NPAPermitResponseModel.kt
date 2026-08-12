package com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitModel


import androidx.annotation.Keep

@Keep

data class NPAPermitResponseModel(
    val apiMessage: ApiMessage,
    val `data`: Data
)