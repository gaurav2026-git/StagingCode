package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep


@Keep

data class DlRequestForEligibilityRequest(val requestBody: String, val param: String)

@Keep

data class DlRequestForEligibility(var applNumber: String) {
    var dob: String = ""
    var stateCd: String = ""
    constructor(applNumber: String, dob: String, stateCd: String): this(applNumber){
        this.dob = dob
        this.stateCd = stateCd
    }
    override fun toString(): String {
        return "{\"dlNumber\"=\"$applNumber\", \"dob\"=\"$dob\", \"rtoCd\"=\"$stateCd\" }"
    }
}

@Keep
data class DlRequestForEligibilityResponse(val responseBody: String?, val param: String?)


