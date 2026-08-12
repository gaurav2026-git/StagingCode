package com.nic.mparivahan.DPTNotice.Repository

import com.nic.mparivahan.DPTNotice.Services.NoticeService
import okhttp3.RequestBody

class DPTNoticeRepository constructor(private val retrofit: NoticeService) {

    fun searchNoticeUsingNoticeNo(requestBody: RequestBody, timeStamp: String) =
        retrofit.getNoticeListUsingNoticeNo(requestBody, timeStamp)

    fun searchNoticeUsingVehicleNo(requestBody: RequestBody, timeStamp: String) =
        retrofit.getNoticeListUsingVehicleNo(requestBody, timeStamp)

    fun getVirtualCourtDetails(requestBody: RequestBody, timeStamp: String) =
        retrofit.getVirtualCourt(requestBody, timeStamp)

    fun getVerifyPayment(requestBody: RequestBody, timeStamp: String) =
        retrofit.verifyPaymentStatus(requestBody, timeStamp)
}