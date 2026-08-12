package com.nic.mparivahan.dlservices.DupChangeAdd.DupChangeAddModel

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import java.io.Serializable


@Keep

data class ServicesRequested(
    @field:SerializedName("513")
    val `513`: String,

    @field:SerializedName("515")
    val `515`: String
) : Serializable