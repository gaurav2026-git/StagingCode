package com.nic.mparivahan.VahanServices.VahanViewModel

import androidx.annotation.Keep

@Keep

data class SlotAppointmentModel(
    val slot_id: Int,
    val slot: String,
    val total_seat : String,
    val avail_seats : String,
    val slot__service_Id : String,
    val slot_service_descr: String,
    val selectCase : Boolean,
    val selectApptDate: String,
    val day_ofWeek : String
)
