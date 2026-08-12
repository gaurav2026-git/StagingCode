package com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusModel

import androidx.annotation.Keep


@Keep
data class AuctionStatusModel(
    val `data`: Data?,
    val message: String?,
    val status: String?
)