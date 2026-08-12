package com.nic.mparivahan.FetchVahanLog.Pojo

import androidx.annotation.Keep
import com.nic.mparivahan.Account.Model.State


@Keep

data class VahanLog(
    val vahlogAadhar4: Int,
    val vahlogApplDate: String,
    val vahlogApplNo: String,
    val vahlogChassis5: String,
    val vahlogCtzId: Int,
    val vahlogEngine5: String,
    val vahlogDocUplDate: String,
    val vahlogFeeDate: String,
    val vahlogMobileNo: String,
    val vahlogPurCd: Int,
    val vahlogRcNumber: String,
    val vahlogRecordId: Int,
    val vahlogReptDate: String?="",
    val vahlogReptNo: String,
    val vahlogRtoCd: String,
    val vahlogStateCd: String,
    val vahlogVhClass: String,
    val vahlog_eKYC: String,
    val vahlog_eSign: String,
    val vahlogFeeAmt: String,
    val vahlogPhotoUplDate: String,
)

  /*  :Comparable<VahanLog> {
    override fun compareTo(other: VahanLog): Int
    {
        return vahlogApplDate.compareTo(other.vahlogApplDate)
    }
}*/