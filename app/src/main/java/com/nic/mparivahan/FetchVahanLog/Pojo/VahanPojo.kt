package com.nic.mparivahan.FetchVahanLog.Pojo

import androidx.annotation.Keep
import com.nic.mparivahan.FetchVahanLog.Pojo.VahanLog

@Keep
data class VahanPojo(
    val logCount: Int,
    val statusCode: String,
    val statusDesc: String,
    val vahanLogs: ArrayList<VahanLog>
)