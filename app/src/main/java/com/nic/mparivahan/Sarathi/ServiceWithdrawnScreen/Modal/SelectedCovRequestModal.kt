package com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal

import androidx.annotation.Keep

@Keep
data class SelectedCovRequestModal(
    val confirmation: String,
    val remarks: String,
    val appliedService: String,
    val appliedCov: String,
    val status: String
)
