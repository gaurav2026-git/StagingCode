package com.nic.mparivahan.LLServices.editlearnerlicence.ModalData

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class LLDetailsModal(

    @field:SerializedName("bioId")
    val bioId: String = "",

    @field:SerializedName("allClassOfVehicles")
    val allClassOfVehicles : String = "",

    @field:SerializedName("LLRefDetails")
    val LLRefDetails: ArrayList<LLRefDetailsModal>? = null
): Parcelable
