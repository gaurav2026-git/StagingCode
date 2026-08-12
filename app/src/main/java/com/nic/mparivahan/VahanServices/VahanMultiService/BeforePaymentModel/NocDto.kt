package com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel

import androidx.annotation.Keep


@Keep
data class NocDto(
    val appl_no: String,
    val dispatch_no: String,
    val issue_date: String,
    val ncrb_ref: String,
    val new_own_name: String,
    val nocRetention: Boolean,
    val noc_dt: String,
    val noc_no: String,
    val off_cd: Int,
    val off_to: Int,
    val reason: Int,
    val regn_no: String,
    val rto_to: String,
    val state_cd: String,
    val state_to: String
):java.io.Serializable