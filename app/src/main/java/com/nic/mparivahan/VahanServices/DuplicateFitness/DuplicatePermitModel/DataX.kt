package com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class DataX(
    val applNo: String?,
    val docList: String?,
    val doclist: ArrayList<DoclistXX>,
    val firDate: Long,
    val firNumber: String?,
    val offCd: Int,
    val pmtNo: String?,
    val policeStation: String?,
    val purCd: Int,
    val reason: String?,
    val reasonTxt: String?,
    val regnNo: String?,
    val stateCd: String?,
    val status: String?,
    val updatedOn: String?
): Serializable