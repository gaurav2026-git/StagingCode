package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep
data class PermitCustStateResp(
    val allowedVchClassNoresct: String,
    val applicationPrintAllowed: Boolean,
    val countSignAfterAuth: Boolean,
    val countSignReccmLtr: Boolean,
    val counterSignWithoutReccmLtr: Boolean,
    val duplicatePermit: Boolean,
    val editableInsurance: String,
    val endoresementPermit: Boolean,
    val freshPermit: Boolean,
    val freshWithoutVehicle: Boolean,
    val homeAuth: Boolean,
    val insuranceCheckPurCd: String,
    val offCd: Int,
    val paymorthFee: Boolean,
    val permitCatg: String,
    val permitPrintAllowed: Boolean,
    val permitPrintConfig: Any,
    val permitPrintPurcd: String,
    val permitType: String,
    val renewPemit: Boolean,
    val renewalTemporaryPermit: Boolean,
    val routeDisabledViaRegion: String,
    val specialPemit: Boolean,
    val stateCd: String,
    val surrCountSignPermit: Boolean,
    val surrenderPermit: Boolean,
    val temporaryPemit: Boolean,
    val vchClass: String
):Serializable