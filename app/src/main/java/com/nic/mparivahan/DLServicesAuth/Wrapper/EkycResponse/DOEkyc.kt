package com.nic.mparivahan.DLServicesAuth.Wrapper.EkycResponse

import android.os.Parcelable
import androidx.annotation.Keep
import kotlinx.parcelize.Parcelize
@Keep
@Parcelize
data class DOEkyc(
    val aadhaarNo: Int,
    val address: String? = null,
    val careOf: String ,
    val code: String,
    val dist: String,
    val dob: String,
    val email: String? = null,
    val errorCode: String? = null,
    val gender: String ,
    val house: String ,
    val landMark: String? = null,
    val localityIfAny: String,
    val name: String,
    val phone: Int ,
    val pht: String,
    val pincode: Int ,
    val postOffice: String? = null,
    val reason: String? = null,
    val state: String ,
    val status: String,
    val street: String? = null ,
    val subDist: String? = null,
    val villageTownCity: String,
    val vtcCode: String? = null,
    val xmlUID: String
): Parcelable