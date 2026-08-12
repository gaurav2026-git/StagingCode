package com.nic.mparivahan.DLServicesAuth.Wrapper.EkycResponse

import androidx.annotation.Keep
import com.nic.mparivahan.VahanEkyc.Wrapper.EkycResponse.MessageParam
@Keep
data class ApiMessage(
    val developerMessage: String,
    val message: String,
    val messageParam: List<MessageParam>,
    val statusCode: Int
)