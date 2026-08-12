package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import java.io.Serializable

@Keep

data class Vtpucc(
    val pucc_from: String?,
    val pucc_no: String?,
    val pucc_upto: String?,
):Serializable