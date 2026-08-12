package com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfPermitSaveToDraftModel

import androidx.annotation.Keep


@Keep
data class Data(
    val allotmentOffice: String?,
    val applNo: String?,
    val authrizationUpto: String?,
    val entryStatus: String?,
    val flowSrno: Int,
    val ipAddress: String?,
    val officeCode: Int,
    val previousAuthrizationFrom: String?,
    val previousAuthrizationNo: String?,
    val previousAuthrizationUpto: String?,
    val previousIssueDate: String?,
    val previousPermitNo: String?,
    val purposeCode: Int?,
    val regnNo: String?,
    val stateCode: String?
):java.io.Serializable