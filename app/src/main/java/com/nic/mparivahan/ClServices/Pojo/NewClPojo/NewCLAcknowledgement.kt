package com.nic.mparivahan.ClServices.Pojo.NewClPojo

import androidx.annotation.Keep

@Keep
data class NewCLAcknowledgement(
    val applicantGender: String,
    val applicationDate: String,
    val applicationNo: String,
    val bloodGroup: String,
    val dateofBirth: String,
    val fatherName: String,
    val name: String
)