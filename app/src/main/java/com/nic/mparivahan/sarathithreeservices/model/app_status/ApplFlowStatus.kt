package com.nic.mparivahan.Sarathithreeservices.model.app_status

import androidx.annotation.Keep

@Keep

data class ApplFlowStatus (
        val acCd: Int,
        val acDesc: String,
        val flowSlno: Int,
        val status: String,
        val trCd: Int,
        val trName: String
)