package com.nic.mparivahan.VahanServices.AadharFaceVerification

import androidx.annotation.Keep

@Keep
data class DoEkycResponseModal(
    val aadhaarNo: String? = null,
    val address: String? = "",
    val code: String? = "",
    val dist: String? = null,
    val careOf: String? = "",
    val email: String? = "",
    val errorCode: String? = "",
    val landMark: String? = "",
    val localityIfAny: String? = "",
    val reason: String? = "",
    val status: String? = "",
    val subDist: String? = "",
    val xmlUID: String? = "",
    val dob: String? = null,
    val gender: String? = null,
    val house: String? = null,
    val name: String? = null,
    val phone: String? = null,
    val pht: String? = null,
    val pincode: String? = null,
    val postOffice: String? = null,
    val state: String? = null,
    val street: String? = null,
    val villageTownCity: String? = null,
    val vtcCode: String? = null
) :java.io.Serializable
