package com.nic.mparivahan.dlservices.data.model.mobupdate

import androidx.annotation.Keep
import java.io.Serializable


@Keep

data class DlUpdateMobileRequest(var p2Dob: String?, var p3Type: String?,
                                 var p4OldMob: String?, var enc: Boolean?,
                                 var p1DlNumber: String?, var p5NewMob: String?): Serializable


@Keep

data class DlGetMobileRequest(var p2Dob: String?, var p3Type: String?,
                                 var enc: Boolean?, var p1DlNumber: String?): Serializable

   /* override fun toString(): String {
        return "{\"houseNo\":\"$houseNo\", \"street\":\"$street\", \"location\":\"$location\"" +
                " , \"villageOrTown\":\"$villageOrTown\", \"subDistrict\":\"$subDistrict\" , \"district\":\"$district\", \"state\":\"$state\" , \"pinCode\":\"$pinCode\" }"
    }*/


