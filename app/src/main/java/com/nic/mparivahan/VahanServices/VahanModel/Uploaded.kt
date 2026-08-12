package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class Uploaded(
    val catId: String,
    val catName: String,
    val docApproved: Boolean,
    val docRecieved: Boolean,
    val docUploaded: Boolean,
    val docUploadedDate: String,
    val docUrl: String,
    val docVerified: Boolean,
    val mandatory: String,
    val objectId: String,
    val subcategoryMasterData: SubcategoryMasterDataXX,
    val subcategoryMasterDataList: List<SubcategoryMasterDataXXX>,
    val tempDocApproved: Boolean,
    val uniqueRefNo: String
)