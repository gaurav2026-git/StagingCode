package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class DlState(var agentId: String?, var agentPwd: String?,
                    var agentIpAddress: String?, var agentServiceName: String?)
@Keep

data class StateResponse(

        @field:SerializedName("status_code")
        val statusCode: String? = null,

        @field:SerializedName("status_desc")
        val statusDesc: String? = null,

        @field:SerializedName("StateMaster")
        val stateMaster: List<StateMasterItem?>? = null
)
@Keep

data class StateMasterItem(

        @field:SerializedName("state_name")
        val stateName: String? = null,

        @field:SerializedName("state_code")
        val stateCode: String? = null
)
