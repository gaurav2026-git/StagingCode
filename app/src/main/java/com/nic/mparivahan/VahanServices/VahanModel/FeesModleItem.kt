package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep

@Keep

data class FeesModleItem(
    val feeAmount: Int,
    val feeHeadDescr: String,
    val servicecharge:String?="0.0",
    val fineAmount: Double,
    val purCd: Int,
    val totalAmount: Double
  )