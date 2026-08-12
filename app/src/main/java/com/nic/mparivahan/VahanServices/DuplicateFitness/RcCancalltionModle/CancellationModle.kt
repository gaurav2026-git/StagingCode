package com.nic.mparivahan.VahanServices.DuplicateFitness.RcCancalltionModle

import androidx.annotation.Keep


@Keep
data class CancellationModle(
    val applNo: String?,
    val  offCd: Int,
    val  purCd: Int,
    val  regnNo: String?,
    val  stateCd: String?,
    val  surrDt:String?,
    val  fileRefNo:String?,
    val  approvedBy:String?,
    val  reasonval :String?,
    val  rcval :String?,
    val  rcSnoval :String?,
    val  permitval :String?,
    val  permitSnoval :String?,
    val  fcval :String?,
    val  fcSnoval :String?,
    val  taxexemval :String?,
    val  releaseDt:String?,
    val  relFileRefNo:String?,
    val  relApprovedBy:String?,
    val  cancelDt:String?
    )