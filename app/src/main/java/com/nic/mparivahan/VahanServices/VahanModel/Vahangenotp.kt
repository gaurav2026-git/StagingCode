package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class Vahangenotp(
    val apiMessage: ApiMessageXX,
    val `data`: DataX
):Serializable