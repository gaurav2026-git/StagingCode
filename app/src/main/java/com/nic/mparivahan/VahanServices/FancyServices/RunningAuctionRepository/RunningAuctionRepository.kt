package com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionRepository

import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusServices.AuctionStatusRetrofitServices
import okhttp3.RequestBody
import retrofit2.http.Header

class RunningAuctionRepository(private val retrofitService: RunningAuctionRetrofitServices)
{
    fun auctionStatus(requestBody: RequestBody,timestamp: String) = retrofitService.auctionStatus(requestBody,timestamp)

}