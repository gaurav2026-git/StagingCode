package com.nic.mparivahan.dlservices.data.model.idp

import androidx.annotation.Keep


@Keep

class IdpRequestGetNations {

	/*override fun toString(): String {
		return "{\"agentId\":\"$agentId\", " +
				"\"agentPwd\":\"$agentPwd\", \"agentIpAddress\":\"$agentIpAddress\", \"agentServiceName\":\"$agentServiceName\"}"
	}*/
}

@Keep

data class GetNatVisaIssbleForNatCodeRequest(var natCd: String?, var agentId: String?, var agentPwd: String?, var agentIpAddress: String?, var agentServiceName: String?) {
	override fun toString(): String {
		return "{\"natCd\":\"$natCd\", \"agentId\":\"$agentId\", " +
				"\"agentPwd\":\"$agentPwd\", \"agentIpAddress\":\"$agentIpAddress\", \"agentServiceName\":\"$agentServiceName\"}"
	}
}