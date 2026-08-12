package com.nic.mparivahan.VahanServices.VahanViewModel

import androidx.annotation.Keep

@Keep

data class SlotAppointmentRequest(

    private val regn_no: String,
    private val appl_no: String,
    private val state_cd: String,
    private val off_cd: String,
    private val book_dt: String,
    private val sel_services: ArrayList<String>
)
