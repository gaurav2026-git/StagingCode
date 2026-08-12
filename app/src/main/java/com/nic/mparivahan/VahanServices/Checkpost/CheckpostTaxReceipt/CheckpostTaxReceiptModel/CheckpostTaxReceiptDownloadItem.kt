package com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptModel

import androidx.annotation.Keep

@Keep

data class CheckpostTaxReceiptDownloadItem(
    val amount: String,
    val bankRefNo: String,
    val chassisNo: String,
    val ldWt: Int,
    val ownerName: String,
    val paymentDate: String,
    val paymentMode: String,
    val paymentStatus: String,
    val rcptNo: String,
    val regnNo: String,
    val seatingCap: String,
    val serviceType: Any,
    val serviceTypeName: Any,
    val stateCd: Any,
    val taxFrom: String,
    val taxMode: Int,
    val taxModeName: String,
    val taxUpto: String,
    val vehicleClass: String,
    val vehicleClassName: String,
    val vehicleType: String,
    val vehicleTypeName: String
)