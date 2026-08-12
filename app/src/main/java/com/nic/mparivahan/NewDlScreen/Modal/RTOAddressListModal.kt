package com.nic.mparivahan.NewDlScreen.Modal

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class RTOAddressListModal(
    @SerializedName("addValue" ) var addValue : String? = null
)
