package com.nic.mparivahan.VahanServices.DuplicateFitness.RCSurrenderModle

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class RcSurrenderResModel(
    val apiMessage: ApiMessage,
    val `data`: Data
): Serializable