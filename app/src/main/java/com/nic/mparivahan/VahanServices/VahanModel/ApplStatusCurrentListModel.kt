package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class ApplStatusCurrentListModel(
    val appl_no: String,
    val appl_dt : String,
    val regno : String,
    val purCd : Int,
    val purCdDescr : String,
    val currentstatus : String,
    val curr_off_cd:Any,
    val statusDesc : String,
    val registeredAt : String,
    val offName : String?,
    val facelesstransaction : Boolean,
    val isdocuploadpending: Boolean,
    val appointmentpending:Boolean,
    val receiptNo:String?,
    val chassisNo:String?,
    val isrtorejection:Boolean,
    val isdraftpending:Boolean,
    val appointmentRequired:Boolean,
    val documentsRequired:Boolean,
    val publicRemark : String?,
    val auth_mode:String
    )
