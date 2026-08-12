package com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel

import androidx.annotation.Keep


@Keep
data class DuplicatePermitRe(
    val applNo: String,
    val docList: String,
    val doclist: ArrayList<Doclist>,
    val firDate: String,
    val firNumber: String,
    val offCd: Int,
    val pmtNo: String,
    val policeStation: String,
    val prjname: String,
    val purCd: Int,
    val reason: String,
    val reasonTxt: String,
    val regnNo: String,
    val stateCd: String,
    val status: String,
    val updatedOn: String
)