package com.nic.mparivahan.LLServices.editlearnerlicence.ModalData

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class PersonalDetailsModal(

    @field:SerializedName("fname")
    val fname: String = "",

    @field:SerializedName("relationType")
    val relationType: String = "",

    @field:SerializedName("swdLname")
    val swdLname: String = "",

    @field:SerializedName("gender")
    val gender: String = "",

    @field:SerializedName("countryOfBirthCode")
    val countryOfBirthCode : String = "",

    @field:SerializedName("countryOfBirth")
    val countryOfBirth: String = "",

    @field:SerializedName("bloodGroupCode")
    val bloodGroupCode: String = "",

    @field:SerializedName("mobileNumber")
    val mobileNumber: String = "",

    @field:SerializedName("fullName")
    val fullName: String = "",

    @field:SerializedName("dateOfBirth")
    val dateOfBirth: String = "",

    @field:SerializedName("mname")
    val mname: String = "",

    @field:SerializedName("swdFname")
    val swdFname: String ="",

    @field:SerializedName("lname")
    val lname: String = "",

    @field:SerializedName("eduQualCode")
    val eduQualCode: String = "",

    @field:SerializedName("eduQual")
    val eduQual: String = "",

    @field:SerializedName("swdMname")
    val swdMname: String = "",

    @field:SerializedName("idMarks1")
    val idMarks1: String = "",

    @field:SerializedName("idMarks2")
    val idMarks2: String = "",

    @field:SerializedName("email")
    val email: String = "",

    @field:SerializedName("altMobileNumber")
    val altMobileNo: String = ""

): Parcelable
