package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class DlVillageOrTown(var agentId: String?, var agentPwd: String?, var agentIpAddress: String?, var agentServiceName: String?,
                    var stCode: String, var distCode: String, var subDistCode: String, var villageOrTown: String)
@Keep

data class VillageOrTownResponse(

        @field:SerializedName("status_code")
        val statusCode: String? = null,

        @field:SerializedName("status_desc")
        val statusDesc: String? = null,

        @field:SerializedName("VillageAndTownMaster")
        val villageMaster: List<VillageOrTownMasterItem?>? = null
)


@Keep

data class VillageOrTownMasterItem(

        @field:SerializedName("village_name")
        val villageName: String? = null,

        @field:SerializedName("village_code")
        val villageCode: String? = null
)
