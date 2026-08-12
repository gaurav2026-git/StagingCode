package com.nic.mparivahan.Dl.Model

import androidx.annotation.Keep
import java.io.Serializable

@Keep

data class DLServiceResponseModleV1(
    val dldetobj: List<DldetobjX>,
    var statusDesc:String?,
    var statusCode:String?


):Serializable