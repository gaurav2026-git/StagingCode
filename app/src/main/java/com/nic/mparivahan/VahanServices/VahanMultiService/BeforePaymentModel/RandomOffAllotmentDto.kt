package com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel

import androidx.annotation.Keep

@Keep
data class RandomOffAllotmentDto(
    val allotedOffcd: Int,
    val appl_no: String,
    val noofassigneduser: Int,
    val owner_offcd: Int,
    val pendingforVerify: Int,
    val regn_no: String,
    val state_cd: String,
    val valid: Boolean,
    val workpercentage: Int
):java.io.Serializable