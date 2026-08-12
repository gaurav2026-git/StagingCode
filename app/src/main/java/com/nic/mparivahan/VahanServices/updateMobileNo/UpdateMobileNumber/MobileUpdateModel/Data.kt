package com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileUpdateModel

import androidx.annotation.Keep


@Keep
data class Data(
    val ownerDetailEntity: List<OwnerDetailEntity>?,
    val renderAdharDtls:Boolean,
    val vtOwnerIdentitificationEntity: List<VtOwnerIdentitificationEntity>?

)