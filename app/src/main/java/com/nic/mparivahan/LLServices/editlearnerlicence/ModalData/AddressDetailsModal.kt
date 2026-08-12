package com.nic.mparivahan.LLServices.editlearnerlicence.ModalData

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class AddressDetailsModal(

    @field:SerializedName("permDistrict")
    val permDistrict: String = "",

    @field:SerializedName("permHouseNo")
    val permHouseNo: String = "",

    @field:SerializedName("presDistrict")
    val presDistrict: String = "",

    @field:SerializedName("presHouseNo")
    val presHouseNo: String = "",

    @field:SerializedName("presStreet")
    val presStreet: String = "",

    @field:SerializedName("permSubDistrictCode")
    val permSubDistrictCode: String = "",

    @field:SerializedName("presState")
    val presState: String = "",

    @field:SerializedName("permStateCode")
    val permStateCode: String = "",

    @field:SerializedName("permState")
    val permState: String = "",

    @field:SerializedName("presCityCode")
    val presCityCode: String = "",

    @field:SerializedName("permVillageOrTown")
    val permVillageOrTown: String = "",

    @field:SerializedName("presCity")
    val presCity: String = "",

    @field:SerializedName("presSubDistrict")
    val presSubDistrict: String = "",

    @field:SerializedName("presPinCode")
    val presPinCode: String = "",

    @field:SerializedName("permSubDistrict")
    val permSubDistrict: String = "",

    @field:SerializedName("permCityCode")
    val permCityCode: String = "",

    @field:SerializedName("presDistrictCode")
    val presDistrictCode: String = "",

    @field:SerializedName("presSubDistrictCode")
    val presSubDistrictCode: String = "",

    @field:SerializedName("permLocation")
    val permLocation: String = "",

    @field:SerializedName("presStateCode")
    val presStateCode: String = "",

    @field:SerializedName("presLocation")
    val presLocation: String = "",

    @field:SerializedName("permDistrictCode")
    val permDistrictCode: String = "",

    @field:SerializedName("stayPeriodMonths")
    val stayPeriodMonths: String = "",

    @field:SerializedName("permCity")
    val permCity: String = "",

    @field:SerializedName("permStreet")
    val permStreet: String = "",

    @field:SerializedName("presVillageOrTown")
    val presVillageOrTown: String = "",

    @field:SerializedName("permPinCode")
    val permPinCode: String = "",

    @field:SerializedName("stayPeriodYears")
    val stayPeriodYears: String = "",

): Parcelable
