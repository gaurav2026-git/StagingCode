package com.nic.mparivahan.VahanServices.VahanViewModel

import androidx.annotation.Keep


@Keep

data class SaveSlotAppointmentRequest(
    private val state_cd: String,
    private val off_cd: String,
    private val appt_id: String,
    private val day_of_week: String,
    private val slot_id: String,
    private val service_id: String,
    private val counter_id: String,
    private val appl_no: String,
    private val regn_no: String,
    private val appointment_dt: String,
    private val op_date: String,
    private val count_reschedule: String,
    private val book_status: String,
    private val service_descr: String,
    private val fit_officer: String,
    private val mobile_no: Int,
    private val paymemt_status: String,
    private val op_dateas_date: Any,
    private val op_date_release: Any,
    private val new_appl_no: String ,
    private val new_appointment_dt: String,
    private val vh_class: String,
    private val vch_catg: String,
    private val owner_name: String,
    private val vh_class_desc: String,
    private val old_appointment_dt: String,
    private val shift_day_of_week: String,
    private val shift_slot_id: String
)
