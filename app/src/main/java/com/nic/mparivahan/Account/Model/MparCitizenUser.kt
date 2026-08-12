package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep
import java.io.Serializable


@Keep

data class MparCitizenUser(
    val ctzCreatedAt: String?,
    val ctzDispName: String?,
    val ctzEmail: String?,
    val ctzImage: Any?,
    val ctzMobile: String?,
    val ctzMpinStatus: Boolean,
    val ctzRecordId: Long,
    val ctzStateCd: String?,
    val ctzStatus: Int,
    val ctzUpdatedAt: String?
):Serializable