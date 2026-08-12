package com.nic.mparivahan.VahanServices.FitnessCertificateRescheduleAppointment

import androidx.annotation.Keep

@Keep
data class AppDobjFitnessModal(
    var pur_cd: String? = "",
    var regn_no: String? = "",
    var trans_no: String? = "",
    var transc_dt: String? = "",
    var state_cd: String? = "",
    var rto_cd: String? = ""
) :java.io.Serializable
