package com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi

import androidx.annotation.Keep
import java.io.Serializable

@Keep

data class DOEkycX(
    val aadhaarNo: Int,
    val careOf: String,
    val careOfType: String,
    val code: String,
    val dist: String,
    val dob: String,
    val email: String,
    val errorCode: String,
    val gender: String,
    val house: String,
    val landMark: String,
    val localityIfAny: String,
    val name: String,
    val phone: Int,
    val pht: String,
    val pincode: String,
    val postOffice: String,
    val reason: String,
    val state: String,
    val status: String,
    val street: String,
    val subDist: String,
    val villageTownCity: String,
    val vtcCode: String,
    val xmlUID: String
): Serializable