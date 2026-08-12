package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep

data class ModifiedListOfDisposeApplModel(
    val transaction_no : String,
    val pur_cd : Int,
    val regn_no : String,
    val application_status : String,
    val request_dt : String,
    val state_cd : String,
    val off_cd : Int,
    val descr: String
): Serializable
