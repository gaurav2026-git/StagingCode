package com.nic.mparivahan.dlservices.data.model.duplicatedl

import androidx.annotation.Keep


@Keep

data class GetLastRtoDuplicateRequest(var dlno: String?, var dob: String?, var agentId: String?, var agentPwd: String?, var agentIpAddress: String?, var agentServiceName: String?) {
    override fun toString(): String {
        return "{\"dlno\":\"$dlno\", \"dob\":\"$dob\", \"agentId\":\"$agentId\", " +
                "\"agentPwd\":\"$agentPwd\", \"agentIpAddress\":\"$agentIpAddress\", \"agentServiceName\":\"$agentServiceName\"}"
    }
}
