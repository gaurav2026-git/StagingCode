package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class VahanApplDisposeSuccessModel(

    val state_cd: String,
    val off_cd: String,
    val regn_no: String?,
    val mobile_no: String?,
    val chasi_no : String?,
    val eng_no : String?,
    val state_name : String?,
    val owner_name : String?,
    val developerMessage : String = "",

)
