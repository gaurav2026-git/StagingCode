package com.nic.mparivahan.VahanServices.DuplicateFitness.RCReleaseModel

import androidx.annotation.Keep


@Keep
data class ApiMessage(
    val developerMessage: String?,
    val message: String?,
    val statusCode: Int?
)