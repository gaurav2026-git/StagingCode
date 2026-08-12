package com.nic.mparivahan.VahanServices.VahanModel
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName


@Keep
class SlotDateModel(var color: Int, var text: String, dateSlotModel: DateSlotModel) {
    var dateSlotModel : DateSlotModel? = dateSlotModel

}

@Keep
class DateSlotModel {
    @SerializedName("quotadt"       ) var date       : String?  = null
    @SerializedName("timeForDisp"   ) var time   : String?  = null
    @SerializedName("avalableSeats" ) var availabelSeet : Int?     = null
    @SerializedName("qaflag"        ) var quotaAvailableFlag        : Boolean? = null
    @SerializedName("qcflag"        ) var quotaCompleteFlag        : Boolean? = null
    @SerializedName("slotNo"        ) var slotNo        : Int?     = null
    @SerializedName("hflag"         ) var holidayFlag         : Boolean? = null
    @SerializedName("rtoCode"       ) var rtoCode       : String?  = null
}