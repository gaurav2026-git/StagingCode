package com.nic.mparivahan.ClServices.Pojo

import androidx.annotation.Keep

@Keep
data class ClServiceAckknowledgement(
    val applicationDate: String,
    val applicationNo: String,
    val dateofBirth: String,
    val fatherName: String,
    val name: String
)