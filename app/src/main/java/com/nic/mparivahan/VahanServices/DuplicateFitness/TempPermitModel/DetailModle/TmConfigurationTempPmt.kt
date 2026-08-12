package com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.DetailModle

import androidx.annotation.Keep


@Keep
data class TmConfigurationTempPmt(
    val allowedVehicleCondition: String,
    val fitLgnChk: String,
    val insLgnChk: String,
    val interIntraStateSelection: Boolean,
    val maxDaysTemp: Int,
    val maxDaysTempConditionally: String,
    val maxMonthsTemp: Int,
    val maxMonthsTempConditionally: String,
    val maxValidUptoConsider: Any,
    val maxWeeksTemp: Int,
    val maxWeeksTempConditionally: String,
    val minDaysTemp: Int,
    val minDaysTempConditionally: String,
    val minWeeksTemp: Int,
    val minWeeksTempConditionally: String,
    val passengerListTemp: String,
    val perDayRouteDescTemp: Boolean,
    val permanentPermitValid: String,
    val pmtTypeSelectTemp: Boolean,
    val renewTempPmt: String,
    val routeRegionListWithinstate: Boolean,
    val skipFitLgnChk: String,
    val skipInsLgnChk: String,
    val skipTaxLgnChk: String,
    val stateCd: String,
    val taxLgnChk: String,
    val tempPeriodMode: String,
    val tempTaxOnRoute: String,
    val tempTaxOnRouteLen: Boolean
):java.io.Serializable