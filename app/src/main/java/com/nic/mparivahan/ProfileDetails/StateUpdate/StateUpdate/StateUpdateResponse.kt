package com.nic.mparivahan.ProfileDetails.StateUpdate

import androidx.annotation.Keep

@Keep
data class StateUpdateResponse(
    val mparCitizenUser: MparCitizenUser,
    val statusCode: String,
    val statusDesc: String
)