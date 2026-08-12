package com.nic.mparivahan.ProfileDetails.Model

import androidx.annotation.Keep


@Keep
data class CitizenprofileInfo(
    val cpBloodGrp: String,
    val cpCreatedAt: String,
    val cpCtzId: Int,
    val cpDob: String,
    val cpGender: String,
    val cpHeight: Int,
    val cpRecordId: Int,
    val cpUpdatedAt: String,
    val cpWeight: Int
)