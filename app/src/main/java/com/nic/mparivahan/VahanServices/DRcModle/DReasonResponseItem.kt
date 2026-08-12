package com.nic.mparivahan.VahanServices.DRcModle

import androidx.annotation.Keep

@Keep

data class DReasonResponseItem(
    val reason_desc: String?,
    val vmServiceReasonEntityById: VmServiceReasonEntityById?
)