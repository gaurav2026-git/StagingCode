package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep


@Keep
data class MparCitizenUserX(
    val ctzCreatedAt: String,
    val ctzDispName: String,
    val ctzEmail: String,
    val ctzImage: String,
    val ctzMobile: String,
    val ctzMpinStatus: Boolean,
    val ctzRecordId: Long,
    val ctzStateCd: String,
    val ctzStatus: Int,
    val ctzToken: String,
    val ctzTokenAt: String,
    val ctzUpdatedAt: String
)