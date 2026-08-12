package com.nic.mparivahan.Citizen.Models

data class GetAccidentFeedbacks(
    val mparAccidentFeedbacks: ArrayList<MparAccidentFeedback>,
    val statusCode: String,
    val statusDesc: String
)