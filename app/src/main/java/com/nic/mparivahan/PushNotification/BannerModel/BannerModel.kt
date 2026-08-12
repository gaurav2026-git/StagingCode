package com.nic.mparivahan.PushNotification.BannerModel

import androidx.annotation.Keep


@Keep
data class BannerModel(
    val mparBannerList: ArrayList<MparBanner>?,
    val statusCode: String?,
    val statusDesc: String?
)