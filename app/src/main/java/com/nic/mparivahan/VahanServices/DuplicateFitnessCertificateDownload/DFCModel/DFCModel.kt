package com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCModel

import androidx.annotation.Keep


@Keep
data class DFCModel(
    val apiMessage: ApiMessage,
    val `data`: String
)