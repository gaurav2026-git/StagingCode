package com.nic.mparivahan.VahanServices.SpecialPermit

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.ApiMessage
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.Data
import java.io.Serializable

@Keep
data class SaveDraftSpPermitResponse(
    val apiMessage: ApiMessage?,
    val `data`: Data?
): Serializable
