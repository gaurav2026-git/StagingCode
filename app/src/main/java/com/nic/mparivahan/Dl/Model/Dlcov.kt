package com.nic.mparivahan.Dl.Model

import androidx.annotation.Keep
import java.io.Serializable
@Keep

data class Dlcov(
    val covIssueAuthCode: String,
    val covabbrv: String,
    val covdesc: String,
    val dcApplno: String,
    val dcCovStatus: String,
    val dcCovcd: Int,
    val dcEndorsetime: String,
    val dcIssuedt: String,
    val dcLicno: String,
    val endouserid: Int,
    val olaName: String,
    val olacd: String,
    val veShortdesc: String,
    val vecatg: String
):Serializable