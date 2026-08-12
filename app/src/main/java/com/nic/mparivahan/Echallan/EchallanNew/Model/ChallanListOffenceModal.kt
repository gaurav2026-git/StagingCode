package com.nic.mparivahan.Echallan.EchallanNew.Model

import android.os.Parcelable
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class ChallanListOffenceModal(
    @SerializedName("offenceName")
    val offenceName: String = "",
    @SerializedName("offenceId")
    val offenceId: Int = 0,
) : Parcelable
