package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class DlRto(var requestBody: String?, var param: String?)

@Keep

data class DlRtoRequest(var stateCd: String?){
    override fun toString(): String {
        return "{\"stateCd\"=\"$stateCd\" }"
    }
}

@Keep

data class RtoResponse(
        @field:SerializedName("rtosMasterDto")
        val rtosMasterDto: RtosMasterDto? = null
)

@Keep

data class RtosMasterItem(
        @field:SerializedName("rto_code")
        val rtoCode: String? = null,

        @field:SerializedName("rto_name")
        val rtoName: String? = null
)

@Keep

data class RtosMasterDto(
        @field:SerializedName("RtosMaster")
        val rtosMaster: List<RtosMasterItem?>? = null,

        @field:SerializedName("status_code")
        val statusCode: String? = null,

        @field:SerializedName("status_desc")
        val statusDesc: String? = null
)

