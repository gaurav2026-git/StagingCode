package com.nic.mparivahan.dlservices.ui.renewalofdl

import androidx.annotation.Keep

@Keep
data class RenewalValidation(
    var dlno: String,
    var dob: String,
    val rtoCodeDLTr: String,
    var applcatgDLserReq: String,
    var mobileNumber: String,
    var selectedDLSerList: SelectRenewalDLlist,
    val covsForRetest: ArrayList<String>
)