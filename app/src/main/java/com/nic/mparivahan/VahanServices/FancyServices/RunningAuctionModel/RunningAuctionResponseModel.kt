package com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionModel

data class RunningAuctionResponseModel(
    val `data`: List<Data>,
    val message: String,
    val status: String
)