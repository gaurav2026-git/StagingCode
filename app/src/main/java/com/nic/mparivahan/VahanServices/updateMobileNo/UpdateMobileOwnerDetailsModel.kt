package com.nic.mparivahan.VahanServices.updateMobileNo

import androidx.annotation.Keep


@Keep

data class UpdateMobileOwnerDetailsModel(
    var  state_cd : String,
    var state_name: String,
    var regn_no: String,
    var owner_name: String
)
