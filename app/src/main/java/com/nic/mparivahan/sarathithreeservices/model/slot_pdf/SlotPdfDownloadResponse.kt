package com.nic.mparivahan.Sarathithreeservices.model.slot_pdf

import androidx.annotation.Keep

@Keep
data class SlotPdfDownloadResponse(
    val Reportdets: String,
    val status_code: String,
    val status_desc: String
)