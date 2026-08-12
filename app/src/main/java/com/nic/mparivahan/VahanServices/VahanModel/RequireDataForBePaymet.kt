package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class RequireDataForBePaymet(
    val bank_code: String,
    val off_cd: Int,
    val payment_mode: String,
    val rcpt_amt: Int,
    val rcpt_dt: String,
    val regn_no: String,
    val response_code: String,
    val return_rcpt_no: String,
    val rto_challan_dt: Any,
    val state_cd: String,
    val treasury_ref_no: Any,
    val vp_details_EntityById: VpDetailsEntityById
)