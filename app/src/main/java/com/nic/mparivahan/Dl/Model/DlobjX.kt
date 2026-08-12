package com.nic.mparivahan.Dl.Model

import androidx.annotation.Keep
import java.io.Serializable

@Keep

data class DlobjX(
    val dlIssueauth: String,
    val dlIssuedt: String,
    val dlLatestTrcode: Int,
    val dlLicno: String,
    val dlNtValdfrDt: String,
    val dlTrValdfrDt: String?,
    val dlTrValdtoDate: String?,
    val dlTrValdtoDt: String?,
    val dlNtValdtoDt: String,
    val dlOldLicno: String,
    val dlPrintDate: String,
    val dlPrintStatus: String,
    val dlRecGenesis: String,
    val dlRtoCode: String,
    val dlSeqno: String,
    val dlStatus: String,
    val dlTokenId: Int,
    val dlUsid: Int,
    val enforceRemark: String,
    val olaName: String,
    val olacode: String,
    val omOfficeTownname: String,
    val omRtoFullname: String,
    val omRtoShortname: String,
    val stateName: String,
    val statecd: String
):Serializable