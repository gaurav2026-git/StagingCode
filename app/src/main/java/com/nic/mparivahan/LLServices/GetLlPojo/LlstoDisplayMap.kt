package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class LlstoDisplayMap(
    val covs: String,
    val equivalentCovs: String,
    val expiresOn: String,
    val issueDate: String,
    val llNumber: String,
    val oldLLNumber: String
): Serializable