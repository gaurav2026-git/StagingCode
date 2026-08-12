package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep


@Keep
data class AccidentReportDetails(
    val mparCitizenAccidents: ArrayList<MparCitizenAccident>,
    val statusCode: String,
    val statusDesc: String
)