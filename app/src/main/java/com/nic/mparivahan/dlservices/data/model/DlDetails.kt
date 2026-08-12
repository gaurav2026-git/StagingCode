package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep

@Keep

data class DlDetails(val dlRequest: DlRequest)

@Keep

data class DlRequest(var dlno: String, var dob: String)

