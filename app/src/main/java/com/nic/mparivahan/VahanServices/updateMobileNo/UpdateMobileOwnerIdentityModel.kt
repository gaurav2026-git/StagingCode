package com.nic.mparivahan.VahanServices.updateMobileNo

import androidx.annotation.Keep


@Keep

data class UpdateMobileOwnerIdentityModel(
    var  mobile_no : String,
    var email_id: String,
    var aadhar_no: String,
)
