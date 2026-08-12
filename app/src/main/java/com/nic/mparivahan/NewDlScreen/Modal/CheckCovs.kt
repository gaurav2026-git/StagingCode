package com.nic.mparivahan.NewDlScreen.Modal

import android.os.Parcelable
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class CheckCovs(
    @SerializedName("covCode") var covCode: String? = null,
    @SerializedName("covAbbrDesc") var covAbbrDesc: String? = null
): Parcelable
