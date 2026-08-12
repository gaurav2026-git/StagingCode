package com.nic.mparivahan.VahanServices.DMS.DmsModle

import androidx.annotation.Keep

@Keep

class Uploaded
{
    var catId: String?=null
    var catName: String?=null
    var docApproved: Boolean?=false
    var docRecieved: Boolean?=false
    var docUploaded: Boolean?=false
    var docUploadedDate: String?=null
    var docUrl: String?=null
    var docVerified: Boolean?=null
    var mandatory: String?=null
    var objectId: String?=null
    var subcategoryMasterData: SubcategoryMasterDataXX?=null
    var tempDocApproved: Boolean?=false
    var uniqueRefNo: String?=null

}

