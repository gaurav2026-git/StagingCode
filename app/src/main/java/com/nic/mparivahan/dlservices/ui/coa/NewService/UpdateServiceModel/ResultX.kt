package com.nic.mparivahan.dlservices.ui.coa.NewService.UpdateServiceModel

import androidx.annotation.Keep


@Keep

data class ResultX(
    val NTValidities: String,
    val TRValidities: String,
    val applicantAddress: String,
    val applicantGender: String,
    val applicantname: String,
    val applicationNo: String,
    val barCode: String,
    val bloodGroup: String,
    val dLCOVNames: String,
    val dateofBirth: String,
    val dlno: String,
    val documentaryProofsRequired: String,
    val fatherName: String,
    val isFaceless: String,
    val llReqforRetestMsg: String,
    val note1: String,
    val note2: String,
    val note3: String,
    val note4: String,
    val referenceLink: String,
    val rtoLocation: String,
    val servicesRequested: ServicesRequested
)