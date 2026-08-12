package com.nic.mparivahan.DLServicesAuth.Model.GetCurrentRTO

import androidx.annotation.Keep

@Keep

data class CurrentRTO(
    val RtosMaster: List<RtosMaster>,
    val status_code: String,
    val status_desc: String
)