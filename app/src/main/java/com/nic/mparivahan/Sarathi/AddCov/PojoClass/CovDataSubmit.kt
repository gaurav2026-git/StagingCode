package com.nic.mparivahan.Sarathi.AddCov.PojoClass

import androidx.annotation.Keep

@Keep
data class CovDataSubmit(
    val ApplStatus_ACK_Details: ArrayList<ApplStatusACKDetail>,
    val status_code: String,
    val status_desc: String
)