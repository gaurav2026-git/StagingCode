package com.nic.mparivahan.Citizen.Models

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep
data class GetViolationEvidenceResponse(

    val statusCode: String,
    val statusDesc : String,
    val evidences: ArrayList<VoilationEvidenceModel>
)
