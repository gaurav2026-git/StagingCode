package com.nic.mparivahan.Sarathi.AddCov.PojoClass

import androidx.annotation.Keep
import java.io.Serializable

@Keep

data class ApplStatusDetails(
    val Eligiblecovs_EnableMode: ArrayList<String>,
    val IDM1: String,
    val IDM2: String,
    val MobileNO: String,
    val PERMANENT_ADD1: String,
    val PERMANENT_ADD2: String,
    val PERMANENT_ADD3: String,
    val PERMANENT_DISTRICTCODE: String,
    val PERMANENT_PINCODE: String,
    val PERMANENT_SUBDICTCODE: String,
    val PERMANENT_State: String,
    val PERMANENT_VILLAGE: String,
    val PRESENT_ADD1: String,
    val PRESENT_ADD2: String,
    val PRESENT_ADD3: String,
    val PRESENT_DISTRICTCODE: String,
    val PRESENT_PINCODE: String,
    val PRESENT_SUBDICTCODE: String,
    val PRESENT_State: String,
    val PRESENT_VILLAGE: String,
    val Qualcd_Desc: String,
    val StateCd: String,
    val age: Int,
    val allowNewAddr: Boolean,
    val altMobileNumber: String,
    val applDate: String,
    val applName: String,
    val applno: String,
    val bloodGroup: String,
    val countryOfBirth: String,
    val dbLocation: String,
    val dob: String,
    val emailId: String,
    val freshInAddTransaction: String,
    val gender: String,
    val licence: String,
    val placeOfBirth: String,
    val porting: Boolean,
    val relation: String,
    val rtoCd: String,
    val selectedCovs: String,
    val swdName: String,
    val trcode: Int
): Serializable