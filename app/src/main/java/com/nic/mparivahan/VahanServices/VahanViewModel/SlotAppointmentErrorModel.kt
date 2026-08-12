package com.nic.mparivahan.VahanServices.VahanViewModel

import androidx.annotation.Keep

@Keep

data class SlotAppointmentErrorModel(
    val errorcode: Int,
    val errorDesc: String
)
