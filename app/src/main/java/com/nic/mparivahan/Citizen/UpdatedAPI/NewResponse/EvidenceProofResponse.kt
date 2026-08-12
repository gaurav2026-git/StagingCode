package com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse

import androidx.annotation.Keep

@Keep
data class EvidenceProofResponse(
    val citizen_name: String,
    val date_time: String,
    val district_name: String,
    val genuine_flag: String,
    val location_address: String,
    val photo: String,
    val remarks: String,
    val state_code: String,
    val statusCode: String,
    val transaction_id: String,
    val vehicle_regn_no: String,
    val message: String,

)