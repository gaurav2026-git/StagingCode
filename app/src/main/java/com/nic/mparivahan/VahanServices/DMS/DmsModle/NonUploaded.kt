package com.nic.mparivahan.VahanServices.DMS.DmsModle

import android.graphics.Bitmap
import androidx.annotation.Keep

@Keep

class NonUploaded
{
    var catId: String?=null
    var subId : String? = null
    var catName: String?=null
    var docApproved: Boolean?=false
    var docRecieved: Boolean?=false
    var docUploaded: Boolean?=false
    var docVerified: Boolean?=false
    var mandatory: String?=null
    var subcategoryMasterDataList: List<SubcategoryMasterDataX>?=null
    var tempDocApproved: Boolean?=false
    var isAttached: Boolean?=false
    var bitmap: Bitmap?=null
    var docType: Int?=0
    var docBase64: String?=null
    var file_name: String?=null





}