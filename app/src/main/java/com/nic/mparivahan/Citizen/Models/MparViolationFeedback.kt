package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class MparViolationFeedback(
    val feedbackCreatedAt: String,
    val feedbackId: Int,
    val feedbackRemarks: String,
    val feedbackViolationId: Int
)