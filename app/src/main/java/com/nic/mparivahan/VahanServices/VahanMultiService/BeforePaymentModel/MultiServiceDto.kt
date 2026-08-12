package com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel

import androidx.annotation.Keep

@Keep
data class MultiServiceDto(
    val feesList: ArrayList<ArrayList<Fees>>?,
    val purposeCode: ArrayList<Int>?,
    val regn_no: String?,
    val state_cd: String?,
    val totalAmount: Int
):java.io.Serializable