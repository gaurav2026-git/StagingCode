package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class testmodleItem(
    val avail_seats: String,
    val day_ofWeek: Any,
    val selectApptDate: String,
    val selectApptDateDay: Any,
    val selectCase: Boolean,
    val slot: String,
    val slot__service_Id: String,
    val slot_id: Int,
    val slot_service_descr: String,
    val total_seat: String,
    val veh_class: Any
)