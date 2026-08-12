package com.nic.mparivahan.PushNoti.Pojo

import androidx.annotation.Keep


@Keep
data class NotificationResponse(
    val notifications: ArrayList<Notification>,
    val statusCode: String,
    val statusDesc: String
)