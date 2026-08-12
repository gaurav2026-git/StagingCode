package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class NonUploaded(
    val catId: String,
    val catName: String,
    val docApproved: Boolean,
    val docRecieved: Boolean,
    val docUploaded: Boolean,
    val docVerified: Boolean,
    val mandatory: String,
    val subcategoryMasterDataList: List<SubcategoryMasterDataX>,
    val tempDocApproved: Boolean
)