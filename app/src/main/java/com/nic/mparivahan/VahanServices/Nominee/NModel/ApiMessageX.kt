package com.nic.mparivahan.VahanServices.Nominee.NModel


import androidx.annotation.Keep

@Keep

data class ApiMessageX(
    val developerMessage: String?,
    val message: String?,
    val statusCode: Int
)