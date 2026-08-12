package com.nic.mparivahan.VahanServices.ApplicationStatusModel

import androidx.annotation.Keep
import java.io.Serializable
@Keep

data class Applnolist(
    val appl_dt: String,
    val appl_no: String,
    val appointmentpending: Boolean,
    val approvalStatus: String,
    val auth_mode: String,
    val facelesstransaction: Boolean,
    val isdocuploadpending: Boolean,
    val isdraftpending: Boolean,
    val isrtorejection: Boolean,
    val offName: String,
    val office: Any,
    val purCd: Int,
    val purCdDescr: String,
    val regnNo: Any,
    val regno: String,
    val status: String,
    val statusDesc: String,
): Serializable