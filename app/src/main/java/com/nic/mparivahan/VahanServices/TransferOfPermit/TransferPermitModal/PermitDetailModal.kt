package com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.FeeModel.ApiMessage

@Keep
data class PermitDetailModal(
    val apiMessage: ApiMessage?,
    val data: PermitDetailDataModal,
)
