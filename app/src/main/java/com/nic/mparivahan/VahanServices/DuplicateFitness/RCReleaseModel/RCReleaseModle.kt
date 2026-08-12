package com.nic.mparivahan.VahanServices.DuplicateFitness.RCReleaseModel

import androidx.annotation.Keep
import java.io.Serializable

@Keep
class RCReleaseModle(
    val applNo:String?,
    val approvedBy:String?,
    val cancelDt:String?,
    val fcSnoval:String?,
    val fcval:String?,
    val fileRefNo:String?,
    val offCd:Int?,
    val permitSnoval:String?,
    val permitval:String?,
    val purCd:String?,
    val rcSnoval:String?,
    val rcval:String?,
    val reasonval:String?,
    val regnNo:String?,
    val relApprovedBy:String?,
    val relFileRefNo:String?,
    val releaseDt:String?,
    val stateCd:String?,
    val surrDt:String?,
    val taxexemval:String?

): Serializable