package com.nic.mparivahan.Checkpost.CheckPostModel

import androidx.annotation.Keep
import java.io.Serializable

@Keep

data class CheckPostReceiptModel(
    val amount: Int?,
    val chassisNo: String?,
    val checkpostName: String?,
    val checkpostNameCd: String?,
    val districtCd: String?,
    val districtCode: String?,
    val fitnessValidity: String?,
    val fromDate: String?,
    val greenTaxUpto: String?,
    val insValidity: String?,
    val mobileNo: String?,
    val ownerName: String?,
    val permitCategory: Any?,
    val permitCategoryCd: Int?,
    val permitNo: String?,
    val permitType: String?,
    val permitTypeCd: Int?,
    val permitUpto: String?,
    val puccValidity: String?,
    val rcptDate: String?,
    val rcptNo: String?,
    val regnNo: String?,
    val seatingCap: Int?,
    val serviceType: Any?,
    val serviceTypeCd: Any?,
    val sleeperCap: Int?,
    val stateCd: String?,
    val stateCode: String?,
    val taxMode: String?,
    val taxModeCd: Int?,
    val uptoDate: String?,
    val userId: String?,
    val userName: String?,
    val vchUlWt: Int?,
    val vchWt: Int?,
    val vehicleCatg: String?,
    val vehicleClass: String?,
    val vehicleClassCd: Int?,
    val vehicleType: String?,
    val vehicleTypeCd: Int?,
    val vpAccount: List<VpAccount>?,
    val vpDetails: VpDetails?
): Serializable