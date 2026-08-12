package com.nic.mparivahan.dlservices.data.model.duplicatedl

import androidx.annotation.Keep

@Keep

data class GetReasonsTransWiseRequest(var transCode: String?) {
    /*override fun toString(): String {
        return "{\"transCode\":\"$transCode\", \"agentId\":\"$agentId\", " +
                "\"agentPwd\":\"$agentPwd\", \"agentIpAddress\":\"$agentIpAddress\", \"agentServiceName\":\"$agentServiceName\"}"
    }*/
}
