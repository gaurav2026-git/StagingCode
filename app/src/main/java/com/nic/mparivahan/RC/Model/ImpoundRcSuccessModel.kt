package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep


@Keep

data class ImpoundRcSuccessModel(

    val status : Int,
    val message : String,
    val result : ArrayList<ImpoundRcResultModel> = ArrayList()
)
