package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel

import androidx.annotation.Keep
import com.nic.mparivahan.VahanEkyc.Wrapper.EkycResponse.Data
import com.nic.mparivahan.VahanServices.VahanMultiService.ErroModel.ApiMessage

@Keep
data class ErroMultiSelectionTO(
    val apiMessage: ApiMessage?,
    val `data`: Data?
)