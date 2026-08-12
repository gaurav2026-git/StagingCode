package com.nic.mparivahan.ProfileDetails.StateUpdate

import androidx.annotation.Keep

@Keep
data class MparCitizenUser(
    val ctzCreatedAt: String,
    val ctzDispName: String,
    val ctzEmail: String,
    val ctzImage: Any,
    val ctzMobile: String,
    val ctzMpinStatus: Boolean,
    val ctzRecordId: Long,
    val ctzStateCd: String,
    val ctzStatus: Int,
    val ctzUpdatedAt: String
)