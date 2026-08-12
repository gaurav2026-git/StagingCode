package com.nic.mparivahan.NewDlScreen.Modal

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class TransactionListModal(
    @SerializedName("value" ) var value : String? = ""
)
