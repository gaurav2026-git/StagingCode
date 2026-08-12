package com.nic.mparivahan.dlservices.ui.appcancel.Pojo

import android.os.Parcelable
import androidx.annotation.Keep
import kotlinx.android.parcel.Parcelize

@Keep
@Parcelize
data class CancelApplSlotDetailsPojo(
    val rtoName: String = "",
    val rtoCd: String = "",
    val gender: String = "",
    val dob: String = "",
    val applName: String = "",
    val applno: String = "",
    val swdName: String = "",
    val slotDate: String = "",
    val slotTimings: String = "",
    val age: String = "",
    val relation: String = "",
    val reqObjlst: ArrayList<CancelApplReqObjList>,
) : Parcelable
