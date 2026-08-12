package com.nic.mparivahan.NewDlScreen.Modal

import android.os.Parcelable
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class CheckLLExitModal(
    @field:SerializedName("status_code")
    val statusCd: String = "",

    @field:SerializedName("status_desc")
    val statusDesc: String = "",

    @field:SerializedName("LLDetails")
    val LLDetails: ArrayList<LLDetailsResultModal>? = null
): Parcelable
