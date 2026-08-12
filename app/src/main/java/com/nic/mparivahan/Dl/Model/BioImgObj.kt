package com.nic.mparivahan.Dl.Model

import androidx.annotation.Keep
import java.io.Serializable

@Keep

data class BioImgObj(
    val bdDevId: String,
    val biApplno: String,
    val biBioCapturedDt: Any,
    val biBioId: String,
    val biConfirmCapture: Any,
    val biDigest: Any,
    val biDlno: Any,
    val biEndorsedt: Any,
    val biEndorsementNo: Any,
    val biEndorsetime: Any,
    val biLeftThumb: Any,
    val biLeftThumbDate: Any,
    val biLminutia: Any,
    val biLtm19794: Any,
    val biMinutiaCapturedThumb: Any,
    val biPhoto: String?,
    val biPhotoDate: Any,
    val biRightThumb: Any,
    val biRightThumbDate: Any,
    val biRminutia: Any,
    val biRtm19794: Any,
    val biSignDate: Any,
    val biSignature: String,
    val biTokenId: Any,
    val biusid: String
): Serializable