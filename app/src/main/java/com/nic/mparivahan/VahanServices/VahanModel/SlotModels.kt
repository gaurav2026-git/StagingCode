package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep
data class SlotResponse (

    @SerializedName("status_code"  ) var statusCode  : String?           = null,
    @SerializedName("status_desc"  ) var statusDesc  : String?           = null,
    @SerializedName("slot_Details" ) var slotDetails : List<SlotDetails> = arrayListOf()

)
@Keep

data class Slots (

    @SerializedName("timeForDisp"   ) var timeForDisp   : String?  = null,
    @SerializedName("avalableSeats" ) var avalableSeats : Int?     = null,
    @SerializedName("qaflag"        ) var qaflag        : Boolean? = null,
    @SerializedName("qcflag"        ) var qcflag        : Boolean? = null,
    @SerializedName("slotNo"        ) var slotNo        : Int?     = null,
    @SerializedName("hflag"         ) var hflag         : Boolean? = null

)
@Keep

data class SlotDetails (

    @SerializedName("date"  ) var date  : String?     = null,
    @SerializedName("label" ) var label : String?     = null,
    @SerializedName("slots" ) var slots : List<Slots> = arrayListOf()

)