package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class MparCitizenAccidentX(
    val accdCitizenId: Int,
    val accdDistId: Int,
    val accdGaddr: String,
    val accdLatitude: Double,
    val accdLocation: String,
    val accdLongitude: Double,
    val accdRecordId: Int,
    val accdRegnNo: String,
    val accdRemarks: String,
    val accdStateCd: String,
    val accdStatus: Int,
    val accdSubmittedAt: String,
    val accdUpdatedAt: String,
    val accdUpdatedBy: String
)