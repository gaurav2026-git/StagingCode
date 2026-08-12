package com.nic.mparivahan.NewDlScreen.Modal

import android.os.Parcelable
import androidx.annotation.Keep
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class DrivingSchoolDetRequestModal(val enrollDate: String, val covcd: String, val trainTo: String, val certDate: String, val certNo : String, val enrollNo: String, val dschoolCode: String, val trainFrom: String, val vehicleClassName: String, val drivingSchoolName: String) : Parcelable
