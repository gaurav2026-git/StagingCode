package com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.ApiMessage
import java.io.Serializable

@Keep
data class SaveDraftPermitResponse(
    val apiMessage: ApiMessage?,
    val `data`: DraftPermitDataModal?
) : Serializable
