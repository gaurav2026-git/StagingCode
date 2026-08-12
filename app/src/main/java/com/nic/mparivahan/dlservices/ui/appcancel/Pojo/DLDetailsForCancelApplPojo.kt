package com.nic.mparivahan.dlservices.ui.appcancel.Pojo

import android.os.Parcelable
import androidx.annotation.Keep
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class DLDetailsForCancelApplPojo(
    val status_code: String = "",
    val status_desc: String = "",
    val Slot_Details: ArrayList<CancelApplSlotDetailsPojo>,
) : Parcelable
