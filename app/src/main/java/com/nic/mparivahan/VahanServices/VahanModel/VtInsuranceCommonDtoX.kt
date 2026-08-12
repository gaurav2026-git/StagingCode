package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class VtInsuranceCommonDtoX(
    val appl_no: Any,
    val comp_cd: Int,
    val descr: Any,
    val descr1: Any,
    val ic_code: Any,
    val idv: Int,
    val insFrom: Long,
    val insUpto: Long,
    val ins_from: Long,
    val ins_type: Int,
    val ins_upto: Long,
    val instyp_code: Any,
    val instypeName: Any,
    val insuranceFrom: String,
    val insuranceMessge: Any,
    val insuranceType: Int,
    val insuranceUpto: String,
    val issuerCd: Int,
    val issuerName: String,
    val moved_by: Any,
    val moved_on: Any,
    val op_dt: Any,
    val opdt: String,
    val policyNo: String,
    val policy_no: String,
    val regnNo: String,
    val regn_no: Any,
    val vahanVerify: String
)