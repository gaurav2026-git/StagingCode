package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class ResultBulk(
    val accusedName: String,
    val amount: Int,
    val challanDate: String,
    val challanDocNo: String,
    val challanNo: String,
    val challanPlace: String,
    val departType: String,
    val dlNo: String,
    val offCd: String,
    val offenceIds: List<Int>,
    val offences: List<Offence>,
    val officeCode: String,
    val ownerName: String,
    val paymentStatus: String,
    val stateCd: String,
    val statusTxt: String,
    val trafficPolice: String,
    val userType: String,
    var isSelected: Boolean = false
)