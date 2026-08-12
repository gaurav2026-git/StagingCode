package com.nic.mparivahan.DLServicesAuth.Model.RTO

import androidx.annotation.Keep


@Keep

data class DlLastRtoDetailsDto(
    var Result: List<Result>,
    var status_code: String,
    var status_desc: String,
    var ReqStatus: String
)