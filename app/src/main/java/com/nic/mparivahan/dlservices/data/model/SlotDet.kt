package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep

@Keep

class SlotDet {
    var quotadt: String = ""
    var timeForDisp: String = ""
    var avalableSeats = 0
    var qaflag = false
    var qcflag = false
    var slotNo = 0
    var hflag = false
    var rtoCode: String = ""
}