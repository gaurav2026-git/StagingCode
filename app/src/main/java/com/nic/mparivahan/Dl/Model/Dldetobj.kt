package com.nic.mparivahan.Dl.Model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import java.io.Serializable
@Keep

data class Dldetobj(
    //@field:SerializedName("bioImgObj")
    val bioImgObj: BioImgObj?,
    ///@field:SerializedName("bioObj")
    val bioObj: BioObj,
    //@field:SerializedName("dlobj")
    val dlobj: Dlobj,

    val erormsg: Any,
    val errorcd: String
): Serializable