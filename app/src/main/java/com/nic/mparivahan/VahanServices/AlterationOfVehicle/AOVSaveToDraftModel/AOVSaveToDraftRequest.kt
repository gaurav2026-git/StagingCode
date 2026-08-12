package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVSaveToDraftModel

import androidx.annotation.Keep


@Keep
data class AOVSaveToDraftRequest(
    val acFitted: String,
    val applNo: String,
    val audioFitted: String,
    val bodyType: String,
    val chasiNo: String,
    val color: String,
    val cubicCap: Double,
    val engNo: String,
    val fitUpto: String,
    val floorArea: Double,
    val fuel: Double,
    val gcw: Double,
    val height: Double,
    val horsePower: Double,
    val ldWt: Double,
    val length: Double,
    val noCyl: Double,
    val offCd: Int,
    val opDt: String,
    val regnNo: String,
    val seatCap: Double,
    val sleeperCap: Double,
    val standCap: Double,
    val stateCd: String,
    val unldWt: Int,
    val vchCatg: String,
    val vhClass: Int,
    val videoFitted: String,
    val wheelbase: Double,
    val width: Double
)