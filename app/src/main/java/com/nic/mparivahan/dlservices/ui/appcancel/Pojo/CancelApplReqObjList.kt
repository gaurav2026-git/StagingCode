package com.nic.mparivahan.dlservices.ui.appcancel.Pojo

import android.os.Parcelable
import androidx.annotation.Keep
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class CancelApplReqObjList(
    val trtrcd: Int = 0,
    val covs: String = "",
    val covcd: String = "",
    val transaction: String = "",
    val trans: String = "",
    val slno: String = "",
) : Parcelable
