package com.nic.mparivahan.VahanServices.HTPModel

import androidx.annotation.Keep

@Keep

data class VTHypthEntityByid(
    val off_cd: Int,
    val regn_no: String,
    val sr_no: Int,
    val state_cd: String
)