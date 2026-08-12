package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep

data class PermitDetailDto(
    val permitValidFrom: String?,
    val permitValidUpto: String?,
    val issue_dt: String?,
    val permitType: String?,
    val pmt_no: String?,
    val valid_from: Any?,
    val valid_upto: Any?,
    val pmt_type_code: Any?,
    val pmt_catg_code: Any?
    ):Serializable