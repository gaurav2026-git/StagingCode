package com.nic.mparivahan.dlservices.ui.renewalofdl.Revalidation

import com.nic.mparivahan.dlservices.ui.renewalofdl.SelectRenewalDLlist
import androidx.annotation.Keep

@Keep
data class RenewalCoaValidation (

    var dlno: String,
    var dob: String,
    val rtoCodeDLTr: String,
    var applcatgDLserReq: String,
    var mobileNumber: String,
    var selectedDLSerList: SelectRenewalCoalist,
    val covsForRetest: ArrayList<String>,

    var dlHolderAltMobMum: String,
    var willtoDonateOrgans: String,
    var changeOfAddReq: String,
    var perHouseNo: String,
    var perStreet: String,
    var perLocation: String,
    var permVillageOrTown: String,
    var perSubDistrict: String,
    var perDistrict: String,
    var perState: String,
    var perPinCode: String,
    var presHouseNo: String,
    var presStreet: String,
    var presLocation: String,
    var presVillageOrTown: String,
    var presSubDistrict: String,
    var presDistrict: String,
    var presState: String,
    var presPincode: String

)

