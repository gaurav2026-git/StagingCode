package com.nic.mparivahan.ClServices.Pojo

import androidx.annotation.Keep

@Keep
data class ServiceSubmitResponse(
    val ClServiceAckknowledgement: List<ClServiceAckknowledgement>,
    val applied_Service: String,
    val status_code: String,
    val status_desc: String
)