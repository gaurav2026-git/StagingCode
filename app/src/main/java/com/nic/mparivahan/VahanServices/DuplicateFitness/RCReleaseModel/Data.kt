package com.nic.mparivahan.VahanServices.DuplicateFitness.RCReleaseModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class Data(
    val stateCd:String?,
    val offCd:Any?,
    val applNo:String?,
    val purCd:Any?,
    val regNo:String?,
    val releaseDt:String?,
    val relFileRefNo:String?,
    val relApprovedBy:String?,
    val relOpDt:Any?
    ): Serializable