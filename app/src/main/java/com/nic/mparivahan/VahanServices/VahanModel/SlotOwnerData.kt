package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class SlotOwnerData(
    val owner_name : String,
    val vh_class : Int,
    val vh_class_desc : String,
    val vch_catg : String
)
