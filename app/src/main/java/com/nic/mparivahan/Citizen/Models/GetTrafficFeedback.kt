package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class GetTrafficFeedback(
    val violationFeedbacks: ArrayList<MparViolationFeedback>,
    val statusCode: String,
    val statusDesc: String
)