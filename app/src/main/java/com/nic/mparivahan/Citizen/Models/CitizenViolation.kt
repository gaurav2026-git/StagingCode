package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class CitizenViolation(
    val violCitizenId: Long,
    val violDistId: Int,
    val violGaddr: String,
    val violLatitude: String,
    val violLocation: String,
    val violLongitude: String,
    val violOffenceId: Int,
    val violRecordId: Int,
    val violRegnNo: String,
    val violRemarks: String,
    val violStateCd: String,
    val violStatus: Int,
    val violSubmittedAt: String,
    val violUpdatedAt: String,
    val violUpdatedBy: String
)