package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVModel

import androidx.annotation.Keep

@Keep
data class Data(
    val evAlterationOfVehicle: Any,
    val ownerInfo: OwnerInfo,
    val vhClasses: ArrayList<VhClasse>,
    val vmFuel: ArrayList<VmFuel>,
    val vmVchCatgs: ArrayList<VmVchCatg>,
    val vtRetrofittingDtlsAppl: Any
)