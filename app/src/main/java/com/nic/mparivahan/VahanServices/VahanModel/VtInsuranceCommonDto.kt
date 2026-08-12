package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep

data class VtInsuranceCommonDto(
    val insFrom: Any?,
    val insUpto: Any?,
    val ins_from: Any?,
    val ins_type: Int?,
    val ins_upto: Any?,
    val instyp_code: Any?,
    val instypeName: Any?,
    val insuranceFrom: String?,
    val insuranceType: Int?,
    val insuranceUpto: Any?,
    val issuerName: String?,
    val policyNo: String?,
    val policy_no: String?,
    ):Serializable