package com.nic.mparivahan.dlservices.newlearner.DataClass

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
@Keep
data class NewLLAcknowledgement(

    @field:SerializedName("UC01-E167")
    val validLocationError: String = "",

    @field:SerializedName("UC01-E205")
    val vehicleClassError : String = "",

    @field:SerializedName("UC01-E150")
    val bloodGroupError: String = "",

    @field:SerializedName("UC01-E288")
    val mobileError: String = "",

    @field:SerializedName("UC01-E289")
    val same_mob_error: String = "",

    @field:SerializedName("fatherName")
    val fatherName : String = "",

    @field:SerializedName("dateofBirth")
    val dob: String = "",

    @field:SerializedName("applicationNo")
    val applicationNo : String = "",

    @field:SerializedName("applicantAddress")
    val applicantAddress: String = "",

    @field:SerializedName("smsConfirmation")
    val smsConfirmation: String = "",

    @field:SerializedName("referenceLink")
    val referenceLink : String = "",

    @field:SerializedName("bloodGroup")
    val bloodGroup: String = "",

    @field:SerializedName("applicantGender")
    val applicantGender: String = "",

    @field:SerializedName("servicesRequested")
    val servicesRequested : String = "",

    @field:SerializedName("smsToMobile")
    val smsToMobile: String = "",

    @field:SerializedName("documentaryProofsRequired")
    val documentaryProofsRequired: String = "",

    @field:SerializedName("rtoLocation")
    val rtoLocation: String = "",

    @field:SerializedName("name")
    val name: String = "",

    @field:SerializedName("applicationDate")
    val applicationDate: String = "",

    @field:SerializedName("UC01-E287")
    val nameMismatchError : String = "",

    @field:SerializedName("UC01-E164")
    val validSubDistrictInPermanent: String = "",

    @field:SerializedName("UC01-E219")
    val freshLLNotSaved: String = ""
)
