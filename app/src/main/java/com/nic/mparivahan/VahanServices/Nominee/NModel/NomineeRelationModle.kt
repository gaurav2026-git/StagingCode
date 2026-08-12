package com.nic.mparivahan.VahanServices.Nominee.NModel

import androidx.annotation.Keep

@Keep

data class NomineeRelationModle(
    val apiMessage: ApiMessage,
    val `data`: ArrayList<Data>
)