package com.nic.mparivahan.Dl.Model

import androidx.annotation.Keep
import java.io.Serializable

@Keep

data class BioImgObjX(
    val bdDevId: Int,
    val biApplno: Long,
    val biBioCapturedDt: String,
    val biBioId: String,
    val biConfirmCapture: Int,
    val biDigest: String,
    val biEndorsedt: String,
    val biEndorsetime: String,
    val biPhoto: String,
    val biPhotoDate: String,
    val biSignDate: String,
    val biSignature: String,
    val biTokenId: Int,
    val biusid: Int
):Serializable