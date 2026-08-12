package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVModel.ApiMessage

@Keep
data class TalukaMainResponseModal(
    val data: TalukaDataResponseModal,
    val apiMessage: ApiMessage,
    )