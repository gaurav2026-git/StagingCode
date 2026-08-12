package com.nic.mparivahan.dlservices.newlearner.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
@Keep
data class CheckPhotoSignResponseModal(

    @field:SerializedName("photo")
    var photo: String = "",

    @field:SerializedName("signature")
    val signature : String = "",
)
