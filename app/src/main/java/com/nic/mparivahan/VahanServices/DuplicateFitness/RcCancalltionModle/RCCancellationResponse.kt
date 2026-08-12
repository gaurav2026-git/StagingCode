package com.nic.mparivahan.VahanServices.DuplicateFitness.RcCancalltionModle

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class RCCancellationResponse(
    val apiMessage: ApiMessage,
    val `data`: Data
): Serializable