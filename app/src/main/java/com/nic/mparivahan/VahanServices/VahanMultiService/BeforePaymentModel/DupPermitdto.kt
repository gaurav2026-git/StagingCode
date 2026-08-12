package com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel

import androidx.annotation.Keep


@Keep
data class DupPermitdto(
    val applNo: String,
    val docList: String,
    val firDate: String,
    val firNumber: String,
    val offCd: Int,
    val pmtNo: String,
    val policeStation: String,
    val purCd: Int,
    val reason: String,
    val reasonTxt: String,
    val regnNo: String,
    val stateCd: String,
    val status: String,
    val updatedOn: String
):java.io.Serializable