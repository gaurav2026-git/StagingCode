package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep

data class DlDist(var agentId: String?, var agentPwd: String?,
                    var agentIpAddress: String?, var agentServiceName: String?, var stCode: String)


@Keep

data class DistResponse(

        @field:SerializedName("status_code")
        val statusCode: String? = null,

        @field:SerializedName("status_desc")
        val statusDesc: String? = null,

        @field:SerializedName("DistrictMaster")
        val distMaster: List<DistrictsMasterItem?>? = null
)


@Keep

data class DistrictsMasterItem(

        @field:SerializedName("dist_name")
        val distName: String? = null,

        @field:SerializedName("dist_code")
        val distCode: String? = null
)
