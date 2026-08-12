package com.nic.mparivahan.VahanServices.SpecialPermit

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.VaSplPassengerdto
import java.io.Serializable

@Keep
data class RequestForSaveAppSpPermit(
    val allotmentOffice: String,
    val applNo: String?,
    val goodsDetails: String,
    val goodsToCarry: String,
    val goodsType: String,
    val ipAddress: String,
    val issueDt: String,
    val offCd: Int?,
    val others: String,
    val period: Int,
    val periodMode: String,
    val purCd: Int,
    val purposeOfJourny: String,
    val regnNo: String,
    val routeDescription: String,
    val stateCd: String,
    val travelFrom: String,
    val travelUpto: String,
    val vaSplPassengerdto: ArrayList<VaSplPassengerdto>?,
    val validFrom: String,
    val validUpto: String
): Serializable
