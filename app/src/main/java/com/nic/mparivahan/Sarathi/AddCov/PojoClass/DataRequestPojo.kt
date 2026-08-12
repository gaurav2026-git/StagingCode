package com.nic.mparivahan.Sarathi.AddCov.PojoClass

import androidx.annotation.Keep

@Keep

data class DataRequestPojo(
    val ApplStatus_Details: ApplStatusDetails,
    val status_code: String,
    val status_desc: String
)