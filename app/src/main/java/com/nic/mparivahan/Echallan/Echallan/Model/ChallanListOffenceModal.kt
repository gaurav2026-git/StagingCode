package com.nic.mparivahan.Echallan.Echallan.Model

import android.os.Parcelable
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class ChallanListOffenceModal(
    @SerializedName("offence_name")
    val offenceName: String = "",
    @SerializedName("offence_id")
    val offenceId: Int = 0,
) : Parcelable
