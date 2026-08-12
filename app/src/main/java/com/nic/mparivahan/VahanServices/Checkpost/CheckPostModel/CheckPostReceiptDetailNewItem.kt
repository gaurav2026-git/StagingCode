package com.nic.mparivahan.Checkpost.CheckPostModel

import android.os.Parcelable
import androidx.annotation.Keep
import kotlinx.parcelize.Parcelize
import kotlinx.parcelize.RawValue

@Keep
@Parcelize
data class CheckPostReceiptDetailNewItem(
    val amount: String?,
    val bankRefNo: String?,
    val chassisNo: String?,
    val ldWt: Int?,
    val ownerName: String?,
    val paymentDate: String?,
    val paymentMode: String?,
    val paymentStatus: String?,
    val rcptNo: String?,
    val regnNo: String?,
    val seatingCap: String?,
    val serviceType: @RawValue Any? = null,
    val serviceTypeName:@RawValue Any? = null,
    val stateCd:@RawValue Any? = null,
    val taxFrom: String?,
    val taxMode: Int?,
    val taxModeName: String?,
    val taxUpto: String?,
    val vehicleClass: String?,
    val vehicleClassName: String?,
    val vehicleType: String?,
    val vehicleTypeName: String?
): Parcelable