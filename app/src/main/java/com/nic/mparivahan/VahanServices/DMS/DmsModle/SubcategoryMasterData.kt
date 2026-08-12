package com.nic.mparivahan.VahanServices.DMS.DmsModle

import androidx.annotation.Keep

@Keep

data class SubcategoryMasterData(
    val cat_id: String,
    val sub_cat_id: String,
    val sub_cat_name: String
)