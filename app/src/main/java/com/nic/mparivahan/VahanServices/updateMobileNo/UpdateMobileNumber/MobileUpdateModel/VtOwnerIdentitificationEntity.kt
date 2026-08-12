package com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileUpdateModel

import androidx.annotation.Keep


@Keep
data class VtOwnerIdentitificationEntity(
    val aadharNo: String?,
    val emailId: String?,
    val mobileNo: Long,
)