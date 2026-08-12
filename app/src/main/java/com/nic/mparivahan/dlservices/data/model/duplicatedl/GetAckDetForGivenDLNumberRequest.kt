package com.nic.mparivahan.dlservices.data.model.duplicatedl

data class GetAckDetForGivenDLNumberRequest(var dlno: String?, var dob: String?, var rtoCodeDLTr: String?,
											var willtoDonateOrgans: String?,
											var selectedDLSerList: String?,
											var dupDlReasonCode: Int?, var dupDlReasonName: String?,
											var agentId: String?, var agentPwd: String?, var agentIpAddress: String?, var agentServiceName: String?) {
	override fun toString(): String {
		return "{\"dlno\":\"$dlno\", \"dob\":\"$dob\", \"rtoCodeDLTr\":\"$rtoCodeDLTr\", " +
				"\"willtoDonateOrgans\":\"$willtoDonateOrgans\", " +
				"\"selectedDLSerList\":$selectedDLSerList, \"dupDlReasonCode\":$dupDlReasonCode, " +
				"\"dupDlReasonName\":\"$dupDlReasonName\", \"agentId\":\"$agentId\", \"agentPwd\":\"$agentPwd\"," +
				" \"agentIpAddress\":\"$agentIpAddress\", \"agentServiceName\":\"$agentServiceName\"}"
	}
}

/*
override fun toString(): String {
	return "{\"dlno\":\"$dlno\", \"dob\":\"$dob\", \"rtoCodeDLTr\":\"$rtoCodeDLTr\", " +
			"\"applcatgDLserReq\":\"$applcatgDLserReq\", \"dlHolderAltMobMum\":\"$dlHolderAltMobMum\", \"willtoDonateOrgans\":\"$willtoDonateOrgans\", " +
			"\"selectedDLSerList\":$selectedDLSerList, \"dupDlReasonCode\":$dupDlReasonCode, " +
			"\"dupDlReasonName\":\"$dupDlReasonName\", \"agentId\":\"$agentId\", \"agentPwd\":\"$agentPwd\"," +
			" \"agentIpAddress\":\"$agentIpAddress\", \"agentServiceName\":\"$agentServiceName\"}"
}*/
