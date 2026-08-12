package com.nic.mparivahan.VahanServices.VahanPaymentModel

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVModel.ApiMessage

@Keep
data class BeforePaymentNewResModal(
    val data: BeforePaymentNewData,
    val apiMessage: ApiMessage,
)
