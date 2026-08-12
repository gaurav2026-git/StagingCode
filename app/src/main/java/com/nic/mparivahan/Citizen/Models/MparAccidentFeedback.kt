package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class MparAccidentFeedback(
    val feedbackAccidentId: Int,
    val feedbackCreatedAt: String,
    val feedbackId: Int,
    val feedbackRemarks: String
)