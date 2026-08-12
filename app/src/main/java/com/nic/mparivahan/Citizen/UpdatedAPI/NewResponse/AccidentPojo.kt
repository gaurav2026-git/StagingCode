package com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse

import androidx.annotation.Keep

@Keep
data class AccidentPojo(
    var states: ArrayList<AccidentState>,
    var statusCode: String,
    var statusDesc: String
)