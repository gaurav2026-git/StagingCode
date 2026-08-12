package com.nic.mparivahan.dlservices.sarathiStateApi

import androidx.annotation.Keep

@Keep

data class SarathiStatePojo(
    val StateMaster: List<StateMaster>,
    val status_code: String,
    val status_desc: String
)