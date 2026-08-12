package com.nic.mparivahan.VahanServices.DMS.DmsModle

import androidx.annotation.Keep

@Keep

class VahanDmsModleResponse
{
    var statusCode: String? = null
    var statusDesc: String? = null
    var uploadDataDto: UploadDataDto? = null
}