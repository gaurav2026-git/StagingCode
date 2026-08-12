package com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerSaveToDraftAAdhar.TOSaveToDraftModelAadhar.ApiMessage

@Keep
data class MultiServiceBeforePaymentResponse(
    val apiMessage: ApiMessage,
    val data: MultiBeforePaymentResponse
) : java.io.Serializable
