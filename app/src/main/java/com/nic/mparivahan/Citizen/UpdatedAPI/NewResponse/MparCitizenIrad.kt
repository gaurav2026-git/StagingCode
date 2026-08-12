package com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse

import androidx.annotation.Keep

@Keep
data class MparCitizenIrad(
    val iradCitizenId: Int,
    val iradCitizenName: String,
    val iradCreatedAt: String,
    val iradDateTime: String,
    val iradDistId: Int,
    val iradDistName: String,
    val iradLatitude: Double,
    val iradLocationAddress: String,
    val iradLongitude: Double,
    val iradRecordId: Int,
    val iradRegnNo: String,
    val iradRemarks: String,
    val iradStateCd: String,
    val iradStatus: String,
    val iradTransactionId: String,
    val iradUpdatedAt: String
)