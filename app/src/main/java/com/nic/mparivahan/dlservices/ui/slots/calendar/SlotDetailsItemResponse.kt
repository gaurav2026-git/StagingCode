package com.nic.mparivahan.dlservices.ui.slots.calendar

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName



@Keep
data class SlotDetailsItemResponse(

	@field:SerializedName("status_code")
	val statusCode: String? = null,

	@field:SerializedName("status_desc")
	val statusDesc: String? = null,

	@field:SerializedName("Slot_Details")
	val slotDetails: ArrayList<SlotDetailsItem>
)

@Keep

data class SlotDetailsItem(

	@field:SerializedName("quotadt")
	val quotadt: String? = null,

	@field:SerializedName("timeForDisp")
	val timeForDisp: String? = null,

	@field:SerializedName("avalableSeats")
	val avalableSeats: Int = 0,

	@field:SerializedName("qaflag")
	val qaflag: Boolean? = null,

	@field:SerializedName("qcflag")
	val qcflag: Boolean? = null,

	@field:SerializedName("slotNo")
	val slotNo: Int? = null,

	@field:SerializedName("hflag")
	val hflag: Boolean? = null,

	@field:SerializedName("rtoCode")
	val rtoCode: String? = null
)
