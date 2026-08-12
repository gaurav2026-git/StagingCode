package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class MparCitizenViolationX(
    val violCitizenId: Int,
    val violDistId: Int,
    val violGaddr: String,
    val violLatitude: Double,
    val violLocation: String,
    val violLongitude: Double,
    val violOffenceId: Int,
    val violRecordId: Int,
    val violRegnNo: String,
    val violRemarks: String,
    val violStateCd: String,
    val violStatus: Int,
    val violSubmittedAt: String,
    val violUpdatedAt: String,
    val violUpdatedBy: Any
)