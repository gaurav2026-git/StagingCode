package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class VoilationEvidenceModel(
    val evidenceType: String,
    val evidenceName: String,
    val evidenceVal: String
)
