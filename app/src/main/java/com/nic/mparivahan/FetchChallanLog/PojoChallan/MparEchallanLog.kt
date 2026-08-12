package com.nic.mparivahan.FetchChallanLog.PojoChallan

import androidx.annotation.Keep
import com.nic.mparivahan.fetchSarathiLog.FetchSarthiPojo.SarathiLog


@Keep

data class MparEchallanLog(
    val challanAmt: String,
    val echlogChallanDate: String,
    val echlogChallanStatus: String,
    val echlogCreatedAt: String,
    val echlogCtzId: Long,
    val echlogDeptCd: Int,
    val echlogDocNumber: String,
    val echlogDocType: String,
    val echlogMobileNo: String,
    val echlogPaymentDate: String,
    val echlogReceiptNo: String,
    val echlogRecordId: Int,
    val echlogRtoCd: Int,
    val echlogStateCd: String,
    val echlogTransId: String,
    val echlogchallannumber: String
)

   /* :Comparable<MparEchallanLog> {
    override fun compareTo(other: MparEchallanLog): Int
    {
        return echlogChallanDate.compareTo(other.echlogChallanDate)
    }
}*/