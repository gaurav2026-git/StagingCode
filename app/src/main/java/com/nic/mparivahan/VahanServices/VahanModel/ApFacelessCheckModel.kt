package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep

@Keep

data class  ApFacelessCheckModel(
    val aadhaaraddresspermanent: Boolean,
    val auth_signtaure_fornon_indv_vehicle: Boolean,
    val buyer_exactname: Boolean,
    val buyer_prcnt_match: Any,
    val careof_name: Boolean,
    val exactname: Boolean,
    val facelesswithaadharonly: String?,
    val partial_match: Int,
    val self_name: Boolean,
    val state_cd: String,
    val updatemoballowonadharfailed: Boolean
)