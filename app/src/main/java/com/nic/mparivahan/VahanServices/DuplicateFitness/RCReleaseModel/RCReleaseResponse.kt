package com.nic.mparivahan.VahanServices.DuplicateFitness.RCReleaseModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class RCReleaseResponse(
    val apiMessage: ApiMessage?,
    val `data`: Data?
): Serializable