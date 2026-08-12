package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVModel

import androidx.annotation.Keep

@Keep

data class VtOwnerIdentification(
    val aadharno: Any,
    val dl_no: Any,
    val emailid: String,
    val mobileno: Long,
    val offcd: Int,
    val ownerctg: Int,
    val panno: String,
    val passportno: Any,
    val rationcardno: String,
    val regnno: String,
    val statecd: String,
    val verfiedon: Long,
    val voterid: Any
)