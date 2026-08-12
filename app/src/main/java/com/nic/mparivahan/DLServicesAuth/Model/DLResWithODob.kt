package com.nic.mparivahan.DLServicesAuth.Model

import androidx.annotation.Keep


@Keep

data class DLResWithODob(
    val bioObj: BioObj,
    val dbLoc: String,
    val dlcovs: List<Dlcov>,
    val dlobj: Dlobj,
    val errorcd: Int
)