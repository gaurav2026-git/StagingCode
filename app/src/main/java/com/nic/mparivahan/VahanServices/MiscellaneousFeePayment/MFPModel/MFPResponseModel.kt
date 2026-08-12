package com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPModel


import androidx.annotation.Keep

@Keep

data class MFPResponseModel(
    val apiMessage: ApiMessage?,
    val `data`: Data?
)