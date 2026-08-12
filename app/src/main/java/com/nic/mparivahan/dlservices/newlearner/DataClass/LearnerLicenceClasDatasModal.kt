package com.nic.mparivahan.dlservices.ui.newlearner.DataClass

import android.os.Parcelable
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
@Keep
@Parcelize
data class LearnerLicenceClasDatasModal(

    @field:SerializedName("cov_name")
    val covName: String = "",

    @field:SerializedName("cov_code")
    val covCode: String = ""
): Parcelable
