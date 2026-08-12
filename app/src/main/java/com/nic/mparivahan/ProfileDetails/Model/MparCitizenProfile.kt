package com.nic.mparivahan.ProfileDetails.Model

import androidx.annotation.Keep


@Keep
data class MparCitizenProfile(
    val cpBloodGrp: String,
    val cpCtzId: Int,
    val cpDob: String,
    val cpGender: String,
    val cpHeight: Int,
    val cpRecordId: Int,
    val cpWeight: Int
)