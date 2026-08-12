package com.nic.mparivahan.VahanServices.updateMobileNo

import androidx.annotation.Keep


@Keep

data class UpdateMobileUserDetails(

    var  renderAdharDtls : Boolean,
    var ownerDetailEntity : ArrayList<UpdateMobileOwnerDetailsModel>,
    var vtOwnerIdentitificationEntity: ArrayList<UpdateMobileOwnerIdentityModel>,
    var errorcode:String?,
    var errorDesc:String?
)
