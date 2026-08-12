package com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCCertificateModel

import androidx.annotation.Keep

@Keep

data class PUCCCertificateModel(
    val pdfData: String,
    val statusCode: String,
    val statusDescr: String
)