package com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftModel

import androidx.annotation.Keep

@Keep

data class RPSaveToDraftModel(
    val applNo: String,
    val authDateUpto: String,
    val authDatefrom: String,
    val authNo: String,
    val chassisNo: String,
    val domainCd: Int,
    val goodsToCarry: String,
    val ipAddress: String,
    val jorneyPurpose: String,
    val offCd: Int,
    val opDt: String,
    val parking1: String,
    val pmtCatg: Int,
    val pmtNo: String,
    val pmtType: Int,
    val purCd: List<Int>,
    val rcptNo: String,
    val regionCovered: String,
    val regnNo: String,
    val remarks1: String,
    val replaceDate: String,
    val serviceType: String,
    val stateCd: String,
    val validFrom: String,
    val validUpto: String
)