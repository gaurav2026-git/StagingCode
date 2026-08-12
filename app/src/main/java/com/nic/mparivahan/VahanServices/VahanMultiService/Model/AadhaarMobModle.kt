package com.nic.mparivahan.VahanServices.VahanMultiService.Model

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class AadhaarMobModle(
    val apiMessage: ApiMessageX,
    val `data`: DataX
):Serializable