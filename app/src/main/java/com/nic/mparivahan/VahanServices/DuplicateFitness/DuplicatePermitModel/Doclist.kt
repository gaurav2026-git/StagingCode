package com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class Doclist(
    val descr: String,
    val docId: String
):Serializable