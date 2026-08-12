package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class IniApiResponse(
    var encData: String,
    var message: String,
    var pgi_url: String,
    var statusCode: String,
    var statusDesc: String,
    var type: String,
    var url: String,
    var vurl: String
)