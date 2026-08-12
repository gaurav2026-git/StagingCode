package com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataModel


import androidx.annotation.Keep

@Keep

data class VmRegionDetailsDto(
    val offCd: Int?,
    val region: ArrayList<String>?,
    val regionCd: ArrayList<Int>?,
    val regionsCovered: ArrayList<Int>?,
    val stateCd: String?
):java.io.Serializable