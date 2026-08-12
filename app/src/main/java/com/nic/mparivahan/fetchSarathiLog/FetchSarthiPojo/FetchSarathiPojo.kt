package com.nic.mparivahan.fetchSarathiLog.FetchSarthiPojo

import androidx.annotation.Keep
import com.nic.mparivahan.fetchSarathiLog.FetchSarthiPojo.SarathiLog



@Keep

data class FetchSarathiPojo(
    val logCount: Int,
    val sarathiLogs: ArrayList<SarathiLog>,
    val statusCode: String,
    val statusDesc: String
)