package com.nic.mparivahan.Sarathi.AddCov.PojoClass

import androidx.annotation.Keep

@Keep

data class ApplStatusACKDetail(
    val App_Full_Name: String,
    val DOB: String,
    val MSG: String,
    val QRCodeImg: String,
    val StCodeAck: String,
    val ackGender: String,
    val addCovsInNewLL: Boolean,
    val addTransInLLServices: Boolean,
    val applBlGr: String,
    val applSwdName: String,
    val applicationdate: String,
    val biomobileno: String,
    val biotempAdd1: String,
    val biotempAdd2: String,
    val biotempAdd3: String,
    val biotempdistName: String,
    val biotempstName: String,
    val biotempvillName: String,
    val dltransapplno: Int,
    val dltranspages: String,
    val dltranspages2: String,
    val dltranspages3: String,
    val docs4dltransactions: List<String>,
    val individualPrint: Boolean,
    val mp_trnsact: List<String>,
    val relationType: String,
    val rto: List<String>,
    val selectedCovs: String,
    val smsNoDLServices: String,
    val smsNoToDisplay: String
)