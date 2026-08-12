package com.nic.mparivahan.LLServices
import androidx.annotation.Keep

/*data class SubmitLlServiceAPI(
    var applicationNumber: Int,
    var dateOfBirth: String,
    var msg: String
)*/




@Keep
data class SubmitLlServiceAPI(
        val applicationNumber: String,
        var dateOfBirth: String,
        var msg: String
)