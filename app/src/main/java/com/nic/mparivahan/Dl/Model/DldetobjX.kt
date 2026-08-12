package com.nic.mparivahan.Dl.Model

import androidx.annotation.Keep
import java.io.Serializable
@Keep

data class DldetobjX(
    val bioImgObj: BioImgObjX,
    val bioObj: BioObjX,
    val dbLoc: String,
    val dlcovs: List<Dlcov>,
    val dlobj: DlobjX,
    val errorcd: Int,
    val transReqObj: List<TransReqObj>
): Serializable