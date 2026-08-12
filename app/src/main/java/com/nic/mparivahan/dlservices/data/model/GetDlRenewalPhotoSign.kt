package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import java.io.Serializable

@Keep

data class DlPhotoStatusFinalReqeust(val requestBody: String, val param: String)

@Keep

data class DlPhotoStatus(var applNumber: String) {
    var dob: String = ""
    var stateCd: String = ""
    constructor(applNumber: String, dob: String, stateCd: String): this(applNumber){
        this.dob = dob
        this.stateCd = stateCd
    }
    override fun toString(): String {
        return "{\"applNumber\"=\"$applNumber\", \"dob\"=\"$dob\", \"stateCd\"=\"$stateCd\" }"
    }
}

@Keep

data class DlPhotoStatusResponse(val responseBody: String?, val param: String?)

@Keep

data class DlPhotoStatusDycryResponse(
    @field:SerializedName("responseMsg")
    val responseMsg: ResponseMsg? = null,

    @field:SerializedName("photoDto")
    val photoDto: PhotoDto? = null
): Serializable


@Keep

data class PhotoDto(
    @field:SerializedName("signature")
    val signature: String? = null,

    @field:SerializedName("photo")
    val photo: String? = null,

    ): Serializable