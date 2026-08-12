package com.nic.mparivahan.VahanEkyc.Wrapper.EkycResponse

import androidx.annotation.Keep

@Keep
data class DOEkyc(
    val aadhaarNo: Long,
    val address: String?,
    val careOf: String?,
    val code: String?,
    val dist: String?,
    val dob: String?,
    val email: String?,
    val errorCode: String?,
    val gender: String?,
    val house: String?,
    val landMark: String?,
    val localityIfAny: String?,
    val name: String?,
    val phone: Int,
    val pht: String?,
    val pincode: Int,
    val postOffice: String?,
    val reason: String?,
    val state: String?,
    val status: String?,
    val street: String?,
    val subDist: String?,
    val villageTownCity: String?,
    val vtcCode: String?,
    val xmlUID: String?
):java.io.Serializable