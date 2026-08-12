package com.nic.mparivahan.fetchSarathiLog.FetchSarthiPojo

import androidx.annotation.Keep
import com.nic.mparivahan.FetchVahanLog.Pojo.VahanLog


@Keep

data class SarathiLog(
    val sarlogAadhar4: Any,
    val sarlogApplCat: String,
    val sarlogApplDate: String,
    val sarlogApplNo: Long,
    val sarlogCtzId: Int,
    val sarlogDlDob: String,
    val sarlogDlNumber: String,
    val sarlogDocUplDate: Any,
    val sarlogFeeAmt: Any,
    val sarlogFeeDate: String,
    val sarlogGender: String,
    val sarlogMobileNo: String,
    val sarlogOrgDonor: Boolean,
    val sarlogPhotoUplDate: Any,
    val sarlogPurCd: Int,
    val sarlogRecordId: Int,
    val sarlogRtoCd: String,
    val sarlogStateCd: String,
    val sarlog_eKYC: String,
    val sarlog_eSign: String
)
  /*  :Comparable<SarathiLog> {
    override fun compareTo(other: SarathiLog): Int
    {
        return sarlogApplDate.compareTo(other.sarlogApplDate)
    }
}*/