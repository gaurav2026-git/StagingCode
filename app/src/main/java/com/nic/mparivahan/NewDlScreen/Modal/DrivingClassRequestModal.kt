package com.nic.mparivahan.NewDlScreen.Modal

import androidx.annotation.Keep

@Keep
data class DrivingClassRequestModal(
    val enrollDate: String, val covcd: String, val trainTo: String, val certDate: String, val certNo : String, val enrollNo: String, val dschoolCode: String, val trainFrom: String
)
