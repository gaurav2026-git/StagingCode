package com.nic.mparivahan.VahanEkyc

import androidx.annotation.Keep

@Keep

class AadarkycVerify {

    @Keep
    class dOEkyc
    {
        var mobileverify:Boolean? = false
        var status: String? = null
        var last_four_mobile: String? = null

    }

    @Keep
    class DoAadhaarResponse {
        var aadhaarNo: String? = null
        var reason: String? = null
        var status: String? = null
        var txnNo: String? = null
        var dOAuthOTP: dOEkyc? = null
    }

    @Keep

    class Response
    {
        var responseBody : String?= null
        var doAadhaarResponse: DoAadhaarResponse? = null

    }
}