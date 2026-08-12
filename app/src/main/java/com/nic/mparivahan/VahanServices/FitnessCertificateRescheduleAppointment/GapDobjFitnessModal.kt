package com.nic.mparivahan.VahanServices.FitnessCertificateRescheduleAppointment

import androidx.annotation.Keep

@Keep
data class GapDobjFitnessModal(
    var app_book_dt_gap: String,
    var max_book_dt_gap: String,
    var user_cd: Int,
    var op_date: String
) :java.io.Serializable
