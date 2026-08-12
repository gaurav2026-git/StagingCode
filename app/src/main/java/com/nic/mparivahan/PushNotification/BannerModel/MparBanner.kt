package com.nic.mparivahan.PushNotification.BannerModel

import androidx.annotation.Keep

@Keep
data class MparBanner(
    val id: Int,
    val imgDesc: String?,
    val imgUrl: String?,
    val isActive: Int,
    val isAndroid: Boolean?,
    val isIos: Boolean?,
    val stateCd: String?
)