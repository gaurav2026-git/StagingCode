package com.nic.mparivahan.VahanServices.SpecialPermit

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.FeeModel.ApiMessage

@Keep
data class SpecialPermitDetail(
    val apiMessage: ApiMessage?,
    val data: SpPermitData,
)
