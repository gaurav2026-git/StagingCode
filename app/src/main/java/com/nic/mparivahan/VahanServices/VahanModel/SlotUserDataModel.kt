package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class SlotUserDataModel(
    val regn_no : String,
    val appl_no: String,
    val state_cd : String,
    val off_cd: String,
    val pur_cd: String,
    val owner_dobj: SlotOwnerData,
    val sel_services: ArrayList<String>,
    val availableDates: ArrayList<String>,
    val alreadyBookedDates: ArrayList<String>,
    val holidayDeclareDates : ArrayList<String>
)
