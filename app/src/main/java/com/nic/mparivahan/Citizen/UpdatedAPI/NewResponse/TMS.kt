package com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse

import androidx.annotation.Keep

@Keep
data class TMS(
    val accident_datetime: String?,
    val accident_location: String?,
    val approval_status: String?,
    val district: String?,
    val hospital_name: String?,
    val patient_details: String?,
    val police_contact: String?,
    val state: String?,
    val statusCode: String?,
    val pending_time: String?,
    val generated_on: String?,
    val case_severity: String?,
    val tmspatientid: Int?
)