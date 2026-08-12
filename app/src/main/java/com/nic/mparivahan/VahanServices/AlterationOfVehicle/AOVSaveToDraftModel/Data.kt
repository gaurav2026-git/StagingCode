package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVSaveToDraftModel

import androidx.annotation.Keep


@Keep
data class Data(
    val acFitted: String?,
    val applNo: String?,
    val audioFitted: String?,
    val bodyType: String?,
    val chasiNo: String?,
    val color: String?,
    val cubicCap: Int,
    val engNo: String?,
    val fitUpto: Long,
    val floorArea: Int,
    val fuel: Int,
    val gcw: Int,
    val height: Int,
    val horsePower: Int,
    val ldWt: Int,
    val length: Int,
    val noCyl: Int,
    val offCd: Int,
    val opDt: Long,
    val regnNo: String?,
    val seatCap: Int,
    val sleeperCap: Int,
    val standCap: Int,
    val stateCd: String?,
    val unldWt: Int,
    val vchCatg: String?,
    val vhClass: Int,
    val videoFitted: String?,
    val wheelbase: Int,
    val width: Int
):java.io.Serializable