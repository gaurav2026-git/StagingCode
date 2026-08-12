package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVModel

import androidx.annotation.Keep

@Keep

data class VhClasse(
    val classtype: Int,
    val convertibleclasses: String,
    val descr: String,
    val transportcatg: String,
    val vhclass: Int
)