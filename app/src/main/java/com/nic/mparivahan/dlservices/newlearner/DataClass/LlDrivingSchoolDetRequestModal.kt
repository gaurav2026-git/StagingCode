package com.nic.mparivahan.dlservices.newlearner.DataClass

import android.os.Parcelable
import androidx.annotation.Keep
import kotlinx.parcelize.Parcelize
@Keep
@Parcelize
data class LlDrivingSchoolDetRequestModal(
    val enrolmentDate: String,
    val covcd: String,
    val dsTrainedToDate: String,
    val certificateDate: String,
    val certificateNo: String,
    val enrolmentNo: String,
    val dsTrainedFromDate: String,
    val dsName: String,
) : Parcelable
