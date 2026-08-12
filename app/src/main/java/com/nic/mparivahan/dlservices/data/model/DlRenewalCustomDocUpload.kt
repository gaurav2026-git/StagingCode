package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import org.json.JSONArray


@Keep

data class DlRenewalCustomDocUpload(
    var applNo: String, var stateCode: String,
    var transCode: JSONArray
) {
    /*override fun toString(): String {
        return "{\"applNo\":\"$applNo\", \"stateCode\":\"$stateCode\", \"transCode\":$transCode }"
    }*/
}

// Document Upload Changes
@Keep
//data class DlRenewalInsertDocUpload(var applicationNumber: String, var stateCode: String) {
data class DlRenewalInsertDocUpload(
    var applicationNumber: String,
    var stCode: String,
    var agentId: String,
    var agentPW: String
) {
    /*  override fun toString(): String {
          return "{\"applicationNumber\":\"$applNo\", \"stateCode\":\"$stateCode\"}"
      }*/
}

@Keep

data class DlRenewalUploadDocFlow(
    var applNo: String,
    var transCode: String,
    var stateCode: String,
    var rtoCode: String,
    var acCode: Int,
    var acStatus: String,
    var flowSlno: String,
    var agentId: String,
    var agentPwd: String
) {
    override fun toString(): String {
        return "{\"applNo\":\"$applNo\", \"transCode\":\"$transCode\", \"stateCode\":\"$stateCode\", \"acCode\":\"$acCode\", \"rtoCode\":\"$rtoCode\", \"acStatus\":\"$acStatus\", \"flowSlno\":\"$flowSlno\", \"agentId\":\"$agentId\", \"agentPwd\":\"$agentPwd\"}"
    }
}

@Keep

data class UploadDocFlowResponse(

    @field:SerializedName("errCode")
    val errCode: Any? = null,

    @field:SerializedName("devmessage")
    val devmessage: String? = null,

    @field:SerializedName("message")
    val message: String? = null,

    @field:SerializedName("statusCode")
    val statusCode: Int? = null
)


