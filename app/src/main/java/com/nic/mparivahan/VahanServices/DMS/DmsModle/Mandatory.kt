package com.nic.mparivahan.VahanServices.DMS.DmsModle

import androidx.annotation.Keep

@Keep

class Mandatory
{
    var catId: String? = null
    var catName: String?=null
    var docApproved: Boolean?=null
    var docRecieved: Boolean?=null
    var docUploaded: Boolean?=null
    var docVerified: Boolean?=null
    var mandatory: String?=null
    var subcategoryMasterDataList: List<SubcategoryMasterData>?=null
    var tempDocApproved: Boolean?=null
}