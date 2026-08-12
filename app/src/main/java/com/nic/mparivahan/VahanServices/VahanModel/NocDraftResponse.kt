package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep

data class NocDraftResponse(
    val appl_no: String?,
    val dispatch_no: String?,
    val issue_date: String?,
    val ncrb_ref: String?,
    val new_own_name: String?,
    val nocRetention: Boolean,
    val noc_dt: String?,
    val off_cd: Int,
    val off_to: Int,
    val reason: Int,
    val regn_no: String?,
    val rto_to: String?,
    val state_cd: String?,
    val state_to: String?,
    val aadhaartxno:String?
): Serializable