package com.nic.mparivahan.VahanServices.DuplicateFitness.RcCancalltionModle

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class Data(
    val applNo: String?,
    val approvedBy: String?,
    val cancelDt: Long?,
    val fileRefNo: String?,
    val offCd: Int,
    val opdt: Long?,
    val purCd: Int,
    val reason: String?,
    val regnNo: String?,
    val stateCd: String?
): Serializable