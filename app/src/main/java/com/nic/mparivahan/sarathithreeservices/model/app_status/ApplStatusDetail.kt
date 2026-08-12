package com.nic.mparivahan.Sarathithreeservices.model.app_status

import androidx.annotation.Keep

@Keep

data class ApplStatusDetail (
        val applFlowStatusList: ArrayList<ApplFlowStatus>,
        val applName: String,
        val applno: String,
        val applpendStatus: String,
        val dob: String,
        val gender: String,
        val isApsubStgsInorder: String,
        val reqObjlst: List<List<String>>,
        val rtoCd: String,
        val rtoName: String,
        val swdName: String,
        val eKYCOpted: String,
        val eKYCId: String,
        val appPhotoBase64: String,
        val appSignatureBase64: String,
        val pendingAt: ArrayList<PendingAt>
)

@Keep

data class PendingAt(
        val counter: String,
        val pending_at: String,
        val transaction: String
)