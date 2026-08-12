package com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class Data(
    val docList: ArrayList<Doclist>
):Serializable