package com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse

import androidx.annotation.Keep

@Keep

data class UpdateApiResponse(
    var statusCode : String,
    var statusDesc : String,
    var data : String
)
