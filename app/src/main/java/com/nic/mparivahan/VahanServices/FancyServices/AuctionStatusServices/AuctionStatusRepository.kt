package com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusServices

import okhttp3.RequestBody

class AuctionStatusRepository(private val retrofitService: AuctionStatusRetrofitServices)
{
    fun auctionStatus(requestBody: RequestBody, currentTime: String) = retrofitService.auctionStatus(requestBody,currentTime)
}