package com.nic.mparivahan.DLServicesAuth.CheckEligibility

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep

data class FormOneRequest(

    var agentId: String,

    var agentPwd: String,

    var agentIpAddress : String,

    var agentServiceName : String,

    var rtoCode: String,

    var reqTrans: ArrayList<Int>

)

