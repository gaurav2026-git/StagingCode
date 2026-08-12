package com.nic.mparivahan.VahanServices.DMS.DmsModle

import androidx.annotation.Keep

@Keep

class UploadDataDto
{
    var applno: String? = null
    var nonUploadedList: List<NonUploaded>? = null
    var purposeCode: String? = null
    var purposeName: String?=null
    var state: String?=null
    var uploadedList: List<Uploaded>?=null
    var mandatoryList : List<Mandatory>? = null
}

