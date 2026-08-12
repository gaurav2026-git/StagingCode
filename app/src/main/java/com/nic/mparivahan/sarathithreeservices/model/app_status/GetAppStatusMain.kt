package com.nic.mparivahan.Sarathithreeservices.model.app_status

import androidx.annotation.Keep


@Keep

data class GetAppStatusMain(
        val ApplStatus_Details: List<ApplStatusDetail>,
        val status_code: String,
        val status_desc: String
)