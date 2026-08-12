package com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataModel


import androidx.annotation.Keep

@Keep

data class Data(
    val allotmentOffice: String?,
    val applNo: String?,
    val authDateUpto: Any?,
    val authDatefrom: Any?,
    val authNo: Any?,
    val domainCd: Int?,
    val goodsToCarry: List<String>?,
    val jorneyPurpose: String?,
    val offCd: Int,
    val opDt: String?,
    val parking1: String?,
    val period: Int,
    val periodMode: String?,
    val permitCatgDescr: String?,
    val permitTypeDescr: String?,
    val pmtCatg: Int,
    val pmtNo: String?,
    val pmtType: Int,
    val purCd: Int,
    val rcptNo: String?,
    val regionCovered: String?,
    val regnNo: String?,
    val remarks1: String?,
    val serviceType: Int,
    val serviceTypeDescr: String?,
    val stateCd: String?,
    val validFrom: String?,
    val validUpto: String?,
    val vmRegionDetailsDto: VmRegionDetailsDto?

):java.io.Serializable