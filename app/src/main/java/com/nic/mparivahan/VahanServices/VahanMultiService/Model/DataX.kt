package com.nic.mparivahan.VahanServices.VahanMultiService.Model

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class DataX(
    val aadharAuth: String?,
    val mobileAuth: String?,
    val biometricAuth: String?
):Serializable