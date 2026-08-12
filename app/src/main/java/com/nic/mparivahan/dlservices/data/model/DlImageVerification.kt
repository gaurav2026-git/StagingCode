package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep


@Keep

data class DlImageVerification(var dlNumber: String?, var dOsVersion: String?,
                   var oldImage: String?, var newImage: String?)