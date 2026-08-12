package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep


@Keep
data class CitzValidDoc(
    val citizenDocInfo: CitizenDocInfoX?,
    val statusCode: String?,
    val statusDesc: String?,
    val param:String?
)