package com.nic.mparivahan.LLServices.editlearnerlicence.ModalData

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class DetailsSuccessModal(
    @field:SerializedName("status_code")
    val statusCode: String = "",

    @field:SerializedName("status_desc")
    val statusDesc : String = "",

    @field:SerializedName("licenceFromState")
    val licenceFromState: String = "",

    @field:SerializedName("applCatg")
    val applCatg: String = "",

    @field:SerializedName("allowNewAddr")
    val allowNewAddr: Boolean ,

    @field:SerializedName("applDate")
    val applDate : String = "",

    @field:SerializedName("applicationNumber")
    val applicationNumber : String = "",

    @field:SerializedName("licenceFromRTOCode")
    val licenceFromRTOCode: String = "",

    @field:SerializedName("licenceFromStateCode")
    val licenceFromStateCode: String = "",

    @field:SerializedName("reference")
    val reference: String = "",

    @field:SerializedName("licenceFromRTO")
    val licenceFromRTO : String = "",

    @field:SerializedName("jurisdiction")
    val jurisdiction: String = "",

    @field:SerializedName("willingToDonate")
    val willingToDonate: Boolean,

    @field:SerializedName("personalDetails")
    val personalDetails : ArrayList<PersonalDetailsModal>? = null,

    @field:SerializedName("AddressDetails")
    val AddressDetails : ArrayList<AddressDetailsModal>? = null,

    @field:SerializedName("selectedCovsList")
    val selectedCovList : ArrayList<SelectedCovListModal>? = null,

    @field:SerializedName("covDetails")
    val covDetails : ArrayList<CovDetailsModal>? = null,

    @field:SerializedName("LLDetails")
    val LLDetails: LLDetailsModal,
): Parcelable
