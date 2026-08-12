package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep

data class OwnerIdentification(
    val aadhar_no: String?,
    val appl_no: Any?,
    val dlRequired: Boolean?,
    val dlValidationRequired: Boolean?,
    val dl_no: String?,
    val email_id: String?,
    val flag: Boolean?,
    val mobileNoEditable: Boolean?,
    val mobile_no: Long?,
    val ownerCatg: Int?,
    val pan_no: String?,
    val passport_no: String?,
    val ration_card_no: String?,
    val regn_no: Any?,
    val state_cd: Any?,
    val voter_id: String?
):Serializable