package com.nic.mparivahan.DLServicesAuth.Model.SarathiCurrentState

import androidx.annotation.Keep

@Keep

data class CurrentStateSarathi(
    val states: List<State>,
    val statusCode: String,
    val statusDesc: String
)