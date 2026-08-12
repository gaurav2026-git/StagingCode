package com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataModel


import androidx.annotation.Keep

@Keep

data class RPDataModel(
    val apiMessage: ApiMessage?,
    val `data`: Data?
):java.io.Serializable