package com.nic.mparivahan.VahanServices.DuplicateFitness.RCSurrenderModle

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class Data(
    val applNo: String,
    val approvedBy: Any,
    val fc: Any,
    val fcSno: Any,
    val fileRefNo: Any,
    val offCd: Int,
    val opDt: String,
    val permit: Any,
    val permitSno: Any,
    val purCd: Int,
    val rc: Any,
    val rcSno: Any,
    val reason: Any,
    val regnNo: String,
    val stateCd: String,
    val surrDt: String,
    val taxexem: Any
): Serializable