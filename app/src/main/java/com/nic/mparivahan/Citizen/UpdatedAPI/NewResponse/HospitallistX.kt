package com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse

import androidx.annotation.Keep

@Keep
data class HospitallistX(
    val insurance:String?,
    val address:String?,
    val distance:String?,
    val lat:String?,
    val long:String?,
    val name:String?,
    val pincode:String?,
    val pmjay:String?,
    val type:String?
)