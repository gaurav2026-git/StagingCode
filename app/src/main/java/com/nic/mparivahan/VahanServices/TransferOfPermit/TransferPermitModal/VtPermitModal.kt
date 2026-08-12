package com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal

import androidx.annotation.Keep

@Keep
data class VtPermitModal(
    val stateCd: String? = "",
    val offCd: Int = 0,
    val applNo: String = "",
    val pmtNo: String = "",
    val regnNo: String = "",
    val validFrom: String = "",
    val issueDt: String = "",
    val validUpto: String = "",
    val rcptNo: String = "",
    val purCd: String = "",
    val goodsToCarry: String = "",
    val opDt: String = "",
    val order_dt: String? = "",
    val vmPermitType: VermitTypeModal,
    val vmPermitCategory: PermitCategoryModal,
    val vmServiceType: ServiceTypeModal
)
