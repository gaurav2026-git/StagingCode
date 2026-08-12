package com.nic.mparivahan.VahanServices.AadharFaceVerification

import androidx.annotation.Keep

@Keep
data class AadharFaceRequest(
    val dOEkyc: DoEkycResponseModal,
    val finalxml: String?,
    val regn_no: String?,
    val status: String?,
    var txnNo: String?,
    var reason: String?,
    var pur_cd: Int,
    var appl_no: String?
) :java.io.Serializable
