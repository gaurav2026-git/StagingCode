package com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails

import androidx.annotation.Keep
import java.io.Serializable
@Keep
data class ApplicantAddress(
    val biomobileno: String,
    val biotemp1: String,
    val biotemp2: String,
    val biotempdistNa: String,
    val biotemppin: String,
    val biotempstNa: String,
    val swdFullName: String
): Serializable