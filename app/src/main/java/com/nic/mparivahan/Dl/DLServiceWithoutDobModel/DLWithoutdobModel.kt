package com.nic.mparivahan.Dl.DLServiceWithoutDobModel

import androidx.annotation.Keep


@Keep

data class DLWithoutdobModel(
    val bioImgObj: BioImgObj?,
    val bioObj: BioObj,
    val dbLoc: String,
    val dlcovs: List<Dlcov>,
    val dlobj: Dlobj,
    val errorcd: Int,
    val statusDesc:String?,
    val statusCode:String?
)