package com.nic.mparivahan.Welcome.testws

data class Data(
    val allotmentOffice: String,
    val applNo: String,
    val goodsDetails: String,
    val goodsToCarry: String,
    val goodsType: String,
    val ipAddress: String,
    val issueDt: String,
    val offCd: Int,
    val others: String,
    val period: Int,
    val periodMode: String,
    val purCd: Int,
    val purposeOfJourny: String,
    val rcptNo: Any,
    val regnNo: String,
    val routeDescription: String,
    val stateCd: String,
    val travelFrom: String,
    val travelUpto: String,
    val vaSplPassengerdto: List<VaSplPassengerdto>,
    val validFrom: String,
    val validUpto: String
)