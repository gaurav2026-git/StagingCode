package com.nic.mparivahan.VahanServices.AadharFaceVerification

import androidx.annotation.Keep

@Keep
data class DoAadhaarResponseModal(
    var status: String? = null,
    var dOEkyc: DoEkycResponseModal? = null
) :java.io.Serializable
