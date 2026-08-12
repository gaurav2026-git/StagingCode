package com.nic.mparivahan.Dl.DLServiceWithoutDobModel

import androidx.annotation.Keep


@Keep

data class Dlcov(
    val badgeIssuedAuth: Any,
    val badgeIssuedt: Any,
    val badgeNo: Any,
    val covIssueAuthCode: Any,
    val covIssuedt: Any,
    val covabbrv: String,
    val covdesc: String,
    val dbcImvDesig: Any,
    val dbcImvName: Any,
    val dcApplno: Long,
    val dcAuthDt: Any,
    val dcAuthNo: Any,
    val dcCovStatus: String,
    val dcCovcd: Int,
    val dcEndorseNo: Any,
    val dcEndorsedt: Any,
    val dcEndorsetime: Any,
    val dcInvcrgNo: Any,
    val dcInvrgdesc: Any,
    val dcIssRtocode: Any,
    val dcIssuedt: String,
    val dcLicno: String,
    val dcReflicNo: Any,
    val dcReflicType: String,
    val dcTokenId: Any,
    val dlBacklogCovEndtime: Any,
    val dlTestdate: Any,
    val endouserid: Int,
    val olaName: String,
    val olacd: String,
    val veBadgeIssue: Any,
    val veShortdesc: String,
    val vecatg: String
)