package com.nic.mparivahan.LLServices.editlearnerlicence.ModalData

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class CovDetailsModal(

    @field:SerializedName("covCode")
    val covCode : Int ,

    @field:SerializedName("cov")
    val cov: String = ""
): Parcelable
