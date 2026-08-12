package com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class DraftPermitDataModal(
    val applNo: String? = "",
    val stateCd: String? = "",
    val offCd: Int? = 0,
    val regnNo: String? = "",
    val pmtNo: String? = "",
    val purCd: Int? = 0,
    val rcptNo: String? = "",
    val transPurCd: Int? = 0,
    val remarks: String? = "",
    val orderNo: String? = "",
    val orderDt: String? = "",
    val orderBy: String? = "",
    val newRegnNo: String? = "",
    val toBeSurrPurCd: Int? = 0,
    val relationWithPmtHolder: String? = "",
    val excemptedFlag: String? = "",
) : Serializable
