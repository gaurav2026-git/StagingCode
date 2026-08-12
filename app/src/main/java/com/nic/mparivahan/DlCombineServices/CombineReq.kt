package com.nic.mparivahan.DlCombineServices

import androidx.annotation.Keep


@Keep
data class CombineReq(

    var agentId: String? = "",
    var agentPwd: String? = "",
    var agentIpAddress: String? = "",
    var agentServiceName: String? = "",

    var dleDlReasonCode: String? = "",
    var dleDlReasonName: String? = "",

    var applcatgDLserReq: String? = "",
    var dlHolderAltMobMum: String? = "",
    var dlno: String? = "",
    var dob: String? = "",
    var rtoCodeDLTr: String? = "",
    var willtoDonateOrgans: String? = "",
    var relationType: String? = "",
    var conDlReasonCode: Int? = -1,
    var conDlReasonName: String? = "",
    var dlHolderNaturalName: String? = "",
    var conEffdate: String? = "",
    var applFirstName: String? = "",
    var applLastName: String? = "",
    var relFirstName: String? = "",
    var relLastName: String? = "",
    var mobileNumber: String? = "",
    var changeOfAddReq: String? = "",
    var perHouseNo: String? = "",
    var perStreet: String? = "",
    var perLocation: String? = "",
    var permVillageOrTown: String? = "",
    var perSubDistrict: String? = "",
    var perDistrict: String? = "",
    var perState: String? = "",
    var perPinCode: String? = "",
    var presHouseNo: String? = "",
    var presStreet: String? = "",
    var presLocation: String? = "",
    var presVillageOrTown: String? = "",
    var presSubDistrict: String? = "",
    var presDistrict: String? = "",
    var presState: String? = "",
    var presPincode: String? = "",
    var dupDlReasonName: String? = "",
    var dupDlReasonCode: String? = "",
    var applDateOfBirth: String? = "",
    var codobDlReasonName: String? = "",
    var codobDlReasonCode : String? = "",
    var declaringcheck: String? = "",
    var hillcertificate: String? = "",
    var hillissueDate: String? = "",
    var hillvalidFrom: String? = "",
    var hillvalidTo: String? = "",
    var hilldrivingschool: String? = "",
    var hillissby: String? = "",


    var pofbirth: String? = "",
    var country: String? = "",
    var passno: String? = "",
    var passvaltill: String? = "",
    var visano: String? = "",
    var visavaltill: String? = "",
    var tovisit: String? = "",
    var iscountryrestricted: String? = "",
    var countryRestrictedReason: String? = "",
    var isDlSerdisqualified: String? = "",
    var dlSerdisqualifiedReason: String? = "",
    var forAdd1: String? = "",
    var forAdd2: String? = "",
    var forAdd3: String? = "",
    var forAddPinCode: String? = "",
    var forNationMobNum: String? = "",
    var emailID: String? = "",
    var appliedIdpfromIndEmb: String? = "",
    var indEmbName: String? = "",
    var embPlace: String? = "",
    var dateOfVerifEmb: String? = "",
    var embEndorseNo: String? = "",
    var idpcountryapplyfrom: String? = ""


)

//@Keep
//data class CombineReqDlSerList(
//
//    // Duplicate DL
//    @field:SerializedName("513")
//    var jsonMember513: String? = "",
//
//    // Renewal DL
//    @field:SerializedName("514")
//    var jsonMember514: String? = "",
//
//    // Change of Address
//    @field:SerializedName("515")
//    var jsonMember515: String? = "",
//
//    // Replacement of DL
//    @field:SerializedName("516")
//    var jsonMember516: String? = "",
//
//    // DL EXTRACT
//    @field:SerializedName("523")
//    var jsonMember523: String? = "",
//
//    // Drive in Hill Region
//    @field:SerializedName("524")
//    var jsonMember524: String? = "",
//
//    // Change of Name in DL
//    @field:SerializedName("526")
//    var jsonMember526: String? = "",
//
//    // Change of DOB
//    @field:SerializedName("548")
//    var jsonMember548: String? = "",
//
//    )
