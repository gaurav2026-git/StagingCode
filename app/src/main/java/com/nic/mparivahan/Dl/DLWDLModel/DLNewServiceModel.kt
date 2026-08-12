package com.nic.mparivahan.Dl.DLWDLModel

import androidx.annotation.Keep

@Keep

data class DLNewServiceModel(
    val bioObj: BioObj,
    val dbLoc: String,
    val dlcovs: List<Dlcov>,
    val dlobj: Dlobj,
    val errorcd: Int
)