package com.nic.mparivahan.FetchChallanLog.PojoChallan

import androidx.annotation.Keep


@Keep

data class FetchChallanResponse(
    val logCount: Int,
    val mparEchallanLog: ArrayList<MparEchallanLog>,
    val statusCode: String,
    val statusDesc: String
)