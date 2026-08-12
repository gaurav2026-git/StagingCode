package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class UploadDataDto(
    val applno: String,
    val mandatoryList: List<Mandatory>,
    val nonUploadedList: List<NonUploaded>,
    val purposeCode: String,
    val purposeName: String,
    val state: String,
    val uploadedList: List<Uploaded>
)