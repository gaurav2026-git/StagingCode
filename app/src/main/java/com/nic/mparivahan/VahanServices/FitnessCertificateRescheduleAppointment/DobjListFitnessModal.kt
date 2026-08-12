package com.nic.mparivahan.VahanServices.FitnessCertificateRescheduleAppointment

import androidx.annotation.Keep

@Keep
data class DobjListFitnessModal(
    var appointmentID: String? = "",
    var regn_no: String? = "",
    var appoint_Dt: String? = "",
    var booked_slot: String? = "",
    var booked_slot_descr: String? = "",
    var booked_day: String? = "",
    var booked_day_descr: String? = "",
    var state_cd: String? = "",
    var services: String? = "",
    var services_descr: String? = "",
    var off_cd: Int,
    var count_booked: Int
):java.io.Serializable
