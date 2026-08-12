package com.nic.mparivahan.Dl.Model

import androidx.annotation.Keep
import java.io.Serializable
@Keep

data class TransReqObj(
    val olaCode: String,
    val olaOffName: String,
    val trAbbr: String,
    val trApplno: Int,
    val trCovcd: Int,
    val trEntrydt: String,
    val trName: String,
    val trSlNo: Int,
    val trTrCd: Int,
    val trVisitNo: Int
):Serializable