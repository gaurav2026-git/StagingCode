package com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi

import androidx.annotation.Keep

@Keep
data class DOEkyc(
    val aadhaarNo: Int,
    val careOf: String,
    val careOfType: String,
    val code: Any,
    val dist: String,
    val dob: String,
    val email: Any,
    val errorCode: Any,
    val gender: String,
    val house: Any,
    val landMark: String,
    val localityIfAny: String,
    val name: String,
    val phone: Int,
    val pht: String,
    val pincode: Int,
    val postOffice: String,
    val reason: Any,
    val state: String,
    val status: String,
    val street: Any,
    val subDist: Any,
    val villageTownCity: String,
    val vtcCode: Any,
    val xmlUID: String
)