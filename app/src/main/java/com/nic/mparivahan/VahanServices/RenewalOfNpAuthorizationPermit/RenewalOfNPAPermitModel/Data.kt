package com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitModel

import androidx.annotation.Keep

@Keep

data class Data(
    val allotmentOffice: String,
    val authorizationUpto: String,
    val perviousAuthNo: String,
    val previousAuthFrom: String,
    val previousAuthUpto: String,
    val previousIssueDate: String,
    val previousPermitNo: String,
    val purposeCode: Int,
    val regnNo: String
)