package com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusModel

import androidx.annotation.Keep


@Keep
data class Data(
    val ack_no: String?,
    val address: String?,
    val allotted_to: String?,
    val auction_amt: Int?,
    val fancy_no: String?,
    val father_name: String?,
    val mobile_no: String?,
    val op_dt: String?,
    val owner_name: String?,
    val pincode: String?,
    val recp_no: String?,
    val regn_no: String?,
    val reserve_amt: Int?,
    val rto: String?,
    val state: String?,
    val status: String?
)