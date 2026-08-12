package com.nic.mparivahan.dlservices.data.repo.hillpackage

import androidx.annotation.Keep

@Keep
data class HillTrResponse(
    val HZDriMaster: ArrayList<HZDriMaster>,
    val status_code: String,
    val status_desc: String
)