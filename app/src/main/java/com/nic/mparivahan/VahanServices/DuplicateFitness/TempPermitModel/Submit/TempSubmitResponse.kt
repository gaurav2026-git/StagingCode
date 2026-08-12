package com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit

import androidx.annotation.Keep

@Keep
data class TempSubmitResponse(
    val apiMessage: ApiMessage?,
    val `data`: Data?
):java.io.Serializable