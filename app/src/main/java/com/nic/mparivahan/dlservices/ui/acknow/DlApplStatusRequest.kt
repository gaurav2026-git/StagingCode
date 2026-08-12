package com.nic.mparivahan.dlservices.ui.acknow

import androidx.annotation.Keep


@Keep

data class DlApplStatusRequest(
	val applicationNumber: String? = null,
	val dateOfBirth: String? = null,
	val agentServiceName : String = "sarathiservice",
	val agentId : String = "mobSARATHI",
	val agentPwd : String = "657d1c758e2e95af0014e16f5109f933",
	val agentIpAddress : String = "657d1c758e2e95af0014e16f5109f933"
)

