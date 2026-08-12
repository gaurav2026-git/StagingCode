package com.nic.mparivahan.VahanServices.Model

import androidx.annotation.Keep

@Keep
data class VtInsuranceCommonDto(
    val appl_no: Any?,
    val comp_cd: Int?,
    val descr: Any?,
    val descr1: Any?,
    val ic_code: Any?,
    val idv: Int?,
    val insFrom: Any?,
    val insUpto: Any?,
    val ins_from: Any?,
    val ins_type: Any?,
    val ins_upto: Long,
    val instyp_code: Any?,
    val instypeName: Any?,
    val insuranceFrom: String?,
    val insuranceMessge: Any?,
    val insuranceType: Int?,
    val insuranceUpto: String?,
    val issuerCd: Int,
    val issuerName: String?,
    val moved_by: Any,
    val moved_on: Any,
    val op_dt: Any,
    val opdt: String,
    val policyNo: String?,
    val policy_no: String?,
    val regnNo: String?,
    val regn_no: Any?,
    val vahanVerify: String?
)