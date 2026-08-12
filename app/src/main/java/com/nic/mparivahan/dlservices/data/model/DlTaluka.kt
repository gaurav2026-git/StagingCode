package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName



@Keep

data class DlTaluka(var agentId: String?, var agentPwd: String?,
                    var agentIpAddress: String?, var agentServiceName: String?,var stCode: String, var distCode: String)


@Keep

data class TalukaResponse(

        @field:SerializedName("status_code")
        val statusCode: String? = null,

        @field:SerializedName("status_desc")
        val statusDesc: String? = null,

        @field:SerializedName("SubDistrictMaster")
        val takulaMaster: List<TalukaMasterItem?>? = null
)

@Keep

data class TalukaMasterItem(

        @field:SerializedName("subDist_name")
        val subDistname: String? = null,

        @field:SerializedName("subDist_code")
        val subDistcode: String? = null
)
