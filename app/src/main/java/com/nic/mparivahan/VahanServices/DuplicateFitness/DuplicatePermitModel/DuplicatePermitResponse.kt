package com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class DuplicatePermitResponse(
    val `data`: DataX?,
    val apiMessage:ApiMessage?

): Serializable