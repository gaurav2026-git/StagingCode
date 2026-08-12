package com.nic.mparivahan.dlservices.data.model.savelog

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep

data class SaveLogReq(

	@field:SerializedName("sarlogDlDob")
	var sarlogDlDob: String? = null,

	@field:SerializedName("sarlogMobileNo")
	var sarlogMobileNo: String? = null,

	@field:SerializedName("sarlogCtzId")
	var sarlogCtzId: Int? = null,

	@field:SerializedName("sarlog_eKYC")
	var sarlogEKYC: String? = null,

	@field:SerializedName("sarlogAadhar4")
	var sarlogAadhar4: Int? = null,

	@field:SerializedName("sarlogApplDate")
	var sarlogApplDate: String? = null,

	@field:SerializedName("sarlogPurCd")
	var sarlogPurCd: Int? = null,

	@field:SerializedName("sarlogOrgDonor")
	var sarlogOrgDonor: Boolean? = null,

	@field:SerializedName("sarlogGender")
	var sarlogGender: String? = null,

	@field:SerializedName("sarlogRtoCd")
	var sarlogRtoCd: String? = null,

	@field:SerializedName("sarlogApplNo")
	var sarlogApplNo: Int? = null,

	@field:SerializedName("sarlogStateCd")
	var sarlogStateCd: String? = null,

	@field:SerializedName("sarlogDlNumber")
	var sarlogDlNumber: String? = null,

	@field:SerializedName("sarlog_eSign")
	var sarlogESign: String? = null,

	@field:SerializedName("sarlogApplCat")
	var sarlogApplCat: String? = null
)
