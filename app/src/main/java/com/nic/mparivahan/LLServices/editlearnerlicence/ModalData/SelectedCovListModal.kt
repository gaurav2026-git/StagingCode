package com.nic.mparivahan.LLServices.editlearnerlicence.ModalData

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class SelectedCovListModal(
    @field:SerializedName("selectedCovCode")
    val selectedCovCode: Int ,

    @field:SerializedName("selectedcov")
    val selectedcov: String = ""
): Parcelable
