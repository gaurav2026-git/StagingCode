package com.nic.mparivahan.Welcome.testws

import androidx.annotation.Keep


@Keep
data class VaSplPassengerdto(
    val passengerAddress: String?,
    val passengerAge: Int,
    val passengerGender: String?,
    val passengerName: String?,
    val serialNo: Int
):java.io.Serializable