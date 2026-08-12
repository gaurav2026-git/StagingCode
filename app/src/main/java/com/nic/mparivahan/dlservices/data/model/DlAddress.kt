package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep
import java.io.Serializable


@Keep

data class DlAddress(var houseNo: String?, var street: String?,
                     var location: String?, var villageOrTown: String?,
                     var subDistrict: String?, var district: String?,
                     var state: String, var pinCode: String?): Serializable{

   /* override fun toString(): String {
        return "{\"houseNo\":\"$houseNo\", \"street\":\"$street\", \"location\":\"$location\"" +
                " , \"villageOrTown\":\"$villageOrTown\", \"subDistrict\":\"$subDistrict\" , \"district\":\"$district\", \"state\":\"$state\" , \"pinCode\":\"$pinCode\" }"
    }*/
}

