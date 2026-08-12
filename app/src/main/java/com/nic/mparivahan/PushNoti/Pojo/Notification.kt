package com.nic.mparivahan.PushNoti.Pojo

import androidx.annotation.Keep


@Keep
data class Notification(
    val pshnotId: Long,
    val pshnotTmplt: String,
    val pshnotSentAt: String,
    val pshnotType: String
)