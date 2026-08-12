package com.nic.mparivahan.ClServices.Pojo

import androidx.annotation.Keep

@Keep
data class GetClPojo(
    val address: String,
    val cl_No: String,
    val cl_Status: String,
    val dob: String,
    val erormsg: String,
    val errorcd: Int,
    val father_Name: String,
    val issuing_authority: String,
    val mobile_No: String,
    val name: String,
    val old_CL_No: String,
    val photo: String,
    val signature: String,
    val state: String,
    val validity: String
)