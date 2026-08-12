package com.nic.mparivahan.dlservices.ui.appcancel.appdetailsPojo

data class SlotDetail(
    val age: Int,
    val applName: String,
    val applno: String,
    val dob: String,
    val gender: String,
    val relation: String,
    val reqObjlst: List<ReqObjlst>,
    val rtoCd: String,
    val rtoName: String,
    val slotDate: String,
    val slotTimings: String,
    val swdName: String
)