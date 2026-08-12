package com.nic.mparivahan.LLServices.editlearnerlicence.ModalData

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class LLRefDetailsModal(

    @field:SerializedName("llLicenceNo")
    val llLicenceNo: String = "",

    @field:SerializedName("llCovsAbbr")
    val llCovsAbbr: String = "",

    @field:SerializedName("llEquiCovsAbbrv")
    val llEquiCovsAbbrv: String = "",

    @field:SerializedName("llRefRTOCode")
    val llRefRTOCode: String = "",

    @field:SerializedName("llIssuedDate")
    val llIssuedDate: String = "",

    @field:SerializedName("llValidUpto")
    val llValidUpto: String = "",
): Parcelable
