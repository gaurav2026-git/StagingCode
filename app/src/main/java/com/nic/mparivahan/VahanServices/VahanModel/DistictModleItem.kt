package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class DistictModleItem(
    val descr: String,
    val dist_cd: Int,
    val state_cd: String
)