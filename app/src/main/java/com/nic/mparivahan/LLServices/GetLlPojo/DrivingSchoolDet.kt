package com.nic.mparivahan.LLServices.GetLlPojo

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class DrivingSchoolDet(
    val certDate: String,
    val certNo: String,
    val covcd: List<Covcd>,
    val dsName: List<DsName>,
    val enrollDate: String,
    val enrollNo: String,
    val trainFrom: String,
    val trainTo: String
): Serializable