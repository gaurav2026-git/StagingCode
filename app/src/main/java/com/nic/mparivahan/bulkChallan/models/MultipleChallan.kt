package com.nic.mparivahan.bulkChallan.models

import android.os.Parcelable
import androidx.annotation.Keep
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class MultipleChallan(
    val amount: String,
    val challanNo: String,
    val deptType: String,
    val offCode: String,
    val regnDt: String,
    val regnNo: String,
    val stateCd: String
): Parcelable